package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * usageBillingPlan
 */
data class UsageBillingPlan(
    /**
     * Bandwidth additional resources
     */
    @SerializedName("bandwidth")
    var bandwidth: AdditionalResource?,

    /**
     * Executions additional resources
     */
    @SerializedName("executions")
    var executions: AdditionalResource?,

    /**
     * Member additional resources
     */
    @SerializedName("member")
    var member: AdditionalResource?,

    /**
     * Realtime additional resources
     */
    @SerializedName("realtime")
    var realtime: AdditionalResource?,

    /**
     * Realtime messages additional resources
     */
    @SerializedName("realtimeMessages")
    var realtimeMessages: AdditionalResource?,

    /**
     * Realtime bandwidth additional resources
     */
    @SerializedName("realtimeBandwidth")
    var realtimeBandwidth: AdditionalResource?,

    /**
     * Storage additional resources
     */
    @SerializedName("storage")
    var storage: AdditionalResource?,

    /**
     * User additional resources
     */
    @SerializedName("users")
    var users: AdditionalResource?,

    /**
     * GBHour additional resources
     */
    @SerializedName("GBHours")
    var GBHours: AdditionalResource?,

    /**
     * Image transformation additional resources
     */
    @SerializedName("imageTransformations")
    var imageTransformations: AdditionalResource?,

    /**
     * Credits additional resources
     */
    @SerializedName("credits")
    var credits: AdditionalResource?,

    /**
     * Analytics event additional resources
     */
    @SerializedName("analyticsEvents")
    var analyticsEvents: AdditionalResource?,

    /**
     * Review credit additional resources
     */
    @SerializedName("reviewCredits")
    var reviewCredits: AdditionalResource?,

    /**
     * Generated screenshot additional resources
     */
    @SerializedName("screenshotsGenerated")
    var screenshotsGenerated: AdditionalResource?,

    /**
     * Database write additional resources
     */
    @SerializedName("databasesWrites")
    var databasesWrites: AdditionalResource?,

    /**
     * Database read additional resources
     */
    @SerializedName("databasesReads")
    var databasesReads: AdditionalResource?,

    /**
     * Nomic text embedding token additional resources
     */
    @SerializedName("embeddingsNomicTokens")
    var embeddingsNomicTokens: AdditionalResource?,

    /**
     * MiniLM text embedding token additional resources
     */
    @SerializedName("embeddingsMinilmTokens")
    var embeddingsMinilmTokens: AdditionalResource?,

    /**
     * Dedicated database storage additional resources
     */
    @SerializedName("dedicatedDbStorage")
    var dedicatedDbStorage: AdditionalResource?,

    /**
     * Dedicated database bandwidth additional resources
     */
    @SerializedName("dedicatedDbBandwidth")
    var dedicatedDbBandwidth: AdditionalResource?,

    /**
     * Dedicated database replica additional resources
     */
    @SerializedName("dedicatedDbReplica")
    var dedicatedDbReplica: AdditionalResource?,

    /**
     * Dedicated database cross-region replica additional resources
     */
    @SerializedName("dedicatedDbCrossRegionReplica")
    var dedicatedDbCrossRegionReplica: AdditionalResource?,

    /**
     * Dedicated database point-in-time recovery additional resources
     */
    @SerializedName("dedicatedDbPitr")
    var dedicatedDbPitr: AdditionalResource?,

    /**
     * Dedicated database extension additional resources
     */
    @SerializedName("dedicatedDbExtensions")
    var dedicatedDbExtensions: AdditionalResource?,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "bandwidth" to bandwidth?.toMap() as Any?,
        "executions" to executions?.toMap() as Any?,
        "member" to member?.toMap() as Any?,
        "realtime" to realtime?.toMap() as Any?,
        "realtimeMessages" to realtimeMessages?.toMap() as Any?,
        "realtimeBandwidth" to realtimeBandwidth?.toMap() as Any?,
        "storage" to storage?.toMap() as Any?,
        "users" to users?.toMap() as Any?,
        "GBHours" to GBHours?.toMap() as Any?,
        "imageTransformations" to imageTransformations?.toMap() as Any?,
        "credits" to credits?.toMap() as Any?,
        "analyticsEvents" to analyticsEvents?.toMap() as Any?,
        "reviewCredits" to reviewCredits?.toMap() as Any?,
        "screenshotsGenerated" to screenshotsGenerated?.toMap() as Any?,
        "databasesWrites" to databasesWrites?.toMap() as Any?,
        "databasesReads" to databasesReads?.toMap() as Any?,
        "embeddingsNomicTokens" to embeddingsNomicTokens?.toMap() as Any?,
        "embeddingsMinilmTokens" to embeddingsMinilmTokens?.toMap() as Any?,
        "dedicatedDbStorage" to dedicatedDbStorage?.toMap() as Any?,
        "dedicatedDbBandwidth" to dedicatedDbBandwidth?.toMap() as Any?,
        "dedicatedDbReplica" to dedicatedDbReplica?.toMap() as Any?,
        "dedicatedDbCrossRegionReplica" to dedicatedDbCrossRegionReplica?.toMap() as Any?,
        "dedicatedDbPitr" to dedicatedDbPitr?.toMap() as Any?,
        "dedicatedDbExtensions" to dedicatedDbExtensions?.toMap() as Any?,
    )

    companion object {
        @Suppress("UNCHECKED_CAST")
        fun from(
            map: Map<String, Any>,
        ) = UsageBillingPlan(
            bandwidth = (map["bandwidth"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            executions = (map["executions"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            member = (map["member"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            realtime = (map["realtime"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            realtimeMessages = (map["realtimeMessages"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            realtimeBandwidth = (map["realtimeBandwidth"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            storage = (map["storage"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            users = (map["users"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            GBHours = (map["GBHours"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            imageTransformations = (map["imageTransformations"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            credits = (map["credits"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            analyticsEvents = (map["analyticsEvents"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            reviewCredits = (map["reviewCredits"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            screenshotsGenerated = (map["screenshotsGenerated"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            databasesWrites = (map["databasesWrites"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            databasesReads = (map["databasesReads"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            embeddingsNomicTokens = (map["embeddingsNomicTokens"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            embeddingsMinilmTokens = (map["embeddingsMinilmTokens"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            dedicatedDbStorage = (map["dedicatedDbStorage"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            dedicatedDbBandwidth = (map["dedicatedDbBandwidth"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            dedicatedDbReplica = (map["dedicatedDbReplica"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            dedicatedDbCrossRegionReplica = (map["dedicatedDbCrossRegionReplica"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            dedicatedDbPitr = (map["dedicatedDbPitr"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
            dedicatedDbExtensions = (map["dedicatedDbExtensions"] as? Map<String, Any>)?.let { AdditionalResource.from(map = it) },
        )
    }
}
