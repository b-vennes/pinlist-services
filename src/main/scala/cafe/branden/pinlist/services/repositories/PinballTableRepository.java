package cafe.branden.pinlist.services.repositories;

import cafe.branden.pinlist.services.datamodels.PinballTableEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface PinballTableRepository extends PagingAndSortingRepository<PinballTableEntity, Long>, ListCrudRepository<PinballTableEntity, Long> {
    Page<PinballTableEntity> findAllByListID(long listID, Pageable pageable);
}
