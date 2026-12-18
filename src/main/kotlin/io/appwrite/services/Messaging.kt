package io.appwrite.services

import io.appwrite.Client
import io.appwrite.enums.*
import io.appwrite.exceptions.AppwriteException
import io.appwrite.extensions.classOf
import io.appwrite.models.*
import okhttp3.Cookie
import java.io.File

/**
 * The Messaging service allows you to send messages to any provider type (SMTP, push notification, SMS, etc.).
 */
class Messaging(client: Client) : Service(client) {
    /**
     * Get a list of all messages from the current Appwrite project.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: scheduledAt, deliveredAt, deliveredTotal, status, description, providerType, users, targets
     * @param search Search term to filter your list results. Max length: 256 chars.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.MessageList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listMessages(
        queries: List<String>? = null,
        search: String? = null,
        total: Boolean? = null,
    ): io.appwrite.models.MessageList {
        val apiPath = "/messaging/messages"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "search" to search,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.MessageList = {
            io.appwrite.models.MessageList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.MessageList::class.java,
            converter,
        )
    }

    /**
     * Create a new email message.
     *
     * @param messageId Message ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param subject Email Subject.
     * @param content Email Content.
     * @param topics List of Topic IDs.
     * @param users List of User IDs.
     * @param targets List of Targets IDs.
     * @param cc Array of target IDs to be added as CC.
     * @param bcc Array of target IDs to be added as BCC.
     * @param attachments Array of compound ID strings of bucket IDs and file IDs to be attached to the email. They should be formatted as <BUCKET_ID>:<FILE_ID>.
     * @param draft Is message a draft
     * @param html Is content of type HTML
     * @param scheduledAt Scheduled delivery time for message in [ISO 8601](https://www.iso.org/iso-8601-date-and-time-format.html) format. DateTime value must be in future.
     * @param replyToEmail Email address to reply to. If not set, defaults to the sender email address.
     * @param replyToName Name of the reply to recipient. If not set, defaults to the sender name.
     * @param emails List of email addresses to send the message to. Use this to deliver to recipients that are not backed by an Appwrite user, target, or topic.
     * @return [io.appwrite.models.Message]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createEmail(
        messageId: String,
        subject: String,
        content: String,
        topics: List<String>? = null,
        users: List<String>? = null,
        targets: List<String>? = null,
        cc: List<String>? = null,
        bcc: List<String>? = null,
        attachments: List<String>? = null,
        draft: Boolean? = null,
        html: Boolean? = null,
        scheduledAt: String? = null,
        replyToEmail: String? = null,
        replyToName: String? = null,
        emails: List<String>? = null,
    ): io.appwrite.models.Message {
        val apiPath = "/messaging/messages/email"
        val apiParams = mutableMapOf<String, Any?>(
            "messageId" to messageId,
            "subject" to subject,
            "content" to content,
            "topics" to topics,
            "users" to users,
            "targets" to targets,
            "cc" to cc,
            "bcc" to bcc,
            "attachments" to attachments,
            "draft" to draft,
            "html" to html,
            "scheduledAt" to scheduledAt,
            "replyToEmail" to replyToEmail,
            "replyToName" to replyToName,
            "emails" to emails,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Message = {
            io.appwrite.models.Message.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Message::class.java,
            converter,
        )
    }

    /**
     * Update an email message by its unique ID. This endpoint only works on messages that are in draft status. Messages that are already processing, sent, or failed cannot be updated.
     *
     *
     * @param messageId Message ID.
     * @param topics List of Topic IDs.
     * @param users List of User IDs.
     * @param targets List of Targets IDs.
     * @param subject Email Subject.
     * @param content Email Content.
     * @param draft Is message a draft
     * @param html Is content of type HTML
     * @param cc Array of target IDs to be added as CC.
     * @param bcc Array of target IDs to be added as BCC.
     * @param scheduledAt Scheduled delivery time for message in [ISO 8601](https://www.iso.org/iso-8601-date-and-time-format.html) format. DateTime value must be in future.
     * @param attachments Array of compound ID strings of bucket IDs and file IDs to be attached to the email. They should be formatted as <BUCKET_ID>:<FILE_ID>.
     * @param replyToEmail Email address to reply to. Pass an empty string to restore the provider or sender default.
     * @param replyToName Name of the reply to recipient. Pass an empty string to restore the provider or sender default.
     * @param emails List of email addresses to send the message to. Use this to deliver to recipients that are not backed by an Appwrite user, target, or topic.
     * @return [io.appwrite.models.Message]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateEmail(
        messageId: String,
        topics: List<String>? = null,
        users: List<String>? = null,
        targets: List<String>? = null,
        subject: String? = null,
        content: String? = null,
        draft: Boolean? = null,
        html: Boolean? = null,
        cc: List<String>? = null,
        bcc: List<String>? = null,
        scheduledAt: String? = null,
        attachments: List<String>? = null,
        replyToEmail: String? = null,
        replyToName: String? = null,
        emails: List<String>? = null,
    ): io.appwrite.models.Message {
        if (messageId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"messageId\"")
        }
        val apiPath = ("/messaging/messages/email/{messageId}"
            .replace("{messageId}", Client.encodePath(messageId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "topics" to topics,
            "users" to users,
            "targets" to targets,
            "subject" to subject,
            "content" to content,
            "draft" to draft,
            "html" to html,
            "cc" to cc,
            "bcc" to bcc,
            "scheduledAt" to scheduledAt,
            "attachments" to attachments,
            "replyToEmail" to replyToEmail,
            "replyToName" to replyToName,
            "emails" to emails,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Message = {
            io.appwrite.models.Message.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Message::class.java,
            converter,
        )
    }

    /**
     * Create a new push notification.
     *
     * @param messageId Message ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param title Title for push notification.
     * @param body Body for push notification.
     * @param topics List of Topic IDs.
     * @param users List of User IDs.
     * @param targets List of Targets IDs.
     * @param data Additional key-value pair data for push notification.
     * @param action Action for push notification.
     * @param image Image for push notification. Must be a compound bucket ID to file ID of a jpeg, png, or bmp image in Appwrite Storage. It should be formatted as <BUCKET_ID>:<FILE_ID>.
     * @param icon Icon for push notification. Available only for Android and Web Platform.
     * @param sound Sound for push notification. Available only for Android and iOS Platform.
     * @param color Color for push notification. Available only for Android Platform.
     * @param tag Tag for push notification. Available only for Android Platform.
     * @param badge Badge for push notification. Available only for iOS Platform.
     * @param draft Is message a draft
     * @param scheduledAt Scheduled delivery time for message in [ISO 8601](https://www.iso.org/iso-8601-date-and-time-format.html) format. DateTime value must be in future.
     * @param contentAvailable If set to true, the notification will be delivered in the background. Available only for iOS Platform.
     * @param critical If set to true, the notification will be marked as critical. This requires the app to have the critical notification entitlement. Available only for iOS Platform.
     * @param priority Set the notification priority. "normal" will consider device state and may not deliver notifications immediately. "high" will always attempt to immediately deliver the notification.
     * @param channelId ID of the notification channel to deliver the notification on. The app must have already created a channel with this ID, otherwise the channel from the app manifest is used. Available only for Android Platform.
     * @param mutableContent If set to true, iOS runs the app's notification service extension before showing the notification, so it can change the content. Pushes with an image always set it. Available only for iOS Platform.
     * @return [io.appwrite.models.Message]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createPush(
        messageId: String,
        title: String? = null,
        body: String? = null,
        topics: List<String>? = null,
        users: List<String>? = null,
        targets: List<String>? = null,
        data: Map<String, Any?>? = null,
        action: String? = null,
        image: String? = null,
        icon: String? = null,
        sound: String? = null,
        color: String? = null,
        tag: String? = null,
        badge: Long? = null,
        draft: Boolean? = null,
        scheduledAt: String? = null,
        contentAvailable: Boolean? = null,
        critical: Boolean? = null,
        priority: io.appwrite.enums.MessagePriority? = null,
        channelId: String? = null,
        mutableContent: Boolean? = null,
    ): io.appwrite.models.Message {
        val apiPath = "/messaging/messages/push"
        val apiParams = mutableMapOf<String, Any?>(
            "messageId" to messageId,
            "title" to title,
            "body" to body,
            "topics" to topics,
            "users" to users,
            "targets" to targets,
            "data" to data,
            "action" to action,
            "image" to image,
            "icon" to icon,
            "sound" to sound,
            "color" to color,
            "tag" to tag,
            "badge" to badge,
            "draft" to draft,
            "scheduledAt" to scheduledAt,
            "contentAvailable" to contentAvailable,
            "critical" to critical,
            "priority" to priority,
            "channelId" to channelId,
            "mutableContent" to mutableContent,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Message = {
            io.appwrite.models.Message.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Message::class.java,
            converter,
        )
    }

    /**
     * Update a push notification by its unique ID. This endpoint only works on messages that are in draft status. Messages that are already processing, sent, or failed cannot be updated.
     *
     *
     * @param messageId Message ID.
     * @param topics List of Topic IDs.
     * @param users List of User IDs.
     * @param targets List of Targets IDs.
     * @param title Title for push notification.
     * @param body Body for push notification.
     * @param data Additional Data for push notification.
     * @param action Action for push notification.
     * @param image Image for push notification. Must be a compound bucket ID to file ID of a jpeg, png, or bmp image in Appwrite Storage. It should be formatted as <BUCKET_ID>:<FILE_ID>.
     * @param icon Icon for push notification. Available only for Android and Web platforms.
     * @param sound Sound for push notification. Available only for Android and iOS platforms.
     * @param color Color for push notification. Available only for Android platforms.
     * @param tag Tag for push notification. Available only for Android platforms.
     * @param badge Badge for push notification. Available only for iOS platforms.
     * @param draft Is message a draft
     * @param scheduledAt Scheduled delivery time for message in [ISO 8601](https://www.iso.org/iso-8601-date-and-time-format.html) format. DateTime value must be in future.
     * @param contentAvailable If set to true, the notification will be delivered in the background. Available only for iOS Platform.
     * @param critical If set to true, the notification will be marked as critical. This requires the app to have the critical notification entitlement. Available only for iOS Platform.
     * @param priority Set the notification priority. "normal" will consider device battery state and may send notifications later. "high" will always attempt to immediately deliver the notification.
     * @param channelId ID of the notification channel to deliver the notification on. The app must have already created a channel with this ID, otherwise the channel from the app manifest is used. Pass an empty string to clear it. Available only for Android platforms.
     * @param mutableContent If set to true, iOS runs the app's notification service extension before showing the notification, so it can change the content. Pushes with an image always set it. Available only for iOS Platform.
     * @return [io.appwrite.models.Message]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updatePush(
        messageId: String,
        topics: List<String>? = null,
        users: List<String>? = null,
        targets: List<String>? = null,
        title: String? = null,
        body: String? = null,
        data: Map<String, Any?>? = null,
        action: String? = null,
        image: String? = null,
        icon: String? = null,
        sound: String? = null,
        color: String? = null,
        tag: String? = null,
        badge: Long? = null,
        draft: Boolean? = null,
        scheduledAt: String? = null,
        contentAvailable: Boolean? = null,
        critical: Boolean? = null,
        priority: io.appwrite.enums.MessagePriority? = null,
        channelId: String? = null,
        mutableContent: Boolean? = null,
    ): io.appwrite.models.Message {
        if (messageId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"messageId\"")
        }
        val apiPath = ("/messaging/messages/push/{messageId}"
            .replace("{messageId}", Client.encodePath(messageId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "topics" to topics,
            "users" to users,
            "targets" to targets,
            "title" to title,
            "body" to body,
            "data" to data,
            "action" to action,
            "image" to image,
            "icon" to icon,
            "sound" to sound,
            "color" to color,
            "tag" to tag,
            "badge" to badge,
            "draft" to draft,
            "scheduledAt" to scheduledAt,
            "contentAvailable" to contentAvailable,
            "critical" to critical,
            "priority" to priority,
            "channelId" to channelId,
            "mutableContent" to mutableContent,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Message = {
            io.appwrite.models.Message.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Message::class.java,
            converter,
        )
    }

    /**
     * Create a new SMS message.
     *
     * @param messageId Message ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param content SMS Content.
     * @param topics List of Topic IDs.
     * @param users List of User IDs.
     * @param targets List of Targets IDs.
     * @param draft Is message a draft
     * @param scheduledAt Scheduled delivery time for message in [ISO 8601](https://www.iso.org/iso-8601-date-and-time-format.html) format. DateTime value must be in future.
     * @return [io.appwrite.models.Message]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Messaging.createSMS` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Messaging.createSMS")
    )
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createSms(
        messageId: String,
        content: String,
        topics: List<String>? = null,
        users: List<String>? = null,
        targets: List<String>? = null,
        draft: Boolean? = null,
        scheduledAt: String? = null,
    ): io.appwrite.models.Message {
        val apiPath = "/messaging/messages/sms"
        val apiParams = mutableMapOf<String, Any?>(
            "messageId" to messageId,
            "content" to content,
            "topics" to topics,
            "users" to users,
            "targets" to targets,
            "draft" to draft,
            "scheduledAt" to scheduledAt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Message = {
            io.appwrite.models.Message.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Message::class.java,
            converter,
        )
    }

    /**
     * Create a new SMS message.
     *
     * @param messageId Message ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param content SMS Content.
     * @param topics List of Topic IDs.
     * @param users List of User IDs.
     * @param targets List of Targets IDs.
     * @param draft Is message a draft
     * @param scheduledAt Scheduled delivery time for message in [ISO 8601](https://www.iso.org/iso-8601-date-and-time-format.html) format. DateTime value must be in future.
     * @return [io.appwrite.models.Message]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createSMS(
        messageId: String,
        content: String,
        topics: List<String>? = null,
        users: List<String>? = null,
        targets: List<String>? = null,
        draft: Boolean? = null,
        scheduledAt: String? = null,
    ): io.appwrite.models.Message {
        val apiPath = "/messaging/messages/sms"
        val apiParams = mutableMapOf<String, Any?>(
            "messageId" to messageId,
            "content" to content,
            "topics" to topics,
            "users" to users,
            "targets" to targets,
            "draft" to draft,
            "scheduledAt" to scheduledAt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Message = {
            io.appwrite.models.Message.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Message::class.java,
            converter,
        )
    }

    /**
     * Update an SMS message by its unique ID. This endpoint only works on messages that are in draft status. Messages that are already processing, sent, or failed cannot be updated.
     *
     *
     * @param messageId Message ID.
     * @param topics List of Topic IDs.
     * @param users List of User IDs.
     * @param targets List of Targets IDs.
     * @param content Email Content.
     * @param draft Is message a draft
     * @param scheduledAt Scheduled delivery time for message in [ISO 8601](https://www.iso.org/iso-8601-date-and-time-format.html) format. DateTime value must be in future.
     * @return [io.appwrite.models.Message]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Messaging.updateSMS` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Messaging.updateSMS")
    )
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateSms(
        messageId: String,
        topics: List<String>? = null,
        users: List<String>? = null,
        targets: List<String>? = null,
        content: String? = null,
        draft: Boolean? = null,
        scheduledAt: String? = null,
    ): io.appwrite.models.Message {
        if (messageId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"messageId\"")
        }
        val apiPath = ("/messaging/messages/sms/{messageId}"
            .replace("{messageId}", Client.encodePath(messageId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "topics" to topics,
            "users" to users,
            "targets" to targets,
            "content" to content,
            "draft" to draft,
            "scheduledAt" to scheduledAt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Message = {
            io.appwrite.models.Message.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Message::class.java,
            converter,
        )
    }

    /**
     * Update an SMS message by its unique ID. This endpoint only works on messages that are in draft status. Messages that are already processing, sent, or failed cannot be updated.
     *
     *
     * @param messageId Message ID.
     * @param topics List of Topic IDs.
     * @param users List of User IDs.
     * @param targets List of Targets IDs.
     * @param content Email Content.
     * @param draft Is message a draft
     * @param scheduledAt Scheduled delivery time for message in [ISO 8601](https://www.iso.org/iso-8601-date-and-time-format.html) format. DateTime value must be in future.
     * @return [io.appwrite.models.Message]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateSMS(
        messageId: String,
        topics: List<String>? = null,
        users: List<String>? = null,
        targets: List<String>? = null,
        content: String? = null,
        draft: Boolean? = null,
        scheduledAt: String? = null,
    ): io.appwrite.models.Message {
        if (messageId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"messageId\"")
        }
        val apiPath = ("/messaging/messages/sms/{messageId}"
            .replace("{messageId}", Client.encodePath(messageId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "topics" to topics,
            "users" to users,
            "targets" to targets,
            "content" to content,
            "draft" to draft,
            "scheduledAt" to scheduledAt,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Message = {
            io.appwrite.models.Message.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Message::class.java,
            converter,
        )
    }

    /**
     * Get a message by its unique ID.
     *
     *
     * @param messageId Message ID.
     * @return [io.appwrite.models.Message]
     */
    @Throws(AppwriteException::class)
    suspend fun getMessage(
        messageId: String,
    ): io.appwrite.models.Message {
        if (messageId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"messageId\"")
        }
        val apiPath = ("/messaging/messages/{messageId}"
            .replace("{messageId}", Client.encodePath(messageId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Message = {
            io.appwrite.models.Message.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Message::class.java,
            converter,
        )
    }

    /**
     * Delete a message. If the message is not a draft or scheduled, but has been sent, this will not recall the message.
     *
     * @param messageId Message ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun delete(
        messageId: String,
    ): Any {
        if (messageId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"messageId\"")
        }
        val apiPath = ("/messaging/messages/{messageId}"
            .replace("{messageId}", Client.encodePath(messageId))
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
     * Get a list of the targets associated with a message.
     *
     * @param messageId Message ID.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: userId, providerId, identifier, providerType
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.TargetList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listTargets(
        messageId: String,
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.TargetList {
        if (messageId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"messageId\"")
        }
        val apiPath = ("/messaging/messages/{messageId}/targets"
            .replace("{messageId}", Client.encodePath(messageId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.TargetList = {
            io.appwrite.models.TargetList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.TargetList::class.java,
            converter,
        )
    }

    /**
     * Get a list of all providers from the current Appwrite project.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: name, provider, type, enabled
     * @param search Search term to filter your list results. Max length: 256 chars.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.ProviderList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listProviders(
        queries: List<String>? = null,
        search: String? = null,
        total: Boolean? = null,
    ): io.appwrite.models.ProviderList {
        val apiPath = "/messaging/providers"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "search" to search,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ProviderList = {
            io.appwrite.models.ProviderList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ProviderList::class.java,
            converter,
        )
    }

    /**
     * Create a new Apple Push Notification service provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param authKey APNS authentication key.
     * @param authKeyId APNS authentication key ID.
     * @param teamId APNS team ID.
     * @param bundleId APNS bundle ID.
     * @param sandbox Use APNS sandbox environment.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Messaging.createAPNSProvider` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Messaging.createAPNSProvider")
    )
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createApnsProvider(
        providerId: String,
        name: String,
        authKey: String? = null,
        authKeyId: String? = null,
        teamId: String? = null,
        bundleId: String? = null,
        sandbox: Boolean? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/apns"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "authKey" to authKey,
            "authKeyId" to authKeyId,
            "teamId" to teamId,
            "bundleId" to bundleId,
            "sandbox" to sandbox,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Apple Push Notification service provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param authKey APNS authentication key.
     * @param authKeyId APNS authentication key ID.
     * @param teamId APNS team ID.
     * @param bundleId APNS bundle ID.
     * @param sandbox Use APNS sandbox environment.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createAPNSProvider(
        providerId: String,
        name: String,
        authKey: String? = null,
        authKeyId: String? = null,
        teamId: String? = null,
        bundleId: String? = null,
        sandbox: Boolean? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/apns"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "authKey" to authKey,
            "authKeyId" to authKeyId,
            "teamId" to teamId,
            "bundleId" to bundleId,
            "sandbox" to sandbox,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Apple Push Notification service provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param authKey APNS authentication key.
     * @param authKeyId APNS authentication key ID.
     * @param teamId APNS team ID.
     * @param bundleId APNS bundle ID.
     * @param sandbox Use APNS sandbox environment.
     * @return [io.appwrite.models.Provider]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Messaging.updateAPNSProvider` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Messaging.updateAPNSProvider")
    )
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateApnsProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        authKey: String? = null,
        authKeyId: String? = null,
        teamId: String? = null,
        bundleId: String? = null,
        sandbox: Boolean? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/apns/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "authKey" to authKey,
            "authKeyId" to authKeyId,
            "teamId" to teamId,
            "bundleId" to bundleId,
            "sandbox" to sandbox,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Apple Push Notification service provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param authKey APNS authentication key.
     * @param authKeyId APNS authentication key ID.
     * @param teamId APNS team ID.
     * @param bundleId APNS bundle ID.
     * @param sandbox Use APNS sandbox environment.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateAPNSProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        authKey: String? = null,
        authKeyId: String? = null,
        teamId: String? = null,
        bundleId: String? = null,
        sandbox: Boolean? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/apns/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "authKey" to authKey,
            "authKeyId" to authKeyId,
            "teamId" to teamId,
            "bundleId" to bundleId,
            "sandbox" to sandbox,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Appwrite push provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param qos Default QoS for topics on this provider (0 or 1). Null lets the subscriber choose.
     * @param expiry Default message retention in seconds for offline delivery. Max 7 days (604800). Applies to topics with a null expiry; the lowest across enabled Appwrite providers wins.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createAppwriteProvider(
        providerId: String,
        name: String,
        enabled: Boolean? = null,
        qos: Long? = null,
        expiry: Long? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/appwrite"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "enabled" to enabled,
            "qos" to qos,
            "expiry" to expiry,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update an Appwrite push provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param qos Default QoS for topics on this provider (0 or 1). Null lets the subscriber choose.
     * @param expiry Default message retention in seconds for offline delivery. Max 7 days (604800). Applies to topics with a null expiry; the lowest across enabled Appwrite providers wins.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateAppwriteProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        qos: Long? = null,
        expiry: Long? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/appwrite/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "qos" to qos,
            "expiry" to expiry,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Bird email provider. It sends email through Bird's email API with a workspace API key that holds the `emails:write` scope.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param apiKey Bird workspace API key.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address. Its domain must be verified in the Bird workspace.
     * @param replyToName Name set in the reply to field for the mail. Default value is sender name.
     * @param replyToEmail Email set in the reply to field for the mail. Default value is sender email.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createBirdEmailProvider(
        providerId: String,
        name: String,
        apiKey: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/bird-email"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "apiKey" to apiKey,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Bird email provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param apiKey Bird workspace API key.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address. Its domain must be verified in the Bird workspace.
     * @param replyToName Name set in the Reply To field for the mail. Default value is Sender Name.
     * @param replyToEmail Email set in the Reply To field for the mail. Default value is Sender Email.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateBirdEmailProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        apiKey: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/bird-email/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "apiKey" to apiKey,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Bird SMS provider. It sends SMS through Bird with a workspace API key that holds the `sms:write` scope.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param from Sender phone number or alphanumeric sender ID. Format phone numbers with a leading '+' and a country code, e.g., +16175551212.
     * @param apiKey Bird workspace API key.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createBirdSMSProvider(
        providerId: String,
        name: String,
        from: String? = null,
        apiKey: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/bird-sms"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "from" to from,
            "apiKey" to apiKey,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Bird SMS provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param apiKey Bird workspace API key.
     * @param from Sender phone number or alphanumeric sender ID. Format phone numbers with a leading '+' and a country code, e.g., +16175551212.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateBirdSMSProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        apiKey: String? = null,
        from: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/bird-sms/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "apiKey" to apiKey,
            "from" to from,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Firebase Cloud Messaging provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param serviceAccountJSON FCM service account JSON.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Messaging.createFCMProvider` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Messaging.createFCMProvider")
    )
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createFcmProvider(
        providerId: String,
        name: String,
        serviceAccountJSON: Map<String, Any?>? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/fcm"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "serviceAccountJSON" to serviceAccountJSON,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Firebase Cloud Messaging provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param serviceAccountJSON FCM service account JSON.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createFCMProvider(
        providerId: String,
        name: String,
        serviceAccountJSON: Map<String, Any?>? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/fcm"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "serviceAccountJSON" to serviceAccountJSON,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Firebase Cloud Messaging provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param serviceAccountJSON FCM service account JSON.
     * @return [io.appwrite.models.Provider]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Messaging.updateFCMProvider` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Messaging.updateFCMProvider")
    )
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateFcmProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        serviceAccountJSON: Map<String, Any?>? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/fcm/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "serviceAccountJSON" to serviceAccountJSON,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Firebase Cloud Messaging provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param serviceAccountJSON FCM service account JSON.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateFCMProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        serviceAccountJSON: Map<String, Any?>? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/fcm/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "serviceAccountJSON" to serviceAccountJSON,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Mailgun provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param apiKey Mailgun API Key.
     * @param domain Mailgun Domain.
     * @param isEuRegion Set as EU region.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the reply to field for the mail. Default value is sender name. Reply to name must have reply to email as well.
     * @param replyToEmail Email set in the reply to field for the mail. Default value is sender email. Reply to email must have reply to name as well.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createMailgunProvider(
        providerId: String,
        name: String,
        apiKey: String? = null,
        domain: String? = null,
        isEuRegion: Boolean? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/mailgun"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "apiKey" to apiKey,
            "domain" to domain,
            "isEuRegion" to isEuRegion,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Mailgun provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param apiKey Mailgun API Key.
     * @param domain Mailgun Domain.
     * @param isEuRegion Set as EU region.
     * @param enabled Set as enabled.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the reply to field for the mail. Default value is sender name.
     * @param replyToEmail Email set in the reply to field for the mail. Default value is sender email.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateMailgunProvider(
        providerId: String,
        name: String? = null,
        apiKey: String? = null,
        domain: String? = null,
        isEuRegion: Boolean? = null,
        enabled: Boolean? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/mailgun/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "apiKey" to apiKey,
            "domain" to domain,
            "isEuRegion" to isEuRegion,
            "enabled" to enabled,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new MSG91 provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param templateId Msg91 template ID
     * @param senderId Msg91 sender ID.
     * @param authKey Msg91 auth key.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createMsg91Provider(
        providerId: String,
        name: String,
        templateId: String? = null,
        senderId: String? = null,
        authKey: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/msg91"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "templateId" to templateId,
            "senderId" to senderId,
            "authKey" to authKey,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a MSG91 provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param templateId Msg91 template ID.
     * @param senderId Msg91 sender ID.
     * @param authKey Msg91 auth key.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateMsg91Provider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        templateId: String? = null,
        senderId: String? = null,
        authKey: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/msg91/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "templateId" to templateId,
            "senderId" to senderId,
            "authKey" to authKey,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Resend provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param apiKey Resend API key.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the reply to field for the mail. Default value is sender name.
     * @param replyToEmail Email set in the reply to field for the mail. Default value is sender email.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createResendProvider(
        providerId: String,
        name: String,
        apiKey: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/resend"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "apiKey" to apiKey,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Resend provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param apiKey Resend API key.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the Reply To field for the mail. Default value is Sender Name.
     * @param replyToEmail Email set in the Reply To field for the mail. Default value is Sender Email.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateResendProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        apiKey: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/resend/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "apiKey" to apiKey,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Sendgrid provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param apiKey Sendgrid API key.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the reply to field for the mail. Default value is sender name.
     * @param replyToEmail Email set in the reply to field for the mail. Default value is sender email.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createSendgridProvider(
        providerId: String,
        name: String,
        apiKey: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/sendgrid"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "apiKey" to apiKey,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Sendgrid provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param apiKey Sendgrid API key.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the Reply To field for the mail. Default value is Sender Name.
     * @param replyToEmail Email set in the Reply To field for the mail. Default value is Sender Email.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateSendgridProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        apiKey: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/sendgrid/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "apiKey" to apiKey,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Amazon SES provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param accessKey AWS access key ID.
     * @param secretKey AWS secret access key.
     * @param region AWS region, for example us-east-1.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the reply to field for the mail. Default value is sender name.
     * @param replyToEmail Email set in the reply to field for the mail. Default value is sender email.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createSesProvider(
        providerId: String,
        name: String,
        accessKey: String? = null,
        secretKey: String? = null,
        region: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/ses"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "accessKey" to accessKey,
            "secretKey" to secretKey,
            "region" to region,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update an Amazon SES provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param accessKey AWS access key ID.
     * @param secretKey AWS secret access key.
     * @param region AWS region, for example us-east-1.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the Reply To field for the mail. Default value is Sender Name.
     * @param replyToEmail Email set in the Reply To field for the mail. Default value is Sender Email.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateSesProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        accessKey: String? = null,
        secretKey: String? = null,
        region: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/ses/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "accessKey" to accessKey,
            "secretKey" to secretKey,
            "region" to region,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new SMTP provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param host SMTP hosts. Either a single hostname or multiple semicolon-delimited hostnames. You can also specify a different port for each host such as `smtp1.example.com:25;smtp2.example.com`. You can also specify encryption type, for example: `tls://smtp1.example.com:587;ssl://smtp2.example.com:465"`. Hosts will be tried in order.
     * @param port The default SMTP server port.
     * @param username Authentication username.
     * @param password Authentication password.
     * @param encryption Encryption type. Can be omitted, 'ssl', or 'tls'
     * @param autoTLS Enable SMTP AutoTLS feature.
     * @param mailer The value to use for the X-Mailer header.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the reply to field for the mail. Default value is sender name.
     * @param replyToEmail Email set in the reply to field for the mail. Default value is sender email.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Messaging.createSMTPProvider` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Messaging.createSMTPProvider")
    )
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createSmtpProvider(
        providerId: String,
        name: String,
        host: String,
        port: Long? = null,
        username: String? = null,
        password: String? = null,
        encryption: io.appwrite.enums.SmtpEncryption? = null,
        autoTLS: Boolean? = null,
        mailer: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/smtp"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "host" to host,
            "port" to port,
            "username" to username,
            "password" to password,
            "encryption" to encryption,
            "autoTLS" to autoTLS,
            "mailer" to mailer,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new SMTP provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param host SMTP hosts. Either a single hostname or multiple semicolon-delimited hostnames. You can also specify a different port for each host such as `smtp1.example.com:25;smtp2.example.com`. You can also specify encryption type, for example: `tls://smtp1.example.com:587;ssl://smtp2.example.com:465"`. Hosts will be tried in order.
     * @param port The default SMTP server port.
     * @param username Authentication username.
     * @param password Authentication password.
     * @param encryption Encryption type. Can be omitted, 'ssl', or 'tls'
     * @param autoTLS Enable SMTP AutoTLS feature.
     * @param mailer The value to use for the X-Mailer header.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the reply to field for the mail. Default value is sender name.
     * @param replyToEmail Email set in the reply to field for the mail. Default value is sender email.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createSMTPProvider(
        providerId: String,
        name: String,
        host: String,
        port: Long? = null,
        username: String? = null,
        password: String? = null,
        encryption: io.appwrite.enums.SmtpEncryption? = null,
        autoTLS: Boolean? = null,
        mailer: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/smtp"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "host" to host,
            "port" to port,
            "username" to username,
            "password" to password,
            "encryption" to encryption,
            "autoTLS" to autoTLS,
            "mailer" to mailer,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a SMTP provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param host SMTP hosts. Either a single hostname or multiple semicolon-delimited hostnames. You can also specify a different port for each host such as `smtp1.example.com:25;smtp2.example.com`. You can also specify encryption type, for example: `tls://smtp1.example.com:587;ssl://smtp2.example.com:465"`. Hosts will be tried in order.
     * @param port SMTP port.
     * @param username Authentication username.
     * @param password Authentication password.
     * @param encryption Encryption type. Can be 'ssl' or 'tls'
     * @param autoTLS Enable SMTP AutoTLS feature.
     * @param mailer The value to use for the X-Mailer header.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the Reply To field for the mail. Default value is Sender Name.
     * @param replyToEmail Email set in the Reply To field for the mail. Default value is Sender Email.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @Deprecated(
        message = "This API has been deprecated since 1.8.0. Please use `Messaging.updateSMTPProvider` instead.",
        replaceWith = ReplaceWith("io.appwrite.services.Messaging.updateSMTPProvider")
    )
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateSmtpProvider(
        providerId: String,
        name: String? = null,
        host: String? = null,
        port: Long? = null,
        username: String? = null,
        password: String? = null,
        encryption: io.appwrite.enums.SmtpEncryption? = null,
        autoTLS: Boolean? = null,
        mailer: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/smtp/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "host" to host,
            "port" to port,
            "username" to username,
            "password" to password,
            "encryption" to encryption,
            "autoTLS" to autoTLS,
            "mailer" to mailer,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a SMTP provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param host SMTP hosts. Either a single hostname or multiple semicolon-delimited hostnames. You can also specify a different port for each host such as `smtp1.example.com:25;smtp2.example.com`. You can also specify encryption type, for example: `tls://smtp1.example.com:587;ssl://smtp2.example.com:465"`. Hosts will be tried in order.
     * @param port SMTP port.
     * @param username Authentication username.
     * @param password Authentication password.
     * @param encryption Encryption type. Can be 'ssl' or 'tls'
     * @param autoTLS Enable SMTP AutoTLS feature.
     * @param mailer The value to use for the X-Mailer header.
     * @param fromName Sender Name.
     * @param fromEmail Sender email address.
     * @param replyToName Name set in the Reply To field for the mail. Default value is Sender Name.
     * @param replyToEmail Email set in the Reply To field for the mail. Default value is Sender Email.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateSMTPProvider(
        providerId: String,
        name: String? = null,
        host: String? = null,
        port: Long? = null,
        username: String? = null,
        password: String? = null,
        encryption: io.appwrite.enums.SmtpEncryption? = null,
        autoTLS: Boolean? = null,
        mailer: String? = null,
        fromName: String? = null,
        fromEmail: String? = null,
        replyToName: String? = null,
        replyToEmail: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/smtp/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "host" to host,
            "port" to port,
            "username" to username,
            "password" to password,
            "encryption" to encryption,
            "autoTLS" to autoTLS,
            "mailer" to mailer,
            "fromName" to fromName,
            "fromEmail" to fromEmail,
            "replyToName" to replyToName,
            "replyToEmail" to replyToEmail,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Telesign provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param from Sender Phone number. Format this number with a leading '+' and a country code, e.g., +16175551212.
     * @param customerId Telesign customer ID.
     * @param apiKey Telesign API key.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createTelesignProvider(
        providerId: String,
        name: String,
        from: String? = null,
        customerId: String? = null,
        apiKey: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/telesign"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "from" to from,
            "customerId" to customerId,
            "apiKey" to apiKey,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Telesign provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param customerId Telesign customer ID.
     * @param apiKey Telesign API key.
     * @param from Sender number.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateTelesignProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        customerId: String? = null,
        apiKey: String? = null,
        from: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/telesign/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "customerId" to customerId,
            "apiKey" to apiKey,
            "from" to from,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Telnyx provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param from Sender Phone number. Format this number with a leading '+' and a country code, e.g., +16175551212.
     * @param apiKey Telnyx API key.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createTelnyxProvider(
        providerId: String,
        name: String,
        from: String? = null,
        apiKey: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/telnyx"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "from" to from,
            "apiKey" to apiKey,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update the Telnyx provider.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param apiKey Telnyx API key.
     * @param from Sender Phone number. Format this number with a leading '+' and a country code, e.g., +16175551212.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateTelnyxProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        apiKey: String? = null,
        from: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/telnyx/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "apiKey" to apiKey,
            "from" to from,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Textmagic provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param from Sender Phone number. Format this number with a leading '+' and a country code, e.g., +16175551212.
     * @param username Textmagic username.
     * @param apiKey Textmagic apiKey.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createTextmagicProvider(
        providerId: String,
        name: String,
        from: String? = null,
        username: String? = null,
        apiKey: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/textmagic"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "from" to from,
            "username" to username,
            "apiKey" to apiKey,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Textmagic provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param username Textmagic username.
     * @param apiKey Textmagic apiKey.
     * @param from Sender number.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateTextmagicProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        username: String? = null,
        apiKey: String? = null,
        from: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/textmagic/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "username" to username,
            "apiKey" to apiKey,
            "from" to from,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Twilio provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param from Sender phone number or alphanumeric sender ID. Format phone numbers with a leading '+' and a country code, e.g., +16175551212.
     * @param accountSid Twilio account secret ID.
     * @param authToken Twilio authentication token.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createTwilioProvider(
        providerId: String,
        name: String,
        from: String? = null,
        accountSid: String? = null,
        authToken: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/twilio"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "from" to from,
            "accountSid" to accountSid,
            "authToken" to authToken,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Twilio provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param accountSid Twilio account secret ID.
     * @param authToken Twilio authentication token.
     * @param from Sender phone number or alphanumeric sender ID. Format phone numbers with a leading '+' and a country code, e.g., +16175551212.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateTwilioProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        accountSid: String? = null,
        authToken: String? = null,
        from: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/twilio/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "accountSid" to accountSid,
            "authToken" to authToken,
            "from" to from,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Create a new Vonage provider.
     *
     * @param providerId Provider ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param name Provider name.
     * @param from Sender Phone number. Format this number with a leading '+' and a country code, e.g., +16175551212.
     * @param apiKey Vonage API key.
     * @param apiSecret Vonage API secret.
     * @param enabled Set as enabled.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createVonageProvider(
        providerId: String,
        name: String,
        from: String? = null,
        apiKey: String? = null,
        apiSecret: String? = null,
        enabled: Boolean? = null,
    ): io.appwrite.models.Provider {
        val apiPath = "/messaging/providers/vonage"
        val apiParams = mutableMapOf<String, Any?>(
            "providerId" to providerId,
            "name" to name,
            "from" to from,
            "apiKey" to apiKey,
            "apiSecret" to apiSecret,
            "enabled" to enabled,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Update a Vonage provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @param name Provider name.
     * @param enabled Set as enabled.
     * @param apiKey Vonage API key.
     * @param apiSecret Vonage API secret.
     * @param from Sender number.
     * @return [io.appwrite.models.Provider]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateVonageProvider(
        providerId: String,
        name: String? = null,
        enabled: Boolean? = null,
        apiKey: String? = null,
        apiSecret: String? = null,
        from: String? = null,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/vonage/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "enabled" to enabled,
            "apiKey" to apiKey,
            "apiSecret" to apiSecret,
            "from" to from,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Get a provider by its unique ID.
     *
     *
     * @param providerId Provider ID.
     * @return [io.appwrite.models.Provider]
     */
    @Throws(AppwriteException::class)
    suspend fun getProvider(
        providerId: String,
    ): io.appwrite.models.Provider {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Provider = {
            io.appwrite.models.Provider.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Provider::class.java,
            converter,
        )
    }

    /**
     * Delete a provider by its unique ID.
     *
     * @param providerId Provider ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteProvider(
        providerId: String,
    ): Any {
        if (providerId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"providerId\"")
        }
        val apiPath = ("/messaging/providers/{providerId}"
            .replace("{providerId}", Client.encodePath(providerId))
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
     * Get a list of all topics from the current Appwrite project.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: name, description, emailTotal, smsTotal, pushTotal
     * @param search Search term to filter your list results. Max length: 256 chars.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.TopicList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listTopics(
        queries: List<String>? = null,
        search: String? = null,
        total: Boolean? = null,
    ): io.appwrite.models.TopicList {
        val apiPath = "/messaging/topics"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "search" to search,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.TopicList = {
            io.appwrite.models.TopicList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.TopicList::class.java,
            converter,
        )
    }

    /**
     * Create a new topic.
     *
     * @param topicId Topic ID. Choose a custom Topic ID or a new Topic ID.
     * @param name Topic Name.
     * @param subscribe An array of role strings with subscribe permission. By default all users are granted with any subscribe permission. [learn more about roles](https://appwrite.io/docs/permissions#permission-roles). Maximum of 100 roles are allowed, each 64 characters long.
     * @param qos MQTT delivery quality of service for this topic. 0 is fire-and-forget (delivered only to clients connected at publish time). 1 persists each message and replays it when a client reconnects without having acknowledged it. Null lets the subscriber choose.
     * @param expiry Message retention in seconds for offline delivery. Max 7 days (604800). Null inherits the lowest expiry of the project's enabled Appwrite providers, or the 7-day ledger window if none sets one.
     * @param description Optional description for the topic.
     * @return [io.appwrite.models.Topic]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createTopic(
        topicId: String,
        name: String,
        subscribe: List<String>? = null,
        qos: Long? = null,
        expiry: Long? = null,
        description: String? = null,
    ): io.appwrite.models.Topic {
        val apiPath = "/messaging/topics"
        val apiParams = mutableMapOf<String, Any?>(
            "topicId" to topicId,
            "name" to name,
            "subscribe" to subscribe,
            "qos" to qos,
            "expiry" to expiry,
            "description" to description,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Topic = {
            io.appwrite.models.Topic.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Topic::class.java,
            converter,
        )
    }

    /**
     * Get a topic by its unique ID.
     *
     *
     * @param topicId Topic ID.
     * @return [io.appwrite.models.Topic]
     */
    @Throws(AppwriteException::class)
    suspend fun getTopic(
        topicId: String,
    ): io.appwrite.models.Topic {
        if (topicId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"topicId\"")
        }
        val apiPath = ("/messaging/topics/{topicId}"
            .replace("{topicId}", Client.encodePath(topicId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Topic = {
            io.appwrite.models.Topic.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Topic::class.java,
            converter,
        )
    }

    /**
     * Update a topic by its unique ID.
     *
     *
     * @param topicId Topic ID.
     * @param name Topic Name.
     * @param subscribe An array of role strings with subscribe permission. By default all users are granted with any subscribe permission. [learn more about roles](https://appwrite.io/docs/permissions#permission-roles). Maximum of 100 roles are allowed, each 64 characters long.
     * @param qos MQTT delivery quality of service for this topic. 0 is fire-and-forget (delivered only to clients connected at publish time). 1 persists each message and replays it when a client reconnects without having acknowledged it. Null lets the subscriber choose.
     * @param expiry Message retention in seconds for offline delivery. Max 7 days (604800). Null inherits the lowest expiry of the project's enabled Appwrite providers, or the 7-day ledger window if none sets one.
     * @param description Optional description for the topic.
     * @return [io.appwrite.models.Topic]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun updateTopic(
        topicId: String,
        name: String? = null,
        subscribe: List<String>? = null,
        qos: Long? = null,
        expiry: Long? = null,
        description: String? = null,
    ): io.appwrite.models.Topic {
        if (topicId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"topicId\"")
        }
        val apiPath = ("/messaging/topics/{topicId}"
            .replace("{topicId}", Client.encodePath(topicId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "name" to name,
            "subscribe" to subscribe,
            "qos" to qos,
            "expiry" to expiry,
            "description" to description,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Topic = {
            io.appwrite.models.Topic.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Topic::class.java,
            converter,
        )
    }

    /**
     * Delete a topic by its unique ID.
     *
     * @param topicId Topic ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteTopic(
        topicId: String,
    ): Any {
        if (topicId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"topicId\"")
        }
        val apiPath = ("/messaging/topics/{topicId}"
            .replace("{topicId}", Client.encodePath(topicId))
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
     * Get a list of all subscribers from the current Appwrite project.
     *
     * @param topicId Topic ID. The topic ID subscribed to.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: targetId, topicId, userId, providerType
     * @param search Search term to filter your list results. Max length: 256 chars.
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.SubscriberList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listSubscribers(
        topicId: String,
        queries: List<String>? = null,
        search: String? = null,
        total: Boolean? = null,
    ): io.appwrite.models.SubscriberList {
        if (topicId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"topicId\"")
        }
        val apiPath = ("/messaging/topics/{topicId}/subscribers"
            .replace("{topicId}", Client.encodePath(topicId))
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
        val converter: (Any) -> io.appwrite.models.SubscriberList = {
            io.appwrite.models.SubscriberList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SubscriberList::class.java,
            converter,
        )
    }

    /**
     * Create a new subscriber.
     *
     * @param topicId Topic ID. The topic ID to subscribe to.
     * @param subscriberId Subscriber ID. Choose a custom Subscriber ID or a new Subscriber ID.
     * @param targetId Target ID. The target ID to link to the specified Topic ID.
     * @return [io.appwrite.models.Subscriber]
     */
    @Throws(AppwriteException::class)
    suspend fun createSubscriber(
        topicId: String,
        subscriberId: String,
        targetId: String,
    ): io.appwrite.models.Subscriber {
        if (topicId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"topicId\"")
        }
        val apiPath = ("/messaging/topics/{topicId}/subscribers"
            .replace("{topicId}", Client.encodePath(topicId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "subscriberId" to subscriberId,
            "targetId" to targetId,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Subscriber = {
            io.appwrite.models.Subscriber.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Subscriber::class.java,
            converter,
        )
    }

    /**
     * Get a subscriber by its unique ID.
     *
     *
     * @param topicId Topic ID. The topic ID subscribed to.
     * @param subscriberId Subscriber ID.
     * @return [io.appwrite.models.Subscriber]
     */
    @Throws(AppwriteException::class)
    suspend fun getSubscriber(
        topicId: String,
        subscriberId: String,
    ): io.appwrite.models.Subscriber {
        if (topicId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"topicId\"")
        }
        if (subscriberId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"subscriberId\"")
        }
        val apiPath = ("/messaging/topics/{topicId}/subscribers/{subscriberId}"
            .replace("{topicId}", Client.encodePath(topicId))
            .replace("{subscriberId}", Client.encodePath(subscriberId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Subscriber = {
            io.appwrite.models.Subscriber.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Subscriber::class.java,
            converter,
        )
    }

    /**
     * Delete a subscriber by its unique ID.
     *
     * @param topicId Topic ID. The topic ID subscribed to.
     * @param subscriberId Subscriber ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteSubscriber(
        topicId: String,
        subscriberId: String,
    ): Any {
        if (topicId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"topicId\"")
        }
        if (subscriberId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"subscriberId\"")
        }
        val apiPath = ("/messaging/topics/{topicId}/subscribers/{subscriberId}"
            .replace("{topicId}", Client.encodePath(topicId))
            .replace("{subscriberId}", Client.encodePath(subscriberId))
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
