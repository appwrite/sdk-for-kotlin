```java
import io.appwrite.Client;
import io.appwrite.coroutines.CoroutineCallback;
import io.appwrite.exceptions.AppwriteException;
import io.appwrite.services.Analytics;
import io.appwrite.enums.AnalyticsGoalType;
import java.util.List;

Client client = new Client()
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID
    .setKey("<YOUR_API_KEY>"); // Your secret API key

Analytics analytics = new Analytics(client);

try {
    analytics.updateGoal(
        "<PROPERTY_ID>", // propertyId
        "<GOAL_ID>", // goalId
        "<NAME>", // name (optional)
        AnalyticsGoalType.EVENT, // type (optional)
        "<EVENT_NAME>", // eventName (optional)
        "<PAGE_PATH>", // pagePath (optional)
        List.of(), // queries (optional)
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
