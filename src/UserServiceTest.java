import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UserServiceTest {
    public static void main(String[] args) {
        UserService service = new UserService();
        int testsPassed = 0;
        int totalTests = 4;

        System.out.println("Running UserServiceTest...");

        // Test 1: Empty token should throw 401
        try {
            service.getUsers("", new ArrayList<>());
            System.out.println("Test 1 (Empty Token) Failed: Did not throw 401.");
        } catch (RuntimeException e) {
            if (e.getMessage() != null && e.getMessage().contains("401")) {
                System.out.println("Test 1 (Empty Token) Passed: Caught 401.");
                testsPassed++;
            } else {
                System.out.println("Test 1 (Empty Token) Failed: Caught " + e);
            }
        } catch (Exception e) {
            System.out.println("Test 1 (Empty Token) Failed: Caught " + e);
        }

        // Test 2: Null token should throw 401
        try {
            service.getUsers(null, new ArrayList<>());
            System.out.println("Test 2 (Null Token) Failed: Did not throw 401.");
        } catch (RuntimeException e) {
            if (e.getMessage() != null && e.getMessage().contains("401")) {
                System.out.println("Test 2 (Null Token) Passed: Caught 401.");
                testsPassed++;
            } else {
                System.out.println("Test 2 (Null Token) Failed: Caught " + e);
            }
        } catch (Exception e) {
            System.out.println("Test 2 (Null Token) Failed: Caught " + e);
        }

        // Test 3: Null input should not throw NPE
        try {
            List<String> result = service.getUsers("valid-token", null);
            if (result != null && result.isEmpty()) {
                System.out.println("Test 3 (Null Input) Passed: Handled null input.");
                testsPassed++;
            } else {
                System.out.println("Test 3 (Null Input) Failed: Unexpected result " + result);
            }
        } catch (Exception e) {
            System.out.println("Test 3 (Null Input) Failed: Caught " + e);
        }

        // Test 4: Valid token and input
        try {
            List<String> input = Arrays.asList("user1", "user2");
            List<String> result = service.getUsers("valid-token", input);
            if (result != null && result.size() == 2 && result.contains("user1") && result.contains("user2")) {
                System.out.println("Test 4 (Valid Input) Passed.");
                testsPassed++;
            } else {
                System.out.println("Test 4 (Valid Input) Failed: Unexpected result " + result);
            }
        } catch (Exception e) {
            System.out.println("Test 4 (Valid Input) Failed: Caught " + e);
        }

        System.out.println("Tests passed: " + testsPassed + "/" + totalTests);
        if (testsPassed != totalTests) {
            System.exit(1);
        }
    }
}
