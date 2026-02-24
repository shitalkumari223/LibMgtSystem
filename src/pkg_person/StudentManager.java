package pkg_person;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

public class StudentManager {

    ObjectOutputStream oos_student = null;
    ObjectInputStream ois_student = null;

    File student_file = new File("Student.dat");

    ArrayList<Student> student_list = null;

    @SuppressWarnings("unchecked")
    public StudentManager() {

        student_list = new ArrayList<Student>();

        if (student_file.exists()) {
            try {
                ois_student = new ObjectInputStream(new FileInputStream(student_file));
                student_list = (ArrayList<Student>) ois_student.readObject();
                ois_student.close();
            } 
            catch (IOException e) {
                e.printStackTrace();
            } 
            catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

    // Add Student
    public void addAStudent(Student student) {
        student_list.add(student);
    }

    // View All Students
    public void viewAllStudents() {
        for (Student student : student_list)
            System.out.println(student);
    }

    // Search Student by Roll No
    public Student searchByRoll(int roll) {
        for (Student student : student_list) {
            if (student.getRollno() == roll)
                return student;
        }
        return null;
    }

    // Delete Student by Roll
    public boolean deleteStudent(int roll) {
        Iterator<Student> iterator = student_list.iterator();

        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getRollno() == roll) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    // ******** UPDATE STUDENT *********
    public boolean updateStudent(int update_rollNo, String name, String emailId, String phoneNumber,
                                 String address, String dob, int std, String division) {

        for (Student student : student_list) {

            if (student.getRollno() == update_rollNo) {

                student.setName(name);
                student.setEmailId(emailId);
                student.setPhoneNumber(phoneNumber);
                student.setAddress(address);
                student.setDob(dob);
                student.setStd(std);
                student.setDivision(division);

                return true;
            }
        }
        return false;
    }
    public void writeToFile() {
        try {
            FileOutputStream fos = new FileOutputStream(student_file);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(student_list);

            oos.close();
            fos.close();
        } catch (Exception e) {
            System.out.println("Error Writing File: " + e);
        }
    }

    // Save students
    public void saveStudents() {
        writeToFile();
    }
}