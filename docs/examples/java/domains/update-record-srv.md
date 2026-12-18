```java
import io.appwrite.Client;
import io.appwrite.coroutines.CoroutineCallback;
import io.appwrite.exceptions.AppwriteException;
import io.appwrite.services.Domains;

Client client = new Client()
    .setEndpoint("https://<REGION>.cloud.appwrite.io/v1") // Your API Endpoint
    .setProject("<YOUR_PROJECT_ID>") // Your project ID
    .setKey("<YOUR_API_KEY>"); // Your secret API key

Domains domains = new Domains(client);

try {
    domains.updateRecordSRV(
        "<DOMAIN_ID>", // domainId
        "<RECORD_ID>", // recordId
        "", // name
        "<VALUE>", // value
        1L, // ttl (optional)
        0L, // priority (optional)
        0L, // weight (optional)
        0L, // port (optional)
        "<COMMENT>", // comment (optional)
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
