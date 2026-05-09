import java.util.ArrayList;
import java.util.List;

public class UserService {
    public List<String> getUsers(List<String> input) {
        if (input == null) {
            return new ArrayList<>();
        }
        synchronized (input) {
            return new ArrayList<>(input);
        }
    }
}
