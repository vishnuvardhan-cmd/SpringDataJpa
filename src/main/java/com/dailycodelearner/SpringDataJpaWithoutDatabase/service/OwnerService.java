package com.dailycodelearner.SpringDataJpaWithoutDatabase.service;


import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.OwnerDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.exception.OwnerNotFoundException;

import java.time.LocalDate;
import java.util.List;



/**
 * @author abhishekvermaa10
 */
public interface OwnerService {

    OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException;

    List<OwnerDTO> findAllOwnersByFirstNameInitials(String firstNameInitials);

    OwnerDTO findOwnerByPetId(int petId) throws OwnerNotFoundException;

    List<OwnerDTO> findByAllOwnersByPetDateOfBirthBetween(LocalDate startDate,LocalDate endDate);

    List<Object[]> findIdAndFirstNameAndLastNameAndPetNameOfPaginatedOwners(int pageNumber,int numberOfRecordsPerPage);

}

