package Generics.models;

import Generics.models.Service.Impl.UserServiceImpl;
import Generics.models.Service.UserService;

public class Main {
    public static void main(String[] args) {

        UserService<User> userService = new UserServiceImpl();
        userService.saveUser(new User("Ernis", "e@gmail.com","ernis","james",24));
        System.out.println(userService.getAll());
        System.out.println(userService.getByValue("Ernis"));
        userService.update("Ernis", new User("Abu","a@gmail.com","a","b",19));
        System.out.println("update" + userService.getAll());
        userService.delete("Abu");
        System.out.println("delete: " +userService.getAll());
    }
}