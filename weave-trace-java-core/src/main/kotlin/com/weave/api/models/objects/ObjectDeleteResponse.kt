// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.objects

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

class ObjectDeleteResponse
private constructor(
    private val numDeleted: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("num_deleted") @ExcludeMissing numDeleted: JsonField<Long> = JsonMissing.of()
    ) : this(numDeleted, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun numDeleted(): Long = numDeleted.getRequired("num_deleted")

    /**
     * Returns the raw JSON value of [numDeleted].
     *
     * Unlike [numDeleted], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("num_deleted") @ExcludeMissing fun _numDeleted(): JsonField<Long> = numDeleted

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
         * Returns a mutable builder for constructing an instance of [ObjectDeleteResponse].
         *
         * The following fields are required:
         * ```java
         * .numDeleted()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ObjectDeleteResponse]. */
    class Builder internal constructor() {

        private var numDeleted: JsonField<Long>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(objectDeleteResponse: ObjectDeleteResponse) = apply {
            numDeleted = objectDeleteResponse.numDeleted
            additionalProperties = objectDeleteResponse.additionalProperties.toMutableMap()
        }

        fun numDeleted(numDeleted: Long) = numDeleted(JsonField.of(numDeleted))

        /**
         * Sets [Builder.numDeleted] to an arbitrary JSON value.
         *
         * You should usually call [Builder.numDeleted] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun numDeleted(numDeleted: JsonField<Long>) = apply { this.numDeleted = numDeleted }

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
         * Returns an immutable instance of [ObjectDeleteResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .numDeleted()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ObjectDeleteResponse =
            ObjectDeleteResponse(
                checkRequired("numDeleted", numDeleted),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): ObjectDeleteResponse = apply {
        if (validated) {
            return@apply
        }

        numDeleted()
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
    @JvmSynthetic internal fun validity(): Int = (if (numDeleted.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ObjectDeleteResponse &&
            numDeleted == other.numDeleted &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(numDeleted, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ObjectDeleteResponse{numDeleted=$numDeleted, additionalProperties=$additionalProperties}"
}
