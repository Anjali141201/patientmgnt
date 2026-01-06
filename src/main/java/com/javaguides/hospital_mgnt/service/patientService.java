package com.javaguides.hospital_mgnt.service;

import com.javaguides.hospital_mgnt.model.Patient;
import com.javaguides.hospital_mgnt.repository.PatientRepository;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;



@Service
public class patientService {
    @Autowired
    private PatientRepository patientRepository;

    //private static final Logger logger = (Logger) LoggerFactory.getLogger(patientService.class);

    public List<Patient> getAllPatients() {
        try {
            System.out.println("into service layer");


            return patientRepository.findAll();

        } catch (Exception e) {
            System.out.println("error msg" + e.getMessage());
            //logger.log(" An error occurred :{}",e.getMessage());
            return null;
        }
    }

    public Patient getPatientById(Long id) {
            try {
                Optional<Patient> patient = patientRepository.findById(id);
                return patient.orElseThrow(() -> new RuntimeException("patient not found"));
            }
            catch (Exception e) {
                System.out.println("error msg" + e.getMessage());
                return null;
            }


    }



    public Patient createpatient(Patient patient) {
        try {
            return patientRepository.save(patient);
        } catch (Exception e) {
            System.out.println("error msg" + e.getMessage());
            return null;
        }


    }

    public void deletepatient(Long id) {
        try {
            patientRepository.deleteById(id);
        } catch (Exception e) {
            System.out.println("error msg" + e.getMessage());

        }

    }

    public Patient updatepatient(Long id, Patient updatedPatient) {
        try {
            Optional<Patient> existingPatient = patientRepository.findById(id);
            if (existingPatient.isPresent()) {
                Patient p = existingPatient.get();
                p.setName(updatedPatient.getName());
                p.setBill(updatedPatient.getBill());
                //p.setId(updatedPatient.getId());
                p.setGender(updatedPatient.getGender());
                patientRepository.save(p);

                return updatedPatient;

            } else {
                System.out.println(" not found");
                return null;
            }

        } catch (Exception e) {
            System.out.println("error msg" + e.getMessage());
            return null;
        }
    }

//return doctorRepository.findById(id).map(Doctor d->{d.setName(updated.getName)}).orElse(null)
}

