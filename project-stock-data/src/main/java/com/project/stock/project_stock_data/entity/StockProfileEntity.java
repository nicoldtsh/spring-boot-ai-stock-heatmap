package com.project.stock.project_stock_data.entity;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "stock_profiles")
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class StockProfileEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(length = 255)
  private String name;

  @Column(length = 255)
  private String industry;

  @Column(name = "market_cap")
  private Double marketCap;

  private String logo;

  @Column(name = "share_outstanding")
  private Double shareOutstanding;

  private String country;

  private String currency;

  private String exchange;

  @Column(name = "ipo_date")
  private LocalDate ipoDate;

  private String phone;

  private String website;

  @OneToOne
  @JoinColumn(name = "stock_id", nullable = false, unique = true)
  @Setter
  private StockEntity stockEntity;
}
