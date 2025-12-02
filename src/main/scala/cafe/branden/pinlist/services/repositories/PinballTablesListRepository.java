package cafe.branden.pinlist.services.repositories;

import cafe.branden.pinlist.services.datamodels.PinballTablesListEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface PinballTablesListRepository extends PagingAndSortingRepository<PinballTablesListEntity, Long>, ListCrudRepository<PinballTablesListEntity, Long> {
    Page<PinballTablesListEntity> findAllByOwner(String owner, Pageable pageable);
}
