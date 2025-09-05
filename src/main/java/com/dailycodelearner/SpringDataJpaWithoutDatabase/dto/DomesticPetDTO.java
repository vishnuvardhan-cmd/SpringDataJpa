package com.dailycodelearner.SpringDataJpaWithoutDatabase.dto;



import java.time.LocalDate;


import com.dailycodelearner.SpringDataJpaWithoutDatabase.enums.Gender;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.enums.PetType;
import lombok.*;

/**
 * @author abhishekvermaa10
 */

@ToString(callSuper = true)
@Setter
@Getter
@NoArgsConstructor
public class DomesticPetDTO extends PetDTO {

    private LocalDate birthDate;

    @Builder
    public DomesticPetDTO(int id, String name, Gender gender, PetType type, OwnerDTO ownerDTO, LocalDate birthDate) {
        super(id, name, gender, type, ownerDTO);
        this.birthDate = birthDate;
    }

}

