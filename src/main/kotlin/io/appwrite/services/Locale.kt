package io.appwrite.services

import io.appwrite.Client
import io.appwrite.enums.*
import io.appwrite.exceptions.AppwriteException
import io.appwrite.extensions.classOf
import io.appwrite.models.*
import okhttp3.Cookie
import java.io.File

/**
 * The Locale service allows you to customize your app based on your users' location.
 */
class Locale(client: Client) : Service(client) {
    /**
     * Get the current user location based on IP. Returns an object with user country code, country name, continent name, continent code, ip address and suggested currency. You can use the locale header to get the data in a supported language.
     *
     * ([IP Geolocation by DB-IP](https://db-ip.com))
     *
     * @return [io.appwrite.models.Locale]
     */
    @Throws(AppwriteException::class)
    suspend fun get(): io.appwrite.models.Locale {
        val apiPath = "/locale"
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Locale = {
            io.appwrite.models.Locale.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Locale::class.java,
            converter,
        )
    }

    /**
     * List of all locale codes in [ISO 639-1](https://en.wikipedia.org/wiki/List_of_ISO_639-1_codes).
     *
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: code, name
     * @return [io.appwrite.models.LocaleCodeList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listCodes(
        total: Boolean? = null,
        queries: List<String>? = null,
    ): io.appwrite.models.LocaleCodeList {
        val apiPath = "/locale/codes"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
            "queries" to queries,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.LocaleCodeList = {
            io.appwrite.models.LocaleCodeList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.LocaleCodeList::class.java,
            converter,
        )
    }

    /**
     * List of all continents. You can use the locale header to get the data in a supported language.
     *
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: name, code
     * @return [io.appwrite.models.ContinentList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listContinents(
        total: Boolean? = null,
        queries: List<String>? = null,
    ): io.appwrite.models.ContinentList {
        val apiPath = "/locale/continents"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
            "queries" to queries,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.ContinentList = {
            io.appwrite.models.ContinentList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.ContinentList::class.java,
            converter,
        )
    }

    /**
     * List of all countries. You can use the locale header to get the data in a supported language.
     *
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: name, code
     * @return [io.appwrite.models.CountryList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listCountries(
        total: Boolean? = null,
        queries: List<String>? = null,
    ): io.appwrite.models.CountryList {
        val apiPath = "/locale/countries"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
            "queries" to queries,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.CountryList = {
            io.appwrite.models.CountryList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.CountryList::class.java,
            converter,
        )
    }

    /**
     * List of all countries that are currently members of the EU. You can use the locale header to get the data in a supported language.
     *
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: name, code
     * @return [io.appwrite.models.CountryList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listCountriesEU(
        total: Boolean? = null,
        queries: List<String>? = null,
    ): io.appwrite.models.CountryList {
        val apiPath = "/locale/countries/eu"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
            "queries" to queries,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.CountryList = {
            io.appwrite.models.CountryList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.CountryList::class.java,
            converter,
        )
    }

    /**
     * List of all countries phone codes. You can use the locale header to get the data in a supported language.
     *
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: code, countryCode, countryName
     * @return [io.appwrite.models.PhoneList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listCountriesPhones(
        total: Boolean? = null,
        queries: List<String>? = null,
    ): io.appwrite.models.PhoneList {
        val apiPath = "/locale/countries/phones"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
            "queries" to queries,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.PhoneList = {
            io.appwrite.models.PhoneList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.PhoneList::class.java,
            converter,
        )
    }

    /**
     * List of all currencies, including currency symbol, name, plural, and decimal digits for all major and minor currencies. You can use the locale header to get the data in a supported language.
     *
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: symbol, name, symbolNative, decimalDigits, rounding, code, namePlural
     * @return [io.appwrite.models.CurrencyList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listCurrencies(
        total: Boolean? = null,
        queries: List<String>? = null,
    ): io.appwrite.models.CurrencyList {
        val apiPath = "/locale/currencies"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
            "queries" to queries,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.CurrencyList = {
            io.appwrite.models.CurrencyList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.CurrencyList::class.java,
            converter,
        )
    }

    /**
     * List of all languages classified by ISO 639-1 including 2-letter code, name in English, and name in the respective language.
     *
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: name, code, nativeName
     * @return [io.appwrite.models.LanguageList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listLanguages(
        total: Boolean? = null,
        queries: List<String>? = null,
    ): io.appwrite.models.LanguageList {
        val apiPath = "/locale/languages"
        val apiParams = mutableMapOf<String, Any?>(
            "total" to total,
            "queries" to queries,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.LanguageList = {
            io.appwrite.models.LanguageList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.LanguageList::class.java,
            converter,
        )
    }
}
