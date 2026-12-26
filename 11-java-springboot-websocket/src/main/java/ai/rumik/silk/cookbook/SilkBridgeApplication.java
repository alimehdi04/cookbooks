package ai.rumik.silk.cookbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Spring Boot bridge: browser ⇄ Spring Boot ⇄ Silk realtime socket.
 *
 * <pre>
 *   WS   /ws/agent          browser sends raw PCM (binary); the server registers a call,
 *                           connects to Silk, relays audio both ways and forwards the
 *                           control events (transcripts, interruption, …) as JSON.
 *   POST /api/agent-token   mint a single-use token for clients that connect directly.
 *
 *   ./mvnw spring-boot:run   then open http://localhost:8000
 * </pre>
 */
@SpringBootApplication
@EnableConfigurationProperties(SilkProperties.class)
public class SilkBridgeApplication {

  public static void main(String[] args) {
    SpringApplication.run(SilkBridgeApplication.class, args);
  }
}
