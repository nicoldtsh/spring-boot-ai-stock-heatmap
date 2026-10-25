package com.project.stock.project_stock_data.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "stocks")
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StockEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, length = 5)
  private String symbol;

  @Column(length = 255)
  private String name;

  private String sector;

  @Column (name = "sub_industry")
  private String subIndustry;

  @OneToOne(mappedBy = "stockEntity", cascade = CascadeType.ALL,
      fetch = jakarta.persistence.FetchType.LAZY)
  private StockProfileEntity stockProfileEntity;
}
