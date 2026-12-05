package ir.negahdar.heli.unititem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AssemblyRepository extends JpaRepository<Assembly, Long> {

    List<Assembly> findByHelicopterId(Long helicopterId);
}
