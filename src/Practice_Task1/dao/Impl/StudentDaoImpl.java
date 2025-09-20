package Practice_Task1.dao.Impl;

import Practice_Task1.dao.GenericDaoCrud;
import Practice_Task1.db.Database;
import Practice_Task1.models.Group;
import Practice_Task1.models.Student;

import java.util.Comparator;
import java.util.List;

public class StudentDaoImpl implements GenericDaoCrud<Student,Long,String> {
    @Override
    public void add(Student student) {
        Database.students.add(student);
    }

    @Override
    public List<Student> getAll() {
        return Database.students;
    }

    @Override
    public Student getById(Long stdId) {
        try {
            for (Student student : Database.students) {
                if (student.getId().equals(stdId)){
                    return student;
                }
            }
            throw new RuntimeException("Not found with ID: " + stdId);
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String update(Long stdId, Student newStudent) {
        try {
            for (Student student : Database.students) {
                if (student.getId().equals(stdId)){
                    student.setName(newStudent.getName());
                    student.setlastName(newStudent.getlastName());
                    student.setEmail(newStudent.getEmail());
                    student.setPhoneNumber(newStudent.getPhoneNumber());
                    return "Student successfully updated to: " + newStudent;
                }
            }
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String delete(Long stdId) {
        try {
            for (Student student : Database.students) {
                if (student.getId().equals(stdId)){
                    Database.students.remove(student);
                    return "Success deleted!! " + stdId;
                }
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public void sortByName() {
        Database.students.sort(Comparator.comparing(Student::getName));
    }


}
