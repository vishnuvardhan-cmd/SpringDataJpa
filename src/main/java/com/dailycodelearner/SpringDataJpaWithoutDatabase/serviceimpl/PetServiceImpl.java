package com.dailycodelearner.SpringDataJpaWithoutDatabase.serviceimpl;


import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.PetDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.exception.PetNotFoundException;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.repository.PetRepository;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.service.PetService;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.util.PetMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;



import lombok.RequiredArgsConstructor;

/**
 * @author abhishekvermaa10
 */
@RequiredArgsConstructor
@Service
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;
    @Value("${pet.not.found}")
    private String petNotFound;

    private final PetMapper petMapper;

    @Override
    public PetDTO findPet(int petId) throws PetNotFoundException {
        return petRepository.findById(petId)
                .map(petMapper::petToPetDTO)
                .orElseThrow(() -> new PetNotFoundException(String.format(petNotFound, petId)));
    }

    @Override
    public Double findAverageAgeOfPet() {
        return petRepository.findAverageAgeOfPet().orElse(0.0);
    }

}
