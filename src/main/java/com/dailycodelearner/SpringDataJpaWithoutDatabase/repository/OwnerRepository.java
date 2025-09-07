package com.dailycodelearner.SpringDataJpaWithoutDatabase.repository;


import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Owner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


/**
 * @author abhishekvermaa10
 */
public interface OwnerRepository extends JpaRepository<Owner,Integer> {

   List<Owner> findByFirstNameStartsWith(String initials);

   Optional<Owner> findByPet_Id(Integer petId);
}


