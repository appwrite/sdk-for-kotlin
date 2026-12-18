```kotlin
import io.appwrite.Client
import io.appwrite.coroutines.CoroutineCallback
import io.appwrite.services.Sandboxes

val client = Client()
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID
    .setKey("<YOUR_API_KEY>") // Your secret API key

val sandboxes = Sandboxes(client)

val response = sandboxes.create(
    sandboxId = "<SANDBOX_ID>",
    specification = null, // optional
    timeout = 0, // optional
    idleTimeout = 60, // optional
    variables = mapOf( "a" to "b" ) // optional
)
```
