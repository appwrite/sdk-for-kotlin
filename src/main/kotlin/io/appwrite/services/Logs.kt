package io.appwrite.services

import io.appwrite.Client
import io.appwrite.enums.*
import io.appwrite.exceptions.AppwriteException
import io.appwrite.extensions.classOf
import io.appwrite.models.*
import okhttp3.Cookie
import java.io.File

/**
 * The Logs service allows you to read the log lines your functions and sites write to stdout and stderr.
 */
class Logs(client: Client) : Service(client) {
    /**
     * List the log lines a resource wrote to stdout and stderr, newest first. Leave out resourceType and resourceId to list every resource in the project. Each row is stamped with the region that served it. Results are limited to your plan's log retention.
     *
     * @param resourceType Type of the resource that wrote the logs. Leave out, together with resourceId, to list logs from every resource in the project.
     * @param resourceId ID of the resource that wrote the logs. Leave out, together with resourceType, to list logs from every resource in the project.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/databases#querying-documents). Maximum of 100 queries are allowed, each 4096 characters long. Functions and sites require a deploymentId equal filter. You may also filter on region, stream and timestamp, and on resourceType and resourceId when listing the whole project.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.RuntimeLogList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun list(
        resourceType: String? = null,
        resourceId: String? = null,
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.RuntimeLogList {
        val apiPath = "/logs"
        val apiParams = mutableMapOf<String, Any?>(
            "resourceType" to resourceType,
            "resourceId" to resourceId,
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.RuntimeLogList = {
            io.appwrite.models.RuntimeLogList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.RuntimeLogList::class.java,
            converter,
        )
    }

    /**
     * Get a log line by its unique ID. The log must belong to the given resource and fall within your plan's log retention.
     *
     * @param logId Log ID.
     * @param resourceType Type of the resource that wrote the log.
     * @param resourceId ID of the resource that wrote the log.
     * @return [io.appwrite.models.RuntimeLog]
     */
    @Throws(AppwriteException::class)
    suspend fun get(
        logId: String,
        resourceType: String,
        resourceId: String,
    ): io.appwrite.models.RuntimeLog {
        if (logId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"logId\"")
        }
        val apiPath = ("/logs/{logId}"
            .replace("{logId}", Client.encodePath(logId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "resourceType" to resourceType,
            "resourceId" to resourceId,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.RuntimeLog = {
            io.appwrite.models.RuntimeLog.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.RuntimeLog::class.java,
            converter,
        )
    }
}
