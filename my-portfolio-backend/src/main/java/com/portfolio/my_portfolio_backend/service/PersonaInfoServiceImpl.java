package com.portfolio.my_portfolio_backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Validator;

import com.portfolio.my_portfolio_backend.exception.ValidationException;
import com.portfolio.my_portfolio_backend.model.PersonalInfo;
import com.portfolio.my_portfolio_backend.repository.IPersonalInfoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonaInfoServiceImpl implements IPersonaService {

    private final IPersonalInfoRepository personalInfoRepository;
        private final Validator validator;

    // public PersonaInfoServiceImpl(IPersonalInfoRepository personalInfoRepository) {
    //     this.personalInfoRepository = personalInfoRepository;
    // }

@Override
public PersonalInfo save(PersonalInfo personalInfo){
    BindingResult result = new BeanPropertyBindingResult(personalInfo, "personalInfo");
    validator.validate(personalInfo, result);
if(result.hasErrors()){
    // System.out.println("Errores de validación encontrados: " + result.getAllErrors());

    throw new ValidationException( result );
}
    return personalInfoRepository.save(personalInfo);
}

@Override
public Optional<PersonalInfo> findById(Long id) {
    return personalInfoRepository.findById(id);
}

@Override
public List<PersonalInfo> findAll() {
    return personalInfoRepository.findAll();
}

@Override
public void deleteById(Long id) {
    personalInfoRepository.deleteById(id);
}

}
