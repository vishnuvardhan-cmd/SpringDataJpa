package com.dailycodelearner.SpringDataJpaWithoutDatabase.serviceimpl;



import java.util.List;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.dto.OwnerDTO;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.repository.OwnerRepository;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.service.OwnerService;
import com.dailycodelearner.SpringDataJpaWithoutDatabase.util.OwnerMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;



import lombok.RequiredArgsConstructor;

/**
 * @author abhishekvermaa10
 */

@RequiredArgsConstructor
@Service
public class OwnerServiceImpl implements OwnerService {

    private final OwnerRepository ownerRepository;



    private final OwnerMapper ownerMapper;



    @Override
    public List<OwnerDTO> findAllOwners() {
        return ownerRepository.findAll().stream().map(ownerMapper::ownerToOwnerDTO).toList();
    }

    @Override
    public List<OwnerDTO> findAllSortedOwners(String sortingParameter, boolean sortDescending) {
        Direction direction=sortDescending? Direction.DESC: Direction.ASC;
        Sort sort= Sort.by(direction,sortingParameter);
        return ownerRepository.
                findAll(sort).
                stream().
                map(ownerMapper::ownerToOwnerDTO).toList();
    }

    @Override
    public List<OwnerDTO> findAllPaginatedOwners(int pageNumber, int pageSize) {
        Pageable pageable= PageRequest.of(pageNumber,pageSize);
        return ownerRepository.
                findAll(pageable).
                stream().
                map(ownerMapper::ownerToOwnerDTO).toList();
    }

    @Override
    public List<OwnerDTO> findAllPaginatedAndSortedOwners(int pageNumber, int pageSize, String sortingParameter, boolean sortDescending) {
        Direction direction=sortDescending? Direction.DESC: Direction.ASC;
        Sort sort= Sort.by(direction,sortingParameter);
        Pageable pageable= PageRequest.of(pageNumber,pageSize,sort);
        return ownerRepository.
                findAll(pageable).
                stream().map(ownerMapper::ownerToOwnerDTO).toList();
    }

}

