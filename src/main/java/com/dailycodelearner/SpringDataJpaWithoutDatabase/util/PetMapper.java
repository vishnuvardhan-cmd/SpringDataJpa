package com.dailycodelearner.SpringDataJpaWithoutDatabase.util;

import ch.qos.logback.core.model.ComponentModel;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.DomesticPetDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.PetDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.WildPetDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.DomesticPet;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Pet;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.WildPet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PetMapper {
   String UNSUPPORTED_PET_INSTANCE = "Unsupported pet instance: %s";

    default PetDTO petToPetDTO(Pet pet) {
        return switch (pet) {
            case DomesticPet domesticPet -> domesticPetToDomesticPetDTO(domesticPet);
            case WildPet wildPet -> wildPetToWildPetDTO(wildPet);
            default -> throw new IllegalArgumentException(String.format(UNSUPPORTED_PET_INSTANCE, pet.getClass()));
        };
    }

    @Mapping(target="ownerDTO.petDTO",ignore = true)
    @Mapping(source="domesticPet.owner",target = "ownerDTO")
    DomesticPetDTO domesticPetToDomesticPetDTO(DomesticPet domesticPet);

    @Mapping(target="ownerDTO.petDTO",ignore = true)
    @Mapping(source = "wildPet.owner",target="ownerDTO")
    WildPetDTO wildPetToWildPetDTO(WildPet wildPet);
}
