package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.user.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    // Find all schedules that contain this specific employee
    List<Schedule> findAllByEmployees(Employee employee);

    // Find all schedules that contain this specific pet
    List<Schedule> findAllByPets(Pet pet);

    // Find all schedules for a LIST of pets (We use this to find Customer schedules!)
    List<Schedule> findAllByPetsIn(List<Pet> pets);
}
