```kotlin
import io.appwrite.Client
import io.appwrite.coroutines.CoroutineCallback
import io.appwrite.services.Waf

val client = Client()
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID
    .setKey("<YOUR_API_KEY>") // Your secret API key

val waf = Waf(client)

val response = waf.updateChallengeRule(
    ruleId = "<RULE_ID>",
    resourceType = "api", // optional
    resourceId = "<RESOURCE_ID>", // optional
    name = "<NAME>", // optional
    description = "<DESCRIPTION>", // optional
    challengeType = "compute", // optional
    priority = -100000, // optional
    enabled = false, // optional
    conditions = listOf(), // optional
    difficulty = 1, // optional
    ttl = 900, // optional
    password = "password", // optional
    attempts = 1, // optional
    attemptsInterval = 60, // optional
    schedule = mapOf( "a" to "b" ) // optional
)
```
