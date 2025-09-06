package com.dailycodelearner.SpringDataJpaWithoutDatabase.repository;



import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;



/**
 * @author abhishekvermaa10
 */
public interface PetRepository extends JpaRepository<Pet,Integer> {


}
