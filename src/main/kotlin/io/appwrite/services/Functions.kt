package io.appwrite.services

import io.appwrite.Client
import io.appwrite.enums.*
import io.appwrite.exceptions.AppwriteException
import io.appwrite.extensions.classOf
import io.appwrite.models.*
import okhttp3.Cookie
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrl
import java.io.File

/**
 * The Functions Service allows you view, create and manage your Cloud Functions.
 */
class Functions(client: Client) : Service(client) {
    /**
     * Get a list of all the project's functions. You can use the query params to filter your results.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: name, enabled, runtime, deploymentId, schedule, scheduleNext, schedulePrevious, timeout, entrypoint, commands, installationId
     * @param search Search term to filter your list results. Max length: 256 chars.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.FunctionList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun list(
        queries: List<String>? = null,
        search: String? = null,
        total: Boolean? = null,
    ): io.appwrite.models.FunctionList {
        val apiPath = "/functions"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "search" to search,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.FunctionList = {
            io.appwrite.models.FunctionList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.FunctionList::class.java,
            converter,
        )
    }

    /**
     * Create a new function. You can pass a list of [permissions](https://appwrite.io/docs/permissions) to allow different project users or team with access to execute the function using the client API.
     *
     * @param functionId Function ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Function name. Max length: 128 chars.
     * @param runtime Execution runtime.
     * @param execute An array of role strings with execution permissions. By default no user is granted with any execute permissions. [learn more about roles](https://appwrite.io/docs/permissions#permission-roles). Maximum of 100 roles are allowed, each 64 characters long.
     * @param events Events list. Maximum of 100 events are allowed.
     * @param schedule Schedule CRON syntax. Cannot be combined with interval.
     * @param timeout Function maximum execution time in seconds.
     * @param enabled Is function enabled? When set to 'disabled', users cannot access the function but Server SDKs with and API key can still access the function. No data is lost when this is toggled.
     * @param logging When disabled, executions will exclude logs and errors, and will be slightly faster. Disabled by default.
     * @param entrypoint Entrypoint File. This path is relative to the "providerRootDirectory".
     * @param commands Build Commands.
     * @param scopes List of scopes allowed for API key auto-generated for every execution. Maximum of 200 scopes are allowed.
     * @param installationId Appwrite Installation ID for VCS (Version Control System) deployment.
     * @param providerRepositoryId Repository ID of the repo linked to the function.
     * @param providerBranch Production branch for the repo linked to the function.
     * @param providerSilentMode Is the VCS (Version Control System) connection in silent mode for the repo linked to the function? In silent mode, no comments or checks are posted to commits and pull requests.
     * @param providerRootDirectory Path to function code in the linked repo.
     * @param providerBranches List of branch name patterns to trigger automatic deployments. Supports wildcards. Leave empty to deploy on all branches.
     * @param providerPaths List of file path patterns to trigger automatic deployments. Supports wildcards. Leave empty to deploy on all file changes.
     * @param buildSpecification Build specification for the function deployments.
     * @param runtimeSpecification Runtime specification for the function executions.
     * @param deploymentRetention Days to keep non-active deployments before deletion. Value 0 keeps all deployments unless the server applies a default retention.
     * @param interval Minutes between scheduled executions. Appwrite picks when within each interval the function runs. Use 0 to disable. Cannot be combined with schedule.
     * @param description Optional description for the function.
     * @param providerComments Post a build summary on pull requests for the repo linked to the function. Commit statuses are still reported when disabled. Ignored in silent mode.
     * @param providerDeployments Deploy every push that matches the branch and path rules for the repo linked to the function. When disabled, deploy manually.
     * @param providerStatuses Report the build status on each commit for the repo linked to the function. Ignored in silent mode.
     * @param framework Web framework the function runs, such as `express`. The function's code is then an app of that framework, listening on the `PORT` environment variable. Leave empty for a function written for the Appwrite runtime.
     * @return [io.appwrite.models.Function]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun create(
        functionId: String,
        name: String,
        runtime: io.appwrite.enums.Runtime,
        execute: List<String>? = null,
        events: List<String>? = null,
        schedule: String? = null,
        timeout: Long? = null,
        enabled: Boolean? = null,
        logging: Boolean? = null,
        entrypoint: String? = null,
        commands: String? = null,
        scopes: List<io.appwrite.enums.ProjectKeyScopes>? = null,
        installationId: String? = null,
        providerRepositoryId: String? = null,
        providerBranch: String? = null,
        providerSilentMode: Boolean? = null,
        providerRootDirectory: String? = null,
        providerBranches: List<String>? = null,
        providerPaths: List<String>? = null,
        buildSpecification: String? = null,
        runtimeSpecification: String? = null,
        deploymentRetention: Long? = null,
        interval: Long? = null,
        description: String? = null,
        providerComments: Boolean? = null,
        providerDeployments: Boolean? = null,
        providerStatuses: Boolean? = null,
        framework: String? = null,
    ): io.appwrite.models.Function {
        val apiPath = "/functions"
        val apiParams = mutableMapOf<String, Any?>(
            "functionId" to functionId,
            "name" to name,
            "runtime" to runtime,
            "execute" to execute,
            "events" to events,
            "schedule" to schedule,
            "timeout" to timeout,
            "enabled" to enabled,
            "logging" to logging,
            "entrypoint" to entrypoint,
            "commands" to commands,
            "scopes" to scopes,
            "installationId" to installationId,
            "providerRepositoryId" to providerRepositoryId,
            "providerBranch" to providerBranch,
            "providerSilentMode" to providerSilentMode,
            "providerRootDirectory" to providerRootDirectory,
            "providerBranches" to providerBranches,
            "providerPaths" to providerPaths,
            "buildSpecification" to buildSpecification,
            "runtimeSpecification" to runtimeSpecification,
            "deploymentRetention" to deploymentRetention,
            "interval" to interval,
            "description" to description,
            "providerComments" to providerComments,
            "providerDeployments" to providerDeployments,
            "providerStatuses" to providerStatuses,
            "framework" to framework,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Function = {
            io.appwrite.models.Function.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Function::class.java,
            converter,
        )
    }

    /**
     * List the web frameworks functions can run on this server, such as Express, with the runtimes each one supports.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: key, name, runtimes
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.FunctionFrameworkList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listFrameworks(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.FunctionFrameworkList {
        val apiPath = "/functions/frameworks"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.FunctionFrameworkList = {
            io.appwrite.models.FunctionFrameworkList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.FunctionFrameworkList::class.java,
            converter,
        )
    }

    /**
     * Get a list of all runtimes that are currently active on your instance.
     *
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: key, name, version, base, image, logo, supports
     * @return [io.appwrite.models.RuntimeList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listRuntimes(
        total: Boolean? = null,
        queries: List<String>? = null,
    ): io.appwrite.models.RuntimeList {
        val apiPath = "/functions/runtimes"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
            "queries" to queries,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.RuntimeList = {
            io.appwrite.models.RuntimeList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.RuntimeList::class.java,
            converter,
        )
    }

    /**
     * List allowed function specifications for this instance.
     *
     * @param type Specification type to list. Can be one of: runtimes, builds. Defaults to runtimes.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.SpecificationList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listSpecifications(
        type: String? = null,
        total: Boolean? = null,
    ): io.appwrite.models.SpecificationList {
        val apiPath = "/functions/specifications"
        val apiParams = mutableMapOf<String, Any?>(
            "type" to type,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SpecificationList = {
            io.appwrite.models.SpecificationList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SpecificationList::class.java,
            converter,
        )
    }

    /**
     * Get a function by its unique ID.
     *
     * @param functionId Function ID.
     * @return [io.appwrite.models.Function]
     */
    @Throws(AppwriteException::class)
    suspend fun get(
        functionId: String,
    ): io.appwrite.models.Function {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Function = {
            io.appwrite.models.Function.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Function::class.java,
            converter,
        )
    }

