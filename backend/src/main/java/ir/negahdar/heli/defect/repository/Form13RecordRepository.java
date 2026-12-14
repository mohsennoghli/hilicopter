package ir.negahdar.heli.defect.repository;

import ir.negahdar.heli.defect.model.Form13Record;
import ir.negahdar.heli.defect.model.Form13Status;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Form13RecordRepository extends JpaRepository<Form13Record, Long> {

    /** Newest open -13 of an asset first (id order = creation order). */
    List<Form13Record> findByAssetIdAndStatusOrderByIdDesc(Long assetId, Form13Status status);

    /** All -13 records of one status, newest first (global grid filter). */
    List<Form13Record> findByStatusOrderByIdDesc(Form13Status status);

    /** All -13 records, newest first (global grid, no filter). */
    List<Form13Record> findAllByOrderByIdDesc();

    /** The newest open -13 of an asset, if any — new defects attach here. */
    Optional<Form13Record> findFirstByAssetIdAndStatusOrderByIdDesc(Long assetId, Form13Status status);
}
