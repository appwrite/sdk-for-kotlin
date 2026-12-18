package io.appwrite.services

import io.appwrite.Client
import io.appwrite.enums.*
import io.appwrite.exceptions.AppwriteException
import io.appwrite.extensions.classOf
import io.appwrite.models.*
import okhttp3.Cookie
import java.io.File

/**
 * The Project service allows you to manage all the projects in your Appwrite server.
 */
class Project(client: Client) : Service(client) {
    /**
     * Get a project.
     *
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> get(
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Get a project.
     *
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun get(): io.appwrite.models.Project<Map<String, Any>> = get(
        nestedType = classOf(),
    )

    /**
     * Delete a project.
     *
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun delete(): Any {
        val apiPath = "/project"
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
     * Update properties of a specific auth method. Use this endpoint to enable or disable a method in your project.
     *
     * @param methodId Auth Method ID. Possible values: email-password,magic-url,email-otp,anonymous,invites,jwt,phone,passkey,qr,ldap
     * @param enabled Auth method status.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateAuthMethod(
        methodId: io.appwrite.enums.ProjectAuthMethodId,
        enabled: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = ("/project/auth-methods/{methodId}"
            .replace("{methodId}", Client.encodePath(methodId.value))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update properties of a specific auth method. Use this endpoint to enable or disable a method in your project.
     *
     * @param methodId Auth Method ID. Possible values: email-password,magic-url,email-otp,anonymous,invites,jwt,phone,passkey,qr,ldap
     * @param enabled Auth method status.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateAuthMethod(
        methodId: io.appwrite.enums.ProjectAuthMethodId,
        enabled: Boolean,
    ): io.appwrite.models.Project<Map<String, Any>> = updateAuthMethod(
        methodId,
        enabled,
        nestedType = classOf(),
    )

    /**
     * Get a list of all environments of the project. You can use the query params to filter your results. An environment is listed by its ID, the one passed in the `X-Appwrite-Environment` header to act in it.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: $id, name, search
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.EnvironmentList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listEnvironments(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.EnvironmentList {
        val apiPath = "/project/environments"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.EnvironmentList = {
            io.appwrite.models.EnvironmentList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.EnvironmentList::class.java,
            converter,
        )
    }

    /**
     * Create a new environment of the project. An environment is a separate project in the same organization and region, with its own resources and users. Its usage is billed under the project it belongs to. Requests act in the environment when they carry the project's ID in the `X-Appwrite-Project` header and the environment's ID in the `X-Appwrite-Environment` header; the environment has no project ID of its own to pass.
     *
     * Pass `resources` to copy the project into the environment. The environment is returned at once and the copy runs as a migration of the environment, listed by its migrations routes and announced on its `migrations.*` realtime events; a resource whose ID can be chosen keeps it. Users are copied newest first and at most 90 of them, so the environment keeps room under its limit of 100 users for test accounts, and the memberships of users left behind are not copied.
     *
     * @param environmentId Environment ID, unique within the project and passed in the `X-Appwrite-Environment` header to act in the environment. Choose a custom ID such as `staging`, or generate a random ID with `ID.unique()`. Valid chars are a-z, 0-9, and hyphen. Can't start with a special char. Max length is 36 chars.
     * @param name Environment name. Max length: 128 chars.
     * @param resources Resources to copy from the project into the environment, by type. A structural type such as `database`, `table`, `column`, `index`, `bucket`, `team`, `function` or `site` copies the structure and its settings; `row`, `file`, `user`, `membership`, `deployment` and `site-deployment` copy what it holds. A function or site is copied with its active deployment; add `deployment` or `site-deployment` to copy every deployment. Users are copied newest first and at most 90 of them, leaving room under the limit of 100 users of an environment for test accounts; the memberships of users left behind are not copied. Leave empty for an empty environment. Maximum of 100 types.
     * @return [io.appwrite.models.Environment]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createEnvironment(
        environmentId: String,
        name: String,
        resources: List<io.appwrite.enums.EnvironmentResource>? = null,
    ): io.appwrite.models.Environment {
        val apiPath = "/project/environments"
        val apiParams = mutableMapOf<String, Any?>(
            "environmentId" to environmentId,
            "name" to name,
            "resources" to resources,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Environment = {
            io.appwrite.models.Environment.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Environment::class.java,
            converter,
        )
    }

    /**
     * Get an environment of the project by its ID, the one passed in the `X-Appwrite-Environment` header to act in it.
     *
     * @param environmentId Environment ID.
     * @return [io.appwrite.models.Environment]
     */
    @Throws(AppwriteException::class)
    suspend fun getEnvironment(
        environmentId: String,
    ): io.appwrite.models.Environment {
        if (environmentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"environmentId\"")
        }
        val apiPath = ("/project/environments/{environmentId}"
            .replace("{environmentId}", Client.encodePath(environmentId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Environment = {
            io.appwrite.models.Environment.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Environment::class.java,
            converter,
        )
    }

    /**
     * Update the name of an environment of the project. The environment ID cannot be changed.
     *
     * @param environmentId Environment ID.
     * @param name Environment name. Max length: 128 chars.
     * @return [io.appwrite.models.Environment]
     */
    @Throws(AppwriteException::class)
    suspend fun updateEnvironment(
        environmentId: String,
        name: String,
    ): io.appwrite.models.Environment {
        if (environmentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"environmentId\"")
        }
        val apiPath = ("/project/environments/{environmentId}"
            .replace("{environmentId}", Client.encodePath(environmentId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Environment = {
            io.appwrite.models.Environment.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Environment::class.java,
            converter,
        )
    }

    /**
     * Delete an environment of the project, with all of its resources and users.
     *
     * @param environmentId Environment ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteEnvironment(
        environmentId: String,
    ): Any {
        if (environmentId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"environmentId\"")
        }
        val apiPath = ("/project/environments/{environmentId}"
            .replace("{environmentId}", Client.encodePath(environmentId))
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
     * Get a list of all API keys from the current project.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: expire, accessedAt, name, scopes
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.KeyList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listKeys(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.KeyList {
        val apiPath = "/project/keys"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.KeyList = {
            io.appwrite.models.KeyList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.KeyList::class.java,
            converter,
        )
    }

    /**
     * Create a new ephemeral API key. It's recommended to have multiple API keys with strict scopes for separate functions within your project.
     *
     * You can also create a standard API key if you need a longer-lived key instead.
     *
     * @param scopes Key scopes list. Maximum of 200 scopes are allowed.
     * @param duration Time in seconds before ephemeral key expires. Maximum duration is 3600 seconds.
     * @return [io.appwrite.models.EphemeralKey]
     */
    @Throws(AppwriteException::class)
    suspend fun createEphemeralKey(
        scopes: List<io.appwrite.enums.ProjectKeyScopes>,
        duration: Long,
    ): io.appwrite.models.EphemeralKey {
        val apiPath = "/project/keys/ephemeral"
        val apiParams = mutableMapOf<String, Any?>(
            "scopes" to scopes,
            "duration" to duration,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.EphemeralKey = {
            io.appwrite.models.EphemeralKey.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.EphemeralKey::class.java,
            converter,
        )
    }

    /**
     * Get a key by its unique ID.
     *
     * @param keyId Key ID.
     * @return [io.appwrite.models.Key]
     */
    @Throws(AppwriteException::class)
    suspend fun getKey(
        keyId: String,
    ): io.appwrite.models.Key {
        if (keyId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"keyId\"")
        }
        val apiPath = ("/project/keys/{keyId}"
            .replace("{keyId}", Client.encodePath(keyId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Key = {
            io.appwrite.models.Key.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Key::class.java,
            converter,
        )
    }

    /**
     * Update a key by its unique ID. Use this endpoint to update the name, scopes, or expiration time of an API key.
     *
     * @param keyId Key ID.
     * @param name Key name. Max length: 128 chars.
     * @param scopes Key scopes list. Maximum of 200 scopes are allowed.
     * @param expire Expiration time in [ISO 8601](https://www.iso.org/iso-8601-date-and-time-format.html) format. Use null for unlimited expiration.
     * @param description Optional description for the key.
     * @return [io.appwrite.models.Key]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateKey(
        keyId: String,
        name: String,
        scopes: List<io.appwrite.enums.ProjectKeyScopes>,
        expire: String? = null,
        description: String? = null,
    ): io.appwrite.models.Key {
        if (keyId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"keyId\"")
        }
        val apiPath = ("/project/keys/{keyId}"
            .replace("{keyId}", Client.encodePath(keyId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "scopes" to scopes,
            "expire" to expire,
            "description" to description,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Key = {
            io.appwrite.models.Key.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Key::class.java,
            converter,
        )
    }

    /**
     * Delete a key by its unique ID. Once deleted, the key can no longer be used to authenticate API calls.
     *
     * @param keyId Key ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteKey(
        keyId: String,
    ): Any {
        if (keyId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"keyId\"")
        }
        val apiPath = ("/project/keys/{keyId}"
            .replace("{keyId}", Client.encodePath(keyId))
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
     * Update the project labels. Labels can be used to easily filter projects in an organization.
     *
     * @param labels Array of project labels. Replaces the previous labels. Maximum of 1000 labels are allowed, each up to 36 alphanumeric characters long.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateLabels(
        labels: List<String>,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/labels"
        val apiParams = mutableMapOf<String, Any?>(
            "labels" to labels,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update the project labels. Labels can be used to easily filter projects in an organization.
     *
     * @param labels Array of project labels. Replaces the previous labels. Maximum of 1000 labels are allowed, each up to 36 alphanumeric characters long.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateLabels(
        labels: List<String>,
    ): io.appwrite.models.Project<Map<String, Any>> = updateLabels(
        labels,
        nestedType = classOf(),
    )

    /**
     * Update the LDAP configuration for your project. Use this endpoint to connect your project to an LDAP directory, such as OpenLDAP or Active Directory, so users can sign in with their directory credentials. Omitted parameters keep their stored value. Enabling LDAP connects to the directory and binds as the service account, so a project cannot be left enabled with a configuration that cannot sign anyone in.
     *
     * @param enabled Enable or disable LDAP sign-in. Enabling connects to the directory to validate the configuration.
     * @param hosts Directory hostnames or IP addresses, tried in order until one answers. IPv6 addresses can be written with or without square brackets. Maximum of 10 hosts are allowed. For example: ["ldap.example.com"]
     * @param port Directory port. Defaults to 636 for LDAPS and 389 otherwise.
     * @param encryption Transport encryption. Use "ldaps" for TLS from the first byte, "starttls" to upgrade a plain connection, or "none" for a trusted network only. Allowed values are: none, ldaps, starttls. Defaults to ldaps.
     * @param verification Certificate verification, false for disabled or true for enabled. Defaults to true. Has no effect when encryption is none.
     * @param certificate Certificate in PEM format of the authority that signed the directory certificate, or the directory certificate itself when it is self-signed. Several certificates can be given one after another. Leave empty to use the system trust store. Pass an empty string to clear a previously set value.
     * @param timeout Seconds to wait for the directory to connect and answer each operation. Maximum is 30 seconds. Defaults to 10.
     * @param baseDn Subtree the user search starts from. For example: ou=people,dc=example,dc=com
     * @param bindDn Service account used to search for users. Pass an empty string if the directory allows anonymous search. For example: cn=appwrite,ou=services,dc=example,dc=com
     * @param bindPassword Service account password. This property is stored securely and cannot be read in future (write-only). Required again when hosts, port, encryption, verification, certificate or bindDn change.
     * @param userFilter LDAP filter that finds the user signing in. {username} is replaced with the username they enter and must appear at least once. Pass an empty string to use the default, (uid={username}). For example: (sAMAccountName={username}) on Active Directory, or (|(uid={username})(mail={username})) to accept a username or an email address.
     * @param requiredGroupDn Group a user must belong to in order to sign in, checked on every sign-in. Pass an empty string to allow every user the directory authenticates. For example: cn=staff,ou=groups,dc=example,dc=com
     * @param idAttribute Attribute holding the identifier that stays the same when an entry is renamed or moved. Defaults to entryUUID; use objectGUID on Active Directory.
     * @param emailAttribute Attribute holding the email address. Defaults to mail.
     * @param nameAttribute Attribute holding the display name. Defaults to cn.
     * @param phoneAttribute Attribute holding the phone number, in international format. Leave empty, the default, to leave the phone unmapped. For example: mobile
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> updateLDAP(
        enabled: Boolean? = null,
        hosts: List<String>? = null,
        port: Long? = null,
        encryption: io.appwrite.enums.ProjectLDAPEncryption? = null,
        verification: Boolean? = null,
        certificate: String? = null,
        timeout: Long? = null,
        baseDn: String? = null,
        bindDn: String? = null,
        bindPassword: String? = null,
        userFilter: String? = null,
        requiredGroupDn: String? = null,
        idAttribute: String? = null,
        emailAttribute: String? = null,
        nameAttribute: String? = null,
        phoneAttribute: String? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/ldap"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
            "hosts" to hosts,
            "port" to port,
            "encryption" to encryption,
            "verification" to verification,
            "certificate" to certificate,
            "timeout" to timeout,
            "baseDn" to baseDn,
            "bindDn" to bindDn,
            "bindPassword" to bindPassword,
            "userFilter" to userFilter,
            "requiredGroupDn" to requiredGroupDn,
            "idAttribute" to idAttribute,
            "emailAttribute" to emailAttribute,
            "nameAttribute" to nameAttribute,
            "phoneAttribute" to phoneAttribute,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update the LDAP configuration for your project. Use this endpoint to connect your project to an LDAP directory, such as OpenLDAP or Active Directory, so users can sign in with their directory credentials. Omitted parameters keep their stored value. Enabling LDAP connects to the directory and binds as the service account, so a project cannot be left enabled with a configuration that cannot sign anyone in.
     *
     * @param enabled Enable or disable LDAP sign-in. Enabling connects to the directory to validate the configuration.
     * @param hosts Directory hostnames or IP addresses, tried in order until one answers. IPv6 addresses can be written with or without square brackets. Maximum of 10 hosts are allowed. For example: ["ldap.example.com"]
     * @param port Directory port. Defaults to 636 for LDAPS and 389 otherwise.
     * @param encryption Transport encryption. Use "ldaps" for TLS from the first byte, "starttls" to upgrade a plain connection, or "none" for a trusted network only. Allowed values are: none, ldaps, starttls. Defaults to ldaps.
     * @param verification Certificate verification, false for disabled or true for enabled. Defaults to true. Has no effect when encryption is none.
     * @param certificate Certificate in PEM format of the authority that signed the directory certificate, or the directory certificate itself when it is self-signed. Several certificates can be given one after another. Leave empty to use the system trust store. Pass an empty string to clear a previously set value.
     * @param timeout Seconds to wait for the directory to connect and answer each operation. Maximum is 30 seconds. Defaults to 10.
     * @param baseDn Subtree the user search starts from. For example: ou=people,dc=example,dc=com
     * @param bindDn Service account used to search for users. Pass an empty string if the directory allows anonymous search. For example: cn=appwrite,ou=services,dc=example,dc=com
     * @param bindPassword Service account password. This property is stored securely and cannot be read in future (write-only). Required again when hosts, port, encryption, verification, certificate or bindDn change.
     * @param userFilter LDAP filter that finds the user signing in. {username} is replaced with the username they enter and must appear at least once. Pass an empty string to use the default, (uid={username}). For example: (sAMAccountName={username}) on Active Directory, or (|(uid={username})(mail={username})) to accept a username or an email address.
     * @param requiredGroupDn Group a user must belong to in order to sign in, checked on every sign-in. Pass an empty string to allow every user the directory authenticates. For example: cn=staff,ou=groups,dc=example,dc=com
     * @param idAttribute Attribute holding the identifier that stays the same when an entry is renamed or moved. Defaults to entryUUID; use objectGUID on Active Directory.
     * @param emailAttribute Attribute holding the email address. Defaults to mail.
     * @param nameAttribute Attribute holding the display name. Defaults to cn.
     * @param phoneAttribute Attribute holding the phone number, in international format. Leave empty, the default, to leave the phone unmapped. For example: mobile
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateLDAP(
        enabled: Boolean? = null,
        hosts: List<String>? = null,
        port: Long? = null,
        encryption: io.appwrite.enums.ProjectLDAPEncryption? = null,
        verification: Boolean? = null,
        certificate: String? = null,
        timeout: Long? = null,
        baseDn: String? = null,
        bindDn: String? = null,
        bindPassword: String? = null,
        userFilter: String? = null,
        requiredGroupDn: String? = null,
        idAttribute: String? = null,
        emailAttribute: String? = null,
        nameAttribute: String? = null,
        phoneAttribute: String? = null,
    ): io.appwrite.models.Project<Map<String, Any>> = updateLDAP(
        enabled,
        hosts,
        port,
        encryption,
        verification,
        certificate,
        timeout,
        baseDn,
        bindDn,
        bindPassword,
        userFilter,
        requiredGroupDn,
        idAttribute,
        emailAttribute,
        nameAttribute,
        phoneAttribute,
        nestedType = classOf(),
    )

    /**
     * Test the stored LDAP configuration against the directory without signing anyone in. Connects to the directory, binds as the service account and reads the base DN. Pass a username to also look the user up and check the required group, and a password to also verify it. The error names the step that failed.
     *
     * @param username Username to look up in the directory. Leave empty to test the connection and service account only.
     * @param password Password of the user to verify. Only used together with a username.
     * @return [Any]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createLDAPTest(
        username: String? = null,
        password: String? = null,
    ): Any {
        val apiPath = "/project/ldap/tests"
        val apiParams = mutableMapOf<String, Any?>(
            "username" to username,
            "password" to password,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Get a list of all mock phones in the project. This endpoint returns an array of all mock phones and their OTPs.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Only supported methods are limit and offset
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.MockNumberList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listMockPhones(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.MockNumberList {
        val apiPath = "/project/mock-phones"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MockNumberList = {
            io.appwrite.models.MockNumberList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MockNumberList::class.java,
            converter,
        )
    }

    /**
     * Create a new mock phone for your project. Use this endpoint to register a mock phone number and its sign-in OTP for your testers.
     *
     * @param number Phone number to associate with the mock phone. Must be a valid E.164 formatted phone number.
     * @param otp One-time password (OTP) to associate with the mock phone. Must be a 6-digit numeric code.
     * @return [io.appwrite.models.MockNumber]
     */
    @Throws(AppwriteException::class)
    suspend fun createMockPhone(
        number: String,
        otp: String,
    ): io.appwrite.models.MockNumber {
        val apiPath = "/project/mock-phones"
        val apiParams = mutableMapOf<String, Any?>(
            "number" to number,
            "otp" to otp,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MockNumber = {
            io.appwrite.models.MockNumber.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MockNumber::class.java,
            converter,
        )
    }

    /**
     * Get a mock phone by its unique number. This endpoint returns the mock phone's OTP.
     *
     * @param number Phone number associated with the mock phone. Must be a valid E.164 formatted phone number.
     * @return [io.appwrite.models.MockNumber]
     */
    @Throws(AppwriteException::class)
    suspend fun getMockPhone(
        number: String,
    ): io.appwrite.models.MockNumber {
        if (number.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"number\"")
        }
        val apiPath = ("/project/mock-phones/{number}"
            .replace("{number}", Client.encodePath(number))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MockNumber = {
            io.appwrite.models.MockNumber.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MockNumber::class.java,
            converter,
        )
    }

    /**
     * Update a mock phone by its unique number. Use this endpoint to update the mock phone's OTP.
     *
     * @param number Phone number associated with the mock phone. Must be a valid E.164 formatted phone number.
     * @param otp One-time password (OTP) to associate with the mock phone. Must be a 6-digit numeric code.
     * @return [io.appwrite.models.MockNumber]
     */
    @Throws(AppwriteException::class)
    suspend fun updateMockPhone(
        number: String,
        otp: String,
    ): io.appwrite.models.MockNumber {
        if (number.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"number\"")
        }
        val apiPath = ("/project/mock-phones/{number}"
            .replace("{number}", Client.encodePath(number))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "otp" to otp,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MockNumber = {
            io.appwrite.models.MockNumber.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MockNumber::class.java,
            converter,
        )
    }

    /**
     * Delete a mock phone by its unique number. This endpoint removes the mock phone and its OTP configuration from the project.
     *
     * @param number Phone number associated with the mock phone. Must be a valid E.164 formatted phone number.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteMockPhone(
        number: String,
    ): Any {
        if (number.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"number\"")
        }
        val apiPath = ("/project/mock-phones/{number}"
            .replace("{number}", Client.encodePath(number))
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
     * Get a list of all OAuth2 providers supported by the server, along with the project's configuration for each. Credential fields are write-only and always returned empty.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: $id, enabled
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.OAuth2ProviderList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listOAuth2Providers(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.OAuth2ProviderList {
        val apiPath = "/project/oauth2"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2ProviderList = {
            io.appwrite.models.OAuth2ProviderList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2ProviderList::class.java,
            converter,
        )
    }

    /**
     * Update the OAuth2 server (OIDC provider) configuration.
     *
     * @param enabled Enable or disable the OAuth2 server.
     * @param authorizationUrl URL to your application with consent screen.
     * @param scopes List of allowed OAuth2 scopes. Maximum of 100 scopes are allowed, each up to 128 characters long.
     * @param authorizationDetailsTypes List of accepted `authorization_details` types. Maximum of 100 types are allowed, each up to 128 characters long.
     * @param accessTokenDuration Access token duration in seconds for confidential clients (server-side apps that authenticate with a client secret). Leave empty to use default 8 hours.
     * @param refreshTokenDuration Refresh token duration in seconds for confidential clients (server-side apps that authenticate with a client secret). Leave empty to use default 1 year.
     * @param publicAccessTokenDuration Access token duration in seconds for public clients (SPAs, mobile, and native apps that cannot keep a client secret). Leave empty to use default 1 hour.
     * @param publicRefreshTokenDuration Refresh token duration in seconds for public clients (SPAs, mobile, and native apps that cannot keep a client secret). Leave empty to use default 30 days.
     * @param installationAccessTokenDuration Access token duration in seconds for app installation access tokens. Leave empty to use default 1 hour.
     * @param confidentialPkce When enabled, PKCE is required for confidential clients (server-side flows using client_secret). PKCE is always required for public clients regardless of this setting.
     * @param verificationUrl URL to your application page where users enter the device flow user code. Required to enable the Device Authorization Grant.
     * @param userCodeLength Number of characters in the device flow user code, excluding the formatting separator. Shorter codes are easier to type but weaker; pair short codes with short expiry. Leave empty to use default 8.
     * @param userCodeFormat Character set for device flow user codes: `numeric` (digits only — best for numeric keypads and TV remotes), `alphabetic` (letters only), or `alphanumeric` (letters and digits — highest entropy per character). Defaults to `alphanumeric`.
     * @param deviceCodeDuration Lifetime in seconds of device flow device codes and user codes. Device codes are intentionally short-lived. Leave empty to use default 600.
     * @param defaultScopes List of OAuth2 scopes used when an authorization request omits the scope parameter. Every default scope must also be allowed by the OAuth2 server. Maximum of 100 scopes are allowed, each up to 128 characters long.
     * @param installationScopes List of scopes an application may request when installed on a team. Omitting the parameter clears the list, so no installation scopes can be granted. Maximum of 100 scopes are allowed, each up to 128 characters long.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> updateOAuth2Server(
        enabled: Boolean,
        authorizationUrl: String,
        scopes: List<String>? = null,
        authorizationDetailsTypes: List<String>? = null,
        accessTokenDuration: Long? = null,
        refreshTokenDuration: Long? = null,
        publicAccessTokenDuration: Long? = null,
        publicRefreshTokenDuration: Long? = null,
        installationAccessTokenDuration: Long? = null,
        confidentialPkce: Boolean? = null,
        verificationUrl: String? = null,
        userCodeLength: Long? = null,
        userCodeFormat: String? = null,
        deviceCodeDuration: Long? = null,
        defaultScopes: List<String>? = null,
        installationScopes: List<String>? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/oauth2-server"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
            "authorizationUrl" to authorizationUrl,
            "scopes" to scopes,
            "authorizationDetailsTypes" to authorizationDetailsTypes,
            "accessTokenDuration" to accessTokenDuration,
            "refreshTokenDuration" to refreshTokenDuration,
            "publicAccessTokenDuration" to publicAccessTokenDuration,
            "publicRefreshTokenDuration" to publicRefreshTokenDuration,
            "installationAccessTokenDuration" to installationAccessTokenDuration,
            "confidentialPkce" to confidentialPkce,
            "verificationUrl" to verificationUrl,
            "userCodeLength" to userCodeLength,
            "userCodeFormat" to userCodeFormat,
            "deviceCodeDuration" to deviceCodeDuration,
            "defaultScopes" to defaultScopes,
            "installationScopes" to installationScopes,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update the OAuth2 server (OIDC provider) configuration.
     *
     * @param enabled Enable or disable the OAuth2 server.
     * @param authorizationUrl URL to your application with consent screen.
     * @param scopes List of allowed OAuth2 scopes. Maximum of 100 scopes are allowed, each up to 128 characters long.
     * @param authorizationDetailsTypes List of accepted `authorization_details` types. Maximum of 100 types are allowed, each up to 128 characters long.
     * @param accessTokenDuration Access token duration in seconds for confidential clients (server-side apps that authenticate with a client secret). Leave empty to use default 8 hours.
     * @param refreshTokenDuration Refresh token duration in seconds for confidential clients (server-side apps that authenticate with a client secret). Leave empty to use default 1 year.
     * @param publicAccessTokenDuration Access token duration in seconds for public clients (SPAs, mobile, and native apps that cannot keep a client secret). Leave empty to use default 1 hour.
     * @param publicRefreshTokenDuration Refresh token duration in seconds for public clients (SPAs, mobile, and native apps that cannot keep a client secret). Leave empty to use default 30 days.
     * @param installationAccessTokenDuration Access token duration in seconds for app installation access tokens. Leave empty to use default 1 hour.
     * @param confidentialPkce When enabled, PKCE is required for confidential clients (server-side flows using client_secret). PKCE is always required for public clients regardless of this setting.
     * @param verificationUrl URL to your application page where users enter the device flow user code. Required to enable the Device Authorization Grant.
     * @param userCodeLength Number of characters in the device flow user code, excluding the formatting separator. Shorter codes are easier to type but weaker; pair short codes with short expiry. Leave empty to use default 8.
     * @param userCodeFormat Character set for device flow user codes: `numeric` (digits only — best for numeric keypads and TV remotes), `alphabetic` (letters only), or `alphanumeric` (letters and digits — highest entropy per character). Defaults to `alphanumeric`.
     * @param deviceCodeDuration Lifetime in seconds of device flow device codes and user codes. Device codes are intentionally short-lived. Leave empty to use default 600.
     * @param defaultScopes List of OAuth2 scopes used when an authorization request omits the scope parameter. Every default scope must also be allowed by the OAuth2 server. Maximum of 100 scopes are allowed, each up to 128 characters long.
     * @param installationScopes List of scopes an application may request when installed on a team. Omitting the parameter clears the list, so no installation scopes can be granted. Maximum of 100 scopes are allowed, each up to 128 characters long.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Server(
        enabled: Boolean,
        authorizationUrl: String,
        scopes: List<String>? = null,
        authorizationDetailsTypes: List<String>? = null,
        accessTokenDuration: Long? = null,
        refreshTokenDuration: Long? = null,
        publicAccessTokenDuration: Long? = null,
        publicRefreshTokenDuration: Long? = null,
        installationAccessTokenDuration: Long? = null,
        confidentialPkce: Boolean? = null,
        verificationUrl: String? = null,
        userCodeLength: Long? = null,
        userCodeFormat: String? = null,
        deviceCodeDuration: Long? = null,
        defaultScopes: List<String>? = null,
        installationScopes: List<String>? = null,
    ): io.appwrite.models.Project<Map<String, Any>> = updateOAuth2Server(
        enabled,
        authorizationUrl,
        scopes,
        authorizationDetailsTypes,
        accessTokenDuration,
        refreshTokenDuration,
        publicAccessTokenDuration,
        publicRefreshTokenDuration,
        installationAccessTokenDuration,
        confidentialPkce,
        verificationUrl,
        userCodeLength,
        userCodeFormat,
        deviceCodeDuration,
        defaultScopes,
        installationScopes,
        nestedType = classOf(),
    )

    /**
     * Update the project OAuth2 Amazon configuration.
     *
     * @param clientId 'Client ID' of Amazon OAuth2 app. For example: amzn1.application-oa2-client.87400c00000000000000000000063d5b2
     * @param clientSecret 'Client Secret' of Amazon OAuth2 app. For example: 79ffe4000000000000000000000000000000000000000000000000000002de55
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Amazon]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Amazon(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Amazon {
        val apiPath = "/project/oauth2/amazon"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Amazon = {
            io.appwrite.models.OAuth2Amazon.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Amazon::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Apple configuration.
     *
     * @param serviceId 'Service ID' of Apple OAuth2 app. For example: ip.appwrite.app.web
     * @param keyId 'Key ID' of Apple OAuth2 app. For example: P4000000N8
     * @param teamId 'Team ID' of Apple OAuth2 app. For example: D4000000R6
     * @param p8File Contents of the Apple OAuth2 app .p8 private key file. The secret key wrapped by the PEM markers is 200 characters long. For example: -----BEGIN PRIVATE KEY-----MIGTAg...jy2Xbna-----END PRIVATE KEY-----
     * @param enabled Browser-based OAuth2 sign-in status. Set to true to enable new session creation through the redirect flow. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid. Has no effect on native sign-in, which is controlled by nativeEnabled only.
     * @param nativeClientIds App bundle IDs accepted as ID token audiences for native Sign in with Apple. For example: com.example.app. Together with the Services ID, these are the only client IDs whose tokens are trusted. Pass an empty array to clear the list.
     * @param nativeEnabled Native Sign in with Apple status. This is the only switch for creating sessions from ID tokens obtained on device and is independent of enabled. Needs a Services ID or at least one native client ID to match tokens against, but no key or team ID: this method verifies a signature rather than redeeming an authorization code.
     * @return [io.appwrite.models.OAuth2Apple]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Apple(
        serviceId: String? = null,
        keyId: String? = null,
        teamId: String? = null,
        p8File: String? = null,
        enabled: Boolean? = null,
        nativeClientIds: List<String>? = null,
        nativeEnabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Apple {
        val apiPath = "/project/oauth2/apple"
        val apiParams = mutableMapOf<String, Any?>(
            "serviceId" to serviceId,
            "keyId" to keyId,
            "teamId" to teamId,
            "p8File" to p8File,
            "enabled" to enabled,
            "nativeClientIds" to nativeClientIds,
            "nativeEnabled" to nativeEnabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Apple = {
            io.appwrite.models.OAuth2Apple.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Apple::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Appwrite configuration.
     *
     * @param clientId 'Client ID' of Appwrite OAuth2 app. For example: 6a42000000000000b5a0
     * @param clientSecret 'Client Secret' of Appwrite OAuth2 app. For example: b86afd000000000000000000000000000000000000000000000000000ced5f93
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Appwrite]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Appwrite(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Appwrite {
        val apiPath = "/project/oauth2/appwrite"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Appwrite = {
            io.appwrite.models.OAuth2Appwrite.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Appwrite::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Atlassian configuration.
     *
     * @param clientId 'Client ID' of Atlassian OAuth2 app. For example: uQ7mZ3s0000000000000000000000000
     * @param clientSecret 'Client Secret' of Atlassian OAuth2 app. For example: ATOA0000000000000000000000000000000000000000000000000000000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Atlassian]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Atlassian(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Atlassian {
        val apiPath = "/project/oauth2/atlassian"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Atlassian = {
            io.appwrite.models.OAuth2Atlassian.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Atlassian::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Auth0 configuration.
     *
     * @param clientId 'Client ID' of Auth0 OAuth2 app. For example: OaOkIA000000000000000000005KLSYq
     * @param clientSecret 'Client Secret' of Auth0 OAuth2 app. For example: zXz0000-00000000000000000000000000000-00000000000000000000PJafnF
     * @param endpoint Domain of Auth0 instance. For example: example.us.auth0.com
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @param prompt Array of Auth0 OAuth2 prompt values. If "none" is included, it must be the only element. "none" means: don't display any authentication or consent screens. "login" means: prompt the user to re-authenticate. "consent" means: prompt the user for consent. Pass an empty array to use the Auth0 default.
     * @return [io.appwrite.models.OAuth2Auth0]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Auth0(
        clientId: String? = null,
        clientSecret: String? = null,
        endpoint: String? = null,
        enabled: Boolean? = null,
        prompt: List<io.appwrite.enums.ProjectOAuth2Auth0Prompt>? = null,
    ): io.appwrite.models.OAuth2Auth0 {
        val apiPath = "/project/oauth2/auth0"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "endpoint" to endpoint,
            "enabled" to enabled,
            "prompt" to prompt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Auth0 = {
            io.appwrite.models.OAuth2Auth0.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Auth0::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Authentik configuration.
     *
     * @param clientId 'Client ID' of Authentik OAuth2 app. For example: dTKOPa0000000000000000000000000000e7G8hv
     * @param clientSecret 'Client Secret' of Authentik OAuth2 app. For example: ntQadq000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000Hp5WK
     * @param endpoint Domain of Authentik instance. For example: example.authentik.com
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Authentik]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Authentik(
        clientId: String? = null,
        clientSecret: String? = null,
        endpoint: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Authentik {
        val apiPath = "/project/oauth2/authentik"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "endpoint" to endpoint,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Authentik = {
            io.appwrite.models.OAuth2Authentik.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Authentik::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Autodesk configuration.
     *
     * @param clientId 'Client ID' of Autodesk OAuth2 app. For example: 5zw90v00000000000000000000kVYXN7
     * @param clientSecret 'Client Secret' of Autodesk OAuth2 app. For example: 7I000000000000MW
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Autodesk]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Autodesk(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Autodesk {
        val apiPath = "/project/oauth2/autodesk"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Autodesk = {
            io.appwrite.models.OAuth2Autodesk.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Autodesk::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Bird configuration.
     *
     * @param clientId 'Client ID' of Bird OAuth2 app. For example: oac_01m7sv000000000000008r9qt6
     * @param clientSecret 'Client Secret' of Bird OAuth2 app. For example: D6XGgt0000000000000000000000000000000l7JvQ8
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Bird]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Bird(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Bird {
        val apiPath = "/project/oauth2/bird"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Bird = {
            io.appwrite.models.OAuth2Bird.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Bird::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Bitbucket configuration.
     *
     * @param key 'Key' of Bitbucket OAuth2 app. For example: Knt70000000000ByRc
     * @param secret 'Secret' of Bitbucket OAuth2 app. For example: NMfLZJ00000000000000000000TLQdDx
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Bitbucket]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Bitbucket(
        key: String? = null,
        secret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Bitbucket {
        val apiPath = "/project/oauth2/bitbucket"
        val apiParams = mutableMapOf<String, Any?>(
            "key" to key,
            "secret" to secret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Bitbucket = {
            io.appwrite.models.OAuth2Bitbucket.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Bitbucket::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Bitly configuration.
     *
     * @param clientId 'Client ID' of Bitly OAuth2 app. For example: d95151000000000000000000000000000067af9b
     * @param clientSecret 'Client Secret' of Bitly OAuth2 app. For example: a13e250000000000000000000000000000d73095
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Bitly]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Bitly(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Bitly {
        val apiPath = "/project/oauth2/bitly"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Bitly = {
            io.appwrite.models.OAuth2Bitly.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Bitly::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Box configuration.
     *
     * @param clientId 'Client ID' of Box OAuth2 app. For example: deglcs00000000000000000000x2og6y
     * @param clientSecret 'Client Secret' of Box OAuth2 app. For example: OKM1f100000000000000000000eshEif
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Box]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Box(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Box {
        val apiPath = "/project/oauth2/box"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Box = {
            io.appwrite.models.OAuth2Box.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Box::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Clerk configuration.
     *
     * @param clientId 'Client ID' of Clerk OAuth2 app. For example: 0000000000000000
     * @param clientSecret 'Client Secret' of Clerk OAuth2 app. For example: 00000000000000000000000000000000
     * @param endpoint Frontend API domain of the Clerk instance. For example: clerk.example.com
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Clerk]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Clerk(
        clientId: String? = null,
        clientSecret: String? = null,
        endpoint: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Clerk {
        val apiPath = "/project/oauth2/clerk"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "endpoint" to endpoint,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Clerk = {
            io.appwrite.models.OAuth2Clerk.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Clerk::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Cloudflare configuration.
     *
     * @param clientId 'Client ID' of Cloudflare OAuth2 app. For example: 4b866000000000000000000000c9e4e2
     * @param clientSecret 'Client Secret' of Cloudflare OAuth2 app. For example: cfoc_5Q6YRl0000000000000000000000000000000000003d214f
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Cloudflare]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Cloudflare(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Cloudflare {
        val apiPath = "/project/oauth2/cloudflare"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Cloudflare = {
            io.appwrite.models.OAuth2Cloudflare.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Cloudflare::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Dailymotion configuration.
     *
     * @param apiKey 'API Key' of Dailymotion OAuth2 app. For example: 07a9000000000000067f
     * @param apiSecret 'API Secret' of Dailymotion OAuth2 app. For example: a399a90000000000000000000000000000d90639
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Dailymotion]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Dailymotion(
        apiKey: String? = null,
        apiSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Dailymotion {
        val apiPath = "/project/oauth2/dailymotion"
        val apiParams = mutableMapOf<String, Any?>(
            "apiKey" to apiKey,
            "apiSecret" to apiSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Dailymotion = {
            io.appwrite.models.OAuth2Dailymotion.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Dailymotion::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Discord configuration.
     *
     * @param clientId 'Client ID' of Discord OAuth2 app. For example: 950722000000343754
     * @param clientSecret 'Client Secret' of Discord OAuth2 app. For example: YmPXnM000000000000000000002zFg5D
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @param prompt Array with at most one Discord OAuth2 prompt value. "none" means: skip the authorization screen for users who already authorized the app with the requested scopes. "consent" means: ask users who already authorized the app to approve it again. Pass an empty array to use the Discord default.
     * @return [io.appwrite.models.OAuth2Discord]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Discord(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
        prompt: List<io.appwrite.enums.ProjectOAuth2DiscordPrompt>? = null,
    ): io.appwrite.models.OAuth2Discord {
        val apiPath = "/project/oauth2/discord"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
            "prompt" to prompt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Discord = {
            io.appwrite.models.OAuth2Discord.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Discord::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Disqus configuration.
     *
     * @param publicKey 'Public Key, also known as API Key' of Disqus OAuth2 app. For example: cgegH70000000000000000000000000000000000000000000000000000Hr1nYX
     * @param secretKey 'Secret Key, also known as API Secret' of Disqus OAuth2 app. For example: W7Bykj00000000000000000000000000000000000000000000000000003o43w9
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Disqus]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Disqus(
        publicKey: String? = null,
        secretKey: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Disqus {
        val apiPath = "/project/oauth2/disqus"
        val apiParams = mutableMapOf<String, Any?>(
            "publicKey" to publicKey,
            "secretKey" to secretKey,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Disqus = {
            io.appwrite.models.OAuth2Disqus.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Disqus::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Dropbox configuration.
     *
     * @param appKey 'App Key' of Dropbox OAuth2 app. For example: jl000000000009t
     * @param appSecret 'App Secret' of Dropbox OAuth2 app. For example: g200000000000vw
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Dropbox]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Dropbox(
        appKey: String? = null,
        appSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Dropbox {
        val apiPath = "/project/oauth2/dropbox"
        val apiParams = mutableMapOf<String, Any?>(
            "appKey" to appKey,
            "appSecret" to appSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Dropbox = {
            io.appwrite.models.OAuth2Dropbox.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Dropbox::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Etsy configuration.
     *
     * @param keyString 'Keystring' of Etsy OAuth2 app. For example: nsgzxh0000000000008j85a2
     * @param sharedSecret 'Shared Secret' of Etsy OAuth2 app. For example: tp000000ru
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Etsy]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Etsy(
        keyString: String? = null,
        sharedSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Etsy {
        val apiPath = "/project/oauth2/etsy"
        val apiParams = mutableMapOf<String, Any?>(
            "keyString" to keyString,
            "sharedSecret" to sharedSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Etsy = {
            io.appwrite.models.OAuth2Etsy.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Etsy::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Facebook configuration.
     *
     * @param appId 'App ID' of Facebook OAuth2 app. For example: 260600000007694
     * @param appSecret 'App Secret' of Facebook OAuth2 app. For example: 2d0b2800000000000000000000d38af4
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Facebook]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Facebook(
        appId: String? = null,
        appSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Facebook {
        val apiPath = "/project/oauth2/facebook"
        val apiParams = mutableMapOf<String, Any?>(
            "appId" to appId,
            "appSecret" to appSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Facebook = {
            io.appwrite.models.OAuth2Facebook.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Facebook::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Figma configuration.
     *
     * @param clientId 'Client ID' of Figma OAuth2 app. For example: byay5H0000000000VtiI40
     * @param clientSecret 'Client Secret' of Figma OAuth2 app. For example: yEpOYn0000000000000000004iIsU5
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Figma]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Figma(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Figma {
        val apiPath = "/project/oauth2/figma"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Figma = {
            io.appwrite.models.OAuth2Figma.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Figma::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 FusionAuth configuration.
     *
     * @param clientId 'Client ID' of FusionAuth OAuth2 app. For example: b2222c00-0000-0000-0000-000000862097
     * @param clientSecret 'Client Secret' of FusionAuth OAuth2 app. For example: Jx4s0C0000000000000000000000000000000wGqLsc
     * @param endpoint Domain of FusionAuth instance. For example: example.fusionauth.io
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2FusionAuth]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2FusionAuth(
        clientId: String? = null,
        clientSecret: String? = null,
        endpoint: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2FusionAuth {
        val apiPath = "/project/oauth2/fusionauth"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "endpoint" to endpoint,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2FusionAuth = {
            io.appwrite.models.OAuth2FusionAuth.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2FusionAuth::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 GitHub configuration.
     *
     * @param clientId 'OAuth2 app Client ID, or App ID' of GitHub OAuth2 app. For example: e4d87900000000540733. Example of wrong value: 370006
     * @param clientSecret 'Client Secret' of GitHub OAuth2 app. For example: 5e07c00000000000000000000000000000198bcc
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @param prompt Array of GitHub OAuth2 prompt values. "select_account" means: prompt the user to select an account. Pass an empty array to use the GitHub default.
     * @return [io.appwrite.models.OAuth2Github]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2GitHub(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
        prompt: List<io.appwrite.enums.ProjectOAuth2GitHubPrompt>? = null,
    ): io.appwrite.models.OAuth2Github {
        val apiPath = "/project/oauth2/github"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
            "prompt" to prompt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Github = {
            io.appwrite.models.OAuth2Github.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Github::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Gitlab configuration.
     *
     * @param applicationId 'Application ID' of Gitlab OAuth2 app. For example: d41ffe0000000000000000000000000000000000000000000000000000d5e252
     * @param secret 'Secret' of Gitlab OAuth2 app. For example: gloas-838cfa0000000000000000000000000000000000000000000000000000ecbb38
     * @param endpoint Endpoint URL of self-hosted GitLab instance. For example: https://gitlab.com
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Gitlab]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Gitlab(
        applicationId: String? = null,
        secret: String? = null,
        endpoint: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Gitlab {
        val apiPath = "/project/oauth2/gitlab"
        val apiParams = mutableMapOf<String, Any?>(
            "applicationId" to applicationId,
            "secret" to secret,
            "endpoint" to endpoint,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Gitlab = {
            io.appwrite.models.OAuth2Gitlab.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Gitlab::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Google configuration.
     *
     * @param clientId 'Client ID' of Google OAuth2 app. For example: 120000000095-92ifjb00000000000000000000g7ijfb.apps.googleusercontent.com
     * @param clientSecret 'Client Secret' of Google OAuth2 app. For example: GOCSPX-2k8gsR0000000000000000VNahJj
     * @param prompt Array of Google OAuth2 prompt values. If "none" is included, it must be the only element. "none" means: don't display any authentication or consent screens. Must not be specified with other values. "consent" means: prompt the user for consent. "select_account" means: prompt the user to select an account.
     * @param enabled Browser-based OAuth2 sign-in status. Set to true to enable new session creation through the redirect flow. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid. Has no effect on native sign-in, which is controlled by nativeEnabled only.
     * @param nativeClientIds Additional OAuth2 client IDs accepted as ID token audiences for native sign-in (Android and iOS client IDs). Together with the client ID, which is always accepted, these are the only client IDs whose tokens are trusted. Pass an empty array to clear the list.
     * @param nativeEnabled Native Google sign-in status. This is the only switch for creating sessions from ID tokens obtained on device and is independent of enabled. Needs a client ID or at least one native client ID to match tokens against, but no client secret: this method verifies a signature rather than redeeming an authorization code.
     * @return [io.appwrite.models.OAuth2Google]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Google(
        clientId: String? = null,
        clientSecret: String? = null,
        prompt: List<io.appwrite.enums.ProjectOAuth2GooglePrompt>? = null,
        enabled: Boolean? = null,
        nativeClientIds: List<String>? = null,
        nativeEnabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Google {
        val apiPath = "/project/oauth2/google"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "prompt" to prompt,
            "enabled" to enabled,
            "nativeClientIds" to nativeClientIds,
            "nativeEnabled" to nativeEnabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Google = {
            io.appwrite.models.OAuth2Google.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Google::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Hugging Face configuration.
     *
     * @param clientId 'Client ID' of Hugging Face OAuth2 app. For example: 2ab9cff9-d711-40ad-a91e-b08a49c42d24
     * @param clientSecret 'Client Secret' of Hugging Face OAuth2 app. For example: oauth_app_secret_wcLhRtl000000000000000000000xbNdLt
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2HuggingFace]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2HuggingFace(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2HuggingFace {
        val apiPath = "/project/oauth2/huggingface"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2HuggingFace = {
            io.appwrite.models.OAuth2HuggingFace.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2HuggingFace::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Instagram configuration.
     *
     * @param clientId 'Client ID' of Instagram OAuth2 app. For example: 00000000000000000000000000000000
     * @param clientSecret 'Client Secret' of Instagram OAuth2 app. For example: 00000000000000000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Instagram]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Instagram(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Instagram {
        val apiPath = "/project/oauth2/instagram"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Instagram = {
            io.appwrite.models.OAuth2Instagram.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Instagram::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Kakao configuration.
     *
     * @param clientId 'REST API key' of Kakao OAuth2 app. For example: 839ff5000000000000000000013206de
     * @param clientSecret 'Client Secret' of Kakao OAuth2 app. For example: jLNVOK00000000000000000000yJebea. Generate it under Kakao Login > Security and set its status to enabled
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @param prompt Array of Kakao OAuth2 prompt values. If "none" is included, it must be the only element. "none" means: don't display any authentication or consent screens. "login" means: prompt the user to re-authenticate. "create" means: prompt the user to sign up. "select_account" means: prompt the user to select an account. Pass an empty array to use the Kakao default.
     * @return [io.appwrite.models.OAuth2Kakao]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Kakao(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
        prompt: List<io.appwrite.enums.ProjectOAuth2KakaoPrompt>? = null,
    ): io.appwrite.models.OAuth2Kakao {
        val apiPath = "/project/oauth2/kakao"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
            "prompt" to prompt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Kakao = {
            io.appwrite.models.OAuth2Kakao.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Kakao::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Keycloak configuration.
     *
     * @param clientId 'Client ID' of Keycloak OAuth2 app. For example: appwrite-o0000000st-app
     * @param clientSecret 'Client Secret' of Keycloak OAuth2 app. For example: jdjrJd00000000000000000000HUsaZO
     * @param endpoint Domain of Keycloak instance. For example: keycloak.example.com
     * @param realmName Keycloak realm name. For example: appwrite-realm
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Keycloak]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Keycloak(
        clientId: String? = null,
        clientSecret: String? = null,
        endpoint: String? = null,
        realmName: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Keycloak {
        val apiPath = "/project/oauth2/keycloak"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "endpoint" to endpoint,
            "realmName" to realmName,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Keycloak = {
            io.appwrite.models.OAuth2Keycloak.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Keycloak::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Kick configuration.
     *
     * @param clientId 'Client ID' of Kick OAuth2 app. For example: 01KQ7C00000000000001MFHS32
     * @param clientSecret 'Client Secret' of Kick OAuth2 app. For example: 34ac5600000000000000000000000000000000000000000000000000e830c8b
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Kick]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Kick(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Kick {
        val apiPath = "/project/oauth2/kick"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Kick = {
            io.appwrite.models.OAuth2Kick.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Kick::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 LINE configuration.
     *
     * @param clientId 'Client ID' of LINE OAuth2 app. For example: 1650000000
     * @param clientSecret 'Client Secret' of LINE OAuth2 app. For example: a1b2c3d4e5f600000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Line]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Line(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Line {
        val apiPath = "/project/oauth2/line"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Line = {
            io.appwrite.models.OAuth2Line.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Line::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Linear configuration.
     *
     * @param clientId 'Client ID' of Linear OAuth2 app. For example: 5e1c0000000000000000000000000000
     * @param clientSecret 'Client Secret' of Linear OAuth2 app. For example: 9f8e7d6c5b4a00000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Linear]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Linear(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Linear {
        val apiPath = "/project/oauth2/linear"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Linear = {
            io.appwrite.models.OAuth2Linear.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Linear::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Linkedin configuration.
     *
     * @param clientId 'Client ID' of Linkedin OAuth2 app. For example: 770000000000dv
     * @param primaryClientSecret 'Primary Client Secret or Secondary Client Secret' of Linkedin OAuth2 app. For example: WPL_AP1.2Bf0000000000000./HtlYw==
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Linkedin]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Linkedin(
        clientId: String? = null,
        primaryClientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Linkedin {
        val apiPath = "/project/oauth2/linkedin"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "primaryClientSecret" to primaryClientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Linkedin = {
            io.appwrite.models.OAuth2Linkedin.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Linkedin::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Microsoft configuration.
     *
     * @param applicationId 'Entra ID Application ID, also known as Client ID' of Microsoft OAuth2 app. For example: 00001111-aaaa-2222-bbbb-3333cccc4444
     * @param applicationSecret 'Entra ID Application Secret, also known as Client Secret' of Microsoft OAuth2 app. For example: A1bC2dE3fH4iJ5kL6mN7oP8qR9sT0u
     * @param tenant Microsoft Entra ID tenant identifier. Use 'common', 'organizations', 'consumers' or a specific tenant ID. For example: common
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @param prompt Array of Microsoft OAuth2 prompt values. "none" means: don't display any authentication or consent screens. "login" means: prompt the user to re-authenticate. "consent" means: prompt the user for consent. "select_account" means: prompt the user to select an account. Pass an empty array to use the Microsoft default.
     * @return [io.appwrite.models.OAuth2Microsoft]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Microsoft(
        applicationId: String? = null,
        applicationSecret: String? = null,
        tenant: String? = null,
        enabled: Boolean? = null,
        prompt: List<io.appwrite.enums.ProjectOAuth2MicrosoftPrompt>? = null,
    ): io.appwrite.models.OAuth2Microsoft {
        val apiPath = "/project/oauth2/microsoft"
        val apiParams = mutableMapOf<String, Any?>(
            "applicationId" to applicationId,
            "applicationSecret" to applicationSecret,
            "tenant" to tenant,
            "enabled" to enabled,
            "prompt" to prompt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Microsoft = {
            io.appwrite.models.OAuth2Microsoft.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Microsoft::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Naver configuration.
     *
     * @param clientId 'Client ID' of Naver OAuth2 app. For example: jK8pQ0000000000000Zv
     * @param clientSecret 'Client Secret' of Naver OAuth2 app. For example: 9f42A0000000000c1dEb. Find it under Application > My Applications, on the overview of your app
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Naver]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Naver(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Naver {
        val apiPath = "/project/oauth2/naver"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Naver = {
            io.appwrite.models.OAuth2Naver.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Naver::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Netlify configuration.
     *
     * @param clientId 'Client ID' of Netlify OAuth2 app. For example: 00000000000000000000000000000000
     * @param clientSecret 'Client Secret' of Netlify OAuth2 app. For example: 00000000000000000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Netlify]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Netlify(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Netlify {
        val apiPath = "/project/oauth2/netlify"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Netlify = {
            io.appwrite.models.OAuth2Netlify.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Netlify::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Notion configuration.
     *
     * @param oauthClientId 'OAuth Client ID' of Notion OAuth2 app. For example: 341d8700-0000-0000-0000-000000446ee3
     * @param oauthClientSecret 'OAuth Client Secret' of Notion OAuth2 app. For example: secret_dLUr4b000000000000000000000000000000lFHAa9
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Notion]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Notion(
        oauthClientId: String? = null,
        oauthClientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Notion {
        val apiPath = "/project/oauth2/notion"
        val apiParams = mutableMapOf<String, Any?>(
            "oauthClientId" to oauthClientId,
            "oauthClientSecret" to oauthClientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Notion = {
            io.appwrite.models.OAuth2Notion.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Notion::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Oidc configuration.
     *
     * @param clientId 'Client ID' of Oidc OAuth2 app. For example: qibI2x0000000000000000000000000006L2YFoG
     * @param clientSecret 'Client Secret' of Oidc OAuth2 app. For example: Ah68ed000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000003qpcHV
     * @param wellKnownURL OpenID Connect well-known configuration URL. When provided, authorization, token, and user info endpoints can be discovered automatically. For example: https://myoauth.com/.well-known/openid-configuration
     * @param authorizationURL OpenID Connect authorization endpoint URL. Required when wellKnownURL is not provided. For example: https://myoauth.com/oauth2/authorize
     * @param tokenURL OpenID Connect token endpoint URL. Required when wellKnownURL is not provided. For example: https://myoauth.com/oauth2/token
     * @param userInfoURL OpenID Connect user info endpoint URL. Required when wellKnownURL is not provided. For example: https://myoauth.com/oauth2/userinfo
     * @param prompt Array of OpenID Connect prompt values controlling the authentication and consent screens. If "none" is included, it must be the only element. "none" means: don't display any authentication or consent screens. "login" means: prompt the user to re-authenticate. "consent" means: prompt the user for consent. "select_account" means: prompt the user to select an account.
     * @param maxAge Maximum authentication age in seconds. When set, the user must have authenticated within this many seconds, otherwise they are prompted to re-authenticate.
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Oidc]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Oidc(
        clientId: String? = null,
        clientSecret: String? = null,
        wellKnownURL: String? = null,
        authorizationURL: String? = null,
        tokenURL: String? = null,
        userInfoURL: String? = null,
        prompt: List<io.appwrite.enums.ProjectOAuth2OidcPrompt>? = null,
        maxAge: Long? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Oidc {
        val apiPath = "/project/oauth2/oidc"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "wellKnownURL" to wellKnownURL,
            "authorizationURL" to authorizationURL,
            "tokenURL" to tokenURL,
            "userInfoURL" to userInfoURL,
            "prompt" to prompt,
            "maxAge" to maxAge,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Oidc = {
            io.appwrite.models.OAuth2Oidc.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Oidc::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Okta configuration.
     *
     * @param clientId 'Client ID' of Okta OAuth2 app. For example: 0oa00000000000000698
     * @param clientSecret 'Client Secret' of Okta OAuth2 app. For example: Kiq0000000000000000000000000000000000000-00000000000H2L5-3SJ-vRV
     * @param domain Okta company domain. Required when enabling the provider. For example: trial-6400025.okta.com. Example of wrong value: trial-6400025-admin.okta.com, or https://trial-6400025.okta.com/
     * @param authorizationServerId Custom Authorization Servers. Optional, can be left empty or unconfigured. For example: aus000000000000000h7z
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @param prompt Array of Okta OAuth2 prompt values. If "none" is included, it must be the only element. "none" means: don't display any authentication or consent screens. "login" means: prompt the user to re-authenticate. "consent" means: prompt the user for consent. Pass an empty array to use the Okta default.
     * @return [io.appwrite.models.OAuth2Okta]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Okta(
        clientId: String? = null,
        clientSecret: String? = null,
        domain: String? = null,
        authorizationServerId: String? = null,
        enabled: Boolean? = null,
        prompt: List<io.appwrite.enums.ProjectOAuth2OktaPrompt>? = null,
    ): io.appwrite.models.OAuth2Okta {
        val apiPath = "/project/oauth2/okta"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "domain" to domain,
            "authorizationServerId" to authorizationServerId,
            "enabled" to enabled,
            "prompt" to prompt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Okta = {
            io.appwrite.models.OAuth2Okta.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Okta::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Patreon configuration.
     *
     * @param clientId 'Client ID' of Patreon OAuth2 app. For example: 00000000000000000000000000000000
     * @param clientSecret 'Client Secret' of Patreon OAuth2 app. For example: 00000000000000000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Patreon]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Patreon(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Patreon {
        val apiPath = "/project/oauth2/patreon"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Patreon = {
            io.appwrite.models.OAuth2Patreon.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Patreon::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Paypal configuration.
     *
     * @param clientId 'Client ID' of Paypal OAuth2 app. For example: AdhIEG7-000000000000-0000000000000000000000000000000-0000000000000000000000-2pyB
     * @param secretKey 'Secret Key 1 or Secret Key 2' of Paypal OAuth2 app. For example: EH8KCXtew--000000000000000000000000000000000000000_C-1_5UP_000000000000000CB7KDp
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Paypal]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Paypal(
        clientId: String? = null,
        secretKey: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Paypal {
        val apiPath = "/project/oauth2/paypal"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "secretKey" to secretKey,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Paypal = {
            io.appwrite.models.OAuth2Paypal.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Paypal::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 PaypalSandbox configuration.
     *
     * @param clientId 'Client ID' of PaypalSandbox OAuth2 app. For example: AdhIEG7-000000000000-0000000000000000000000000000000-0000000000000000000000-2pyB
     * @param secretKey 'Secret Key 1 or Secret Key 2' of PaypalSandbox OAuth2 app. For example: EH8KCXtew--000000000000000000000000000000000000000_C-1_5UP_000000000000000CB7KDp
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Paypal]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2PaypalSandbox(
        clientId: String? = null,
        secretKey: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Paypal {
        val apiPath = "/project/oauth2/paypalSandbox"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "secretKey" to secretKey,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Paypal = {
            io.appwrite.models.OAuth2Paypal.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Paypal::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Podio configuration.
     *
     * @param clientId 'Client ID' of Podio OAuth2 app. For example: appwrite-o0000000st-app
     * @param clientSecret 'Client Secret' of Podio OAuth2 app. For example: Rn247T0000000000000000000000000000000000000000000000000000W2zWTN
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Podio]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Podio(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Podio {
        val apiPath = "/project/oauth2/podio"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Podio = {
            io.appwrite.models.OAuth2Podio.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Podio::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Railway configuration.
     *
     * @param clientId 'Client ID' of Railway OAuth2 app. For example: 00000000000000000000000000000000
     * @param clientSecret 'Client Secret' of Railway OAuth2 app. For example: 00000000000000000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Railway]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Railway(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Railway {
        val apiPath = "/project/oauth2/railway"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Railway = {
            io.appwrite.models.OAuth2Railway.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Railway::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Reddit configuration.
     *
     * @param clientId 'Client ID' of Reddit OAuth2 app. For example: aBcD0000000000000000aB
     * @param clientSecret 'Client Secret' of Reddit OAuth2 app. For example: xYz00000000000000000000000000a
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Reddit]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Reddit(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Reddit {
        val apiPath = "/project/oauth2/reddit"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Reddit = {
            io.appwrite.models.OAuth2Reddit.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Reddit::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Resend configuration.
     *
     * @param clientId 'Client ID' of Resend OAuth2 app. For example: f47ac10b-58cc-4372-a567-0e02b2c3d479
     * @param clientSecret 'Client Secret' of Resend OAuth2 app. For example: 9c1e4b00000000000000000000000000000000000000000000000000a72d5f4
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Resend]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Resend(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Resend {
        val apiPath = "/project/oauth2/resend"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Resend = {
            io.appwrite.models.OAuth2Resend.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Resend::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Roblox configuration.
     *
     * @param clientId 'Client ID' of Roblox OAuth2 app. For example: 1234567890123456789
     * @param clientSecret 'Client Secret' of Roblox OAuth2 app. For example: RBX-0000000000000000000000000000000000000000000000000000000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Roblox]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Roblox(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Roblox {
        val apiPath = "/project/oauth2/roblox"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Roblox = {
            io.appwrite.models.OAuth2Roblox.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Roblox::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Salesforce configuration.
     *
     * @param customerKey 'Consumer Key' of Salesforce OAuth2 app. For example: 3MVG9I0000000000000000000000000000000000000000000000000000000000000000000000000C5Aejq
     * @param customerSecret 'Consumer Secret' of Salesforce OAuth2 app. For example: 3w000000000000e2
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @param prompt Array of Salesforce OAuth2 prompt values. "login" means: prompt the user to re-authenticate. "consent" means: prompt the user for consent. Pass an empty array to use the Salesforce default.
     * @return [io.appwrite.models.OAuth2Salesforce]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Salesforce(
        customerKey: String? = null,
        customerSecret: String? = null,
        enabled: Boolean? = null,
        prompt: List<io.appwrite.enums.ProjectOAuth2SalesforcePrompt>? = null,
    ): io.appwrite.models.OAuth2Salesforce {
        val apiPath = "/project/oauth2/salesforce"
        val apiParams = mutableMapOf<String, Any?>(
            "customerKey" to customerKey,
            "customerSecret" to customerSecret,
            "enabled" to enabled,
            "prompt" to prompt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Salesforce = {
            io.appwrite.models.OAuth2Salesforce.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Salesforce::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Slack configuration.
     *
     * @param clientId 'Client ID' of Slack OAuth2 app. For example: 23000000089.15000000000023
     * @param clientSecret 'Client Secret' of Slack OAuth2 app. For example: 81656000000000000000000000f3d2fd
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Slack]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Slack(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Slack {
        val apiPath = "/project/oauth2/slack"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Slack = {
            io.appwrite.models.OAuth2Slack.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Slack::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Spotify configuration.
     *
     * @param clientId 'Client ID' of Spotify OAuth2 app. For example: 6ec271000000000000000000009beace
     * @param clientSecret 'Client Secret' of Spotify OAuth2 app. For example: db068a000000000000000000008b5b9f
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Spotify]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Spotify(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Spotify {
        val apiPath = "/project/oauth2/spotify"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Spotify = {
            io.appwrite.models.OAuth2Spotify.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Spotify::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Strava configuration.
     *
     * @param clientId 'Client ID' of Strava OAuth2 app. For example: 00000000000000000000000000000000
     * @param clientSecret 'Client Secret' of Strava OAuth2 app. For example: 00000000000000000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Strava]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Strava(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Strava {
        val apiPath = "/project/oauth2/strava"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Strava = {
            io.appwrite.models.OAuth2Strava.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Strava::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Stripe configuration.
     *
     * @param clientId 'Client ID' of Stripe OAuth2 app. For example: ca_UKibXX0000000000000000000006byvR
     * @param apiSecretKey 'API Secret Key' of Stripe OAuth2 app. For example: sk_51SfOd000000000000000000000000000000000000000000000000000000000000000000000000000000000000000QGWYfp
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Stripe]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Stripe(
        clientId: String? = null,
        apiSecretKey: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Stripe {
        val apiPath = "/project/oauth2/stripe"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "apiSecretKey" to apiSecretKey,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Stripe = {
            io.appwrite.models.OAuth2Stripe.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Stripe::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Supabase configuration.
     *
     * @param clientId 'Client ID' of Supabase OAuth2 app. For example: 00000000-0000-0000-0000-000000000000
     * @param clientSecret 'Client Secret' of Supabase OAuth2 app. For example: 00000000000000000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Supabase]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Supabase(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Supabase {
        val apiPath = "/project/oauth2/supabase"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Supabase = {
            io.appwrite.models.OAuth2Supabase.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Supabase::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 TikTok configuration.
     *
     * @param clientId 'Client key' of TikTok OAuth2 app. For example: awz000000000tyw0
     * @param clientSecret 'Client secret' of TikTok OAuth2 app. For example: 6wXewM00000000000000000000yXnite
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2TikTok]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2TikTok(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2TikTok {
        val apiPath = "/project/oauth2/tiktok"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2TikTok = {
            io.appwrite.models.OAuth2TikTok.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2TikTok::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Tradeshift configuration.
     *
     * @param oauth2ClientId 'OAuth2 Client ID' of Tradeshift OAuth2 app. For example: appwrite-tes00000.0000000000est-app
     * @param oauth2ClientSecret 'OAuth2 Client Secret' of Tradeshift OAuth2 app. For example: 7cb52700-0000-0000-0000-000000ca5b83
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Tradeshift]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Tradeshift(
        oauth2ClientId: String? = null,
        oauth2ClientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Tradeshift {
        val apiPath = "/project/oauth2/tradeshift"
        val apiParams = mutableMapOf<String, Any?>(
            "oauth2ClientId" to oauth2ClientId,
            "oauth2ClientSecret" to oauth2ClientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Tradeshift = {
            io.appwrite.models.OAuth2Tradeshift.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Tradeshift::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Tradeshift Sandbox configuration.
     *
     * @param oauth2ClientId 'OAuth2 Client ID' of Tradeshift Sandbox OAuth2 app. For example: appwrite-tes00000.0000000000est-app
     * @param oauth2ClientSecret 'OAuth2 Client Secret' of Tradeshift Sandbox OAuth2 app. For example: 7cb52700-0000-0000-0000-000000ca5b83
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Tradeshift]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2TradeshiftSandbox(
        oauth2ClientId: String? = null,
        oauth2ClientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Tradeshift {
        val apiPath = "/project/oauth2/tradeshiftBox"
        val apiParams = mutableMapOf<String, Any?>(
            "oauth2ClientId" to oauth2ClientId,
            "oauth2ClientSecret" to oauth2ClientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Tradeshift = {
            io.appwrite.models.OAuth2Tradeshift.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Tradeshift::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Twitch configuration.
     *
     * @param clientId 'Client ID' of Twitch OAuth2 app. For example: vvi0in000000000000000000ikmt9p
     * @param clientSecret 'Client Secret' of Twitch OAuth2 app. For example: pmapue000000000000000000zylw3v
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Twitch]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Twitch(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Twitch {
        val apiPath = "/project/oauth2/twitch"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Twitch = {
            io.appwrite.models.OAuth2Twitch.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Twitch::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Vercel configuration.
     *
     * @param clientId 'Client ID' of Vercel OAuth2 app. For example: cl_0000000000000000000000000000000
     * @param clientSecret 'Client Secret' of Vercel OAuth2 app. For example: vc_0000000000000000000000000000000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Vercel]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Vercel(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Vercel {
        val apiPath = "/project/oauth2/vercel"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Vercel = {
            io.appwrite.models.OAuth2Vercel.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Vercel::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Vipps MobilePay configuration.
     *
     * @param clientId 'Client ID' of Vipps MobilePay OAuth2 app. For example: 9a3a4b3e-0000-0000-0000-0f1a6d1c3b2e
     * @param clientSecret 'Client Secret' of Vipps MobilePay OAuth2 app. For example: Ay1jb000000000000000000000000000000Vx3k
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Vipps]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Vipps(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Vipps {
        val apiPath = "/project/oauth2/vipps"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Vipps = {
            io.appwrite.models.OAuth2Vipps.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Vipps::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Vipps MobilePay Sandbox configuration.
     *
     * @param clientId 'Client ID' of Vipps MobilePay Sandbox OAuth2 app. For example: 9a3a4b3e-0000-0000-0000-0f1a6d1c3b2e
     * @param clientSecret 'Client Secret' of Vipps MobilePay Sandbox OAuth2 app. For example: Ay1jb000000000000000000000000000000Vx3k
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Vipps]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2VippsSandbox(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Vipps {
        val apiPath = "/project/oauth2/vippsSandbox"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Vipps = {
            io.appwrite.models.OAuth2Vipps.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Vipps::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 VK configuration.
     *
     * @param clientId 'Client ID' of VK OAuth2 app. For example: 00000000000000000000000000000000
     * @param clientSecret 'Client Secret' of VK OAuth2 app. For example: 00000000000000000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2VK]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2VK(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2VK {
        val apiPath = "/project/oauth2/vk"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2VK = {
            io.appwrite.models.OAuth2VK.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2VK::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Webflow configuration.
     *
     * @param clientId 'Client ID' of Webflow OAuth2 app. For example: 8bb20000000000000000000000000000000000000000000000000000000040dd
     * @param clientSecret 'Client Secret' of Webflow OAuth2 app. For example: 59bf00000000000000000000000000000000000000000000000000000000fe59
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Webflow]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Webflow(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Webflow {
        val apiPath = "/project/oauth2/webflow"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Webflow = {
            io.appwrite.models.OAuth2Webflow.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Webflow::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 WordPress configuration.
     *
     * @param clientId 'Client ID' of WordPress OAuth2 app. For example: 130005
     * @param clientSecret 'Client Secret' of WordPress OAuth2 app. For example: PlBfJS0000000000000000000000000000000000000000000000000000EdUZJk
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2WordPress]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2WordPress(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2WordPress {
        val apiPath = "/project/oauth2/wordpress"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2WordPress = {
            io.appwrite.models.OAuth2WordPress.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2WordPress::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 WorkOS configuration.
     *
     * @param clientId 'Client ID' of WorkOS OAuth2 app. For example: client_01H0000000000000000000000
     * @param clientSecret 'Client Secret' of WorkOS OAuth2 app. For example: wos0000000000000000000000000000000000000000000000000000000000000
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2WorkOS]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2WorkOS(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2WorkOS {
        val apiPath = "/project/oauth2/workos"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2WorkOS = {
            io.appwrite.models.OAuth2WorkOS.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2WorkOS::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 X configuration.
     *
     * @param customerKey 'Customer Key' of X OAuth2 app. For example: slzZV0000000000000NFLaWT
     * @param secretKey 'Secret Key' of X OAuth2 app. For example: tkEPkp00000000000000000000000000000000000000FTxbI9
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2X]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2X(
        customerKey: String? = null,
        secretKey: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2X {
        val apiPath = "/project/oauth2/x"
        val apiParams = mutableMapOf<String, Any?>(
            "customerKey" to customerKey,
            "secretKey" to secretKey,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2X = {
            io.appwrite.models.OAuth2X.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2X::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Yahoo configuration.
     *
     * @param clientId 'Client ID, also known as Customer Key' of Yahoo OAuth2 app. For example: dj0yJm000000000000000000000000000000000000000000000000000000000000000000000000000000000000Z4PWRm
     * @param clientSecret 'Client Secret, also known as Customer Secret' of Yahoo OAuth2 app. For example: cf978f0000000000000000000000000000c5e2e9
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Yahoo]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Yahoo(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Yahoo {
        val apiPath = "/project/oauth2/yahoo"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Yahoo = {
            io.appwrite.models.OAuth2Yahoo.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Yahoo::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Yandex configuration.
     *
     * @param clientId 'Client ID' of Yandex OAuth2 app. For example: 6a8a6a0000000000000000000091483c
     * @param clientSecret 'Client Secret' of Yandex OAuth2 app. For example: bbf98500000000000000000000c75a63
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Yandex]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Yandex(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Yandex {
        val apiPath = "/project/oauth2/yandex"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Yandex = {
            io.appwrite.models.OAuth2Yandex.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Yandex::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Zoho configuration.
     *
     * @param clientId 'Client ID' of Zoho OAuth2 app. For example: 1000.83C178000000000000000000RPNX0B
     * @param clientSecret 'Client Secret' of Zoho OAuth2 app. For example: fb5cac000000000000000000000000000000a68f6e
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @param prompt Array of Zoho OAuth2 prompt values. "consent" means: prompt the user for consent. Pass an empty array to use the Zoho default.
     * @return [io.appwrite.models.OAuth2Zoho]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Zoho(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
        prompt: List<io.appwrite.enums.ProjectOAuth2ZohoPrompt>? = null,
    ): io.appwrite.models.OAuth2Zoho {
        val apiPath = "/project/oauth2/zoho"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
            "prompt" to prompt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Zoho = {
            io.appwrite.models.OAuth2Zoho.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Zoho::class.java,
            converter,
        )
    }

    /**
     * Update the project OAuth2 Zoom configuration.
     *
     * @param clientId 'Client ID' of Zoom OAuth2 app. For example: QMAC00000000000000w0AQ
     * @param clientSecret 'Client Secret' of Zoom OAuth2 app. For example: GAWsG4000000000000000000007U01ON
     * @param enabled OAuth2 sign-in method status. Set to true to enable new session creation. Setting to true will trigger end-to-end credentials validation, and will throw if the credentials are invalid.
     * @return [io.appwrite.models.OAuth2Zoom]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateOAuth2Zoom(
        clientId: String? = null,
        clientSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.OAuth2Zoom {
        val apiPath = "/project/oauth2/zoom"
        val apiParams = mutableMapOf<String, Any?>(
            "clientId" to clientId,
            "clientSecret" to clientSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.OAuth2Zoom = {
            io.appwrite.models.OAuth2Zoom.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.OAuth2Zoom::class.java,
            converter,
        )
    }

    /**
     * Get a single OAuth2 provider configuration. Credential fields (client secret, p8 file, key/team IDs) are write-only and always returned empty.
     *
     * @param providerId OAuth2 provider key. For example: github, google, apple.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun getOAuth2Provider(
        providerId: io.appwrite.enums.ProjectOAuthProviderId,
    ): Any {
        val apiPath = ("/project/oauth2/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId.value))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> Any = {
            val responseMap = it as? Map<String, Any>
                ?: throw Exception("Unable to match response to any expected response model")
            when {
                responseMap["\$id"]?.toString() == "github" -> io.appwrite.models.OAuth2Github.from(map = responseMap)
                responseMap["\$id"]?.toString() == "discord" -> io.appwrite.models.OAuth2Discord.from(map = responseMap)
                responseMap["\$id"]?.toString() == "figma" -> io.appwrite.models.OAuth2Figma.from(map = responseMap)
                responseMap["\$id"]?.toString() == "dropbox" -> io.appwrite.models.OAuth2Dropbox.from(map = responseMap)
                responseMap["\$id"]?.toString() == "dailymotion" -> io.appwrite.models.OAuth2Dailymotion.from(map = responseMap)
                responseMap["\$id"]?.toString() == "bitbucket" -> io.appwrite.models.OAuth2Bitbucket.from(map = responseMap)
                responseMap["\$id"]?.toString() == "bitly" -> io.appwrite.models.OAuth2Bitly.from(map = responseMap)
                responseMap["\$id"]?.toString() == "box" -> io.appwrite.models.OAuth2Box.from(map = responseMap)
                responseMap["\$id"]?.toString() == "autodesk" -> io.appwrite.models.OAuth2Autodesk.from(map = responseMap)
                responseMap["\$id"]?.toString() == "google" -> io.appwrite.models.OAuth2Google.from(map = responseMap)
                responseMap["\$id"]?.toString() == "zoom" -> io.appwrite.models.OAuth2Zoom.from(map = responseMap)
                responseMap["\$id"]?.toString() == "zoho" -> io.appwrite.models.OAuth2Zoho.from(map = responseMap)
                responseMap["\$id"]?.toString() == "yandex" -> io.appwrite.models.OAuth2Yandex.from(map = responseMap)
                responseMap["\$id"]?.toString() == "x" -> io.appwrite.models.OAuth2X.from(map = responseMap)
                responseMap["\$id"]?.toString() == "wordpress" -> io.appwrite.models.OAuth2WordPress.from(map = responseMap)
                responseMap["\$id"]?.toString() == "webflow" -> io.appwrite.models.OAuth2Webflow.from(map = responseMap)
                responseMap["\$id"]?.toString() == "twitch" -> io.appwrite.models.OAuth2Twitch.from(map = responseMap)
                responseMap["\$id"]?.toString() == "stripe" -> io.appwrite.models.OAuth2Stripe.from(map = responseMap)
                responseMap["\$id"]?.toString() == "spotify" -> io.appwrite.models.OAuth2Spotify.from(map = responseMap)
                responseMap["\$id"]?.toString() == "slack" -> io.appwrite.models.OAuth2Slack.from(map = responseMap)
                responseMap["\$id"]?.toString() == "podio" -> io.appwrite.models.OAuth2Podio.from(map = responseMap)
                responseMap["\$id"]?.toString() == "notion" -> io.appwrite.models.OAuth2Notion.from(map = responseMap)
                responseMap["\$id"]?.toString() == "salesforce" -> io.appwrite.models.OAuth2Salesforce.from(map = responseMap)
                responseMap["\$id"]?.toString() == "yahoo" -> io.appwrite.models.OAuth2Yahoo.from(map = responseMap)
                responseMap["\$id"]?.toString() == "huggingface" -> io.appwrite.models.OAuth2HuggingFace.from(map = responseMap)
                responseMap["\$id"]?.toString() == "instagram" -> io.appwrite.models.OAuth2Instagram.from(map = responseMap)
                responseMap["\$id"]?.toString() == "patreon" -> io.appwrite.models.OAuth2Patreon.from(map = responseMap)
                responseMap["\$id"]?.toString() == "strava" -> io.appwrite.models.OAuth2Strava.from(map = responseMap)
                responseMap["\$id"]?.toString() == "vk" -> io.appwrite.models.OAuth2VK.from(map = responseMap)
                responseMap["\$id"]?.toString() == "netlify" -> io.appwrite.models.OAuth2Netlify.from(map = responseMap)
                responseMap["\$id"]?.toString() == "clerk" -> io.appwrite.models.OAuth2Clerk.from(map = responseMap)
                responseMap["\$id"]?.toString() == "supabase" -> io.appwrite.models.OAuth2Supabase.from(map = responseMap)
                responseMap["\$id"]?.toString() == "railway" -> io.appwrite.models.OAuth2Railway.from(map = responseMap)
                responseMap["\$id"]?.toString() == "reddit" -> io.appwrite.models.OAuth2Reddit.from(map = responseMap)
                responseMap["\$id"]?.toString() == "vercel" -> io.appwrite.models.OAuth2Vercel.from(map = responseMap)
                responseMap["\$id"]?.toString() == "atlassian" -> io.appwrite.models.OAuth2Atlassian.from(map = responseMap)
                responseMap["\$id"]?.toString() == "line" -> io.appwrite.models.OAuth2Line.from(map = responseMap)
                responseMap["\$id"]?.toString() == "linear" -> io.appwrite.models.OAuth2Linear.from(map = responseMap)
                responseMap["\$id"]?.toString() == "roblox" -> io.appwrite.models.OAuth2Roblox.from(map = responseMap)
                responseMap["\$id"]?.toString() == "workos" -> io.appwrite.models.OAuth2WorkOS.from(map = responseMap)
                responseMap["\$id"]?.toString() == "resend" -> io.appwrite.models.OAuth2Resend.from(map = responseMap)
                responseMap["\$id"]?.toString() == "bird" -> io.appwrite.models.OAuth2Bird.from(map = responseMap)
                responseMap["\$id"]?.toString() == "cloudflare" -> io.appwrite.models.OAuth2Cloudflare.from(map = responseMap)
                responseMap["\$id"]?.toString() == "linkedin" -> io.appwrite.models.OAuth2Linkedin.from(map = responseMap)
                responseMap["\$id"]?.toString() == "disqus" -> io.appwrite.models.OAuth2Disqus.from(map = responseMap)
                responseMap["\$id"]?.toString() == "amazon" -> io.appwrite.models.OAuth2Amazon.from(map = responseMap)
                responseMap["\$id"]?.toString() == "etsy" -> io.appwrite.models.OAuth2Etsy.from(map = responseMap)
                responseMap["\$id"]?.toString() == "facebook" -> io.appwrite.models.OAuth2Facebook.from(map = responseMap)
                responseMap["\$id"]?.toString() == "tradeshift" -> io.appwrite.models.OAuth2Tradeshift.from(map = responseMap)
                responseMap["\$id"]?.toString() == "tradeshiftBox" -> io.appwrite.models.OAuth2Tradeshift.from(map = responseMap)
                responseMap["\$id"]?.toString() == "paypal" -> io.appwrite.models.OAuth2Paypal.from(map = responseMap)
                responseMap["\$id"]?.toString() == "paypalSandbox" -> io.appwrite.models.OAuth2Paypal.from(map = responseMap)
                responseMap["\$id"]?.toString() == "gitlab" -> io.appwrite.models.OAuth2Gitlab.from(map = responseMap)
                responseMap["\$id"]?.toString() == "authentik" -> io.appwrite.models.OAuth2Authentik.from(map = responseMap)
                responseMap["\$id"]?.toString() == "auth0" -> io.appwrite.models.OAuth2Auth0.from(map = responseMap)
                responseMap["\$id"]?.toString() == "fusionauth" -> io.appwrite.models.OAuth2FusionAuth.from(map = responseMap)
                responseMap["\$id"]?.toString() == "keycloak" -> io.appwrite.models.OAuth2Keycloak.from(map = responseMap)
                responseMap["\$id"]?.toString() == "oidc" -> io.appwrite.models.OAuth2Oidc.from(map = responseMap)
                responseMap["\$id"]?.toString() == "apple" -> io.appwrite.models.OAuth2Apple.from(map = responseMap)
                responseMap["\$id"]?.toString() == "okta" -> io.appwrite.models.OAuth2Okta.from(map = responseMap)
                responseMap["\$id"]?.toString() == "kick" -> io.appwrite.models.OAuth2Kick.from(map = responseMap)
                responseMap["\$id"]?.toString() == "microsoft" -> io.appwrite.models.OAuth2Microsoft.from(map = responseMap)
                responseMap["\$id"]?.toString() == "tiktok" -> io.appwrite.models.OAuth2TikTok.from(map = responseMap)
                responseMap["\$id"]?.toString() == "kakao" -> io.appwrite.models.OAuth2Kakao.from(map = responseMap)
                responseMap["\$id"]?.toString() == "naver" -> io.appwrite.models.OAuth2Naver.from(map = responseMap)
                responseMap["\$id"]?.toString() == "vipps" -> io.appwrite.models.OAuth2Vipps.from(map = responseMap)
                responseMap["\$id"]?.toString() == "vippsSandbox" -> io.appwrite.models.OAuth2Vipps.from(map = responseMap)
                else -> throw Exception("Unable to match response to any expected response model")
            }
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
            converter,
        )
    }

    /**
     * Delete all passwords in the project, forcing every user to reset their password. Any password set before this request stops working for email and password sign-in immediately: signing in returns a `user_password_reset_required` error until the user sets a new password through password recovery, or until a new password is set for them with the Users API. Existing sessions are not affected; call the delete sessions endpoint to sign users out as well. Users without a password and API keys are not affected by this action.
     *
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deletePasswords(): Any {
        val apiPath = "/project/passwords"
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
     * List the platforms and their configurations for the current project. A platform ID missing from this list may still be in use by another project.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: type, name, hostname, bundleIdentifier, applicationId, packageIdentifierName, packageName
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.PlatformList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listPlatforms(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.PlatformList {
        val apiPath = "/project/platforms"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PlatformList = {
            io.appwrite.models.PlatformList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PlatformList::class.java,
            converter,
        )
    }

    /**
     * Create a new Android platform for your project. Use this endpoint to register a new Android platform where your users will run your application which will interact with the Appwrite API.
     *
     * @param platformId Platform ID. Custom IDs must be unique across projects on the same Appwrite instance. To generate an ID, use `ID.unique()` in an SDK or pass `unique()` in a REST request. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Platform name. Max length: 128 chars.
     * @param applicationId Android application ID. Max length: 256 chars.
     * @param fingerprints SHA-256 fingerprints of the certificates your app is signed with, such as "14:6D:E9:...:2B:6A". Passkeys created in the app are accepted when its signature matches one. Find them under App signing in Play Console, or with `./gradlew signingReport`.
     * @return [io.appwrite.models.PlatformAndroid]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createAndroidPlatform(
        platformId: String,
        name: String,
        applicationId: String,
        fingerprints: List<String>? = null,
    ): io.appwrite.models.PlatformAndroid {
        val apiPath = "/project/platforms/android"
        val apiParams = mutableMapOf<String, Any?>(
            "platformId" to platformId,
            "name" to name,
            "applicationId" to applicationId,
            "fingerprints" to fingerprints,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PlatformAndroid = {
            io.appwrite.models.PlatformAndroid.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PlatformAndroid::class.java,
            converter,
        )
    }

    /**
     * Update an Android platform by its unique ID. Use this endpoint to update the platform's name, application ID or signing certificate fingerprints.
     *
     * @param platformId Platform ID.
     * @param name Platform name. Max length: 128 chars.
     * @param applicationId Android application ID. Max length: 256 chars.
     * @param fingerprints SHA-256 fingerprints of the certificates your app is signed with, such as "14:6D:E9:...:2B:6A". Passkeys created in the app are accepted when its signature matches one. Find them under App signing in Play Console, or with `./gradlew signingReport`. Omit to keep the current list, or pass an empty array to clear it.
     * @return [io.appwrite.models.PlatformAndroid]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateAndroidPlatform(
        platformId: String,
        name: String,
        applicationId: String,
        fingerprints: List<String>? = null,
    ): io.appwrite.models.PlatformAndroid {
        if (platformId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"platformId\"")
        }
        val apiPath = ("/project/platforms/android/{platformId}"
            .replace("{platformId}", Client.encodePath(platformId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "applicationId" to applicationId,
            "fingerprints" to fingerprints,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PlatformAndroid = {
            io.appwrite.models.PlatformAndroid.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PlatformAndroid::class.java,
            converter,
        )
    }

    /**
     * Create a new Apple platform for your project. Use this endpoint to register a new Apple platform where your users will run your application which will interact with the Appwrite API.
     *
     * @param platformId Platform ID. Custom IDs must be unique across projects on the same Appwrite instance. To generate an ID, use `ID.unique()` in an SDK or pass `unique()` in a REST request. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Platform name. Max length: 128 chars.
     * @param bundleIdentifier Apple bundle identifier. Max length: 256 chars.
     * @return [io.appwrite.models.PlatformApple]
     */
    @Throws(AppwriteException::class)
    suspend fun createApplePlatform(
        platformId: String,
        name: String,
        bundleIdentifier: String,
    ): io.appwrite.models.PlatformApple {
        val apiPath = "/project/platforms/apple"
        val apiParams = mutableMapOf<String, Any?>(
            "platformId" to platformId,
            "name" to name,
            "bundleIdentifier" to bundleIdentifier,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PlatformApple = {
            io.appwrite.models.PlatformApple.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PlatformApple::class.java,
            converter,
        )
    }

    /**
     * Update an Apple platform by its unique ID. Use this endpoint to update the platform's name or bundle identifier.
     *
     * @param platformId Platform ID.
     * @param name Platform name. Max length: 128 chars.
     * @param bundleIdentifier Apple bundle identifier. Max length: 256 chars.
     * @return [io.appwrite.models.PlatformApple]
     */
    @Throws(AppwriteException::class)
    suspend fun updateApplePlatform(
        platformId: String,
        name: String,
        bundleIdentifier: String,
    ): io.appwrite.models.PlatformApple {
        if (platformId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"platformId\"")
        }
        val apiPath = ("/project/platforms/apple/{platformId}"
            .replace("{platformId}", Client.encodePath(platformId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "bundleIdentifier" to bundleIdentifier,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PlatformApple = {
            io.appwrite.models.PlatformApple.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PlatformApple::class.java,
            converter,
        )
    }

    /**
     * Create a new Linux platform for your project. Use this endpoint to register a new Linux platform where your users will run your application which will interact with the Appwrite API.
     *
     * @param platformId Platform ID. Custom IDs must be unique across projects on the same Appwrite instance. To generate an ID, use `ID.unique()` in an SDK or pass `unique()` in a REST request. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Platform name. Max length: 128 chars.
     * @param packageName Linux package name. Max length: 256 chars.
     * @return [io.appwrite.models.PlatformLinux]
     */
    @Throws(AppwriteException::class)
    suspend fun createLinuxPlatform(
        platformId: String,
        name: String,
        packageName: String,
    ): io.appwrite.models.PlatformLinux {
        val apiPath = "/project/platforms/linux"
        val apiParams = mutableMapOf<String, Any?>(
            "platformId" to platformId,
            "name" to name,
            "packageName" to packageName,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PlatformLinux = {
            io.appwrite.models.PlatformLinux.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PlatformLinux::class.java,
            converter,
        )
    }

    /**
     * Update a Linux platform by its unique ID. Use this endpoint to update the platform's name or package name.
     *
     * @param platformId Platform ID.
     * @param name Platform name. Max length: 128 chars.
     * @param packageName Linux package name. Max length: 256 chars.
     * @return [io.appwrite.models.PlatformLinux]
     */
    @Throws(AppwriteException::class)
    suspend fun updateLinuxPlatform(
        platformId: String,
        name: String,
        packageName: String,
    ): io.appwrite.models.PlatformLinux {
        if (platformId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"platformId\"")
        }
        val apiPath = ("/project/platforms/linux/{platformId}"
            .replace("{platformId}", Client.encodePath(platformId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "packageName" to packageName,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PlatformLinux = {
            io.appwrite.models.PlatformLinux.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PlatformLinux::class.java,
            converter,
        )
    }

    /**
     * Create a new web platform for your project. Use this endpoint to register a new platform where your users will run your application which will interact with the Appwrite API.
     *
     * @param platformId Platform ID. Custom IDs must be unique across projects on the same Appwrite instance. To generate an ID, use `ID.unique()` in an SDK or pass `unique()` in a REST request. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Platform name. Max length: 128 chars.
     * @param hostname Platform web hostname. Max length: 256 chars.
     * @return [io.appwrite.models.PlatformWeb]
     */
    @Throws(AppwriteException::class)
    suspend fun createWebPlatform(
        platformId: String,
        name: String,
        hostname: String,
    ): io.appwrite.models.PlatformWeb {
        val apiPath = "/project/platforms/web"
        val apiParams = mutableMapOf<String, Any?>(
            "platformId" to platformId,
            "name" to name,
            "hostname" to hostname,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PlatformWeb = {
            io.appwrite.models.PlatformWeb.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PlatformWeb::class.java,
            converter,
        )
    }

    /**
     * Update a web platform by its unique ID. Use this endpoint to update the platform's name or hostname.
     *
     * @param platformId Platform ID.
     * @param name Platform name. Max length: 128 chars.
     * @param hostname Platform web hostname. Max length: 256 chars.
     * @return [io.appwrite.models.PlatformWeb]
     */
    @Throws(AppwriteException::class)
    suspend fun updateWebPlatform(
        platformId: String,
        name: String,
        hostname: String,
    ): io.appwrite.models.PlatformWeb {
        if (platformId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"platformId\"")
        }
        val apiPath = ("/project/platforms/web/{platformId}"
            .replace("{platformId}", Client.encodePath(platformId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "hostname" to hostname,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PlatformWeb = {
            io.appwrite.models.PlatformWeb.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PlatformWeb::class.java,
            converter,
        )
    }

    /**
     * Create a new Windows platform for your project. Use this endpoint to register a new Windows platform where your users will run your application which will interact with the Appwrite API.
     *
     * @param platformId Platform ID. Custom IDs must be unique across projects on the same Appwrite instance. To generate an ID, use `ID.unique()` in an SDK or pass `unique()` in a REST request. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Platform name. Max length: 128 chars.
     * @param packageIdentifierName Windows package identifier name. Max length: 256 chars.
     * @return [io.appwrite.models.PlatformWindows]
     */
    @Throws(AppwriteException::class)
    suspend fun createWindowsPlatform(
        platformId: String,
        name: String,
        packageIdentifierName: String,
    ): io.appwrite.models.PlatformWindows {
        val apiPath = "/project/platforms/windows"
        val apiParams = mutableMapOf<String, Any?>(
            "platformId" to platformId,
            "name" to name,
            "packageIdentifierName" to packageIdentifierName,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PlatformWindows = {
            io.appwrite.models.PlatformWindows.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PlatformWindows::class.java,
            converter,
        )
    }

    /**
     * Update a Windows platform by its unique ID. Use this endpoint to update the platform's name or package identifier name.
     *
     * @param platformId Platform ID.
     * @param name Platform name. Max length: 128 chars.
     * @param packageIdentifierName Windows package identifier name. Max length: 256 chars.
     * @return [io.appwrite.models.PlatformWindows]
     */
    @Throws(AppwriteException::class)
    suspend fun updateWindowsPlatform(
        platformId: String,
        name: String,
        packageIdentifierName: String,
    ): io.appwrite.models.PlatformWindows {
        if (platformId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"platformId\"")
        }
        val apiPath = ("/project/platforms/windows/{platformId}"
            .replace("{platformId}", Client.encodePath(platformId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "packageIdentifierName" to packageIdentifierName,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PlatformWindows = {
            io.appwrite.models.PlatformWindows.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PlatformWindows::class.java,
            converter,
        )
    }

    /**
     * Get a platform by its unique ID. This endpoint returns the platform's details, including its name, type, and key configurations.
     *
     * @param platformId Platform ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun getPlatform(
        platformId: String,
    ): Any {
        if (platformId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"platformId\"")
        }
        val apiPath = ("/project/platforms/{platformId}"
            .replace("{platformId}", Client.encodePath(platformId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> Any = {
            val responseMap = it as? Map<String, Any>
                ?: throw Exception("Unable to match response to any expected response model")
            when {
                responseMap["type"]?.toString() == "web" -> io.appwrite.models.PlatformWeb.from(map = responseMap)
                responseMap["type"]?.toString() == "apple" -> io.appwrite.models.PlatformApple.from(map = responseMap)
                responseMap["type"]?.toString() == "android" -> io.appwrite.models.PlatformAndroid.from(map = responseMap)
                responseMap["type"]?.toString() == "windows" -> io.appwrite.models.PlatformWindows.from(map = responseMap)
                responseMap["type"]?.toString() == "linux" -> io.appwrite.models.PlatformLinux.from(map = responseMap)
                else -> throw Exception("Unable to match response to any expected response model")
            }
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
            converter,
        )
    }

    /**
     * Delete a platform by its unique ID. This endpoint removes the platform and all its configurations from the project.
     *
     * @param platformId Platform ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deletePlatform(
        platformId: String,
    ): Any {
        if (platformId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"platformId\"")
        }
        val apiPath = ("/project/platforms/{platformId}"
            .replace("{platformId}", Client.encodePath(platformId))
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
     * Get a list of all project policies and their current configuration.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: $id
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.PolicyList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listPolicies(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.PolicyList {
        val apiPath = "/project/policies"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PolicyList = {
            io.appwrite.models.PolicyList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PolicyList::class.java,
            converter,
        )
    }

    /**
     * Update whether account devices are enabled for the project. When enabled, a browser can create an account device that holds multiple sessions and switch between them. When disabled, account devices can no longer be created, so each browser is limited to a single active session.
     *
     * @param enabled Set to true to allow account devices, or false to disable them for this project.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateAccountDevicesPolicy(
        enabled: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/account-devices"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update whether account devices are enabled for the project. When enabled, a browser can create an account device that holds multiple sessions and switch between them. When disabled, account devices can no longer be created, so each browser is limited to a single active session.
     *
     * @param enabled Set to true to allow account devices, or false to disable them for this project.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateAccountDevicesPolicy(
        enabled: Boolean,
    ): io.appwrite.models.Project<Map<String, Any>> = updateAccountDevicesPolicy(
        enabled,
        nestedType = classOf(),
    )

    /**
     * Configures if aliased emails such as subaddresses and emails with suffixes are denied during new users sign-ups and email updates.
     *
     * @param enabled Set whether or not to block aliased emails during signup and email updates.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateDenyAliasedEmailPolicy(
        enabled: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/deny-aliased-email"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Configures if aliased emails such as subaddresses and emails with suffixes are denied during new users sign-ups and email updates.
     *
     * @param enabled Set whether or not to block aliased emails during signup and email updates.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateDenyAliasedEmailPolicy(
        enabled: Boolean,
    ): io.appwrite.models.Project<Map<String, Any>> = updateDenyAliasedEmailPolicy(
        enabled,
        nestedType = classOf(),
    )

    /**
     * Configures if only corporate email addresses (non-free and non-disposable domains) are allowed during new user sign-ups and email updates.
     *
     * @param enabled Set whether or not to restrict sign-ups and email updates to corporate email addresses only.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateDenyCorporateEmailPolicy(
        enabled: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/deny-corporate-email"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Configures if only corporate email addresses (non-free and non-disposable domains) are allowed during new user sign-ups and email updates.
     *
     * @param enabled Set whether or not to restrict sign-ups and email updates to corporate email addresses only.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateDenyCorporateEmailPolicy(
        enabled: Boolean,
    ): io.appwrite.models.Project<Map<String, Any>> = updateDenyCorporateEmailPolicy(
        enabled,
        nestedType = classOf(),
    )

    /**
     * Configures if disposable emails from known temporary domains are denied during new users sign-ups and email updates.
     *
     * @param enabled Set whether or not to block disposable email addresses during signup and email updates.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateDenyDisposableEmailPolicy(
        enabled: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/deny-disposable-email"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Configures if disposable emails from known temporary domains are denied during new users sign-ups and email updates.
     *
     * @param enabled Set whether or not to block disposable email addresses during signup and email updates.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateDenyDisposableEmailPolicy(
        enabled: Boolean,
    ): io.appwrite.models.Project<Map<String, Any>> = updateDenyDisposableEmailPolicy(
        enabled,
        nestedType = classOf(),
    )

    /**
     * Configures if emails from free providers such as Gmail or Yahoo are denied during new users sign-ups and email updates.
     *
     * @param enabled Set whether or not to block free email addresses during signup and email updates.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateDenyFreeEmailPolicy(
        enabled: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/deny-free-email"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Configures if emails from free providers such as Gmail or Yahoo are denied during new users sign-ups and email updates.
     *
     * @param enabled Set whether or not to block free email addresses during signup and email updates.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateDenyFreeEmailPolicy(
        enabled: Boolean,
    ): io.appwrite.models.Project<Map<String, Any>> = updateDenyFreeEmailPolicy(
        enabled,
        nestedType = classOf(),
    )

    /**
     * Configures if guests, connections without a signed-in user, may subscribe to realtime channels. When enabled, a guest can still connect and sign in over the connection, but cannot subscribe until it does.
     *
     * @param enabled Set whether or not to stop guests from subscribing to realtime channels.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateDenyRealtimeGuestsPolicy(
        enabled: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/deny-realtime-guests"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Configures if guests, connections without a signed-in user, may subscribe to realtime channels. When enabled, a guest can still connect and sign in over the connection, but cannot subscribe until it does.
     *
     * @param enabled Set whether or not to stop guests from subscribing to realtime channels.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateDenyRealtimeGuestsPolicy(
        enabled: Boolean,
    ): io.appwrite.models.Project<Map<String, Any>> = updateDenyRealtimeGuestsPolicy(
        enabled,
        nestedType = classOf(),
    )

    /**
     * Updating this policy allows you to control if team members can see other members information. When enabled, all team members can see ID, name, email, phone number, and MFA status of other members..
     *
     * @param userId Set to true if you want make user ID visible to all team members, or false to hide it.
     * @param userEmail Set to true if you want make user email visible to all team members, or false to hide it.
     * @param userPhone Set to true if you want make user phone number visible to all team members, or false to hide it.
     * @param userName Set to true if you want make user name visible to all team members, or false to hide it.
     * @param userMFA Set to true if you want make user MFA status visible to all team members, or false to hide it.
     * @param userAccessedAt Set to true if you want make user last access time visible to all team members, or false to hide it.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> updateMembershipPrivacyPolicy(
        userId: Boolean? = null,
        userEmail: Boolean? = null,
        userPhone: Boolean? = null,
        userName: Boolean? = null,
        userMFA: Boolean? = null,
        userAccessedAt: Boolean? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/membership-privacy"
        val apiParams = mutableMapOf<String, Any?>(
            "userId" to userId,
            "userEmail" to userEmail,
            "userPhone" to userPhone,
            "userName" to userName,
            "userMFA" to userMFA,
            "userAccessedAt" to userAccessedAt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Updating this policy allows you to control if team members can see other members information. When enabled, all team members can see ID, name, email, phone number, and MFA status of other members..
     *
     * @param userId Set to true if you want make user ID visible to all team members, or false to hide it.
     * @param userEmail Set to true if you want make user email visible to all team members, or false to hide it.
     * @param userPhone Set to true if you want make user phone number visible to all team members, or false to hide it.
     * @param userName Set to true if you want make user name visible to all team members, or false to hide it.
     * @param userMFA Set to true if you want make user MFA status visible to all team members, or false to hide it.
     * @param userAccessedAt Set to true if you want make user last access time visible to all team members, or false to hide it.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateMembershipPrivacyPolicy(
        userId: Boolean? = null,
        userEmail: Boolean? = null,
        userPhone: Boolean? = null,
        userName: Boolean? = null,
        userMFA: Boolean? = null,
        userAccessedAt: Boolean? = null,
    ): io.appwrite.models.Project<Map<String, Any>> = updateMembershipPrivacyPolicy(
        userId,
        userEmail,
        userPhone,
        userName,
        userMFA,
        userAccessedAt,
        nestedType = classOf(),
    )

    /**
     * Updating this policy allows you to control which factors users can use to complete an MFA challenge. Disabled factors cannot be used to create a challenge and are reported as unavailable when listing factors. The custom factor is disabled by default; enable it to deliver challenge codes through your own channel. Recovery codes always remain available as a fallback.
     *
     * @param totp Set to true to allow TOTP to complete an MFA challenge, or false to disable it.
     * @param email Set to true to allow email to complete an MFA challenge, or false to disable it.
     * @param phone Set to true to allow phone (SMS) to complete an MFA challenge, or false to disable it.
     * @param custom Set to true to allow the custom factor to complete an MFA challenge, or false to disable it.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> updateMFAFactorsPolicy(
        totp: Boolean? = null,
        email: Boolean? = null,
        phone: Boolean? = null,
        custom: Boolean? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/mfa-factors"
        val apiParams = mutableMapOf<String, Any?>(
            "totp" to totp,
            "email" to email,
            "phone" to phone,
            "custom" to custom,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Updating this policy allows you to control which factors users can use to complete an MFA challenge. Disabled factors cannot be used to create a challenge and are reported as unavailable when listing factors. The custom factor is disabled by default; enable it to deliver challenge codes through your own channel. Recovery codes always remain available as a fallback.
     *
     * @param totp Set to true to allow TOTP to complete an MFA challenge, or false to disable it.
     * @param email Set to true to allow email to complete an MFA challenge, or false to disable it.
     * @param phone Set to true to allow phone (SMS) to complete an MFA challenge, or false to disable it.
     * @param custom Set to true to allow the custom factor to complete an MFA challenge, or false to disable it.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateMFAFactorsPolicy(
        totp: Boolean? = null,
        email: Boolean? = null,
        phone: Boolean? = null,
        custom: Boolean? = null,
    ): io.appwrite.models.Project<Map<String, Any>> = updateMFAFactorsPolicy(
        totp,
        email,
        phone,
        custom,
        nestedType = classOf(),
    )

    /**
     * Set the relying party ID passkeys are bound to: the domain of your application. Passkeys work on the project's web platforms on that domain or its subdomains, and on the domain itself for Apple apps. A localhost web platform enables passkeys for local development without a relying party ID. The relying party ID cannot change while users have passkeys, and any change invalidates ceremonies in progress.
     *
     * @param rpId Relying party ID: the domain of your application, such as `example.com`. Use `localhost` for local development, or an empty string to unset it.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updatePasskeyPolicy(
        rpId: String,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/passkey"
        val apiParams = mutableMapOf<String, Any?>(
            "rpId" to rpId,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Set the relying party ID passkeys are bound to: the domain of your application. Passkeys work on the project's web platforms on that domain or its subdomains, and on the domain itself for Apple apps. A localhost web platform enables passkeys for local development without a relying party ID. The relying party ID cannot change while users have passkeys, and any change invalidates ceremonies in progress.
     *
     * @param rpId Relying party ID: the domain of your application, such as `example.com`. Use `localhost` for local development, or an empty string to unset it.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updatePasskeyPolicy(
        rpId: String,
    ): io.appwrite.models.Project<Map<String, Any>> = updatePasskeyPolicy(
        rpId,
        nestedType = classOf(),
    )

    /**
     * Updating this policy allows you to control if new passwords are checked against most common passwords dictionary. When enabled, and user changes their password, password must not be contained in the dictionary.
     *
     * Custom denyList entries use case-sensitive equality and apply only while this policy is enabled. Omit denyList or pass null to preserve it, pass an array to replace it, or pass [] to clear it. Entries are stored without trimming or deduplication. Existing passwords remain valid for sign-in and password confirmation. The combined serialized project authentication configuration must fit within 16,384 characters, even when each list meets its entry limits.
     *
     * @param enabled Toggle password dictionary policy. Set to true if you want password change to block passwords in the dictionary, or false to allow them. When changing this policy, existing passwords remain valid.
     * @param denyList Custom blocked values using case-sensitive equality. Up to 100 entries of 1 to 256 characters. Omit or pass null to preserve, an array to replace, or [] to clear. Combined authentication settings must fit within 16,384 characters.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> updatePasswordDictionaryPolicy(
        enabled: Boolean,
        denyList: List<String>? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/password-dictionary"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
            "denyList" to denyList,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Updating this policy allows you to control if new passwords are checked against most common passwords dictionary. When enabled, and user changes their password, password must not be contained in the dictionary.
     *
     * Custom denyList entries use case-sensitive equality and apply only while this policy is enabled. Omit denyList or pass null to preserve it, pass an array to replace it, or pass [] to clear it. Entries are stored without trimming or deduplication. Existing passwords remain valid for sign-in and password confirmation. The combined serialized project authentication configuration must fit within 16,384 characters, even when each list meets its entry limits.
     *
     * @param enabled Toggle password dictionary policy. Set to true if you want password change to block passwords in the dictionary, or false to allow them. When changing this policy, existing passwords remain valid.
     * @param denyList Custom blocked values using case-sensitive equality. Up to 100 entries of 1 to 256 characters. Omit or pass null to preserve, an array to replace, or [] to clear. Combined authentication settings must fit within 16,384 characters.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updatePasswordDictionaryPolicy(
        enabled: Boolean,
        denyList: List<String>? = null,
    ): io.appwrite.models.Project<Map<String, Any>> = updatePasswordDictionaryPolicy(
        enabled,
        denyList,
        nestedType = classOf(),
    )

    /**
     * Updates one of password strength policies. Based on total length configured, previous password hashes are stored, and users cannot choose a new password that is already stored in the passwird history list, when updating an user password, or setting new one through password recovery.
     *
     * Keep in mind, while password history policy is disabled, the history is not being stored. Enabling the policy will not have any history on existing users, and it will only start to collect and enforce the policy on password changes since the policy is enabled.
     *
     * @param total Set the password history length per user. Value can be between 1 and 20, or null to disable the limit.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updatePasswordHistoryPolicy(
        total: Long? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/password-history"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Updates one of password strength policies. Based on total length configured, previous password hashes are stored, and users cannot choose a new password that is already stored in the passwird history list, when updating an user password, or setting new one through password recovery.
     *
     * Keep in mind, while password history policy is disabled, the history is not being stored. Enabling the policy will not have any history on existing users, and it will only start to collect and enforce the policy on password changes since the policy is enabled.
     *
     * @param total Set the password history length per user. Value can be between 1 and 20, or null to disable the limit.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updatePasswordHistoryPolicy(
        total: Long? = null,
    ): io.appwrite.models.Project<Map<String, Any>> = updatePasswordHistoryPolicy(
        total,
        nestedType = classOf(),
    )

    /**
     * Updating this policy allows you to control if password strength is checked against personal data. When enabled, and user sets or changes their password, the password must not contain user ID, name, email or phone number.
     *
     * Custom denyList entries use case-insensitive substring matching and apply only while this policy is enabled. Omit denyList or pass null to preserve it, pass an array to replace it, or pass [] to clear it. Entries are stored without trimming or deduplication. Existing passwords remain valid for sign-in and password confirmation. The combined serialized project authentication configuration must fit within 16,384 characters, even when each list meets its entry limits.
     * Password recovery also checks the recovered user profile, closing the previous gap in profile-based personal-data validation.
     *
     * @param enabled Toggle password personal data policy. Set to true if you want to block passwords including user's personal data, or false to allow it. When changing this policy, existing passwords remain valid.
     * @param denyList Custom blocked values using case-insensitive substring matching. Up to 100 entries of 1 to 256 characters. Omit or pass null to preserve, an array to replace, or [] to clear. Combined authentication settings must fit within 16,384 characters.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> updatePasswordPersonalDataPolicy(
        enabled: Boolean,
        denyList: List<String>? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/password-personal-data"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
            "denyList" to denyList,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Updating this policy allows you to control if password strength is checked against personal data. When enabled, and user sets or changes their password, the password must not contain user ID, name, email or phone number.
     *
     * Custom denyList entries use case-insensitive substring matching and apply only while this policy is enabled. Omit denyList or pass null to preserve it, pass an array to replace it, or pass [] to clear it. Entries are stored without trimming or deduplication. Existing passwords remain valid for sign-in and password confirmation. The combined serialized project authentication configuration must fit within 16,384 characters, even when each list meets its entry limits.
     * Password recovery also checks the recovered user profile, closing the previous gap in profile-based personal-data validation.
     *
     * @param enabled Toggle password personal data policy. Set to true if you want to block passwords including user's personal data, or false to allow it. When changing this policy, existing passwords remain valid.
     * @param denyList Custom blocked values using case-insensitive substring matching. Up to 100 entries of 1 to 256 characters. Omit or pass null to preserve, an array to replace, or [] to clear. Combined authentication settings must fit within 16,384 characters.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updatePasswordPersonalDataPolicy(
        enabled: Boolean,
        denyList: List<String>? = null,
    ): io.appwrite.models.Project<Map<String, Any>> = updatePasswordPersonalDataPolicy(
        enabled,
        denyList,
        nestedType = classOf(),
    )

    /**
     * Updating this policy allows you to control if passwords are checked against the Have I Been Pwned breach database. When enabled, every password a user signs up, signs in or resets with is checked and the result is recorded on the user as `passwordPwned`. On its own the policy only records. Enable `users` to reject a breached password when a user signs up or sets a new password, and `sessions` to refuse a sign-in with a breached password until it is reset. Only the first five characters of the password hash are ever shared with the service. Options left out keep their current value.
     *
     * @param enabled Toggle password pwned policy. Set to true to check passwords against known data breaches and record the result on the user, or false to never check. Default is true. On its own this only records; use `users` and `sessions` to block. When changing this policy, existing passwords remain valid.
     * @param sessions Whether a sign-in with a breached password is refused until the password is reset. Default is false, which allows the sign-in and only records the result.
     * @param users Whether a breached password is rejected when a user signs up or sets a new password. Default is false, which allows the password and only records the result.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> updatePasswordPwnedPolicy(
        enabled: Boolean? = null,
        sessions: Boolean? = null,
        users: Boolean? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/password-pwned"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
            "sessions" to sessions,
            "users" to users,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Updating this policy allows you to control if passwords are checked against the Have I Been Pwned breach database. When enabled, every password a user signs up, signs in or resets with is checked and the result is recorded on the user as `passwordPwned`. On its own the policy only records. Enable `users` to reject a breached password when a user signs up or sets a new password, and `sessions` to refuse a sign-in with a breached password until it is reset. Only the first five characters of the password hash are ever shared with the service. Options left out keep their current value.
     *
     * @param enabled Toggle password pwned policy. Set to true to check passwords against known data breaches and record the result on the user, or false to never check. Default is true. On its own this only records; use `users` and `sessions` to block. When changing this policy, existing passwords remain valid.
     * @param sessions Whether a sign-in with a breached password is refused until the password is reset. Default is false, which allows the sign-in and only records the result.
     * @param users Whether a breached password is rejected when a user signs up or sets a new password. Default is false, which allows the password and only records the result.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updatePasswordPwnedPolicy(
        enabled: Boolean? = null,
        sessions: Boolean? = null,
        users: Boolean? = null,
    ): io.appwrite.models.Project<Map<String, Any>> = updatePasswordPwnedPolicy(
        enabled,
        sessions,
        users,
        nestedType = classOf(),
    )

    /**
     * Require a password reset when an email/password sign-in uses a password older than the configured maximum age. Options left out keep their current value.
     *
     * @param enabled Enable password rotation. Disabled by default.
     * @param maxAge Maximum password age in seconds. Minimum allowed value is 86400 seconds (1 day), and maximum is 10 years, which is 315360000 seconds. Defaults to 1 year, which is 31536000 seconds.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> updatePasswordRotationPolicy(
        enabled: Boolean? = null,
        maxAge: Long? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/password-rotation"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
            "maxAge" to maxAge,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Require a password reset when an email/password sign-in uses a password older than the configured maximum age. Options left out keep their current value.
     *
     * @param enabled Enable password rotation. Disabled by default.
     * @param maxAge Maximum password age in seconds. Minimum allowed value is 86400 seconds (1 day), and maximum is 10 years, which is 315360000 seconds. Defaults to 1 year, which is 31536000 seconds.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updatePasswordRotationPolicy(
        enabled: Boolean? = null,
        maxAge: Long? = null,
    ): io.appwrite.models.Project<Map<String, Any>> = updatePasswordRotationPolicy(
        enabled,
        maxAge,
        nestedType = classOf(),
    )

    /**
     * Update the password strength requirements for users in the project.
     *
     * @param min Minimum password length. Value must be between 8 and 256. Default is 8.
     * @param uppercase Whether passwords must include at least one uppercase letter.
     * @param lowercase Whether passwords must include at least one lowercase letter.
     * @param number Whether passwords must include at least one number.
     * @param symbols Whether passwords must include at least one symbol.
     * @return [io.appwrite.models.PolicyPasswordStrength]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updatePasswordStrengthPolicy(
        min: Long? = null,
        uppercase: Boolean? = null,
        lowercase: Boolean? = null,
        number: Boolean? = null,
        symbols: Boolean? = null,
    ): io.appwrite.models.PolicyPasswordStrength {
        val apiPath = "/project/policies/password-strength"
        val apiParams = mutableMapOf<String, Any?>(
            "min" to min,
            "uppercase" to uppercase,
            "lowercase" to lowercase,
            "number" to number,
            "symbols" to symbols,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PolicyPasswordStrength = {
            io.appwrite.models.PolicyPasswordStrength.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PolicyPasswordStrength::class.java,
            converter,
        )
    }

    /**
     * Updating this policy allows you to control if email alert is sent upon session creation. When enabled, and user signs into their account, they will be sent an email notification. There is an exception, the first session after a new sign up does not trigger an alert, even if the policy is enabled.
     *
     * @param enabled Toggle session alert policy. Set to true if you want users to receive email notifications when a sessions are created for their users, or false to not send email alerts.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateSessionAlertPolicy(
        enabled: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/session-alert"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Updating this policy allows you to control if email alert is sent upon session creation. When enabled, and user signs into their account, they will be sent an email notification. There is an exception, the first session after a new sign up does not trigger an alert, even if the policy is enabled.
     *
     * @param enabled Toggle session alert policy. Set to true if you want users to receive email notifications when a sessions are created for their users, or false to not send email alerts.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateSessionAlertPolicy(
        enabled: Boolean,
    ): io.appwrite.models.Project<Map<String, Any>> = updateSessionAlertPolicy(
        enabled,
        nestedType = classOf(),
    )

    /**
     * Update maximum duration how long sessions created within a project should stay active for.
     *
     * @param duration Maximum session length in seconds. Minium allowed value is 60 seconds, and maximum is 1 year, which is 31536000 seconds.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateSessionDurationPolicy(
        duration: Long,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/session-duration"
        val apiParams = mutableMapOf<String, Any?>(
            "duration" to duration,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update maximum duration how long sessions created within a project should stay active for.
     *
     * @param duration Maximum session length in seconds. Minium allowed value is 60 seconds, and maximum is 1 year, which is 31536000 seconds.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateSessionDurationPolicy(
        duration: Long,
    ): io.appwrite.models.Project<Map<String, Any>> = updateSessionDurationPolicy(
        duration,
        nestedType = classOf(),
    )

    /**
     * Updating this policy allows you to control if existing sessions should be invalidated when a password of a user is changed. When enabled, and user changes their password, they will be logged out of all their devices.
     *
     * @param enabled Toggle session invalidation policy. Set to true if you want password change to invalidate all sessions of an user, or false to keep sessions active.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateSessionInvalidationPolicy(
        enabled: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/session-invalidation"
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Updating this policy allows you to control if existing sessions should be invalidated when a password of a user is changed. When enabled, and user changes their password, they will be logged out of all their devices.
     *
     * @param enabled Toggle session invalidation policy. Set to true if you want password change to invalidate all sessions of an user, or false to keep sessions active.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateSessionInvalidationPolicy(
        enabled: Boolean,
    ): io.appwrite.models.Project<Map<String, Any>> = updateSessionInvalidationPolicy(
        enabled,
        nestedType = classOf(),
    )

    /**
     * Update the maximum number of sessions allowed per user. When the limit is hit, the oldest session will be deleted to make room for new one.
     *
     * @param total Set the maximum number of sessions allowed per user. Value can be between 1 and 100.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateSessionLimitPolicy(
        total: Long,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/session-limit"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update the maximum number of sessions allowed per user. When the limit is hit, the oldest session will be deleted to make room for new one.
     *
     * @param total Set the maximum number of sessions allowed per user. Value can be between 1 and 100.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateSessionLimitPolicy(
        total: Long,
    ): io.appwrite.models.Project<Map<String, Any>> = updateSessionLimitPolicy(
        total,
        nestedType = classOf(),
    )

    /**
     * Update the maximum number of users in the project. When the limit is hit or amount of existing users already exceeded the limit, all users remain active, but new user sign up will be prohibited.
     *
     * @param total Set the maximum number of users allowed in the project. Value can be between 0 and 10000. Use 0 or null to disable the limit.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateUserLimitPolicy(
        total: Long? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/policies/user-limit"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update the maximum number of users in the project. When the limit is hit or amount of existing users already exceeded the limit, all users remain active, but new user sign up will be prohibited.
     *
     * @param total Set the maximum number of users allowed in the project. Value can be between 0 and 10000. Use 0 or null to disable the limit.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateUserLimitPolicy(
        total: Long? = null,
    ): io.appwrite.models.Project<Map<String, Any>> = updateUserLimitPolicy(
        total,
        nestedType = classOf(),
    )

    /**
     * Get a policy by its unique ID. This endpoint returns the current configuration for the requested project policy.
     *
     * @param policyId Policy ID. Can be one of: password-dictionary, password-history, password-strength, password-personal-data, password-pwned, password-rotation, session-alert, session-duration, session-invalidation, session-limit, user-limit, membership-privacy, mfa-factors, deny-aliased-email, deny-disposable-email, deny-free-email, deny-corporate-email, deny-realtime-guests, passkey, account-devices, ai-data.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun getPolicy(
        policyId: io.appwrite.enums.ProjectPolicyId,
    ): Any {
        val apiPath = ("/project/policies/{policyId}"
            .replace("{policyId}", Client.encodePath(policyId.value))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> Any = {
            val responseMap = it as? Map<String, Any>
                ?: throw Exception("Unable to match response to any expected response model")
            when {
                responseMap["\$id"]?.toString() == "password-dictionary" -> io.appwrite.models.PolicyPasswordDictionary.from(map = responseMap)
                responseMap["\$id"]?.toString() == "password-history" -> io.appwrite.models.PolicyPasswordHistory.from(map = responseMap)
                responseMap["\$id"]?.toString() == "password-strength" -> io.appwrite.models.PolicyPasswordStrength.from(map = responseMap)
                responseMap["\$id"]?.toString() == "password-personal-data" -> io.appwrite.models.PolicyPasswordPersonalData.from(map = responseMap)
                responseMap["\$id"]?.toString() == "password-pwned" -> io.appwrite.models.PolicyPasswordPwned.from(map = responseMap)
                responseMap["\$id"]?.toString() == "password-rotation" -> io.appwrite.models.PolicyPasswordRotation.from(map = responseMap)
                responseMap["\$id"]?.toString() == "session-alert" -> io.appwrite.models.PolicySessionAlert.from(map = responseMap)
                responseMap["\$id"]?.toString() == "session-duration" -> io.appwrite.models.PolicySessionDuration.from(map = responseMap)
                responseMap["\$id"]?.toString() == "session-invalidation" -> io.appwrite.models.PolicySessionInvalidation.from(map = responseMap)
                responseMap["\$id"]?.toString() == "session-limit" -> io.appwrite.models.PolicySessionLimit.from(map = responseMap)
                responseMap["\$id"]?.toString() == "user-limit" -> io.appwrite.models.PolicyUserLimit.from(map = responseMap)
                responseMap["\$id"]?.toString() == "membership-privacy" -> io.appwrite.models.PolicyMembershipPrivacy.from(map = responseMap)
                responseMap["\$id"]?.toString() == "mfa-factors" -> io.appwrite.models.PolicyMfaFactors.from(map = responseMap)
                responseMap["\$id"]?.toString() == "deny-aliased-email" -> io.appwrite.models.PolicyDenyAliasedEmail.from(map = responseMap)
                responseMap["\$id"]?.toString() == "deny-disposable-email" -> io.appwrite.models.PolicyDenyDisposableEmail.from(map = responseMap)
                responseMap["\$id"]?.toString() == "deny-free-email" -> io.appwrite.models.PolicyDenyFreeEmail.from(map = responseMap)
                responseMap["\$id"]?.toString() == "deny-corporate-email" -> io.appwrite.models.PolicyDenyCorporateEmail.from(map = responseMap)
                responseMap["\$id"]?.toString() == "deny-realtime-guests" -> io.appwrite.models.PolicyDenyRealtimeGuests.from(map = responseMap)
                responseMap["\$id"]?.toString() == "passkey" -> io.appwrite.models.PolicyPasskey.from(map = responseMap)
                responseMap["\$id"]?.toString() == "account-devices" -> io.appwrite.models.PolicyAccountDevices.from(map = responseMap)
                responseMap["\$id"]?.toString() == "ai-data" -> io.appwrite.models.PolicyAiData.from(map = responseMap)
                else -> throw Exception("Unable to match response to any expected response model")
            }
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
            converter,
        )
    }

    /**
     * Get the project preferences. Preferences are a key-value object stored on the project for anyone working on it.
     *
     * @return [io.appwrite.models.Preferences<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> getPrefs(
        nestedType: Class<T>,
    ): io.appwrite.models.Preferences<T> {
        val apiPath = "/project/prefs"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Preferences<T> = {
            io.appwrite.models.Preferences.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Get the project preferences. Preferences are a key-value object stored on the project for anyone working on it.
     *
     * @return [io.appwrite.models.Preferences<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun getPrefs(): io.appwrite.models.Preferences<Map<String, Any>> = getPrefs(
        nestedType = classOf(),
    )

    /**
     * Update the project preferences. The object you pass is stored as is and replaces any previous value. The maximum allowed prefs size is 64kB and throws an error if exceeded.
     *
     * @param prefs Prefs key-value JSON object.
     * @return [io.appwrite.models.Preferences<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updatePrefs(
        prefs: Map<String, Any?>,
        nestedType: Class<T>,
    ): io.appwrite.models.Preferences<T> {
        val apiPath = "/project/prefs"
        val apiParams = mutableMapOf<String, Any?>(
            "prefs" to prefs,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Preferences<T> = {
            io.appwrite.models.Preferences.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PUT",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update the project preferences. The object you pass is stored as is and replaces any previous value. The maximum allowed prefs size is 64kB and throws an error if exceeded.
     *
     * @param prefs Prefs key-value JSON object.
     * @return [io.appwrite.models.Preferences<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updatePrefs(
        prefs: Map<String, Any?>,
    ): io.appwrite.models.Preferences<Map<String, Any>> = updatePrefs(
        prefs,
        nestedType = classOf(),
    )

    /**
     * Update properties of a specific protocol. Use this endpoint to enable or disable a protocol in your project.
     *
     * @param protocolId Protocol name. Can be one of: rest, graphql, websocket
     * @param enabled Protocol status.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateProtocol(
        protocolId: io.appwrite.enums.ProjectProtocolId,
        enabled: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = ("/project/protocols/{protocolId}"
            .replace("{protocolId}", Client.encodePath(protocolId.value))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update properties of a specific protocol. Use this endpoint to enable or disable a protocol in your project.
     *
     * @param protocolId Protocol name. Can be one of: rest, graphql, websocket
     * @param enabled Protocol status.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateProtocol(
        protocolId: io.appwrite.enums.ProjectProtocolId,
        enabled: Boolean,
    ): io.appwrite.models.Project<Map<String, Any>> = updateProtocol(
        protocolId,
        enabled,
        nestedType = classOf(),
    )

    /**
     * Update properties of a specific service. Use this endpoint to enable or disable a service in your project.
     *
     * @param serviceId Service name. Can be one of: account, avatars, databases, tablesdb, locale, health, project, storage, teams, users, vcs, sites, functions, proxy, graphql, migrations, messaging, advisor, oauth2
     * @param enabled Service status.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun <T> updateService(
        serviceId: io.appwrite.enums.ProjectServiceId,
        enabled: Boolean,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = ("/project/services/{serviceId}"
            .replace("{serviceId}", Client.encodePath(serviceId.value))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update properties of a specific service. Use this endpoint to enable or disable a service in your project.
     *
     * @param serviceId Service name. Can be one of: account, avatars, databases, tablesdb, locale, health, project, storage, teams, users, vcs, sites, functions, proxy, graphql, migrations, messaging, advisor, oauth2
     * @param enabled Service status.
     * @return [io.appwrite.models.Project<T>]
     */
    @Throws(AppwriteException::class)
    suspend fun updateService(
        serviceId: io.appwrite.enums.ProjectServiceId,
        enabled: Boolean,
    ): io.appwrite.models.Project<Map<String, Any>> = updateService(
        serviceId,
        enabled,
        nestedType = classOf(),
    )

    /**
     * Delete all sessions in the project. Any session created before this request will be invalidated immediately: users will be signed out of every active client (web, mobile, server SDKs, JWTs), and will be able to sign in again afterwards. API keys are not affected by this action.
     *
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteSessions(): Any {
        val apiPath = "/project/sessions"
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
     * Update the SMTP configuration for your project. Use this endpoint to configure your project's SMTP provider with your custom settings for sending transactional emails.
     *
     * @param host SMTP server hostname (domain)
     * @param port SMTP server port
     * @param username SMTP server username. Pass an empty string to clear a previously set value.
     * @param password SMTP server password. Pass an empty string to clear a previously set value. This property is stored securely and cannot be read in future (write-only).
     * @param senderEmail Email address shown in inbox as the sender of the email. Pass an empty string to clear a previously set value.
     * @param senderName Name shown in inbox as the sender of the email. Pass an empty string to clear a previously set value.
     * @param replyToEmail Email used when user replies to the email. Pass an empty string to clear a previously set value.
     * @param replyToName Name used when user replies to the email. Pass an empty string to clear a previously set value.
     * @param secure Configures if communication with SMTP server is encrypted. Allowed values are: tls, ssl. Leave empty for no encryption.
     * @param enabled Enable or disable custom SMTP. Custom SMTP is useful for branding purposes, but also allows use of custom email templates.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun <T> updateSMTP(
        host: String? = null,
        port: Long? = null,
        username: String? = null,
        password: String? = null,
        senderEmail: String? = null,
        senderName: String? = null,
        replyToEmail: String? = null,
        replyToName: String? = null,
        secure: io.appwrite.enums.ProjectSMTPSecure? = null,
        enabled: Boolean? = null,
        nestedType: Class<T>,
    ): io.appwrite.models.Project<T> {
        val apiPath = "/project/smtp"
        val apiParams = mutableMapOf<String, Any?>(
            "host" to host,
            "port" to port,
            "username" to username,
            "password" to password,
            "senderEmail" to senderEmail,
            "senderName" to senderName,
            "replyToEmail" to replyToEmail,
            "replyToName" to replyToName,
            "secure" to secure,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Project<T> = {
            io.appwrite.models.Project.from(map = it as Map<String, Any>, nestedType)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = classOf(),
            converter,
        )
    }

    /**
     * Update the SMTP configuration for your project. Use this endpoint to configure your project's SMTP provider with your custom settings for sending transactional emails.
     *
     * @param host SMTP server hostname (domain)
     * @param port SMTP server port
     * @param username SMTP server username. Pass an empty string to clear a previously set value.
     * @param password SMTP server password. Pass an empty string to clear a previously set value. This property is stored securely and cannot be read in future (write-only).
     * @param senderEmail Email address shown in inbox as the sender of the email. Pass an empty string to clear a previously set value.
     * @param senderName Name shown in inbox as the sender of the email. Pass an empty string to clear a previously set value.
     * @param replyToEmail Email used when user replies to the email. Pass an empty string to clear a previously set value.
     * @param replyToName Name used when user replies to the email. Pass an empty string to clear a previously set value.
     * @param secure Configures if communication with SMTP server is encrypted. Allowed values are: tls, ssl. Leave empty for no encryption.
     * @param enabled Enable or disable custom SMTP. Custom SMTP is useful for branding purposes, but also allows use of custom email templates.
     * @return [io.appwrite.models.Project<T>]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateSMTP(
        host: String? = null,
        port: Long? = null,
        username: String? = null,
        password: String? = null,
        senderEmail: String? = null,
        senderName: String? = null,
        replyToEmail: String? = null,
        replyToName: String? = null,
        secure: io.appwrite.enums.ProjectSMTPSecure? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Project<Map<String, Any>> = updateSMTP(
        host,
        port,
        username,
        password,
        senderEmail,
        senderName,
        replyToEmail,
        replyToName,
        secure,
        enabled,
        nestedType = classOf(),
    )

    /**
     * Send a test email to verify SMTP configuration.
     *
     * @param emails Array of emails to send test email to. Maximum of 10 emails are allowed.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun createSMTPTest(
        emails: List<String>,
    ): Any {
        val apiPath = "/project/smtp/tests"
        val apiParams = mutableMapOf<String, Any?>(
            "emails" to emails,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Get a list of all custom email templates configured for the project. This endpoint returns an array of all configured email templates and their locales.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Only supported methods are limit and offset
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.EmailTemplateList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listEmailTemplates(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.EmailTemplateList {
        val apiPath = "/project/templates/email"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.EmailTemplateList = {
            io.appwrite.models.EmailTemplateList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.EmailTemplateList::class.java,
            converter,
        )
    }

    /**
     * Update a custom email template for the specified locale and type. Use this endpoint to modify the content of your email templates.
     *
     * @param templateId Custom email template type. Can be one of: verification, magicSession, recovery, invitation, mfaChallenge, sessionAlert, otpSession, otpVerification, otpRecovery
     * @param locale Custom email template locale. If left empty, the fallback locale (en) will be used.
     * @param subject Subject of the email template. Can be up to 255 characters.
     * @param message Plain or HTML body of the email template message. Can be up to 10MB of content.
     * @param senderName Name of the email sender.
     * @param senderEmail Email of the sender. Pass an empty string to clear a previously set value.
     * @param replyToEmail Reply to email. Pass an empty string to clear a previously set value.
     * @param replyToName Reply to name.
     * @return [io.appwrite.models.EmailTemplate]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateEmailTemplate(
        templateId: io.appwrite.enums.ProjectEmailTemplateId,
        locale: io.appwrite.enums.ProjectEmailTemplateLocale? = null,
        subject: String? = null,
        message: String? = null,
        senderName: String? = null,
        senderEmail: String? = null,
        replyToEmail: String? = null,
        replyToName: String? = null,
    ): io.appwrite.models.EmailTemplate {
        val apiPath = "/project/templates/email"
        val apiParams = mutableMapOf<String, Any?>(
            "templateId" to templateId,
            "locale" to locale,
            "subject" to subject,
            "message" to message,
            "senderName" to senderName,
            "senderEmail" to senderEmail,
            "replyToEmail" to replyToEmail,
            "replyToName" to replyToName,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.EmailTemplate = {
            io.appwrite.models.EmailTemplate.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.EmailTemplate::class.java,
            converter,
        )
    }

    /**
     * Get a custom email template for the specified locale and type. This endpoint returns the template content, subject, and other configuration details.
     *
     * @param templateId Custom email template type. Can be one of: verification, magicSession, recovery, invitation, mfaChallenge, sessionAlert, otpSession, otpVerification, otpRecovery
     * @param locale Custom email template locale. If left empty, the fallback locale (en) will be used.
     * @return [io.appwrite.models.EmailTemplate]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun getEmailTemplate(
        templateId: io.appwrite.enums.ProjectEmailTemplateId,
        locale: io.appwrite.enums.ProjectEmailTemplateLocale? = null,
    ): io.appwrite.models.EmailTemplate {
        val apiPath = ("/project/templates/email/{templateId}"
            .replace("{templateId}", Client.encodePath(templateId.value))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "locale" to locale,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.EmailTemplate = {
            io.appwrite.models.EmailTemplate.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.EmailTemplate::class.java,
            converter,
        )
    }

    /**
     * Get a list of all project environment variables.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: key, resourceType, resourceId, secret
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.VariableList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listVariables(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.VariableList {
        val apiPath = "/project/variables"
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
     * Create a new project environment variable. These variables can be accessed by all functions and sites in the project.
     *
     * @param variableId Variable unique ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param key Variable key. Letters, digits and underscores only, must not start with a digit. Max length: 255 chars.
     * @param value Variable value. Max length: 8192 chars.
     * @param secret Secret variables can be updated or deleted, but only projects can read them during build and runtime.
     * @param description Optional description for the variable.
     * @return [io.appwrite.models.Variable]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createVariable(
        variableId: String,
        key: String,
        value: String,
        secret: Boolean? = null,
        description: String? = null,
    ): io.appwrite.models.Variable {
        val apiPath = "/project/variables"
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
     * @param variableId Variable unique ID.
     * @return [io.appwrite.models.Variable]
     */
    @Throws(AppwriteException::class)
    suspend fun getVariable(
        variableId: String,
    ): io.appwrite.models.Variable {
        if (variableId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"variableId\"")
        }
        val apiPath = ("/project/variables/{variableId}"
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
     * @param variableId Variable unique ID.
     * @param key Variable key. Letters, digits and underscores only, must not start with a digit. Max length: 255 chars.
     * @param value Variable value. Max length: 8192 chars.
     * @param secret Secret variables can be updated or deleted, but only projects can read them during build and runtime.
     * @param description Optional description for the variable.
     * @return [io.appwrite.models.Variable]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateVariable(
        variableId: String,
        key: String? = null,
        value: String? = null,
        secret: Boolean? = null,
        description: String? = null,
    ): io.appwrite.models.Variable {
        if (variableId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"variableId\"")
        }
        val apiPath = ("/project/variables/{variableId}"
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
     * @param variableId Variable unique ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteVariable(
        variableId: String,
    ): Any {
        if (variableId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"variableId\"")
        }
        val apiPath = ("/project/variables/{variableId}"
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

    /**
     * Get a list of video profiles in the current project (`GET /v1/project/videos/profiles`). Every profile is returned regardless of codec. Filter with `queries`, for example `Query.equal('codec', ['h264'])` for one encode ladder, or on `name`, `width`, `height`, `videoBitRate` and `audioBitRate`. Search with `Query.search()` on the `search` attribute.
     *
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: name, codec, width, height, videoBitRate, audioBitRate, search
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.VideoProfileList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listVideoProfiles(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.VideoProfileList {
        val apiPath = "/project/videos/profiles"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.VideoProfileList = {
            io.appwrite.models.VideoProfileList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.VideoProfileList::class.java,
            converter,
        )
    }

    /**
     * Create a video profile (`POST /v1/project/videos/profiles`) describing an encoding target: output dimensions, video/audio bitrates, and encode codec. Only codecs enabled on this instance are accepted; the default is `h264`. A disabled codec is rejected. Creating a profile with the same width, height, bitrates, and codec fails with `video_profile_already_exists`. Bitrates are in bits per second and must be multiples of 1000. Renditions are encoded against a profile.
     *
     *
     * @param profileId Video profile ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Video profile name.
     * @param videoBitRate Target video bitrate in bits per second. Must be a multiple of 1000.
     * @param audioBitRate Target audio bitrate in bits per second. Must be a multiple of 1000.
     * @param width Target video width in pixels. Must be an even number.
     * @param height Target video height in pixels. Must be an even number.
     * @param codec Video encode codec. Codecs not enabled on this instance are rejected. Defaults to `h264`.
     * @return [io.appwrite.models.VideoProfile]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createVideoProfile(
        profileId: String,
        name: String,
        videoBitRate: Long,
        audioBitRate: Long,
        width: Long,
        height: Long,
        codec: io.appwrite.enums.VideoCodecId? = null,
    ): io.appwrite.models.VideoProfile {
        val apiPath = "/project/videos/profiles"
        val apiParams = mutableMapOf<String, Any?>(
            "profileId" to profileId,
            "name" to name,
            "videoBitRate" to videoBitRate,
            "audioBitRate" to audioBitRate,
            "width" to width,
            "height" to height,
            "codec" to codec,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.VideoProfile = {
            io.appwrite.models.VideoProfile.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.VideoProfile::class.java,
            converter,
        )
    }

    /**
     * Get a video profile by its unique ID (`GET /v1/project/videos/profiles/:profileId`).
     *
     *
     * @param profileId Video profile unique ID.
     * @return [io.appwrite.models.VideoProfile]
     */
    @Throws(AppwriteException::class)
    suspend fun getVideoProfile(
        profileId: String,
    ): io.appwrite.models.VideoProfile {
        if (profileId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"profileId\"")
        }
        val apiPath = ("/project/videos/profiles/{profileId}"
            .replace("{profileId}", Client.encodePath(profileId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.VideoProfile = {
            io.appwrite.models.VideoProfile.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.VideoProfile::class.java,
            converter,
        )
    }

    /**
     * Update a video profile by its unique ID (`PATCH /v1/project/videos/profiles/:profileId`). Existing renditions are not re-encoded. Changing the profile onto the same width, height, bitrates, and codec as another profile fails with `video_profile_already_exists`.
     *
     *
     * @param profileId Video profile unique ID.
     * @param name Video profile name.
     * @param videoBitRate Target video bitrate in bits per second. Must be a multiple of 1000.
     * @param audioBitRate Target audio bitrate in bits per second. Must be a multiple of 1000.
     * @param width Target video width in pixels. Must be an even number.
     * @param height Target video height in pixels. Must be an even number.
     * @return [io.appwrite.models.VideoProfile]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateVideoProfile(
        profileId: String,
        name: String? = null,
        videoBitRate: Long? = null,
        audioBitRate: Long? = null,
        width: Long? = null,
        height: Long? = null,
    ): io.appwrite.models.VideoProfile {
        if (profileId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"profileId\"")
        }
        val apiPath = ("/project/videos/profiles/{profileId}"
            .replace("{profileId}", Client.encodePath(profileId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "videoBitRate" to videoBitRate,
            "audioBitRate" to audioBitRate,
            "width" to width,
            "height" to height,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.VideoProfile = {
            io.appwrite.models.VideoProfile.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.VideoProfile::class.java,
            converter,
        )
    }

    /**
     * Delete a video profile by its unique ID (`DELETE /v1/project/videos/profiles/:profileId`). Renditions already encoded against it are left in place.
     *
     *
     * @param profileId Video profile unique ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteVideoProfile(
        profileId: String,
    ): Any {
        if (profileId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"profileId\"")
        }
        val apiPath = ("/project/videos/profiles/{profileId}"
            .replace("{profileId}", Client.encodePath(profileId))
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
