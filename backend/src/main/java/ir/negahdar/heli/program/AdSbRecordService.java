package ir.negahdar.heli.program;

import java.util.List;

/** Directives / standard approvals (AD, SB, SOF, ASAM, MWO) that drive
 *  maintenance work: applicability, due date and compliance status. */
public interface AdSbRecordService {

    List<AdSbRecordDto> list(Long assetId);

    AdSbRecordDto getById(Long id);

    AdSbRecordDto create(AdSbRecordRequest request);

    AdSbRecordDto update(Long id, AdSbRecordRequest request);
}
