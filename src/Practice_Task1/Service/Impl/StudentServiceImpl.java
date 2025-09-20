package Practice_Task1.Service.Impl;

import Practice_Task1.Service.GenericServiceCrud;
import Practice_Task1.Service.StudentService;
import Practice_Task1.dao.GenericDaoCrud;
import Practice_Task1.dao.Impl.StudentDaoImpl;
import Practice_Task1.db.Database;
import Practice_Task1.models.Group;
import Practice_Task1.models.Student;

import java.util.List;

public class StudentServiceImpl implements GenericServiceCrud<Student, Long, String>, StudentService {

    private final GenericDaoCrud<Student, Long, String> genericStudent = new StudentDaoImpl();

    @Override
    public void add(Student student) {
        genericStudent.add(student);
    }

    @Override
    public List<Student> getAll() {
        return genericStudent.getAll();
    }

    @Override
    public Student getById(Long Id) {
        return genericStudent.getById(Id);
    }

    @Override
    public String update(Long Id, Student newStudent) {
        return genericStudent.update(Id,newStudent);
    }

    @Override
    public String delete(Long Id) {
        return genericStudent.delete(Id);
    }

    @Override
    public void sortByName() {
        genericStudent.sortByName();
    }

    @Override
    public void addStudentByGroupName(String groupName, Student newStudent) {
        for (Group group : Database.groups) {
            if (group.getGroupName().equals(groupName)){
                group.getStudents().add(newStudent);
                System.out.println("Success std ");
            }
        }
    }
}
