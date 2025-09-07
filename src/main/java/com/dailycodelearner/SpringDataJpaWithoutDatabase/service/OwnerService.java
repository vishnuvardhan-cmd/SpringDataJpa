package com.dailycodelearner.SpringDataJpaWithoutDatabase.service;


import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.OwnerDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.exception.OwnerNotFoundException;

import java.util.List;



/**
 * @author abhishekvermaa10
 */
public interface OwnerService {



    OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException;

    List<OwnerDTO> findAllOwnersByFirstNameInitials(String firstNameInitials);

    OwnerDTO findOwnerByPetId(int petId) throws OwnerNotFoundException;
}

