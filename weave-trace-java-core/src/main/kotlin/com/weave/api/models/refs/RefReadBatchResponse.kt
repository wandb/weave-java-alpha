// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.refs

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
import kotlin.jvm.optionals.getOrNull

class RefReadBatchResponse
private constructor(
    private val vals: JsonField<List<JsonValue>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("vals") @ExcludeMissing vals: JsonField<List<JsonValue>> = JsonMissing.of()
    ) : this(vals, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun vals(): List<JsonValue> = vals.getRequired("vals")

    /**
     * Returns the raw JSON value of [vals].
     *
     * Unlike [vals], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vals") @ExcludeMissing fun _vals(): JsonField<List<JsonValue>> = vals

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
         * Returns a mutable builder for constructing an instance of [RefReadBatchResponse].
         *
         * The following fields are required:
         * ```java
         * .vals()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RefReadBatchResponse]. */
    class Builder internal constructor() {

        private var vals: JsonField<MutableList<JsonValue>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(refReadBatchResponse: RefReadBatchResponse) = apply {
            vals = refReadBatchResponse.vals.map { it.toMutableList() }
            additionalProperties = refReadBatchResponse.additionalProperties.toMutableMap()
        }

        fun vals(vals: List<JsonValue>) = vals(JsonField.of(vals))

        /**
         * Sets [Builder.vals] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vals] with a well-typed `List<JsonValue>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun vals(vals: JsonField<List<JsonValue>>) = apply {
            this.vals = vals.map { it.toMutableList() }
        }

        /**
         * Adds a single [JsonValue] to [vals].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addVal(val_: JsonValue) = apply {
            vals = (vals ?: JsonField.of(mutableListOf())).also { checkKnown("vals", it).add(val_) }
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
         * Returns an immutable instance of [RefReadBatchResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .vals()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): RefReadBatchResponse =
            RefReadBatchResponse(
                checkRequired("vals", vals).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): RefReadBatchResponse = apply {
        if (validated) {
            return@apply
        }

        vals()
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
    @JvmSynthetic internal fun validity(): Int = (vals.asKnown().getOrNull()?.size ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RefReadBatchResponse &&
            vals == other.vals &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(vals, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "RefReadBatchResponse{vals=$vals, additionalProperties=$additionalProperties}"
}
