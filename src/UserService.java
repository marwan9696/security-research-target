import java.util.ArrayList;
import java.util.List;

public class UserService {
    public List<String> getUsers(String token, List<String> input) {
        if (token == null || token.isEmpty()) {
            throw new RuntimeException("401 Unauthorized");
        }

        if (input == null) {
            return new ArrayList<>();
        }

        // Return a defensive copy to prevent memory leaks and threading issues
        return new ArrayList<>(input);
    }
}
