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
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Specification for the `$contains` operation.
 * - `input`: The string to search.
 * - `substr`: The substring to search for.
 * - `case_insensitive`: If true, match is case-insensitive.
 */
class ContainsSpec
private constructor(
    private val input: JsonField<Operation>,
    private val substr: JsonField<Operation>,
    private val caseInsensitive: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("input") @ExcludeMissing input: JsonField<Operation> = JsonMissing.of(),
        @JsonProperty("substr") @ExcludeMissing substr: JsonField<Operation> = JsonMissing.of(),
        @JsonProperty("case_insensitive")
        @ExcludeMissing
        caseInsensitive: JsonField<Boolean> = JsonMissing.of(),
    ) : this(input, substr, caseInsensitive, mutableMapOf())

    /**
     * Represents a constant value in the query language.
     *
     * This can be any standard JSON-serializable value.
     *
     * Example: ` {"$literal": "predict"} `
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun input(): Operation = input.getRequired("input")

    /**
     * Represents a constant value in the query language.
     *
     * This can be any standard JSON-serializable value.
     *
     * Example: ` {"$literal": "predict"} `
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun substr(): Operation = substr.getRequired("substr")

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun caseInsensitive(): Optional<Boolean> = caseInsensitive.getOptional("case_insensitive")

    /**
     * Returns the raw JSON value of [input].
     *
     * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("input") @ExcludeMissing fun _input(): JsonField<Operation> = input

    /**
     * Returns the raw JSON value of [substr].
     *
     * Unlike [substr], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("substr") @ExcludeMissing fun _substr(): JsonField<Operation> = substr

    /**
     * Returns the raw JSON value of [caseInsensitive].
     *
     * Unlike [caseInsensitive], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("case_insensitive")
    @ExcludeMissing
    fun _caseInsensitive(): JsonField<Boolean> = caseInsensitive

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
         * Returns a mutable builder for constructing an instance of [ContainsSpec].
         *
         * The following fields are required:
         * ```java
         * .input()
         * .substr()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ContainsSpec]. */
    class Builder internal constructor() {

        private var input: JsonField<Operation>? = null
        private var substr: JsonField<Operation>? = null
        private var caseInsensitive: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(containsSpec: ContainsSpec) = apply {
            input = containsSpec.input
            substr = containsSpec.substr
            caseInsensitive = containsSpec.caseInsensitive
            additionalProperties = containsSpec.additionalProperties.toMutableMap()
        }

        /**
         * Represents a constant value in the query language.
         *
         * This can be any standard JSON-serializable value.
         *
         * Example: ` {"$literal": "predict"} `
         */
        fun input(input: Operation) = input(JsonField.of(input))

        /**
         * Sets [Builder.input] to an arbitrary JSON value.
         *
         * You should usually call [Builder.input] with a well-typed [Operation] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun input(input: JsonField<Operation>) = apply { this.input = input }

        /** Alias for calling [input] with `Operation.ofLiteral(literal)`. */
        fun input(literal: LiteralOperation) = input(Operation.ofLiteral(literal))

        /** Alias for calling [input] with `Operation.ofGetFieldOperator(getFieldOperator)`. */
        fun input(getFieldOperator: GetFieldOperator) =
            input(Operation.ofGetFieldOperator(getFieldOperator))

        /** Alias for calling [input] with `Operation.ofConvert(convert)`. */
        fun input(convert: ConvertOperation) = input(Operation.ofConvert(convert))

        /** Alias for calling [input] with `Operation.ofAnd(and)`. */
        fun input(and: AndOperation) = input(Operation.ofAnd(and))

        /** Alias for calling [input] with `Operation.ofOr(or)`. */
        fun input(or: OrOperation) = input(Operation.ofOr(or))

        /** Alias for calling [input] with `Operation.ofNot(not)`. */
        fun input(not: NotOperation) = input(Operation.ofNot(not))

        /** Alias for calling [input] with `Operation.ofEq(eq)`. */
        fun input(eq: EqOperation) = input(Operation.ofEq(eq))

        /** Alias for calling [input] with `Operation.ofGt(gt)`. */
        fun input(gt: GtOperation) = input(Operation.ofGt(gt))

        /** Alias for calling [input] with `Operation.ofGte(gte)`. */
        fun input(gte: GteOperation) = input(Operation.ofGte(gte))

        /** Alias for calling [input] with `Operation.ofInOperation(inOperation)`. */
        fun input(inOperation: InOperation) = input(Operation.ofInOperation(inOperation))

        /** Alias for calling [input] with `Operation.ofContains(contains)`. */
        fun input(contains: ContainsOperation) = input(Operation.ofContains(contains))

        /**
         * Represents a constant value in the query language.
         *
         * This can be any standard JSON-serializable value.
         *
         * Example: ` {"$literal": "predict"} `
         */
        fun substr(substr: Operation) = substr(JsonField.of(substr))

        /**
         * Sets [Builder.substr] to an arbitrary JSON value.
         *
         * You should usually call [Builder.substr] with a well-typed [Operation] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun substr(substr: JsonField<Operation>) = apply { this.substr = substr }

        /** Alias for calling [substr] with `Operation.ofLiteral(literal)`. */
        fun substr(literal: LiteralOperation) = substr(Operation.ofLiteral(literal))

        /** Alias for calling [substr] with `Operation.ofGetFieldOperator(getFieldOperator)`. */
        fun substr(getFieldOperator: GetFieldOperator) =
            substr(Operation.ofGetFieldOperator(getFieldOperator))

        /** Alias for calling [substr] with `Operation.ofConvert(convert)`. */
        fun substr(convert: ConvertOperation) = substr(Operation.ofConvert(convert))

        /** Alias for calling [substr] with `Operation.ofAnd(and)`. */
        fun substr(and: AndOperation) = substr(Operation.ofAnd(and))

        /** Alias for calling [substr] with `Operation.ofOr(or)`. */
        fun substr(or: OrOperation) = substr(Operation.ofOr(or))

        /** Alias for calling [substr] with `Operation.ofNot(not)`. */
        fun substr(not: NotOperation) = substr(Operation.ofNot(not))

        /** Alias for calling [substr] with `Operation.ofEq(eq)`. */
        fun substr(eq: EqOperation) = substr(Operation.ofEq(eq))

        /** Alias for calling [substr] with `Operation.ofGt(gt)`. */
        fun substr(gt: GtOperation) = substr(Operation.ofGt(gt))

        /** Alias for calling [substr] with `Operation.ofGte(gte)`. */
        fun substr(gte: GteOperation) = substr(Operation.ofGte(gte))

        /** Alias for calling [substr] with `Operation.ofInOperation(inOperation)`. */
        fun substr(inOperation: InOperation) = substr(Operation.ofInOperation(inOperation))

        /** Alias for calling [substr] with `Operation.ofContains(contains)`. */
        fun substr(contains: ContainsOperation) = substr(Operation.ofContains(contains))

        fun caseInsensitive(caseInsensitive: Boolean?) =
            caseInsensitive(JsonField.ofNullable(caseInsensitive))

        /**
         * Alias for [Builder.caseInsensitive].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun caseInsensitive(caseInsensitive: Boolean) = caseInsensitive(caseInsensitive as Boolean?)

        /** Alias for calling [Builder.caseInsensitive] with `caseInsensitive.orElse(null)`. */
        fun caseInsensitive(caseInsensitive: Optional<Boolean>) =
            caseInsensitive(caseInsensitive.getOrNull())

        /**
         * Sets [Builder.caseInsensitive] to an arbitrary JSON value.
         *
         * You should usually call [Builder.caseInsensitive] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun caseInsensitive(caseInsensitive: JsonField<Boolean>) = apply {
            this.caseInsensitive = caseInsensitive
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
         * Returns an immutable instance of [ContainsSpec].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .input()
         * .substr()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ContainsSpec =
            ContainsSpec(
                checkRequired("input", input),
                checkRequired("substr", substr),
                caseInsensitive,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): ContainsSpec = apply {
        if (validated) {
            return@apply
        }

        input().validate()
        substr().validate()
        caseInsensitive()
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
        (input.asKnown().getOrNull()?.validity() ?: 0) +
            (substr.asKnown().getOrNull()?.validity() ?: 0) +
            (if (caseInsensitive.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ContainsSpec &&
            input == other.input &&
            substr == other.substr &&
            caseInsensitive == other.caseInsensitive &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(input, substr, caseInsensitive, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ContainsSpec{input=$input, substr=$substr, caseInsensitive=$caseInsensitive, additionalProperties=$additionalProperties}"
}
