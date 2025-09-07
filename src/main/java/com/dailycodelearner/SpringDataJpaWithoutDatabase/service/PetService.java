package com.dailycodelearner.SpringDataJpaWithoutDatabase.service;


import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.PetDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.exception.PetNotFoundException;

/**
 * @author abhishekvermaa10
 */
public interface PetService {

    PetDTO findPet(int petId) throws PetNotFoundException;

    Double findAverageAgeOfPet();

}
