package a.syrov.creditapi.repo;

import a.syrov.creditapi.domain.CreditApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditApplicationRepository extends JpaRepository<CreditApplication, Long> {}
