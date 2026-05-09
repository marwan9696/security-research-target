import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReproduceNPE {
    public static void main(String[] args) {
        UserService userService = new UserService();

        test(userService, null, "null");
        test(userService, new ArrayList<>(), "new ArrayList<>()");
        test(userService, Collections.emptyList(), "Collections.emptyList()");
    }

    private static void test(UserService userService, List<String> input, String description) {
        try {
            System.out.println("Testing with " + description + ":");
            userService.getUsers(input);
            System.out.println("No NPE with " + description);
        } catch (NullPointerException e) {
            System.out.println("Caught NPE with " + description);
        } catch (Exception e) {
            System.out.println("Caught " + e.getClass().getName() + " with " + description);
        }
    }
}
