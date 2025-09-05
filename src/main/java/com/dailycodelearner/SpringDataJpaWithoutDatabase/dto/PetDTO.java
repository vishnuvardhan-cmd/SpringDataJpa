package com.dailycodelearner.SpringDataJpaWithoutDatabase.dto;

import com.dailycodelearner.SpringDataJpaWithoutDatabase.enums.Gender;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.enums.PetType;
import lombok.*;

/**
 * @author abhishekvermaa10
 */

@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public abstract class PetDTO {

    @EqualsAndHashCode.Include
    private int id;
    private String name;
    private Gender gender;
    private PetType type;
    private OwnerDTO ownerDTO;

}
