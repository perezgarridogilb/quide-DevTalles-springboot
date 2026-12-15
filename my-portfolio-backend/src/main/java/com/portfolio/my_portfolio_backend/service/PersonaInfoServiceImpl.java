package com.portfolio.my_portfolio_backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.portfolio.my_portfolio_backend.model.PersonalInfo;
import com.portfolio.my_portfolio_backend.repository.IPersonalInfoRepository;

@Service
public class PersonaInfoServiceImpl implements IPersonaService {

    private final IPersonalInfoRepository personalInfoRepository;
    public PersonaInfoServiceImpl(IPersonalInfoRepository personalInfoRepository) {
        this.personalInfoRepository = personalInfoRepository;
    }

@Override
public PersonalInfo save(PersonalInfo info){
    return personalInfoRepository.save(info);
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
