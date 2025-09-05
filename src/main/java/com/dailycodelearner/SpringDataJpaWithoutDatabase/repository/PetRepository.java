package com.dailycodelearner.SpringDataJpaWithoutDatabase.repository;



import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Pet;

import java.util.Optional;



/**
 * @author abhishekvermaa10
 */
public interface PetRepository {

    Optional<Pet> findById(int petId);

}
