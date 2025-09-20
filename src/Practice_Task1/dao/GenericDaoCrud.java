package Practice_Task1.dao;

import Practice_Task1.models.Group;

import java.util.List;

public interface GenericDaoCrud <T,L,S>{
    void add (T t);
    List<T> getAll();
    T getById(L l);
    S update (L l,T t);
    S delete (L l);

    void sortByName();
}
