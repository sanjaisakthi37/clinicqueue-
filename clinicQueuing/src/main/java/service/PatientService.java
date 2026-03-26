package service;

import repository.PatientRepository;
import entity.Patient;

public class PatientService {

    PatientRepository repo = new PatientRepository();

    public void add(Patient p) {
        repo.addPatient(p);
    }

    public void view() {
        repo.viewPatients();
    }

    public void update(Patient p) {
        repo.updatePatient(p);
    }

    public void delete(int id) {
        repo.deletePatient(id);
    }

    public void serveNext() {
        repo.serveNextPatient();
    }
}