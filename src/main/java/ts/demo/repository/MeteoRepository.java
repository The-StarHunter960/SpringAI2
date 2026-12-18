package ts.demo.repository;

import ts.demo.entity.Location;
import ts.demo.entity.Meteo;
import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;

@RepositoryRestResource(path = "meteos")
public interface MeteoRepository extends JpaRepository<Meteo, Long> {

    Page<Meteo> findByDateGreaterThanEqualAndLocation(
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date,
            Location location,
            Pageable pageable
    );
}