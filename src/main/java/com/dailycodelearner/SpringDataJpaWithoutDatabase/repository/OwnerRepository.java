package com.dailycodelearner.SpringDataJpaWithoutDatabase.repository;


import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Owner;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Pet;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


/**
 * @author abhishekvermaa10
 */
public interface OwnerRepository extends JpaRepository<Owner,Integer> {

    @Query("Select o from Owner o JOIN FETCH o.pet where o.id=:id")
    Optional<Owner> findById(int id);

    @Query("Select o from Owner o JOIN FETCH o.pet where o.firstName LIKE CONCAT(:firstName,'%')")
    List<Owner> findByFirstNameStartsWith(String firstName);
    @Query("Select o from Owner o JOIN FETCH o.pet where o.pet.id=:petId")
    Optional<Owner> findOwnerByPetId(int petId);
    @Query("Select o from Owner o JOIN FETCH o.pet where o.pet.birthDate BETWEEN :startDate AND :endDate")
    List<Owner> findAllOwnersByPetDateOfBirthRange(LocalDate startDate, LocalDate endDate);
    @Query("Select o.id,o.firstName,o.lastName,o.pet.name from Owner o JOIN o.pet")
    List<Object[]> findIdAndFirstNameAndLastNameAndPetName(Pageable pageable);

    int pet(Pet pet);
}


