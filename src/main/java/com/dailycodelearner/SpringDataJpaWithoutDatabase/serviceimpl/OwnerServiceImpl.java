package com.dailycodelearner.SpringDataJpaWithoutDatabase.serviceimpl;



import java.util.List;
import java.util.Optional;

import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.OwnerDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Owner;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.exception.OwnerNotFoundException;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.repository.OwnerRepository;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.service.OwnerService;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.util.OwnerMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;



import lombok.RequiredArgsConstructor;

/**
 * @author abhishekvermaa10
 */

@RequiredArgsConstructor
@Service
public class OwnerServiceImpl implements OwnerService {

    private final OwnerRepository ownerRepository;

    @Value("${owner.not.found}")
    private String ownerNotFound;

    @Value("${owner.pet.not.found}")
    private String ownerPetNotFound;

    private final OwnerMapper ownerMapper;


    @Override
    public OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException {
        return ownerRepository.findById(ownerId).map(ownerMapper::ownerToOwnerDTO)
                .orElseThrow(() -> new OwnerNotFoundException(String.format(ownerNotFound, ownerId)));
    }

    @Override
    public List<OwnerDTO> findAllOwnersByFirstNameInitials(String firstNameInitials) {
        List<OwnerDTO> ownerDTOList= ownerRepository.findByFirstNameStartsWith(firstNameInitials).
                stream()
                .map(ownerMapper::ownerToOwnerDTO)
                .toList();
        return ownerDTOList;
    }

    @Override
    public OwnerDTO findOwnerByPetId(int petId) throws OwnerNotFoundException {
       return ownerRepository.findByPet_Id(petId)
                .map(ownerMapper::ownerToOwnerDTO)
                .orElseThrow(()->new OwnerNotFoundException(String.format(ownerPetNotFound,petId)));

    }


}

