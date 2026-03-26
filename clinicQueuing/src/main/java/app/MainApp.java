package app;

import service.*;
import entity.*;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DoctorService ds = new DoctorService();
        PatientService ps = new PatientService();

        while (true) {

            System.out.println("\n1.Add Doctor\n2.View Doctor\n3.Update Doctor\n4.Delete Doctor");
            System.out.println("5.Add Patient\n6.View Patients\n7.Update Patient\n8.Delete Patient");
            System.out.println("9.Serve Next Patient\n10.Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Doctor Name: ");
                    sc.nextLine();
                    ds.add(sc.nextLine());
                    break;

                case 2:
                    ds.view();
                    break;

                case 3:
                    System.out.print("Enter Doctor ID: ");
                    int did = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    ds.update(did, sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter Doctor ID: ");
                    ds.delete(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter Patient Name: ");
                    sc.nextLine();
                    String pname = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Doctor ID: ");
                    int docId = sc.nextInt();

                    ps.add(new Patient(pname, age, docId));
                    break;

                case 6:
                    ps.view();
                    break;

                case 7:
                    System.out.print("Enter Patient ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int newAge = sc.nextInt();

                    System.out.print("Enter Doctor ID: ");
                    int newDoc = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Enter Status: ");
                    String status = sc.nextLine();

                    ps.update(new Patient(pid, name, newAge, status, newDoc));
                    break;

                case 8:
                    System.out.print("Enter Patient ID: ");
                    ps.delete(sc.nextInt());
                    break;

                case 9:
                    ps.serveNext();
                    break;

                case 10:
                    System.exit(0);
            }
        }
    }
}