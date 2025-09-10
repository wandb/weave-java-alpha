// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.weave.api.core.ExcludeMissing
import com.weave.api.core.JsonField
import com.weave.api.core.JsonMissing
import com.weave.api.core.JsonValue
import com.weave.api.core.checkRequired
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class CallQueryStatsResponse
private constructor(
    private val count: JsonField<Long>,
    private val totalStorageSizeBytes: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("count") @ExcludeMissing count: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("total_storage_size_bytes")
        @ExcludeMissing
        totalStorageSizeBytes: JsonField<Long> = JsonMissing.of(),
    ) : this(count, totalStorageSizeBytes, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun count(): Long = count.getRequired("count")

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun totalStorageSizeBytes(): Optional<Long> =
        totalStorageSizeBytes.getOptional("total_storage_size_bytes")

    /**
     * Returns the raw JSON value of [count].
     *
     * Unlike [count], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("count") @ExcludeMissing fun _count(): JsonField<Long> = count

    /**
     * Returns the raw JSON value of [totalStorageSizeBytes].
     *
     * Unlike [totalStorageSizeBytes], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("total_storage_size_bytes")
    @ExcludeMissing
    fun _totalStorageSizeBytes(): JsonField<Long> = totalStorageSizeBytes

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
         * Returns a mutable builder for constructing an instance of [CallQueryStatsResponse].
         *
         * The following fields are required:
         * ```java
         * .count()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CallQueryStatsResponse]. */
    class Builder internal constructor() {

        private var count: JsonField<Long>? = null
        private var totalStorageSizeBytes: JsonField<Long> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(callQueryStatsResponse: CallQueryStatsResponse) = apply {
            count = callQueryStatsResponse.count
            totalStorageSizeBytes = callQueryStatsResponse.totalStorageSizeBytes
            additionalProperties = callQueryStatsResponse.additionalProperties.toMutableMap()
        }

        fun count(count: Long) = count(JsonField.of(count))

        /**
         * Sets [Builder.count] to an arbitrary JSON value.
         *
         * You should usually call [Builder.count] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun count(count: JsonField<Long>) = apply { this.count = count }

        fun totalStorageSizeBytes(totalStorageSizeBytes: Long?) =
            totalStorageSizeBytes(JsonField.ofNullable(totalStorageSizeBytes))

        /**
         * Alias for [Builder.totalStorageSizeBytes].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun totalStorageSizeBytes(totalStorageSizeBytes: Long) =
            totalStorageSizeBytes(totalStorageSizeBytes as Long?)

        /**
         * Alias for calling [Builder.totalStorageSizeBytes] with
         * `totalStorageSizeBytes.orElse(null)`.
         */
        fun totalStorageSizeBytes(totalStorageSizeBytes: Optional<Long>) =
            totalStorageSizeBytes(totalStorageSizeBytes.getOrNull())

        /**
         * Sets [Builder.totalStorageSizeBytes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.totalStorageSizeBytes] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun totalStorageSizeBytes(totalStorageSizeBytes: JsonField<Long>) = apply {
            this.totalStorageSizeBytes = totalStorageSizeBytes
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
         * Returns an immutable instance of [CallQueryStatsResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .count()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CallQueryStatsResponse =
            CallQueryStatsResponse(
                checkRequired("count", count),
                totalStorageSizeBytes,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): CallQueryStatsResponse = apply {
        if (validated) {
            return@apply
        }

        count()
        totalStorageSizeBytes()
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
        (if (count.asKnown().isPresent) 1 else 0) +
            (if (totalStorageSizeBytes.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CallQueryStatsResponse &&
            count == other.count &&
            totalStorageSizeBytes == other.totalStorageSizeBytes &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(count, totalStorageSizeBytes, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CallQueryStatsResponse{count=$count, totalStorageSizeBytes=$totalStorageSizeBytes, additionalProperties=$additionalProperties}"
}