    /**
     * Update function by its unique ID.
     *
     * @param functionId Function ID.
     * @param name Function name. Max length: 128 chars.
     * @param runtime Execution runtime.
     * @param execute An array of role strings with execution permissions. By default no user is granted with any execute permissions. [learn more about roles](https://appwrite.io/docs/permissions#permission-roles). Maximum of 100 roles are allowed, each 64 characters long.
     * @param events Events list. Maximum of 100 events are allowed.
     * @param schedule Schedule CRON syntax. Cannot be combined with interval.
     * @param timeout Maximum execution time in seconds.
     * @param enabled Is function enabled? When set to 'disabled', users cannot access the function but Server SDKs with and API key can still access the function. No data is lost when this is toggled.
     * @param logging When disabled, executions will exclude logs and errors, and will be slightly faster.
     * @param entrypoint Entrypoint File. This path is relative to the "providerRootDirectory".
     * @param commands Build Commands.
     * @param scopes List of scopes allowed for API Key auto-generated for every execution. Maximum of 200 scopes are allowed.
     * @param installationId Appwrite Installation ID for VCS (Version Controle System) deployment.
     * @param providerRepositoryId Repository ID of the repo linked to the function
     * @param providerBranch Production branch for the repo linked to the function
     * @param providerSilentMode Is the VCS (Version Control System) connection in silent mode for the repo linked to the function? In silent mode, no comments or checks are posted to commits and pull requests.
     * @param providerRootDirectory Path to function code in the linked repo.
     * @param providerBranches List of branch name patterns to trigger automatic deployments. Supports wildcards. Leave empty to deploy on all branches.
     * @param providerPaths List of file path patterns to trigger automatic deployments. Supports wildcards. Leave empty to deploy on all file changes.
     * @param buildSpecification Build specification for the function deployments.
     * @param runtimeSpecification Runtime specification for the function executions.
     * @param deploymentRetention Days to keep non-active deployments before deletion. Value 0 keeps all deployments unless the server applies a default retention.
     * @param interval Minutes between scheduled executions. Appwrite picks when within each interval the function runs. Use 0 to disable. Cannot be combined with schedule. When omitted, the current interval is kept unless schedule is set.
     * @param description Optional description for the function.
     * @param providerComments Post a build summary on pull requests for the repo linked to the function. Commit statuses are still reported when disabled. Ignored in silent mode.
     * @param providerDeployments Deploy every push that matches the branch and path rules for the repo linked to the function. When disabled, deploy manually.
     * @param providerStatuses Report the build status on each commit for the repo linked to the function. Ignored in silent mode.
     * @param framework Web framework the function runs, such as `express`. The function's code is then an app of that framework, listening on the `PORT` environment variable. Set to an empty string for a function written for the Appwrite runtime.
     * @param emailEnabled Enable inbound email triggering for this function. When false or omitted on create, SMTP recipients are rejected. Opt-in; default is off.
     * @return [io.appwrite.models.Function]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun update(
        functionId: String,
        name: String,
        runtime: io.appwrite.enums.Runtime? = null,
        execute: List<String>? = null,
        events: List<String>? = null,
        schedule: String? = null,
        timeout: Long? = null,
        enabled: Boolean? = null,
        logging: Boolean? = null,
        entrypoint: String? = null,
        commands: String? = null,
        scopes: List<io.appwrite.enums.ProjectKeyScopes>? = null,
        installationId: String? = null,
        providerRepositoryId: String? = null,
        providerBranch: String? = null,
        providerSilentMode: Boolean? = null,
        providerRootDirectory: String? = null,
        providerBranches: List<String>? = null,
        providerPaths: List<String>? = null,
        buildSpecification: String? = null,
        runtimeSpecification: String? = null,
        deploymentRetention: Long? = null,
        interval: Long? = null,
        description: String? = null,
        providerComments: Boolean? = null,
        providerDeployments: Boolean? = null,
        providerStatuses: Boolean? = null,
        framework: String? = null,
        emailEnabled: Boolean? = null,
    ): io.appwrite.models.Function {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "runtime" to runtime,
            "execute" to execute,
            "events" to events,
            "schedule" to schedule,
            "timeout" to timeout,
            "enabled" to enabled,
            "logging" to logging,
            "entrypoint" to entrypoint,
            "commands" to commands,
            "scopes" to scopes,
            "installationId" to installationId,
            "providerRepositoryId" to providerRepositoryId,
            "providerBranch" to providerBranch,
            "providerSilentMode" to providerSilentMode,
            "providerRootDirectory" to providerRootDirectory,
            "providerBranches" to providerBranches,
            "providerPaths" to providerPaths,
            "buildSpecification" to buildSpecification,
            "runtimeSpecification" to runtimeSpecification,
            "deploymentRetention" to deploymentRetention,
            "interval" to interval,
            "description" to description,
            "providerComments" to providerComments,
            "providerDeployments" to providerDeployments,
            "providerStatuses" to providerStatuses,
            "framework" to framework,
            "emailEnabled" to emailEnabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Function = {
            io.appwrite.models.Function.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Function::class.java,
            converter,
        )
    }

    /**
     * Delete a function by its unique ID.
     *
     * @param functionId Function ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun delete(
        functionId: String,
    ): Any {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Update the function active deployment. Use this endpoint to switch the code deployment that should be used when visitor opens your function.
     *
     * @param functionId Function ID.
     * @param deploymentId Deployment ID.
     * @return [io.appwrite.models.Function]
     */
    @Throws(AppwriteException::class)
    suspend fun updateFunctionDeployment(
        functionId: String,
        deploymentId: String,
    ): io.appwrite.models.Function {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}/deployment"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "deploymentId" to deploymentId,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Function = {
            io.appwrite.models.Function.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Function::class.java,
            converter,
        )
    }

    /**
     * Get a list of all the function's code deployments. You can use the query params to filter your results.
     *
     * @param functionId Function ID.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: buildSize, sourceSize, totalSize, buildDuration, status, activate, type
     * @param search Search term to filter your list results. Max length: 256 chars.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.DeploymentList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listDeployments(
        functionId: String,
        queries: List<String>? = null,
        search: String? = null,
        total: Boolean? = null,
    ): io.appwrite.models.DeploymentList {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}/deployments"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "search" to search,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.DeploymentList = {
            io.appwrite.models.DeploymentList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.DeploymentList::class.java,
            converter,
        )
    }

    /**
     * Create a new function code deployment. Use this endpoint to upload a new version of your code function. To execute your newly uploaded code, you'll need to update the function's deployment to use your new deployment UID.
     *
     * This endpoint accepts a tar or tar.gz file containing your code. Make sure to include any dependencies your code has within the archive. You can learn more about code packaging in the [Appwrite Cloud Functions tutorial](https://appwrite.io/docs/functions).
     *
     * Use the "command" param to set the entrypoint used to execute your code.
     *
     * @param functionId Function ID.
     * @param code Tar or gzip-compressed tar file with your code package. When used with the Appwrite CLI, pass the path to your code directory, and the CLI will automatically package your code. Use a path that is within the current directory.
     * @param activate Automatically activate the deployment when it is finished building.
     * @param entrypoint Entrypoint File.
     * @param commands Build Commands.
     * @return [io.appwrite.models.Deployment]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createDeployment(
        functionId: String,
        code: InputFile,
        activate: Boolean,
        entrypoint: String? = null,
        commands: String? = null,
        onProgress: ((UploadProgress) -> Unit)? = null
    ): io.appwrite.models.Deployment {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}/deployments"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "entrypoint" to entrypoint,
            "commands" to commands,
            "code" to code,
            "activate" to activate,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "multipart/form-data",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Deployment = {
            io.appwrite.models.Deployment.from(map = it as Map<String, Any>)
        }
        val idParamName: String? = null
        val paramName = "code"
        return client.chunkedUpload(
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Deployment::class.java,
            converter,
            paramName = paramName,
            idParamName = idParamName,
            onProgress = onProgress,
            method = "POST",
        )
    }

    /**
     * Create a new build for an existing function deployment. This endpoint allows you to rebuild a deployment with the updated function configuration, including its entrypoint and build commands if they have been modified. The build process will be queued and executed asynchronously. The original deployment's code will be preserved and used for the new build.
     *
     * @param functionId Function ID.
     * @param deploymentId Deployment ID.
     * @param buildId Build unique ID.
     * @return [io.appwrite.models.Deployment]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createDuplicateDeployment(
        functionId: String,
        deploymentId: String,
        buildId: String? = null,
    ): io.appwrite.models.Deployment {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}/deployments/duplicate"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "deploymentId" to deploymentId,
            "buildId" to buildId,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Deployment = {
            io.appwrite.models.Deployment.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Deployment::class.java,
            converter,
        )
    }

    /**
     * Create a deployment based on a template.
     *
     * Use this endpoint with combination of [listTemplates](https://appwrite.io/docs/products/functions/templates) to find the template details.
     *
     * @param functionId Function ID.
     * @param repository Repository name of the template.
     * @param owner The name of the owner of the template.
     * @param rootDirectory Path to function code in the template repo.
     * @param type Type for the reference provided. Can be commit, branch, or tag
     * @param reference Reference value, can be a commit hash, branch name, or release tag
     * @param activate Automatically activate the deployment when it is finished building.
     * @return [io.appwrite.models.Deployment]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createTemplateDeployment(
        functionId: String,
        repository: String,
        owner: String,
        rootDirectory: String,
        type: io.appwrite.enums.TemplateReferenceType,
        reference: String,
        activate: Boolean? = null,
    ): io.appwrite.models.Deployment {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}/deployments/template"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "repository" to repository,
            "owner" to owner,
            "rootDirectory" to rootDirectory,
            "type" to type,
            "reference" to reference,
            "activate" to activate,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Deployment = {
            io.appwrite.models.Deployment.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Deployment::class.java,
            converter,
        )
    }

    /**
     * Create a deployment when a function is connected to VCS.
     *
     * This endpoint lets you create deployment from a branch, commit, or a tag.
     *
     * @param functionId Function ID.
     * @param type Type of reference passed. Allowed values are: branch, commit
     * @param reference VCS reference to create deployment from. Depending on type this can be: branch name, commit hash
     * @param activate Automatically activate the deployment when it is finished building.
     * @return [io.appwrite.models.Deployment]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createVcsDeployment(
        functionId: String,
        type: io.appwrite.enums.VCSReferenceType,
        reference: String,
        activate: Boolean? = null,
    ): io.appwrite.models.Deployment {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}/deployments/vcs"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "type" to type,
            "reference" to reference,
            "activate" to activate,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Deployment = {
            io.appwrite.models.Deployment.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Deployment::class.java,
            converter,
        )
    }

    /**
     * Get a function deployment by its unique ID.
     *
     * @param functionId Function ID.
     * @param deploymentId Deployment ID.
     * @return [io.appwrite.models.Deployment]
     */
    @Throws(AppwriteException::class)
    suspend fun getDeployment(
        functionId: String,
        deploymentId: String,
    ): io.appwrite.models.Deployment {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        if (deploymentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"deploymentId\"")
        }
        val apiPath = ("/functions/{functionId}/deployments/{deploymentId}"
            .replace("{functionId}", Client.encodePath(functionId))
            .replace("{deploymentId}", Client.encodePath(deploymentId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Deployment = {
            io.appwrite.models.Deployment.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Deployment::class.java,
            converter,
        )
    }

    /**
     * Delete a code deployment by its unique ID.
     *
     * @param functionId Function ID.
     * @param deploymentId Deployment ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteDeployment(
        functionId: String,
        deploymentId: String,
    ): Any {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        if (deploymentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"deploymentId\"")
        }
        val apiPath = ("/functions/{functionId}/deployments/{deploymentId}"
            .replace("{functionId}", Client.encodePath(functionId))
            .replace("{deploymentId}", Client.encodePath(deploymentId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Get a function deployment content by its unique ID. The endpoint response return with a 'Content-Disposition: attachment' header that tells the browser to start downloading the file to user downloads directory.
     *
     * @param functionId Function ID.
     * @param deploymentId Deployment ID.
     * @param type Deployment file to download. Can be: "source", "output".
     * @param token Presigned source-download token for accessing this deployment without a session (jobs-service).
     * @return [ByteArray]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun getDeploymentDownload(
        functionId: String,
        deploymentId: String,
        type: io.appwrite.enums.DeploymentDownloadType? = null,
        token: String? = null,
    ): ByteArray {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        if (deploymentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"deploymentId\"")
        }
        val apiPath = ("/functions/{functionId}/deployments/{deploymentId}/download"
            .replace("{functionId}", Client.encodePath(functionId))
            .replace("{deploymentId}", Client.encodePath(deploymentId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "type" to type,
            "token" to token,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "*/*",
        )
        return client.call(
            "GET",
            apiPath,
            headers = apiHeaders,
            params = apiParams,
            responseType = ByteArray::class.java
        )
    }

    /**
     * Cancel an ongoing function deployment build. If the build is already in progress, it will be stopped and marked as canceled. If the build hasn't started yet, it will be marked as canceled without executing. You cannot cancel builds that have already completed (status 'ready') or failed. The response includes the final build status and details.
     *
     * @param functionId Function ID.
     * @param deploymentId Deployment ID.
     * @return [io.appwrite.models.Deployment]
     */
    @Throws(AppwriteException::class)
    suspend fun updateDeploymentStatus(
        functionId: String,
        deploymentId: String,
    ): io.appwrite.models.Deployment {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        if (deploymentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"deploymentId\"")
        }
        val apiPath = ("/functions/{functionId}/deployments/{deploymentId}/status"
            .replace("{functionId}", Client.encodePath(functionId))
            .replace("{deploymentId}", Client.encodePath(deploymentId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Deployment = {
            io.appwrite.models.Deployment.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Deployment::class.java,
            converter,
        )
    }

    /**
     * Get a list of all the current user function execution logs. You can use the query params to filter your results.
     *
     * @param functionId Function ID.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: trigger, status, responseStatusCode, duration, requestMethod, requestPath, deploymentId
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.ExecutionList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listExecutions(
        functionId: String,
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.ExecutionList {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}/executions"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ExecutionList = {
            io.appwrite.models.ExecutionList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ExecutionList::class.java,
            converter,
        )
    }

    /**
     * Trigger a function execution. The returned object will return you the current execution status. You can ping the `Get Execution` endpoint to get updates on the current execution status. Once this endpoint is called, your function execution process will start asynchronously.
     *
     * @param functionId Function ID.
     * @param body HTTP body of execution. Default value is empty string.
     * @param async Execute code in the background. Default value is false.
     * @param path HTTP path of execution. Path can include query params. Default value is /
     * @param method HTTP method of execution. Default value is POST.
     * @param headers HTTP headers of execution. Defaults to empty.
     * @param scheduledAt Scheduled execution time in [ISO 8601](https://www.iso.org/iso-8601-date-and-time-format.html) format. DateTime value must be in future with precision in minutes.
     * @return [io.appwrite.models.Execution]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createExecution(
        functionId: String,
        body: String? = null,
        async: Boolean? = null,
        path: String? = null,
        method: io.appwrite.enums.ExecutionMethod? = null,
        headers: Map<String, Any?>? = null,
        scheduledAt: String? = null,
    ): io.appwrite.models.Execution {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}/executions"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "body" to body,
            "async" to async,
            "path" to path,
            "method" to method,
            "headers" to headers,
            "scheduledAt" to scheduledAt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Execution = {
            io.appwrite.models.Execution.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Execution::class.java,
            converter,
        )
    }

    /**
     * Get a function execution log by its unique ID.
     *
     * @param functionId Function ID.
     * @param executionId Execution ID.
     * @return [io.appwrite.models.Execution]
     */
    @Throws(AppwriteException::class)
    suspend fun getExecution(
        functionId: String,
        executionId: String,
    ): io.appwrite.models.Execution {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        if (executionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"executionId\"")
        }
        val apiPath = ("/functions/{functionId}/executions/{executionId}"
            .replace("{functionId}", Client.encodePath(functionId))
            .replace("{executionId}", Client.encodePath(executionId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Execution = {
            io.appwrite.models.Execution.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Execution::class.java,
            converter,
        )
    }

    /**
     * Delete a function execution by its unique ID.
     *
     * @param functionId Function ID.
     * @param executionId Execution ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteExecution(
        functionId: String,
        executionId: String,
    ): Any {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        if (executionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"executionId\"")
        }
        val apiPath = ("/functions/{functionId}/executions/{executionId}"
            .replace("{functionId}", Client.encodePath(functionId))
            .replace("{executionId}", Client.encodePath(executionId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Get a list of all variables of a specific function.
     *
     * @param functionId Function unique ID.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: key, resourceType, resourceId, secret
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.VariableList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listVariables(
        functionId: String,
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.VariableList {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}/variables"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.VariableList = {
            io.appwrite.models.VariableList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.VariableList::class.java,
            converter,
        )
    }

    /**
     * Create a new function environment variable. These variables can be accessed in the function at runtime as environment variables.
     *
     * @param functionId Function unique ID.
     * @param variableId Variable ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param key Variable key. Letters, digits and underscores only, must not start with a digit. Max length: 255 chars.
     * @param value Variable value. Max length: 8192 chars.
     * @param secret Secret variables can be updated or deleted, but only functions can read them during build and runtime.
     * @param description Optional description for the variable.
     * @return [io.appwrite.models.Variable]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createVariable(
        functionId: String,
        variableId: String,
        key: String,
        value: String,
        secret: Boolean? = null,
        description: String? = null,
    ): io.appwrite.models.Variable {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        val apiPath = ("/functions/{functionId}/variables"
            .replace("{functionId}", Client.encodePath(functionId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "variableId" to variableId,
            "key" to key,
            "value" to value,
            "secret" to secret,
            "description" to description,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Variable = {
            io.appwrite.models.Variable.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Variable::class.java,
            converter,
        )
    }

    /**
     * Get a variable by its unique ID.
     *
     * @param functionId Function unique ID.
     * @param variableId Variable unique ID.
     * @return [io.appwrite.models.Variable]
     */
    @Throws(AppwriteException::class)
    suspend fun getVariable(
        functionId: String,
        variableId: String,
    ): io.appwrite.models.Variable {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        if (variableId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"variableId\"")
        }
        val apiPath = ("/functions/{functionId}/variables/{variableId}"
            .replace("{functionId}", Client.encodePath(functionId))
            .replace("{variableId}", Client.encodePath(variableId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Variable = {
            io.appwrite.models.Variable.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Variable::class.java,
            converter,
        )
    }

    /**
     * Update variable by its unique ID.
     *
     * @param functionId Function unique ID.
     * @param variableId Variable unique ID.
     * @param key Variable key. Letters, digits and underscores only, must not start with a digit. Max length: 255 chars.
     * @param value Variable value. Max length: 8192 chars.
     * @param secret Secret variables can be updated or deleted, but only functions can read them during build and runtime.
     * @param description Optional description for the variable.
     * @return [io.appwrite.models.Variable]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateVariable(
        functionId: String,
        variableId: String,
        key: String? = null,
        value: String? = null,
        secret: Boolean? = null,
        description: String? = null,
    ): io.appwrite.models.Variable {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        if (variableId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"variableId\"")
        }
        val apiPath = ("/functions/{functionId}/variables/{variableId}"
            .replace("{functionId}", Client.encodePath(functionId))
            .replace("{variableId}", Client.encodePath(variableId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "key" to key,
            "value" to value,
            "secret" to secret,
            "description" to description,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Variable = {
            io.appwrite.models.Variable.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Variable::class.java,
            converter,
        )
    }

    /**
     * Delete a variable by its unique ID.
     *
     * @param functionId Function unique ID.
     * @param variableId Variable unique ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteVariable(
        functionId: String,
        variableId: String,
    ): Any {
        if (functionId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"functionId\"")
        }
        if (variableId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"variableId\"")
        }
        val apiPath = ("/functions/{functionId}/variables/{variableId}"
            .replace("{functionId}", Client.encodePath(functionId))
            .replace("{variableId}", Client.encodePath(variableId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }
}
