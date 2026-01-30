package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.pet.PetRepository;
import com.udacity.jdnd.course3.critter.user.Employee;
import com.udacity.jdnd.course3.critter.user.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ScheduleService {

    private final ScheduleRepository scheduleRepo;
    private final EmployeeRepository employeeRepo;
    private final PetRepository petRepo;

    public ScheduleService(ScheduleRepository scheduleRepo,
                           EmployeeRepository employeeRepo,
                           PetRepository petRepo) {
        this.scheduleRepo = scheduleRepo;
        this.employeeRepo = employeeRepo;
        this.petRepo = petRepo;
    }

    public Schedule saveSchedule(Schedule schedule,
                                 List<Long> employeeIds,
                                 List<Long> petIds) {

        List<Employee> employees = employeeRepo.findAllById(employeeIds);
        List<Pet> pets = petRepo.findAllById(petIds);

        schedule.setEmployees(employees);
        schedule.setPets(pets);

        return scheduleRepo.save(schedule);
    }

    public List<Schedule> getAllSchedules() {
        return scheduleRepo.findAll();
    }

    public List<Schedule> getSchedulesForPet(long petId) {
        return scheduleRepo.findAll()
                .stream()
                .filter(s -> s.getPets()
                        .stream()
                        .anyMatch(p -> p.getId().equals(petId)))
                .collect(Collectors.toList());
    }

    public List<Schedule> getSchedulesForEmployee(long employeeId) {
        return scheduleRepo.findAll()
                .stream()
                .filter(s -> s.getEmployees()
                        .stream()
                        .anyMatch(e -> e.getId().equals(employeeId)))
                .collect(Collectors.toList());
    }

    public List<Schedule> getSchedulesForCustomer(long customerId) {
        return scheduleRepo.findAll()
                .stream()
                .filter(s -> s.getPets()
                        .stream()
                        .anyMatch(p ->
                                p.getCustomer() != null &&
                                        p.getCustomer().getId().equals(customerId)))
                .collect(Collectors.toList());
    }
}
