package Practice_Task1.Service;

import java.util.List;

public interface GenericServiceCrud <T,L,S>{
    void add (T t);
    List<T> getAll();
    T getById(L l);
    S update (L l,T t);
    S delete (L l);

    void sortByName();

}
