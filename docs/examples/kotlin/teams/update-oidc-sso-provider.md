```kotlin
import io.appwrite.Client
import io.appwrite.coroutines.CoroutineCallback
import io.appwrite.services.Teams

val client = Client()
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID
    .setKey("<YOUR_API_KEY>") // Your secret API key

val teams = Teams(client)

val response = teams.updateOidcSsoProvider(
    teamId = "<TEAM_ID>",
    providerId = "<PROVIDER_ID>",
    name = "<NAME>",
    roles = listOf(),
    clientId = "<CLIENT_ID>",
    clientSecret = "<CLIENT_SECRET>", // optional
    wellKnownURL = null, // optional
    authorizationURL = null, // optional
    tokenURL = null, // optional
    userInfoURL = null, // optional
    enabled = false // optional
)
```
