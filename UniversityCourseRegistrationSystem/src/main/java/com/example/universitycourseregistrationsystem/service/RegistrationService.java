package com.example.universitycourseregistrationsystem.service;

import com.example.universitycourseregistrationsystem.domain.Registration;
import com.example.universitycourseregistrationsystem.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistrationService {
    private RegistrationRepository registrationRepository;

    public RegistrationService(RegistrationRepository registrationRepository) {
        this.registrationRepository = registrationRepository;
    }

    public List<Registration> getAll(){
        return this.registrationRepository.getAllRegistrations();
    }
    public Registration getById(long id){
        return this.registrationRepository.getRegistrationById(id);



    }
    public void save(Registration registration){
        this.registrationRepository.saveRegistration(registration);
    }
    public void update(long id, Registration registration){
        this.registrationRepository.updateRegistration(id, registration);
    }
    public void delete(long id){
        this.registrationRepository.deleteRegistration(id);
    }
}
