package io.appwrite.models

import com.google.gson.annotations.SerializedName
import io.appwrite.extensions.jsonCast

/**
 * Organization
 */
data class Organization<T>(
    /**
     * Team ID.
     */
    @SerializedName("\$id")
    val id: String,

    /**
     * Team creation date in ISO 8601 format.
     */
    @SerializedName("\$createdAt")
    val createdAt: String,

    /**
     * Team update date in ISO 8601 format.
     */
    @SerializedName("\$updatedAt")
    val updatedAt: String,

    /**
     * Team name.
     */
    @SerializedName("name")
    val name: String,

    /**
     * Total number of team members.
     */
    @SerializedName("total")
    val total: Long,

    /**
     * Team preferences as a key-value object
     */
    @SerializedName("prefs")
    val prefs: Preferences<T>,

    /**
     * Project budget limit. Null when no budget is set.
     */
    @SerializedName("billingBudget")
    var billingBudget: Long?,

    /**
     * Project budget limit
     */
    @SerializedName("budgetAlerts")
    val budgetAlerts: List<Long>,

    /**
     * Organization roles whose confirmed members are emailed when a budget alert fires.
     */
    @SerializedName("budgetNotify")
    val budgetNotify: List<String>,

    /**
     * Budget alert percentages whose push notifications are critical.
     */
    @SerializedName("budgetCritical")
    val budgetCritical: List<Long>,

    /**
     * Whether code reviews keep running past the included review credits and bill the extra. When false, reviews stop at the allowance and no extra credits are billed.
     */
    @SerializedName("reviewCreditsOverage")
    val reviewCreditsOverage: Boolean,

    /**
     * Organization's billing plan ID.
     */
    @SerializedName("billingPlan")
    val billingPlan: String,

    /**
     * Organization's billing plan ID.
     */
    @SerializedName("billingPlanId")
    val billingPlanId: String,

    /**
     * Organization's billing plan.
     */
    @SerializedName("billingPlanDetails")
    val billingPlanDetails: BillingPlan,

    /**
     * Billing email set for the organization.
     */
    @SerializedName("billingEmail")
    val billingEmail: String,

    /**
     * Billing cycle start date.
     */
    @SerializedName("billingStartDate")
    var billingStartDate: String?,

    /**
     * Current invoice cycle start date.
     */
    @SerializedName("billingCurrentInvoiceDate")
    var billingCurrentInvoiceDate: String?,

    /**
     * Next invoice cycle start date.
     */
    @SerializedName("billingNextInvoiceDate")
    var billingNextInvoiceDate: String?,

    /**
     * Start date of trial.
     */
    @SerializedName("billingTrialStartDate")
    var billingTrialStartDate: String?,

    /**
     * Number of trial days.
     */
    @SerializedName("billingTrialDays")
    var billingTrialDays: Long?,

    /**
     * Current active aggregation id.
     */
    @SerializedName("billingAggregationId")
    var billingAggregationId: String?,

    /**
     * Current active aggregation id.
     */
    @SerializedName("billingInvoiceId")
    var billingInvoiceId: String?,

    /**
     * Default payment method.
     */
    @SerializedName("paymentMethodId")
    var paymentMethodId: String?,

    /**
     * Default payment method.
     */
    @SerializedName("billingAddressId")
    var billingAddressId: String?,

    /**
     * Backup payment method.
     */
    @SerializedName("backupPaymentMethodId")
    var backupPaymentMethodId: String?,

    /**
     * Team status.
     */
    @SerializedName("status")
    val status: String,

    /**
     * Remarks on team status.
     */
    @SerializedName("remarks")
    var remarks: String?,

    /**
     * Organization agreements
     */
    @SerializedName("agreementBAA")
    var agreementBAA: String?,

    /**
     * Program manager's name.
     */
    @SerializedName("programManagerName")
    var programManagerName: String?,

    /**
     * Program manager's calendar link.
     */
    @SerializedName("programManagerCalendar")
    var programManagerCalendar: String?,

    /**
     * Program's discord channel name.
     */
    @SerializedName("programDiscordChannelName")
    var programDiscordChannelName: String?,

    /**
     * Program's discord channel URL.
     */
    @SerializedName("programDiscordChannelUrl")
    var programDiscordChannelUrl: String?,

    /**
     * When the education plan ends, for an organization on it.
     */
    @SerializedName("educationExpiresAt")
    var educationExpiresAt: String?,

    /**
     * Billing limits reached
     */
    @SerializedName("billingLimits")
    var billingLimits: BillingLimits?,

    /**
     * Billing plan selected for downgrade.
     */
    @SerializedName("billingPlanDowngrade")
    var billingPlanDowngrade: String?,

    /**
     * Tax Id
     */
    @SerializedName("billingTaxId")
    var billingTaxId: String?,

    /**
     * Marked for deletion
     */
    @SerializedName("markedForDeletion")
    val markedForDeletion: Boolean,

    /**
     * Whether members on the organization's verified domains must reach it through single sign-on. Owners are exempt and can always sign in with any method.
     */
    @SerializedName("ssoRequired")
    val ssoRequired: Boolean,

    /**
     * Product with which the organization is associated (appwrite or imagine)
     */
    @SerializedName("platform")
    val platform: String,

    /**
     * Selected projects
     */
    @SerializedName("projects")
    val projects: List<String>,

) {
    fun toMap(): Map<String, Any?> = mapOf(
        "\$id" to id as Any,
        "\$createdAt" to createdAt as Any,
        "\$updatedAt" to updatedAt as Any,
        "name" to name as Any,
        "total" to total as Any,
        "prefs" to prefs.toMap() as Any,
        "billingBudget" to billingBudget as Any?,
        "budgetAlerts" to budgetAlerts as Any,
        "budgetNotify" to budgetNotify as Any,
        "budgetCritical" to budgetCritical as Any,
        "reviewCreditsOverage" to reviewCreditsOverage as Any,
        "billingPlan" to billingPlan as Any,
        "billingPlanId" to billingPlanId as Any,
        "billingPlanDetails" to billingPlanDetails.toMap() as Any,
        "billingEmail" to billingEmail as Any,
        "billingStartDate" to billingStartDate as Any?,
        "billingCurrentInvoiceDate" to billingCurrentInvoiceDate as Any?,
        "billingNextInvoiceDate" to billingNextInvoiceDate as Any?,
        "billingTrialStartDate" to billingTrialStartDate as Any?,
        "billingTrialDays" to billingTrialDays as Any?,
        "billingAggregationId" to billingAggregationId as Any?,
        "billingInvoiceId" to billingInvoiceId as Any?,
        "paymentMethodId" to paymentMethodId as Any?,
        "billingAddressId" to billingAddressId as Any?,
        "backupPaymentMethodId" to backupPaymentMethodId as Any?,
        "status" to status as Any,
        "remarks" to remarks as Any?,
        "agreementBAA" to agreementBAA as Any?,
        "programManagerName" to programManagerName as Any?,
        "programManagerCalendar" to programManagerCalendar as Any?,
        "programDiscordChannelName" to programDiscordChannelName as Any?,
        "programDiscordChannelUrl" to programDiscordChannelUrl as Any?,
        "educationExpiresAt" to educationExpiresAt as Any?,
        "billingLimits" to billingLimits?.toMap() as Any?,
        "billingPlanDowngrade" to billingPlanDowngrade as Any?,
        "billingTaxId" to billingTaxId as Any?,
        "markedForDeletion" to markedForDeletion as Any,
        "ssoRequired" to ssoRequired as Any,
        "platform" to platform as Any,
        "projects" to projects as Any,
    )

    companion object {
        operator fun invoke(
            id: String,
            createdAt: String,
            updatedAt: String,
            name: String,
            total: Long,
            prefs: Preferences<Map<String, Any>>,
            billingBudget: Long?,
            budgetAlerts: List<Long>,
            budgetNotify: List<String>,
            budgetCritical: List<Long>,
            reviewCreditsOverage: Boolean,
            billingPlan: String,
            billingPlanId: String,
            billingPlanDetails: BillingPlan,
            billingEmail: String,
            billingStartDate: String?,
            billingCurrentInvoiceDate: String?,
            billingNextInvoiceDate: String?,
            billingTrialStartDate: String?,
            billingTrialDays: Long?,
            billingAggregationId: String?,
            billingInvoiceId: String?,
            paymentMethodId: String?,
            billingAddressId: String?,
            backupPaymentMethodId: String?,
            status: String,
            remarks: String?,
            agreementBAA: String?,
            programManagerName: String?,
            programManagerCalendar: String?,
            programDiscordChannelName: String?,
            programDiscordChannelUrl: String?,
            educationExpiresAt: String?,
            billingLimits: BillingLimits?,
            billingPlanDowngrade: String?,
            billingTaxId: String?,
            markedForDeletion: Boolean,
            ssoRequired: Boolean,
            platform: String,
            projects: List<String>,
        ) = Organization<Map<String, Any>>(
            id,
            createdAt,
            updatedAt,
            name,
            total,
            prefs,
            billingBudget,
            budgetAlerts,
            budgetNotify,
            budgetCritical,
            reviewCreditsOverage,
            billingPlan,
            billingPlanId,
            billingPlanDetails,
            billingEmail,
            billingStartDate,
            billingCurrentInvoiceDate,
            billingNextInvoiceDate,
            billingTrialStartDate,
            billingTrialDays,
            billingAggregationId,
            billingInvoiceId,
            paymentMethodId,
            billingAddressId,
            backupPaymentMethodId,
            status,
            remarks,
            agreementBAA,
            programManagerName,
            programManagerCalendar,
            programDiscordChannelName,
            programDiscordChannelUrl,
            educationExpiresAt,
            billingLimits,
            billingPlanDowngrade,
            billingTaxId,
            markedForDeletion,
            ssoRequired,
            platform,
            projects,
        )

        @Suppress("UNCHECKED_CAST")
        fun <T> from(
            map: Map<String, Any>,
            nestedType: Class<T>
        ) = Organization<T>(
            id = (if (map.containsKey("\$id")) map["\$id"] else "") as String,
            createdAt = (if (map.containsKey("\$createdAt")) map["\$createdAt"] else "") as String,
            updatedAt = (if (map.containsKey("\$updatedAt")) map["\$updatedAt"] else "") as String,
            name = (if (map.containsKey("name")) map["name"] else "") as String,
            total = ((if (map.containsKey("total")) map["total"] else 0) as Number).toLong(),
            prefs = Preferences.from(map = map["prefs"] as Map<String, Any>, nestedType),
            billingBudget = (map["billingBudget"] as? Number)?.toLong(),
            budgetAlerts = (if (map.containsKey("budgetAlerts")) map["budgetAlerts"] else listOf<Any?>(75)) as List<Long>,
            budgetNotify = (if (map.containsKey("budgetNotify")) map["budgetNotify"] else listOf<Any?>("owner", "billing")) as List<String>,
            budgetCritical = (if (map.containsKey("budgetCritical")) map["budgetCritical"] else listOf<Any?>()) as List<Long>,
            reviewCreditsOverage = (if (map.containsKey("reviewCreditsOverage")) map["reviewCreditsOverage"] else true) as Boolean,
            billingPlan = (if (map.containsKey("billingPlan")) map["billingPlan"] else "tier-0") as String,
            billingPlanId = (if (map.containsKey("billingPlanId")) map["billingPlanId"] else "tier-0") as String,
            billingPlanDetails = BillingPlan.from(map = map["billingPlanDetails"] as Map<String, Any>),
            billingEmail = (if (map.containsKey("billingEmail")) map["billingEmail"] else "") as String,
            billingStartDate = map["billingStartDate"] as? String,
            billingCurrentInvoiceDate = map["billingCurrentInvoiceDate"] as? String,
            billingNextInvoiceDate = map["billingNextInvoiceDate"] as? String,
            billingTrialStartDate = map["billingTrialStartDate"] as? String,
            billingTrialDays = (map["billingTrialDays"] as? Number)?.toLong(),
            billingAggregationId = map["billingAggregationId"] as? String,
            billingInvoiceId = map["billingInvoiceId"] as? String,
            paymentMethodId = map["paymentMethodId"] as? String,
            billingAddressId = map["billingAddressId"] as? String,
            backupPaymentMethodId = map["backupPaymentMethodId"] as? String,
            status = (if (map.containsKey("status")) map["status"] else "draft") as String,
            remarks = map["remarks"] as? String,
            agreementBAA = map["agreementBAA"] as? String,
            programManagerName = map["programManagerName"] as? String,
            programManagerCalendar = map["programManagerCalendar"] as? String,
            programDiscordChannelName = map["programDiscordChannelName"] as? String,
            programDiscordChannelUrl = map["programDiscordChannelUrl"] as? String,
            educationExpiresAt = map["educationExpiresAt"] as? String,
            billingLimits = (map["billingLimits"] as? Map<String, Any>)?.let { BillingLimits.from(map = it) },
            billingPlanDowngrade = map["billingPlanDowngrade"] as? String,
            billingTaxId = map["billingTaxId"] as? String,
            markedForDeletion = (if (map.containsKey("markedForDeletion")) map["markedForDeletion"] else false) as Boolean,
            ssoRequired = (if (map.containsKey("ssoRequired")) map["ssoRequired"] else false) as Boolean,
            platform = (if (map.containsKey("platform")) map["platform"] else "appwrite") as String,
            projects = (if (map.containsKey("projects")) map["projects"] else listOf<Any?>()) as List<String>,
        )
    }
}
