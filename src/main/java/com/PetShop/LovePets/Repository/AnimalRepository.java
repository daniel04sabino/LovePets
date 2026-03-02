package com.PetShop.LovePets.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.PetShop.LovePets.Model.Animal;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Long> {

}
