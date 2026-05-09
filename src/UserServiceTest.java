import java.util.ArrayList;
import java.util.List;

public class UserServiceTest {
    public static void main(String[] args) {
        UserService service = new UserService();
        int testsPassed = 0;
        int totalTests = 2;

        System.out.println("Running UserServiceTest...");

        // Test 1: Null input
        try {
            List<String> result = service.getUsers(null);
            if (result != null && result.isEmpty()) {
                System.out.println("Test 1 (Null Input) Passed: Returned empty list.");
                testsPassed++;
            } else {
                System.out.println("Test 1 (Null Input) Failed: Returned " + result);
            }
        } catch (Exception e) {
            System.out.println("Test 1 (Null Input) Failed: Caught " + e);
        }

        // Test 2: SubList leak fix
        List<String> input = new ArrayList<>();
        input.add("test");
        List<String> result = service.getUsers(input);
        if (result != null && !result.getClass().getName().contains("SubList")) {
            System.out.println("Test 2 (Memory Leak Fix) Passed: Did not return a SubList.");
            testsPassed++;
        } else {
            System.out.println("Test 2 (Memory Leak Fix) Failed: Returned " + (result != null ? result.getClass().getName() : "null"));
        }

        System.out.println("Tests passed: " + testsPassed + "/" + totalTests);
        if (testsPassed != totalTests) {
            System.exit(1);
        }
    }
}
