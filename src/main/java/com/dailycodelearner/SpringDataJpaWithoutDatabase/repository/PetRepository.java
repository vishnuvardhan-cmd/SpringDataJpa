package com.dailycodelearner.SpringDataJpaWithoutDatabase.repository;



import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;


/**
 * @author abhishekvermaa10
 */
public interface PetRepository extends JpaRepository<Pet,Integer> {

    @Query("Select p from Pet p JOIN FETCH p.owner where p.id=:id")
    Optional<Pet> findPetById(int id);

    @Query("Select AVG(YEAR(CURRENT_DATE) -YEAR(p.birthDate)) from Pet p")
    Optional<Double> findAverageAgeOfPet();
}
