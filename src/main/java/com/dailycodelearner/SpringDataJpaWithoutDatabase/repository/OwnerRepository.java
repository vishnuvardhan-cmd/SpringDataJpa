package com.dailycodelearner.SpringDataJpaWithoutDatabase.repository;


import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Owner;
import org.springframework.data.jpa.repository.JpaRepository;



/**
 * @author abhishekvermaa10
 */
public interface OwnerRepository extends JpaRepository<Owner,Integer> {


}


