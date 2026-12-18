```java
import io.appwrite.Client;
import io.appwrite.coroutines.CoroutineCallback;
import io.appwrite.exceptions.AppwriteException;
import io.appwrite.services.Teams;
import java.util.List;

Client client = new Client()
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID
    .setKey("<YOUR_API_KEY>"); // Your secret API key

Teams teams = new Teams(client);

try {
    teams.updateOidcSsoProvider(
        "<TEAM_ID>", // teamId
        "<PROVIDER_ID>", // providerId
        "<NAME>", // name
        List.of(), // roles
        "<CLIENT_ID>", // clientId
        "<CLIENT_SECRET>", // clientSecret (optional)
        null, // wellKnownURL (optional)
        null, // authorizationURL (optional)
        null, // tokenURL (optional)
        null, // userInfoURL (optional)
        false, // enabled (optional)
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
