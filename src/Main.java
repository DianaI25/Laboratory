import entity.Listener;
import repository.UserRepository;

import javax.management.relation.RoleList;
import java.util.*;

public class Main {
    public static void main(String[] args) {
//        UserRepository userRepository = new UserRepository();
//        List<Listener> users = userRepository.getAllUsers();
//        System.out.println("The following users are  into the database: ");
//        for(Listener user : users){
//            System.out.println(user.getUsername());
//        }
        Collection<String> collection = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        List<Integer> list2 = new LinkedList<>();


        collection.add("strig1");
        collection.add("string2");
        collection.add("string3");
        Collection<String> integers = new HashSet<>();
        integers.add("one");
        integers.add("two");
        integers.add("three");

        printCollection(collection);
        printCollection(integers);
    }

    private static void printCollection(Collection<String> collection) {
        for (String collectionItem : collection) {
            System.out.println(collectionItem);
        }
    }

}
