package repository;

import entity.User;

public class UserRepository {

    private static User[] users = {
            new User("User1", "password1"),
            new User("User2", "password2"),
            new User("User3", "password3")
    };

    public static User[] getAllUsers() {
        return users;

    }
}
