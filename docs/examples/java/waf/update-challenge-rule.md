```java
import io.appwrite.Client;
import io.appwrite.coroutines.CoroutineCallback;
import io.appwrite.exceptions.AppwriteException;
import io.appwrite.services.Waf;
import java.util.List;
import java.util.Map;

Client client = new Client()
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID
    .setKey("<YOUR_API_KEY>"); // Your secret API key

Waf waf = new Waf(client);

try {
    waf.updateChallengeRule(
        "<RULE_ID>", // ruleId
        "api", // resourceType (optional)
        "<RESOURCE_ID>", // resourceId (optional)
        "<NAME>", // name (optional)
        "<DESCRIPTION>", // description (optional)
        "compute", // challengeType (optional)
        -100000L, // priority (optional)
        false, // enabled (optional)
        List.of(), // conditions (optional)
        1L, // difficulty (optional)
        900L, // ttl (optional)
        "password", // password (optional)
        1L, // attempts (optional)
        60L, // attemptsInterval (optional)
        Map.of("a", "b"), // schedule (optional)
        new CoroutineCallback<>((result, error) -> {
            if (error != null) {
                error.printStackTrace();
                return;
            }

            System.out.println(result);
        })
    );
} catch (AppwriteException e) {
    e.printStackTrace();
}
```
