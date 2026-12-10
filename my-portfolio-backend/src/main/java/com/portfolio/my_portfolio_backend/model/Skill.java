package com.portfolio.my_portfolio_backend.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Skill {
    private Long id;
    private String name; // Ej: "Java", "HTML", "CSS"
    private Integer levelPercentage; // Ej: 90, 85 (para barras de progreso)
    private String iconClass; // Ej: "fab fa-java" para FontAwesome
    private Long personalInfoId; // Clave foránea a PersonalInfo
}

