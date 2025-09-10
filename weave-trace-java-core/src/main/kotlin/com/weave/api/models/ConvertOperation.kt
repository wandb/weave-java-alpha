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
import kotlin.jvm.optionals.getOrNull

/**
 * Convert the input value to a specific type (e.g., `int`, `bool`, `string`).
 *
 * Example: ` { "$convert": { "input": {"$getField": "inputs.value"}, "to": "int" } } `
 */
class ConvertOperation
private constructor(
    private val convert: JsonField<ConvertSpec>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("\$convert")
        @ExcludeMissing
        convert: JsonField<ConvertSpec> = JsonMissing.of()
    ) : this(convert, mutableMapOf())

    /**
     * Specifies conversion details for `$convert`.
     * - `input`: The operand to convert.
     * - `to`: The type to convert to.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun convert(): ConvertSpec = convert.getRequired("\$convert")

    /**
     * Returns the raw JSON value of [convert].
     *
     * Unlike [convert], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("\$convert") @ExcludeMissing fun _convert(): JsonField<ConvertSpec> = convert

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
         * Returns a mutable builder for constructing an instance of [ConvertOperation].
         *
         * The following fields are required:
         * ```java
         * .convert()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ConvertOperation]. */
    class Builder internal constructor() {

        private var convert: JsonField<ConvertSpec>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(convertOperation: ConvertOperation) = apply {
            convert = convertOperation.convert
            additionalProperties = convertOperation.additionalProperties.toMutableMap()
        }

        /**
         * Specifies conversion details for `$convert`.
         * - `input`: The operand to convert.
         * - `to`: The type to convert to.
         */
        fun convert(convert: ConvertSpec) = convert(JsonField.of(convert))

        /**
         * Sets [Builder.convert] to an arbitrary JSON value.
         *
         * You should usually call [Builder.convert] with a well-typed [ConvertSpec] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun convert(convert: JsonField<ConvertSpec>) = apply { this.convert = convert }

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
         * Returns an immutable instance of [ConvertOperation].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .convert()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ConvertOperation =
            ConvertOperation(checkRequired("convert", convert), additionalProperties.toMutableMap())
    }

    private var validated: Boolean = false

    fun validate(): ConvertOperation = apply {
        if (validated) {
            return@apply
        }

        convert().validate()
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
    @JvmSynthetic internal fun validity(): Int = (convert.asKnown().getOrNull()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ConvertOperation &&
            convert == other.convert &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(convert, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ConvertOperation{convert=$convert, additionalProperties=$additionalProperties}"
}
