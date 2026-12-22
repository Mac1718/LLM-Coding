package llm.api;

import java.net.URI;
import java.net.http.*;

/** Shows the standard Java HTTP client; it does not call an endpoint by default. */
public class SimpleHttpApiExample {
  public static void main(String[] args) throws Exception {
    String key = System.getenv("OPENAI_API_KEY");
    if (key == null || key.isBlank()) {
      System.out.println("Set OPENAI_API_KEY before enabling an API request.");
      return;
    }
    HttpRequest request =
        HttpRequest.newBuilder(URI.create("https://api.openai.com/v1/models"))
            .header("Authorization", "Bearer " + key)
            .GET()
            .build();
    System.out.println("Request prepared: " + request.uri());
  }
}
