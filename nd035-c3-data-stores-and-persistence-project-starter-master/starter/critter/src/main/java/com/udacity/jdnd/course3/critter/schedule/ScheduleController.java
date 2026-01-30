package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.user.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    private final ScheduleService service;

    public ScheduleController(ScheduleService service) {
        this.service = service;
    }

    @PostMapping
    public ScheduleDTO createSchedule(@RequestBody ScheduleDTO dto) {

        Schedule schedule = new Schedule();
        schedule.setDate(dto.getDate());
        schedule.setActivities(dto.getActivities());

        Schedule saved = service.saveSchedule(
                schedule,
                dto.getEmployeeIds(),
                dto.getPetIds()
        );

        dto.setId(saved.getId());
        return dto;
    }

    @GetMapping
    public List<ScheduleDTO> getAllSchedules() {
        return service.getAllSchedules()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // 🔴 REQUIRED METHOD NAMES
    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> getScheduleForEmployee(@PathVariable Long employeeId) {
        return service.getSchedulesForEmployee(employeeId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> getScheduleForPet(@PathVariable Long petId) {
        return service.getSchedulesForPet(petId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> getScheduleForCustomer(@PathVariable Long customerId) {
        return service.getSchedulesForCustomer(customerId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private ScheduleDTO toDTO(Schedule s) {
        ScheduleDTO dto = new ScheduleDTO();
        dto.setId(s.getId());
        dto.setDate(s.getDate());
        dto.setActivities(s.getActivities());
        dto.setEmployeeIds(
                s.getEmployees().stream()
                        .map(Employee::getId)
                        .collect(Collectors.toList())
        );
        dto.setPetIds(
                s.getPets().stream()
                        .map(Pet::getId)
                        .collect(Collectors.toList())
        );
        return dto;
    }
}
