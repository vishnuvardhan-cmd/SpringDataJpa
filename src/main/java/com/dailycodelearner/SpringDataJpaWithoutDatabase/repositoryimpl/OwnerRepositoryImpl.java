package com.dailycodelearner.SpringDataJpaWithoutDatabase.repositoryimpl;



import java.util.List;
import java.util.Optional;

import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Owner;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.repository.OwnerRepository;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;



import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceContext;



/**
 * @author abhishekvermaa10
 */
@Repository
public class OwnerRepositoryImpl implements OwnerRepository {


    @PersistenceContext
    private EntityManager entityManager;


    @Override
    public void save(Owner owner) {
        throw new UnsupportedOperationException("Adding new owner is not supported.");
    }

    @Override
    public Optional<Owner> findById(int ownerId) {
        throw new UnsupportedOperationException("Fetching owner by ownerId is not supported.");
    }

    @Override
    public void updatePetDetails(int ownerId, String petName) {
        throw new UnsupportedOperationException("Updating name of pet by ownerId is not supported.");
    }

    @Override
    public void deleteById(int ownerId) {
        throw new UnsupportedOperationException("Deleting owner by ownerId is not supported.");
    }

    @Override
    public List<Owner> findAll() {
        throw new UnsupportedOperationException("Fetching all owners is not supported.");
    }

}
