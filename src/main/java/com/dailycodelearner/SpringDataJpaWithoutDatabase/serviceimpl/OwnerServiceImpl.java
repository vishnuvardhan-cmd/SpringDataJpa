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

    private final OwnerMapper ownerMapper;

    @Override
    public void saveOwner(OwnerDTO ownerDTO) {
        Owner owner = ownerMapper.ownerDTOToOwner(ownerDTO);
        ownerRepository.save(owner);
    }

    @Override
    public OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException {
        return ownerRepository.findById(ownerId).map(ownerMapper::ownerToOwnerDTO)
                .orElseThrow(() -> new OwnerNotFoundException(String.format(ownerNotFound, ownerId)));
    }

    @Override
    public void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException {
        Optional<Owner> optionalOwner = ownerRepository.findById(ownerId);
        if (optionalOwner.isEmpty()) {
            throw new OwnerNotFoundException(String.format(ownerNotFound, ownerId));
        }
        Owner owner = optionalOwner.get();
        owner.getPet().setName(petName);
        ownerRepository.save(owner);
    }

    @Override
    public void deleteOwner(int ownerId) throws OwnerNotFoundException {
        Optional<Owner> optionalOwner = ownerRepository.findById(ownerId);
        if (optionalOwner.isEmpty()) {
            throw new OwnerNotFoundException(String.format(ownerNotFound, ownerId));
        } else {
            ownerRepository.deleteById(ownerId);
        }
    }

    @Override
    public List<OwnerDTO> findAllOwners() {
        return ownerRepository.findAll().stream().map(ownerMapper::ownerToOwnerDTO).toList();
    }

}

