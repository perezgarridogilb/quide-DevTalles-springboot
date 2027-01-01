package com.portfolio.my_portfolio_backend.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.portfolio.my_portfolio_backend.model.Skill;
import com.portfolio.my_portfolio_backend.repository.ISkillRepository;

@SpringBootTest
public class SkillServiceTest {
    @Autowired
    private ISkillService skillService;
    @Autowired
    private ISkillRepository skillRepository;

    @Test
void testSaveValidSkill(){
    Skill validSkill = new Skill(null, "Java", 90, "fab fa-java", 1L);
    Skill savedSkill = skillService.save(validSkill);

    assertNotNull(savedSkill.getId(), "El objeto guardado debe tener un ID asignado");

    assertNotNull(skillRepository
            .findById(savedSkill.getId())
            .orElse(null), "El objeto guardado debe existir en la base de datos");
}

}
