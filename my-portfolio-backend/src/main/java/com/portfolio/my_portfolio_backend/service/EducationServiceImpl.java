package com.portfolio.my_portfolio_backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Validator;

import com.portfolio.my_portfolio_backend.exception.ValidationException;
import com.portfolio.my_portfolio_backend.model.Education;
import com.portfolio.my_portfolio_backend.repository.IEducationRepository;


@Service
public class EducationServiceImpl implements IEducationService {

    private final IEducationRepository educationRepository;
            private final Validator validator;




    public EducationServiceImpl(IEducationRepository educationRepository, Validator validator) {
                this.educationRepository = educationRepository;
                this.validator = validator;
            }

    @Override
            @Transactional(readOnly = true)

    public List<Education> findAll() {
        return educationRepository.findAll();
    }

    @Override
            @Transactional(readOnly = true)

    public Optional<Education> findById(Long id) {
        return educationRepository.findById(id);
    }
    @Override
            @Transactional

    public Education save(Education education) {
        // BindingResult: interfaz de Spring que es el contenedor de errores de una validación. 
                BindingResult result = new BeanPropertyBindingResult(education, "education");
                // Equivale al MessageBag / $validator->errors() de Laravel.
                validator.validate(education, result);
                if (result.hasErrors()) {
                    throw new ValidationException(result);
                }
        // // Validación 1: Asegurar que la fecha de inicio no sea nula, como exige la DB
        // if (education.getStartDate() == null) {
        //     throw new IllegalArgumentException("La fecha de inicio de la educación no puede estar vacía.");
        // }

        // // Validación 2: La fecha de inicio no puede ser posterior a la de fin
        // if(education.getEndDate() != null && education.getStartDate().isAfter(education.getEndDate())) {
        //     throw new IllegalArgumentException("La fecha de inicio de la educación no puede ser posterior a la fecha de fin.");
        // }

        return educationRepository.save(education);
    }

    @Override
            @Transactional

    public void deleteById(Long id) {
        System.out.println("Eliminando educación por ID: " + id + " en el servicio...");
        educationRepository.deleteById(id);
    }

    @Override
            @Transactional(readOnly = true)

    public List<Education> findEducationByPersonalInfoId(Long personalInfoId) {
        return educationRepository.findByPersonalInfoId(personalInfoId);
    }
}
