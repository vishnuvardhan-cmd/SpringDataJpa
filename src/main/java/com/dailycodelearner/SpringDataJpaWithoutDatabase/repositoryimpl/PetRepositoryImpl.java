package com.dailycodelearner.SpringDataJpaWithoutDatabase.repositoryimpl;



import java.util.Optional;

import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Pet;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.repository.PetRepository;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;



import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceUnit;

/**
 * @author abhishekvermaa10
 */
@Repository
public class PetRepositoryImpl implements PetRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<Pet> findById(int petId) {
        throw new UnsupportedOperationException("Fetching pet by petId is not supported.");
    }

}

