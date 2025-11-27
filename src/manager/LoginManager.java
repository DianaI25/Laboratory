package manager;

import entity.Listener;
import repository.UserRepository;

import java.util.List;
import java.util.Scanner;

public class LoginManager {

    UserRepository userRepository;

    public LoginManager() {
        this.userRepository = new UserRepository();
    }

    public String readUsernameFromKeyboard() {
        System.out.print("Enter your username: ");
        Scanner scanner = new Scanner(System.in);
        String username = scanner.nextLine(); // will return the line introduced from keyboard

        return username;
    }

    public String readPasswordFromKeyboard() {
        System.out.print("Enter your password: ");
        Scanner scanner = new Scanner(System.in);
        String password = scanner.nextLine();

        return password;
    }

    /*
        We implement the login for a single user object. The login method will return 1 if the user has
        provided correct credentials and -1 otherwise.
     */
    public int login(Listener user, String inputUsername, String inputPassword) {
        if (user.getUsername().equals(inputUsername) && user.getPassword().equals(inputPassword)) {
            return 1; // we return a successful code
        }

        return -1; // we return a failure code
    }

    /*
        Java allows us to have methods with the same name and different parameters hence we can use the same
        method name and give an array of users as parameter
     */
    public int login(Listener[] users, String inputUsername, String inputPassword) {

        for (int i = 0; i < users.length; i++) {
            if (login(users[i], inputUsername, inputPassword) == 1) {
                System.out.println("You logged in successfully!");
                return 1;
            }
        }
        System.out.println("Invalid username or password!");

        return -1;
    }

    public Listener login(String inputUsername, String inputPassword) throws IllegalAccessException {

        List<Listener> users = this.userRepository.getAllUsers();

        for (int i = 0; i < users.size(); i++) {
            if (login(users.get(i), inputUsername, inputPassword) == 1) {
                System.out.println("You logged in successfully!");
                return users.get(i);
            }
        }
        throw new IllegalAccessException("Invalid username or password");
    }

    public void loginWithAttemptCount(Listener[] users, int numberOfAttempts) {
        int countAttempt = 0;

        while (countAttempt < numberOfAttempts) {
            String inputUsername = readUsernameFromKeyboard();
            String inputPassword = readPasswordFromKeyboard();
            if (login(users, inputUsername, inputPassword) == 1) {
                return;
            }
            countAttempt++;

            System.out.println("You have " + (numberOfAttempts - countAttempt) + " attempts left before getting locked out.");
        }

        System.out.println("You have been blocked temporarily. :(");

    }
}
