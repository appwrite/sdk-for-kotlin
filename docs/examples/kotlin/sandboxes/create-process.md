```kotlin
import io.appwrite.Client
import io.appwrite.coroutines.CoroutineCallback
import io.appwrite.services.Sandboxes

val client = Client()
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID
    .setKey("<YOUR_API_KEY>") // Your secret API key

val sandboxes = Sandboxes(client)

val response = sandboxes.createProcess(
    sandboxId = "<SANDBOX_ID>",
    command = "<COMMAND>", // optional
    pty = false, // optional
    cols = 1, // optional
    rows = 1 // optional
)
```
