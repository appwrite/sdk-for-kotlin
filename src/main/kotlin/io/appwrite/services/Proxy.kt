package io.appwrite.services

import io.appwrite.Client
import io.appwrite.enums.*
import io.appwrite.exceptions.AppwriteException
import io.appwrite.extensions.classOf
import io.appwrite.models.*
import okhttp3.Cookie
import java.io.File

/**
 * The Proxy Service allows you to configure actions for your domains beyond DNS configuration.
 */
class Proxy(client: Client) : Service(client) {
    /**
     * Create a new CDN cache invalidation for a domain. Executes a hard purge of cached content.
     *
     * Depending on type, the invalidation purges a single cache tag, a single URL path, or all cached content for the domain.
     *
     * Domains that route to a function do not support cache invalidation.
     *
     * @param domain Domain name.
     * @param type Type of reference passed. Allowed values are: tag, path, all
     * @param reference Reference to invalidate. Depending on type this can be: cache tag name (up to 128 characters), URL path (up to 2048 characters). Not required when type is all.
     * @return [io.appwrite.models.ProxyInvalidation]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createInvalidation(
        domain: String,
        type: io.appwrite.enums.InvalidationType,
        reference: String? = null,
    ): io.appwrite.models.ProxyInvalidation {
        val apiPath = "/proxy/invalidations"
        val apiParams = mutableMapOf<String, Any?>(
            "domain" to domain,
            "type" to type,
            "reference" to reference,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyInvalidation = {
            io.appwrite.models.ProxyInvalidation.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyInvalidation::class.java,
            converter,
        )
    }

    /**
     * Get a list of all the proxy rules. You can use the query params to filter your results.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/databases#querying-documents). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: domain, type, trigger, deploymentResourceType, deploymentResourceId, deploymentId, deploymentVcsProviderBranch, protocol
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.ProxyRuleList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listRules(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.ProxyRuleList {
        val apiPath = "/proxy/rules"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyRuleList = {
            io.appwrite.models.ProxyRuleList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyRuleList::class.java,
            converter,
        )
    }

    /**
     * Create a new proxy rule for serving Appwrite's API on custom domain.
     *
     * Rule ID is automatically generated as MD5 hash of a rule domain for performance purposes.
     *
     * @param domain Domain name.
     * @return [io.appwrite.models.ProxyRule]
     */
    @Throws(AppwriteException::class)
    suspend fun createAPIRule(
        domain: String,
    ): io.appwrite.models.ProxyRule {
        val apiPath = "/proxy/rules/api"
        val apiParams = mutableMapOf<String, Any?>(
            "domain" to domain,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyRule = {
            io.appwrite.models.ProxyRule.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyRule::class.java,
            converter,
        )
    }

    /**
     * Create a new proxy rule for executing Appwrite Function on custom domain.
     *
     * Rule ID is automatically generated as MD5 hash of a rule domain for performance purposes.
     *
     * @param domain Domain name.
     * @param functionId ID of function to be executed.
     * @param branch Name of VCS branch to deploy changes automatically
     * @return [io.appwrite.models.ProxyRule]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createFunctionRule(
        domain: String,
        functionId: String,
        branch: String? = null,
    ): io.appwrite.models.ProxyRule {
        val apiPath = "/proxy/rules/function"
        val apiParams = mutableMapOf<String, Any?>(
            "domain" to domain,
            "functionId" to functionId,
            "branch" to branch,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyRule = {
            io.appwrite.models.ProxyRule.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyRule::class.java,
            converter,
        )
    }

    /**
     * Create a new proxy rule for to redirect from custom domain to another domain.
     *
     * Rule ID is automatically generated as MD5 hash of a rule domain for performance purposes.
     *
     * @param domain Domain name.
     * @param url Target URL of redirection
     * @param statusCode Status code of redirection
     * @param resourceId ID of parent resource.
     * @param resourceType Type of parent resource.
     * @return [io.appwrite.models.ProxyRule]
     */
    @Throws(AppwriteException::class)
    suspend fun createRedirectRule(
        domain: String,
        url: String,
        statusCode: io.appwrite.enums.StatusCode,
        resourceId: String,
        resourceType: io.appwrite.enums.ProxyResourceType,
    ): io.appwrite.models.ProxyRule {
        val apiPath = "/proxy/rules/redirect"
        val apiParams = mutableMapOf<String, Any?>(
            "domain" to domain,
            "url" to url,
            "statusCode" to statusCode,
            "resourceId" to resourceId,
            "resourceType" to resourceType,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyRule = {
            io.appwrite.models.ProxyRule.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyRule::class.java,
            converter,
        )
    }

    /**
     * Create a new proxy rule for serving Appwrite Site on custom domain.
     *
     * Rule ID is automatically generated as MD5 hash of a rule domain for performance purposes.
     *
     * @param domain Domain name.
     * @param siteId ID of site to be executed.
     * @param branch Name of VCS branch to deploy changes automatically
     * @return [io.appwrite.models.ProxyRule]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createSiteRule(
        domain: String,
        siteId: String,
        branch: String? = null,
    ): io.appwrite.models.ProxyRule {
        val apiPath = "/proxy/rules/site"
        val apiParams = mutableMapOf<String, Any?>(
            "domain" to domain,
            "siteId" to siteId,
            "branch" to branch,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyRule = {
            io.appwrite.models.ProxyRule.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyRule::class.java,
            converter,
        )
    }

    /**
     * Create an SMTP ingress rule that asynchronously executes an Appwrite Function for incoming email.
     *
     * @param domain Domain that receives email.
     * @param functionId ID of function to execute.
     * @param branch Name of VCS branch to deploy changes automatically.
     * @return [io.appwrite.models.ProxyRule]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createSMTPRule(
        domain: String,
        functionId: String,
        branch: String? = null,
    ): io.appwrite.models.ProxyRule {
        val apiPath = "/proxy/rules/smtp"
        val apiParams = mutableMapOf<String, Any?>(
            "domain" to domain,
            "functionId" to functionId,
            "branch" to branch,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyRule = {
            io.appwrite.models.ProxyRule.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyRule::class.java,
            converter,
        )
    }

    /**
     * Get a proxy rule by its unique ID.
     *
     * @param ruleId Rule ID.
     * @return [io.appwrite.models.ProxyRule]
     */
    @Throws(AppwriteException::class)
    suspend fun getRule(
        ruleId: String,
    ): io.appwrite.models.ProxyRule {
        if (ruleId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"ruleId\"")
        }
        val apiPath = ("/proxy/rules/{ruleId}"
            .replace("{ruleId}", Client.encodePath(ruleId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyRule = {
            io.appwrite.models.ProxyRule.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyRule::class.java,
            converter,
        )
    }

    /**
     * Delete a proxy rule by its unique ID.
     *
     * @param ruleId Rule ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteRule(
        ruleId: String,
    ): Any {
        if (ruleId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"ruleId\"")
        }
        val apiPath = ("/proxy/rules/{ruleId}"
            .replace("{ruleId}", Client.encodePath(ruleId))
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
     * Update the function and VCS branch a function proxy rule executes. The rule domain cannot be changed.
     *
     * @param ruleId Rule ID.
     * @param functionId ID of function to be executed.
     * @param branch Name of VCS branch to deploy changes automatically
     * @return [io.appwrite.models.ProxyRule]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateFunctionRule(
        ruleId: String,
        functionId: String,
        branch: String? = null,
    ): io.appwrite.models.ProxyRule {
        if (ruleId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"ruleId\"")
        }
        val apiPath = ("/proxy/rules/{ruleId}/function"
            .replace("{ruleId}", Client.encodePath(ruleId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "functionId" to functionId,
            "branch" to branch,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyRule = {
            io.appwrite.models.ProxyRule.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyRule::class.java,
            converter,
        )
    }

    /**
     * Update the target URL, status code and parent resource of a redirect proxy rule. The rule domain cannot be changed.
     *
     * @param ruleId Rule ID.
     * @param url Target URL of redirection
     * @param statusCode Status code of redirection
     * @param resourceId ID of parent resource.
     * @param resourceType Type of parent resource.
     * @return [io.appwrite.models.ProxyRule]
     */
    @Throws(AppwriteException::class)
    suspend fun updateRedirectRule(
        ruleId: String,
        url: String,
        statusCode: io.appwrite.enums.StatusCode,
        resourceId: String,
        resourceType: io.appwrite.enums.ProxyResourceType,
    ): io.appwrite.models.ProxyRule {
        if (ruleId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"ruleId\"")
        }
        val apiPath = ("/proxy/rules/{ruleId}/redirect"
            .replace("{ruleId}", Client.encodePath(ruleId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "url" to url,
            "statusCode" to statusCode,
            "resourceId" to resourceId,
            "resourceType" to resourceType,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyRule = {
            io.appwrite.models.ProxyRule.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyRule::class.java,
            converter,
        )
    }

    /**
     * Update the site and VCS branch a site proxy rule serves. The rule domain cannot be changed.
     *
     * @param ruleId Rule ID.
     * @param siteId ID of site to be executed.
     * @param branch Name of VCS branch to deploy changes automatically
     * @return [io.appwrite.models.ProxyRule]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateSiteRule(
        ruleId: String,
        siteId: String,
        branch: String? = null,
    ): io.appwrite.models.ProxyRule {
        if (ruleId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"ruleId\"")
        }
        val apiPath = ("/proxy/rules/{ruleId}/site"
            .replace("{ruleId}", Client.encodePath(ruleId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "siteId" to siteId,
            "branch" to branch,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyRule = {
            io.appwrite.models.ProxyRule.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyRule::class.java,
            converter,
        )
    }

    /**
     * If not succeeded yet, retry verification process of a proxy rule domain. This endpoint triggers domain verification by checking DNS records. If verification is successful, a TLS certificate will be automatically provisioned for the domain asynchronously in the background. A verified rule whose certificate renewal failed or is blocked, or whose certificate expired, is checked the same way, and its certificate renewed in the background.
     *
     * A domain may also be assigned to a project with a TXT record at `_appwrite.<domain>` holding the project ID. The record is optional until another project tries to add the domain: from then on, an unverified rule verifies only once the record holds this project's ID, as listed in the rule's records. A domain assigned to another project never verifies here, and publishing the record lets this project claim a domain another one holds.
     *
     * @param ruleId Rule ID.
     * @return [io.appwrite.models.ProxyRule]
     */
    @Throws(AppwriteException::class)
    suspend fun updateRuleStatus(
        ruleId: String,
    ): io.appwrite.models.ProxyRule {
        if (ruleId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"ruleId\"")
        }
        val apiPath = ("/proxy/rules/{ruleId}/status"
            .replace("{ruleId}", Client.encodePath(ruleId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProxyRule = {
            io.appwrite.models.ProxyRule.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProxyRule::class.java,
            converter,
        )
    }
}
