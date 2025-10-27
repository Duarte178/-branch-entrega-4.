package com.fiap.twin.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "reading")
public class Reading {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name="sensor_id", nullable=false)
  private String sensorId;

  @Column(nullable=false)
  private Double value;

  private String unit;

  @Column(name="created_at", nullable=false)
  private Instant createdAt = Instant.now();

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getSensorId() { return sensorId; }
  public void setSensorId(String sensorId) { this.sensorId = sensorId; }
  public Double getValue() { return value; }
  public void setValue(Double value) { this.value = value; }
  public String getUnit() { return unit; }
  public void setUnit(String unit) { this.unit = unit; }
  public Instant getCreatedAt() { return createdAt; }
  public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
