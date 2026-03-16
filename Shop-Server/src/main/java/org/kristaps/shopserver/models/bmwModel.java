package org.kristaps.shopserver.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data

public class bmwModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String modelis;
    Double motoratilpums;
    String krasa;
    Integer nobraukums;
    Integer gads;
    Double cena;
    String attelaUrl;

}
