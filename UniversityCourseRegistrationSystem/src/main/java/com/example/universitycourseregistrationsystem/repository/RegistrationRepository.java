package com.example.universitycourseregistrationsystem.repository;

import com.example.universitycourseregistrationsystem.domain.Registration;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class RegistrationRepository {
    private static List<Registration> registrations = new ArrayList<>();

    static {
        registrations.add(new Registration(1, 1,2, LocalDate.of(2026,12,2), "Regigtered"));
        registrations.add(new Registration(2, 3,1, LocalDate.of(2026,12,2), "Regigtered"));
        registrations.add(new Registration(3, 5,3, LocalDate.of(2026,12,2), "Regigtered"));
        registrations.add(new Registration(4, 3,4, LocalDate.of(2026,12,2), "Pending"));
        registrations.add(new Registration(5, 5,1, LocalDate.of(2026,12,2), "Regigtered"));
        registrations.add(new Registration(6, 2,1, LocalDate.of(2026,12,2), "Regigtered"));
    }

    public List<Registration> getAllRegistrations(){
        return registrations;
    }
    public Registration getRegistrationById(long id){
        for(Registration r: registrations){
            if (r.getId() == id){
                return r;
            }
        }
        return null;
    }
    public void saveRegistration(Registration registration){
        registrations.add(registration);

    }
    public void updateRegistration(long id, Registration registration){
        for(Registration r : registrations){
            if(r.getId() == id){
                r.setCourseId(registration.getCourseId());
                r.setRegistrationDate(registration.getRegistrationDate());
                r.setStatus(registration.getStatus());
                r.setStudentId(registration.getStudentId());

            }
        }
    }
    public void deleteRegistration(long id){
        Registration r = getRegistrationById(id);
        registrations.remove(r);
    }
    public int count(){
        return registrations.size();
    }
}
