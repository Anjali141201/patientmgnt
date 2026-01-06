
package com.javaguides.hospital_mgnt.repository;

import com.javaguides.hospital_mgnt.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
}
