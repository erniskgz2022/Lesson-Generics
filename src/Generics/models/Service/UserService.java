package Generics.models.Service;

import java.util.List;

public interface UserService <T>{
    void saveUser(T t);
    List<T> getAll();
    <E> T getByValue(E value);
    <E> void update(E value, T t);
    <E> void delete(E e);
}
