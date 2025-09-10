// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.tables

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.weave.api.core.ExcludeMissing
import com.weave.api.core.JsonField
import com.weave.api.core.JsonMissing
import com.weave.api.core.JsonValue
import com.weave.api.core.checkKnown
import com.weave.api.core.checkRequired
import com.weave.api.core.toImmutable
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class TableCreateResponse
private constructor(
    private val digest: JsonField<String>,
    private val rowDigests: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("digest") @ExcludeMissing digest: JsonField<String> = JsonMissing.of(),
        @JsonProperty("row_digests")
        @ExcludeMissing
        rowDigests: JsonField<List<String>> = JsonMissing.of(),
    ) : this(digest, rowDigests, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun digest(): String = digest.getRequired("digest")

    /**
     * The digests of the rows that were created
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rowDigests(): Optional<List<String>> = rowDigests.getOptional("row_digests")

    /**
     * Returns the raw JSON value of [digest].
     *
     * Unlike [digest], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("digest") @ExcludeMissing fun _digest(): JsonField<String> = digest

    /**
     * Returns the raw JSON value of [rowDigests].
     *
     * Unlike [rowDigests], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("row_digests")
    @ExcludeMissing
    fun _rowDigests(): JsonField<List<String>> = rowDigests

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [TableCreateResponse].
         *
         * The following fields are required:
         * ```java
         * .digest()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TableCreateResponse]. */
    class Builder internal constructor() {

        private var digest: JsonField<String>? = null
        private var rowDigests: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(tableCreateResponse: TableCreateResponse) = apply {
            digest = tableCreateResponse.digest
            rowDigests = tableCreateResponse.rowDigests.map { it.toMutableList() }
            additionalProperties = tableCreateResponse.additionalProperties.toMutableMap()
        }

        fun digest(digest: String) = digest(JsonField.of(digest))

        /**
         * Sets [Builder.digest] to an arbitrary JSON value.
         *
         * You should usually call [Builder.digest] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun digest(digest: JsonField<String>) = apply { this.digest = digest }

        /** The digests of the rows that were created */
        fun rowDigests(rowDigests: List<String>) = rowDigests(JsonField.of(rowDigests))

        /**
         * Sets [Builder.rowDigests] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rowDigests] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun rowDigests(rowDigests: JsonField<List<String>>) = apply {
            this.rowDigests = rowDigests.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [rowDigests].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRowDigest(rowDigest: String) = apply {
            rowDigests =
                (rowDigests ?: JsonField.of(mutableListOf())).also {
                    checkKnown("rowDigests", it).add(rowDigest)
                }
        }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [TableCreateResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .digest()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): TableCreateResponse =
            TableCreateResponse(
                checkRequired("digest", digest),
                (rowDigests ?: JsonMissing.of()).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): TableCreateResponse = apply {
        if (validated) {
            return@apply
        }

        digest()
        rowDigests()
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: WeaveTraceInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (digest.asKnown().isPresent) 1 else 0) + (rowDigests.asKnown().getOrNull()?.size ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TableCreateResponse &&
            digest == other.digest &&
            rowDigests == other.rowDigests &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(digest, rowDigests, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TableCreateResponse{digest=$digest, rowDigests=$rowDigests, additionalProperties=$additionalProperties}"
}
