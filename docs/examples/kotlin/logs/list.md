```kotlin
import io.appwrite.Client
import io.appwrite.coroutines.CoroutineCallback
import io.appwrite.services.Logs

val client = Client()
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID
    .setKey("<YOUR_API_KEY>") // Your secret API key

val logs = Logs(client)

val response = logs.list(
    resourceType = "functions", // optional
    resourceId = "<RESOURCE_ID>", // optional
    queries = listOf(), // optional
    total = false // optional
)
```
