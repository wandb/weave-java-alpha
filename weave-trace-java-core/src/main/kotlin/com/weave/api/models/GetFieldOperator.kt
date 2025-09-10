// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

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

/**
 * Access a field on the traced call.
 *
 * Supports dot notation for nested access, e.g. `summary.usage.tokens`.
 *
 * Only works on fields present in the `CallSchema`, including:
 * - Top-level fields like `op_name`, `trace_id`, `started_at`
 * - Nested fields like `inputs.input_name`, `summary.usage.tokens`, etc.
 *
 * Example: ` {"$getField": "op_name"} `
 */
class GetFieldOperator
private constructor(
    private val getField: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("\$getField") @ExcludeMissing getField: JsonField<String> = JsonMissing.of()
    ) : this(getField, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun getField(): String = getField.getRequired("\$getField")

    /**
     * Returns the raw JSON value of [getField].
     *
     * Unlike [getField], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("\$getField") @ExcludeMissing fun _getField(): JsonField<String> = getField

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
         * Returns a mutable builder for constructing an instance of [GetFieldOperator].
         *
         * The following fields are required:
         * ```java
         * .getField()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [GetFieldOperator]. */
    class Builder internal constructor() {

        private var getField: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(getFieldOperator: GetFieldOperator) = apply {
            getField = getFieldOperator.getField
            additionalProperties = getFieldOperator.additionalProperties.toMutableMap()
        }

        fun getField(getField: String) = getField(JsonField.of(getField))

        /**
         * Sets [Builder.getField] to an arbitrary JSON value.
         *
         * You should usually call [Builder.getField] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun getField(getField: JsonField<String>) = apply { this.getField = getField }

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
         * Returns an immutable instance of [GetFieldOperator].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .getField()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): GetFieldOperator =
            GetFieldOperator(
                checkRequired("getField", getField),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): GetFieldOperator = apply {
        if (validated) {
            return@apply
        }

        getField()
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
    @JvmSynthetic internal fun validity(): Int = (if (getField.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is GetFieldOperator &&
            getField == other.getField &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(getField, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "GetFieldOperator{getField=$getField, additionalProperties=$additionalProperties}"
}
