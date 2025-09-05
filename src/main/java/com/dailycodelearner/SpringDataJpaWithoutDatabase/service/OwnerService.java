package com.dailycodelearner.SpringDataJpaWithoutDatabase.service;


import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.OwnerDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.exception.OwnerNotFoundException;

import java.util.List;



/**
 * @author abhishekvermaa10
 */
public interface OwnerService {

    void saveOwner(OwnerDTO ownerDTO);

    OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException;

    void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException;

    void deleteOwner(int ownerId) throws OwnerNotFoundException;

    List<OwnerDTO> findAllOwners();

}

