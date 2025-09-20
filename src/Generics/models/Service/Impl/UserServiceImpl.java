package Generics.models.Service.Impl;

import Generics.models.Service.UserService;
import Generics.models.User;

import java.util.ArrayList;
import java.util.List;

public class UserServiceImpl implements UserService<User> {
    ArrayList<User> Database = new ArrayList<>();
    @Override
    public void saveUser(User user) {
        Database.add(user);
    }

    @Override
    public List<User> getAll() {
        return Database;
    }

    @Override
    public <E> User getByValue(E value) {
        for (User user : Database) {
            if (user.getUserName().equals(value)){
                return user;
            }
        }
        return null;
    }


    @Override
    public <E> void update(E value, User user) {
        User oldUser = getByValue(value);
        oldUser.setUserName(user.getUserName());
        oldUser.setEmail(user.getUserName());
    }

    @Override
    public <E> void delete(E e) {
        User deleteUser = getByValue(e);
        Database.remove(deleteUser);
    }
}
