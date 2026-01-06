package com.javaguides.hospital_mgnt.controller;

import com.javaguides.hospital_mgnt.model.Patient;
import com.javaguides.hospital_mgnt.service.patientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/v1/patients")
public class patientController {


    @Autowired
    private patientService patientService;


    @GetMapping
    public <Patient>List getAllPatients()
    {
        System.out.println("Fetching all patients");
        return patientService.getAllPatients();
    }

    @PostMapping
    public Patient createpatient(@RequestBody Patient patient)
    {
        System.out.println("creatring patients");
        return patientService.createpatient(patient);
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id){
        System.out.println("fetcthing by id patients");
    return patientService.getPatientById(id);
    }

    @PutMapping("/{id}")
    public Patient updatepatient(@PathVariable Long id , @RequestBody Patient patient)
    {
        System.out.println("updating by id patients");
        return patientService.updatepatient(id,patient);
    }

   @DeleteMapping("/{id}")
   public void deletepatient(@PathVariable Long id)
   {
       System.out.println("deleting patients");
        patientService.deletepatient(id);
   }
}

