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
 * Case-insensitive substring match.
 *
 * Not part of MongoDB. Weave-specific addition.
 *
 * Example: ` { "$contains": { "input": {"$getField": "display_name"}, "substr": {"$literal":
 * "llm"}, "case_insensitive": true } } `
 */
class ContainsOperation
private constructor(
    private val contains: JsonField<ContainsSpec>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("\$contains")
        @ExcludeMissing
        contains: JsonField<ContainsSpec> = JsonMissing.of()
    ) : this(contains, mutableMapOf())

    /**
     * Specification for the `$contains` operation.
     * - `input`: The string to search.
     * - `substr`: The substring to search for.
     * - `case_insensitive`: If true, match is case-insensitive.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun contains(): ContainsSpec = contains.getRequired("\$contains")

    /**
     * Returns the raw JSON value of [contains].
     *
     * Unlike [contains], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("\$contains") @ExcludeMissing fun _contains(): JsonField<ContainsSpec> = contains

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
         * Returns a mutable builder for constructing an instance of [ContainsOperation].
         *
         * The following fields are required:
         * ```java
         * .contains()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ContainsOperation]. */
    class Builder internal constructor() {

        private var contains: JsonField<ContainsSpec>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(containsOperation: ContainsOperation) = apply {
            contains = containsOperation.contains
            additionalProperties = containsOperation.additionalProperties.toMutableMap()
        }

        /**
         * Specification for the `$contains` operation.
         * - `input`: The string to search.
         * - `substr`: The substring to search for.
         * - `case_insensitive`: If true, match is case-insensitive.
         */
        fun contains(contains: ContainsSpec) = contains(JsonField.of(contains))

        /**
         * Sets [Builder.contains] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contains] with a well-typed [ContainsSpec] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun contains(contains: JsonField<ContainsSpec>) = apply { this.contains = contains }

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
         * Returns an immutable instance of [ContainsOperation].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .contains()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ContainsOperation =
            ContainsOperation(
                checkRequired("contains", contains),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): ContainsOperation = apply {
        if (validated) {
            return@apply
        }

        contains().validate()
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
    @JvmSynthetic internal fun validity(): Int = (contains.asKnown().getOrNull()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ContainsOperation &&
            contains == other.contains &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(contains, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ContainsOperation{contains=$contains, additionalProperties=$additionalProperties}"
}
