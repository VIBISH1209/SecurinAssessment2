package com.vibish.cve_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.vibish.cve_service.entity.CveService;

import java.util.List;
import java.util.Optional;

@Repository
public interface CveRepo extends JpaRepository<CveService, Long> {
    Optional<CveService> findBycveId(String id);
     boolean existsBycveId(String id);
}
