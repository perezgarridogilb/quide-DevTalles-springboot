package com.portfolio.my_portfolio_backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;

import com.portfolio.my_portfolio_backend.model.Experience;
import com.portfolio.my_portfolio_backend.repository.IExperienceRepository;
import org.springframework.validation.Validator;
import com.portfolio.my_portfolio_backend.exception.ValidationException;


@Service
public class ExperienceServiceImpl implements IExperienceService {
        private final IExperienceRepository experienceRepository;
            private final Validator validator;


    public ExperienceServiceImpl(IExperienceRepository experienceRepository, Validator validator) {
                this.experienceRepository = experienceRepository;
                this.validator = validator;
            }

    @Override
                @Transactional(readOnly = true)

    public List<Experience> findAll() {
        return experienceRepository.findAll();
    }

    @Override
                @Transactional(readOnly = true)

    public Optional<Experience> findById(Long id) {
        return experienceRepository.findById(id);
    }

     @Override
                 @Transactional

    public Experience save(Experience experience) {
        // // Validación 1: Asegurar que la fecha de inicio no sea nula
        // if(experience.getStartDate() == null){
        //     throw new IllegalArgumentException("La fecha de inicio de la experiencia no puede estar vacía.");
        // }

        // // Validación 2: La fecha de inicio no puede ser posterior a la de fin (solo si end_date no es nula)
        // if(experience.getEndDate()!=null
        //         && experience.getStartDate().isAfter(experience.getEndDate())
        // ){
        //     throw new IllegalArgumentException("La fecha de inicio de la experiencia no puede ser posterior a la fecha de fin.");
        // }

        // // Validaciones 3 y 4 (ya estaban bien):
        // if(experience.getJobTitle()==null || experience.getJobTitle().trim().isEmpty()){
        //     throw new IllegalArgumentException("El título del trabajo no puede estar vacío.");
        // }
        // if(experience.getCompanyName()==null || experience.getCompanyName().trim().isEmpty()){
        //     throw new IllegalArgumentException("El nombre de la compañía no puede estar vacío.");
        // }
                        BindingResult result = new BeanPropertyBindingResult(experience, "experience");
                validator.validate(experience, result);
                                if (result.hasErrors()) {
                    throw new ValidationException(result);
                }
        return experienceRepository.save(experience);
    }

    @Override
                     @Transactional

    public void deleteById(Long id) {
        System.out.println("Eliminando experiencia por ID: " + id + " en el servicio...");
        experienceRepository.deleteById(id);
    }

    @Override
                @Transactional(readOnly = true)

    public List<Experience> findExperienceByPersonalInfoId(Long personalInfoId) {
        return experienceRepository.findByPersonalInfoId(personalInfoId);
    }
}
