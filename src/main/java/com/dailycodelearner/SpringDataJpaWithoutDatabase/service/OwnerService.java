package com.dailycodelearner.SpringDataJpaWithoutDatabase.service;


import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.OwnerDTO;

import java.util.List;



/**
 * @author abhishekvermaa10
 */
public interface OwnerService {

    List<OwnerDTO> findAllOwners();

    List<OwnerDTO> findAllSortedOwners(String sortingParameter,boolean sortDescending);

    List<OwnerDTO> findAllPaginatedOwners(int pageNumber, int pageSize);

    List<OwnerDTO> findAllPaginatedAndSortedOwners(int pageNumber, int pageSize, String sortingParameter,boolean sortDescending);
}

