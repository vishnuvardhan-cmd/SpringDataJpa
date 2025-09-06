package com.dailycodelearner.SpringDataJpaWithoutDatabase.repositoryimpl;



import java.util.List;
import java.util.Optional;

import com.dailycodelearner.SpringDataJpaWithoutDatabase.entity.Owner;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.repository.OwnerRepository;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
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
        Session unwrap = entityManager.unwrap(Session.class);
        unwrap.persist(owner);
    }

    @Override
    public Optional<Owner> findById(int ownerId) {
        Session unwrap = entityManager.unwrap(Session.class);
        Owner owner = unwrap.find(Owner.class, ownerId);
        return Optional.ofNullable(owner);
    }

    @Transactional
    @Override
    public void updatePetDetails(int ownerId, String petName) {
        Session unwrap = entityManager.unwrap(Session.class);
//        unwrap.getTransaction().begin();
        Owner owner = unwrap.find(Owner.class, ownerId);
        owner.getPet().setName(petName);
//        unwrap.merge(owner);
//        unwrap.getTransaction().commit();

    }

    @Transactional
    @Override
    public void deleteById(int ownerId) {
        Session unwrap = entityManager.unwrap(Session.class);
        Owner owner=unwrap.find(Owner.class,ownerId);
        unwrap.remove(owner);
    }

    @Override
    public List<Owner> findAll() {
        Session unwrap = entityManager.unwrap(Session.class);
        List<Owner> fromOwner = unwrap.createQuery("from Owner").list();
        return fromOwner;
    }

}
