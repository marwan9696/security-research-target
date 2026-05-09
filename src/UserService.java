import java.util.List;

public class UserService {
    public List<String> getUsers(List<String> input) {
        if (input == null || input.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        return input.subList(0, input.size());
    }
}
