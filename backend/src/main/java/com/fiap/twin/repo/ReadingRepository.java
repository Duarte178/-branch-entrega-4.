package com.fiap.twin.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fiap.twin.domain.Reading;
import java.time.Instant;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReadingRepository extends JpaRepository<Reading, Long> {
  List<Reading> findTop100BySensorIdOrderByCreatedAtDesc(String sensorId);

  @Query("select r from Reading r where r.createdAt >= :from order by r.createdAt desc")
  List<Reading> findRecent(@Param("from") Instant from);
}
