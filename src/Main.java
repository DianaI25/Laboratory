import entity.User;
import repository.UserRepository;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        List<User> users = userRepository.getAllUsers();
        System.out.println("The following users are  into the database: ");
        for(User user : users){
            System.out.println(user.getUsername());
        }
    }
}
