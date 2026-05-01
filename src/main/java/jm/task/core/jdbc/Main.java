package jm.task.core.jdbc;

import com.mysql.cj.x.protobuf.MysqlxDatatypes;

import jm.task.core.jdbc.dao.UserDaoJDBCImpl;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        // 1. Создание таблицы
        userService.createUsersTable();

        // 2. Добавление 4 пользователей
        userService.saveUser("Ivan", "Ivanov", (byte) 25);
        userService.saveUser("Maria", "Petrova", (byte) 30);
        userService.saveUser("Alex", "Sidorov", (byte) 28);
        userService.saveUser("Anna", "Smirnova", (byte) 22);

        // 3. Получение всех пользователей и вывод
        List<User> users = userService.getAllUsers();
        for (User user : users) {
            System.out.println(user);
        }

        // 4. Очистка таблицы
        userService.cleanUsersTable();

        // 5. Удаление таблицы
        userService.dropUsersTable();

        System.out.println("Программа завершена успешно!");
    }
}
