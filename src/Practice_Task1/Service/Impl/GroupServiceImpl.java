package Practice_Task1.Service.Impl;

import Practice_Task1.Service.GenericServiceCrud;
import Practice_Task1.dao.GenericDaoCrud;
import Practice_Task1.dao.Impl.GroupDaoImpl;
import Practice_Task1.models.Group;

import java.util.List;

public class GroupServiceImpl implements GenericServiceCrud<Group,Long,String> {
    private final GenericDaoCrud<Group,Long,String> genericDaoCrud = new GroupDaoImpl();
    @Override
    public void add(Group group) {
        genericDaoCrud.add(group);
    }

    @Override
    public List<Group> getAll() {
        return genericDaoCrud.getAll();
    }

    @Override
    public Group getById(Long Id) {
        return genericDaoCrud.getById(Id);
    }

    @Override
    public String update(Long groupId, Group newGroup) {
        return genericDaoCrud.update(groupId,newGroup);
    }

    @Override
    public String delete(Long groupId) {
        return  genericDaoCrud.delete(groupId);
    }

    @Override
    public void sortByName() {
        genericDaoCrud.sortByName();
    }



}
