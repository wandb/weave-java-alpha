// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.weave.api.core.Enum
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
 * Specifies conversion details for `$convert`.
 * - `input`: The operand to convert.
 * - `to`: The type to convert to.
 */
class ConvertSpec
private constructor(
    private val input: JsonField<Operation>,
    private val to: JsonField<To>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("input") @ExcludeMissing input: JsonField<Operation> = JsonMissing.of(),
        @JsonProperty("to") @ExcludeMissing to: JsonField<To> = JsonMissing.of(),
    ) : this(input, to, mutableMapOf())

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
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun to(): To = to.getRequired("to")

    /**
     * Returns the raw JSON value of [input].
     *
     * Unlike [input], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("input") @ExcludeMissing fun _input(): JsonField<Operation> = input

    /**
     * Returns the raw JSON value of [to].
     *
     * Unlike [to], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("to") @ExcludeMissing fun _to(): JsonField<To> = to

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
         * Returns a mutable builder for constructing an instance of [ConvertSpec].
         *
         * The following fields are required:
         * ```java
         * .input()
         * .to()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ConvertSpec]. */
    class Builder internal constructor() {

        private var input: JsonField<Operation>? = null
        private var to: JsonField<To>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(convertSpec: ConvertSpec) = apply {
            input = convertSpec.input
            to = convertSpec.to
            additionalProperties = convertSpec.additionalProperties.toMutableMap()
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

        fun to(to: To) = to(JsonField.of(to))

        /**
         * Sets [Builder.to] to an arbitrary JSON value.
         *
         * You should usually call [Builder.to] with a well-typed [To] value instead. This method is
         * primarily for setting the field to an undocumented or not yet supported value.
         */
        fun to(to: JsonField<To>) = apply { this.to = to }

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
         * Returns an immutable instance of [ConvertSpec].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .input()
         * .to()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ConvertSpec =
            ConvertSpec(
                checkRequired("input", input),
                checkRequired("to", to),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): ConvertSpec = apply {
        if (validated) {
            return@apply
        }

        input().validate()
        to().validate()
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
        (input.asKnown().getOrNull()?.validity() ?: 0) + (to.asKnown().getOrNull()?.validity() ?: 0)

    class To @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val DOUBLE = of("double")

            @JvmField val STRING = of("string")

            @JvmField val INT = of("int")

            @JvmField val BOOL = of("bool")

            @JvmField val EXISTS = of("exists")

            @JvmStatic fun of(value: String) = To(JsonField.of(value))
        }

        /** An enum containing [To]'s known values. */
        enum class Known {
            DOUBLE,
            STRING,
            INT,
            BOOL,
            EXISTS,
        }

        /**
         * An enum containing [To]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [To] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DOUBLE,
            STRING,
            INT,
            BOOL,
            EXISTS,
            /** An enum member indicating that [To] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                DOUBLE -> Value.DOUBLE
                STRING -> Value.STRING
                INT -> Value.INT
                BOOL -> Value.BOOL
                EXISTS -> Value.EXISTS
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws WeaveTraceInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                DOUBLE -> Known.DOUBLE
                STRING -> Known.STRING
                INT -> Known.INT
                BOOL -> Known.BOOL
                EXISTS -> Known.EXISTS
                else -> throw WeaveTraceInvalidDataException("Unknown To: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws WeaveTraceInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                WeaveTraceInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        fun validate(): To = apply {
            if (validated) {
                return@apply
            }

            known()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is To && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ConvertSpec &&
            input == other.input &&
            to == other.to &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(input, to, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ConvertSpec{input=$input, to=$to, additionalProperties=$additionalProperties}"
}
