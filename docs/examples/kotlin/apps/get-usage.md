```kotlin
import io.appwrite.Client
import io.appwrite.coroutines.CoroutineCallback
import io.appwrite.services.Apps
import io.appwrite.enums.UsageRange

val client = Client()
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID
    .setSession("") // The user session to authenticate with

val apps = Apps(client)

val response = apps.getUsage(
    appId = "<APP_ID>",
    range = UsageRange.TWENTY_FOUR_HOURS // optional
)
```
