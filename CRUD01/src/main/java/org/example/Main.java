package org.example;

import org.example.DataAccessObject_DAO.UserDao;
import org.example.model.User;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        UserDao userDao = new UserDao();

        User user = new User();
        user.setName("Ivan");
        user.setEmail("ivan@crud.com");

        userDao.createUser(user);
    }
}
