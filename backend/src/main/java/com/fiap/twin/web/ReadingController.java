package com.fiap.twin.web;

import com.fiap.twin.domain.Reading;
import com.fiap.twin.repo.ReadingRepository;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/readings")
public class ReadingController {
  private final ReadingRepository repo;
  public ReadingController(ReadingRepository repo){ this.repo = repo; }

  @GetMapping
  public List<Reading> list(@RequestParam(required=false) String sensorId,
                            @RequestParam(defaultValue="100") int limit){
    if (sensorId != null) {
      return repo.findTop100BySensorIdOrderByCreatedAtDesc(sensorId).stream().limit(limit).toList();
    }
    return repo.findRecent(Instant.now().minus(Duration.ofHours(24)));
  }

  @PostMapping
  public Reading create(@RequestBody Reading r){
    r.setId(null);
    r.setCreatedAt(Instant.now());
    return repo.save(r);
  }
}
