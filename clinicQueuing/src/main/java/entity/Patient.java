package entity;


public class Patient {

    private int id;
    private String name;
    private int age;
    private String status;
    private int doctorId;

    public Patient() {}

    public Patient(String name, int age, int doctorId) {
        this.name = name;
        this.age = age;
        this.doctorId = doctorId;
    }

    public Patient(int id, String name, int age, String status, int doctorId) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.status = status;
        this.doctorId = doctorId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
}