import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpConnectTimeoutException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    private final HttpClient client;
    private static final String DEFAULT_URL = "http://downstream-service:8080/users";

    public UserService() {
        this.client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();
    }

    public List<String> getUsers(List<String> input) {
        if (input == null) {
            return new ArrayList<>();
        }

        String downstreamUrl = System.getenv().getOrDefault("DOWNSTREAM_SERVICE_URL", DEFAULT_URL);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(downstreamUrl))
                .build();

        try {
            client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (HttpConnectTimeoutException e) {
            throw new RuntimeException("Connection timed out calling downstream service", e);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error calling downstream service", e);
        }

        return new ArrayList<>(input);
    }
}
