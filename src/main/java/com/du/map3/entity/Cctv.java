package com.du.map3.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cctv")
@Getter
@Setter
public class Cctv {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String district;
    private String dong ;
    private String manage_no;
    private String lot_address;
    private String road_address;

    private Double latitude;
    private Double longitude;

    private String install_year;
}