```kotlin
import io.appwrite.Client
import io.appwrite.coroutines.CoroutineCallback
import io.appwrite.services.Analytics
import io.appwrite.enums.AnalyticsGoalType

val client = Client()
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID
    .setKey("<YOUR_API_KEY>") // Your secret API key

val analytics = Analytics(client)

val response = analytics.updateGoal(
    propertyId = "<PROPERTY_ID>",
    goalId = "<GOAL_ID>",
    name = "<NAME>", // optional
    type = AnalyticsGoalType.EVENT, // optional
    eventName = "<EVENT_NAME>", // optional
    pagePath = "<PAGE_PATH>", // optional
    queries = listOf() // optional
)
```
