package com.portfolio.my_portfolio_backend;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import com.portfolio.my_portfolio_backend.model.Education;
import com.portfolio.my_portfolio_backend.service.IEducationService;
import com.portfolio.my_portfolio_backend.service.IPersonaService;

/**
 * Sandbox temporal para probar consultas/servicios con el contexto real.
 * Ejecutar un solo método: ./mvnw test -Dtest=PlaygroundTest#nombreDelMetodo
 */
@SpringBootTest
@Transactional
class PlaygroundTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private IEducationService educationService;

    @Autowired
    private IPersonaService personaService;

    @Test
    void listarPersonalInfo() {
        System.out.println("Personas: " + personaService.findAll());
    }

    @Test
    void listarEducacion() {
        List<Education> todas = educationService.findAll();
        System.out.println("Educaciones: " + todas);
    }

    @Test
    void insertarEducacion() {
        Education education = new Education();
        education.setDegree("Curso de prueba");
        education.setInstitution("Universidad de prueba");
        education.setStartDate(LocalDate.of(2024, 1, 1));
        education.setPersonalInfoId(1L);

        Education saved = educationService.save(education);
        System.out.println("Guardada con id: " + saved.getId());
        System.out.println("Total ahora: " + educationService.findAll().size());
    }

    @Test
    void consultaSqlDirecta() {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM personal_info", Integer.class);
        System.out.println("personal_info count = " + count);
    }
}
