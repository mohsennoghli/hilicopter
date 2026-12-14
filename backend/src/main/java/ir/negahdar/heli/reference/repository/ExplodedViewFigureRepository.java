package ir.negahdar.heli.reference.repository;

import ir.negahdar.heli.reference.model.ExplodedViewFigure;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExplodedViewFigureRepository extends JpaRepository<ExplodedViewFigure, Long> {

    Optional<ExplodedViewFigure> findByDocumentCodeAndFigureNo(String documentCode, String figureNo);

    /** Insertion order is the manual's table-of-contents order. */
    List<ExplodedViewFigure> findAllByOrderByIdAsc();
}
