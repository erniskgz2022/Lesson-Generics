package Practice_Task1.dao.Impl;

import Practice_Task1.dao.GenericDaoCrud;
import Practice_Task1.db.Database;
import Practice_Task1.models.Group;

import java.util.Comparator;
import java.util.List;

public class GroupDaoImpl implements GenericDaoCrud<Group,Long, String> {
    @Override
    public void add(Group group) {
        Database.groups.add(group);
    }

    @Override
    public List<Group> getAll() {
        return Database.groups;
    }

    @Override
    public Group getById(Long Id) {
        try {
            for (Group group : Database.groups) {
                if (group.getId().equals(Id)){
                    return group;
                }
            }
            throw  new RuntimeException("Not found with ID " + Id);
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String update(Long groupId, Group newGroup) {
        try {
            for (Group group : Database.groups) {
                if (group.getId().equals(groupId)){
                   group.setGroupName(newGroup.getGroupName());
                   group.setDate(newGroup.getDate());
                   return  "Group  successfully updated to: " + newGroup;
                }
            }
            System.out.println("Group with id " + groupId + " not found!");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String delete(Long groupId) {
        try {
            for (Group group : Database.groups) {
                if (group.getId().equals(groupId)){
                    Database.groups.remove(group);
                    return "Success deleted!! " + groupId;
                }
            }
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public void sortByName() {
        Database.groups.sort(Comparator.comparing(Group::getGroupName));
    }
}
