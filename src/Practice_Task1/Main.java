package Practice_Task1;

import Practice_Task1.Service.GenericServiceCrud;
import Practice_Task1.Service.Impl.GroupServiceImpl;
import Practice_Task1.Service.Impl.StudentServiceImpl;
import Practice_Task1.Service.StudentService;
import Practice_Task1.dao.GenericDaoCrud;
import Practice_Task1.db.Database;
import Practice_Task1.models.Group;
import Practice_Task1.models.Student;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       GenericServiceCrud<Group,Long,String> genericGroup = new GroupServiceImpl();
        GenericServiceCrud<Student,Long,String> genericStudent = new StudentServiceImpl();
        StudentService studentService = new StudentServiceImpl();

        while (true){
            System.out.println("""
                    ~~~~~Group Menu~~~~~
                    1 - Add Group
                    2 - Get all Groups
                    3 - Get By ID
                    4 - Update Group
                    5 - Delete Group
                    6 - Sort By Name Group
                    
                    ~~~~~Student Menu~~~~~
                    7 - Add Student
                    8 - Get All Students
                    9 - Get student by ID
                    10 - Update Student
                    11 - Delete Student
                    12 - Sort by Name Student
                    """);
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1 -> {
                    System.out.print("Write Group Name: ");
                    String gName = sc.nextLine();
                    System.out.print("Write date (yyyy-mm-dd): ");
                    String dt = sc.nextLine();
                    LocalDate dtx = LocalDate.parse(dt);
                    Group group = new Group(gName,dtx);
                    genericGroup.add(group);
                    System.out.println("Success added group!!");
                }
                case 2 ->{
                    System.out.println(genericGroup.getAll());
                }
                case 3 -> {
                    System.out.print("Write ID: ");
                    Long gId = sc.nextLong();
                    System.out.println(genericGroup.getById(gId));
                }
                case 4 -> {
                    System.out.print("Write ID: ");
                    Long upId = sc.nextLong();
                    sc.nextLine();
                    System.out.print("New Group Name: ");
                    String nGrp = sc.nextLine();
                    System.out.print("New Data (yyyy-mm-dd): ");
                    String nDt = sc.nextLine();
                    LocalDate nDtx = LocalDate.parse(nDt);
                    Group newGroup = new Group(nGrp,nDtx);
                    genericGroup.update(upId,newGroup);
                    System.out.println("Success updated!!!");
                }
                case 5 -> {
                    System.out.print("Write ID: ");
                    Long dId = sc.nextLong();
                    genericGroup.delete(dId);
                    System.out.println("Success deleted!!!");
                }
                case 6 -> {
                    System.out.println("Sorting all groups by name...");
                    genericGroup.sortByName();
                    System.out.println(Database.groups);
                }
                case 7 -> {
                    System.out.print("Group Name: ");
                    String gName = sc.nextLine();
                    System.out.print("Write Student Name: ");
                    String stdName = sc.nextLine();
                    System.out.print("Write Student lastName: ");
                    String fName = sc.nextLine();
                    System.out.print("Write Phone number: ");
                    String pNum = sc.nextLine();
                    System.out.print("Write Email: ");
                    String email = sc.nextLine();
                    Student student =  new Student(stdName,fName,pNum,email);
                    genericStudent.add(student);
                    studentService.addStudentByGroupName(gName,student);
                    System.out.println("Success added Student!!!!");
                }
                case 8 ->{
                    System.out.println(genericStudent.getAll());
                }
                case 9 -> {
                    System.out.print("Write ID: ");
                    Long gId = sc.nextLong();
                    System.out.println(genericStudent.getById(gId));
                }
                case 10 -> {
                    System.out.print("Write ID: ");
                    Long sId = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Write new Student Name: ");
                    String nStdName = sc.nextLine();
                    System.out.print("Write new Student lastName: ");
                    String nFName = sc.nextLine();
                    System.out.print("Write new Phone number: ");
                    String pNum = sc.nextLine();
                    System.out.print("Write new Email: ");
                    String email = sc.nextLine();
                    Student newStudent =  new Student(nStdName,nFName,pNum,email);
                    genericStudent.update(sId,newStudent);
                    System.out.println("Success updated Student!!!!");
                }
                case 11 -> {
                    System.out.print("Write ID: ");
                    Long dId = sc.nextLong();
                    genericStudent.delete(dId);
                    System.out.println("Success deleted!!!");
                }
                case 12 -> {
                    System.out.println("Sorting all students by name...");
                    genericStudent.sortByName();
                    System.out.println(Database.students);;
                }

                default -> {
                    System.out.println("Program exit");
                    return;
                }

            }
        }
    }
}
