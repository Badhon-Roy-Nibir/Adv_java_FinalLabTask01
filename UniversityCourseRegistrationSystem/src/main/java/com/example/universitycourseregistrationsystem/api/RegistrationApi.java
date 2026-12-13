package com.example.universitycourseregistrationsystem.api;

import com.example.universitycourseregistrationsystem.domain.Course;
import com.example.universitycourseregistrationsystem.domain.Registration;
import com.example.universitycourseregistrationsystem.service.RegistrationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/registration")
public class RegistrationApi {

    private RegistrationService registrationService;

    public RegistrationApi(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping()
    public List<Registration> getAll(){
        return this.registrationService.getAll();
    }
    @GetMapping("/{id}")
    public Registration getById(@PathVariable long id){
        return this.registrationService.getById(id);
    }
    @PostMapping()
    public void save(Registration registration){
        this.registrationService.save(registration);
    }
    @PutMapping()
    public void update(@PathVariable long id, @RequestBody Registration registration){
        this.registrationService.update(id,registration);
    }
    @DeleteMapping()
    public void delete(@PathVariable long id){
        this.registrationService.delete(id);

    }
}
