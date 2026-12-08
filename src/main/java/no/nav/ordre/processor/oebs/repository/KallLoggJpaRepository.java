package no.nav.ordre.processor.oebs.repository;

import no.nav.ordre.processor.oebs.repository.entity.KallLogg;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KallLoggJpaRepository extends JpaRepository<KallLogg, Long> {

}
