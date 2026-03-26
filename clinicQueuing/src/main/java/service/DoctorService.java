package service;

import repository.DoctorRepository;

public class DoctorService {

    DoctorRepository repo = new DoctorRepository();

    public void add(String name) {
        repo.addDoctor(name);
    }

    public void view() {
        repo.viewDoctors();
    }

    public void update(int id, String name) {
        repo.updateDoctor(id, name);
    }

    public void delete(int id) {
        repo.deleteDoctor(id);
    }
}