package ir.negahdar.heli.unititem;

import java.util.List;

/** Unit-item (asset) operations: register, list, search, detail, logbook and history views. */
public interface AssetService {

    AssetDto create(AssetRequest request);

    List<AssetDto> listAll();

    List<AssetDto> search(String q);

    AssetDto getById(Long id);

    AssetDetailDto getDetailById(Long id);

    Asset findById(Long id);

    List<LogbookEntryDto> logbook(Long assetId);

    List<HistoricalRecordDto> history(Long assetId);
}
