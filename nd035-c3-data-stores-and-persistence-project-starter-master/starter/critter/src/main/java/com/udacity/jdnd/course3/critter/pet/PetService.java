package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PetService {

    private final PetRepository petRepo;
    private final CustomerRepository customerRepo;

    public PetService(PetRepository petRepo,
                      CustomerRepository customerRepo) {
        this.petRepo = petRepo;
        this.customerRepo = customerRepo;
    }

    public Pet save(Pet pet, Long ownerId) {
        Customer owner = customerRepo.findById(ownerId).orElseThrow();
        pet.setCustomer(owner);

        Pet saved = petRepo.save(pet);
        owner.getPets().add(saved);
        customerRepo.save(owner);

        return saved;
    }

    public Pet get(Long id) {
        return petRepo.findById(id).orElse(null);
    }

    public List<Pet> all() {
        return petRepo.findAll();
    }

    public List<Pet> byOwner(Long ownerId) {
        return customerRepo.findById(ownerId)
                .map(Customer::getPets)
                .orElse(List.of());
    }
}
