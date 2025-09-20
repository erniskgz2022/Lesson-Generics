package Practice_Task1.models;

import Practice_Task1.db.GenerateId;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Group {
    private Long id;
    private String groupName;
    private LocalDate date;
    private List<Student> students = new ArrayList<>();


    public Group() {
    }

    public Group( String groupName,LocalDate date) {
        this.id = GenerateId.genGroupId();
        this.groupName = groupName;
        this.date = date;
        this.students =  new ArrayList<>();

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "\n~~~~~~~~Group~~~~~~~" +
                "\nID: " + id +
                "\nGroup Name: " + groupName +
                "\nDate: " + date +
                "\n" + students ;

    }
}
