package com.dailycodelearner.SpringDataJpaWithoutDatabase.repository;


import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Owner;

import java.util.List;
import java.util.Optional;



/**
 * @author abhishekvermaa10
 */
public interface OwnerRepository {

    void save(Owner owner);

    Optional<Owner> findById(int ownerId);

    void updatePetDetails(int ownerId, String petName);

    void deleteById(int ownerId);

    List<Owner> findAll();

}


