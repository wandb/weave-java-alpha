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
import com.weave.api.core.checkKnown
import com.weave.api.core.checkRequired
import com.weave.api.core.toImmutable
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/**
 * Equality check between two operands.
 *
 * Example: ` { "$eq": [{"$getField": "op_name"}, {"$literal": "predict"}] } `
 */
class EqOperation
private constructor(
    private val eq: JsonField<List<Operation>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("\$eq") @ExcludeMissing eq: JsonField<List<Operation>> = JsonMissing.of()
    ) : this(eq, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun eq(): List<Operation> = eq.getRequired("\$eq")

    /**
     * Returns the raw JSON value of [eq].
     *
     * Unlike [eq], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("\$eq") @ExcludeMissing fun _eq(): JsonField<List<Operation>> = eq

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
         * Returns a mutable builder for constructing an instance of [EqOperation].
         *
         * The following fields are required:
         * ```java
         * .eq()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [EqOperation]. */
    class Builder internal constructor() {

        private var eq: JsonField<MutableList<Operation>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(eqOperation: EqOperation) = apply {
            eq = eqOperation.eq.map { it.toMutableList() }
            additionalProperties = eqOperation.additionalProperties.toMutableMap()
        }

        fun eq(eq: List<Operation>) = eq(JsonField.of(eq))

        /**
         * Sets [Builder.eq] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eq] with a well-typed `List<Operation>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun eq(eq: JsonField<List<Operation>>) = apply { this.eq = eq.map { it.toMutableList() } }

        /**
         * Adds a single [Operation] to [Builder.eq].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEq(eq: Operation) = apply {
            this.eq =
                (this.eq ?: JsonField.of(mutableListOf())).also { checkKnown("eq", it).add(eq) }
        }

        /** Alias for calling [addEq] with `Operation.ofLiteral(literal)`. */
        fun addEq(literal: LiteralOperation) = addEq(Operation.ofLiteral(literal))

        /** Alias for calling [addEq] with `Operation.ofGetFieldOperator(getFieldOperator)`. */
        fun addEq(getFieldOperator: GetFieldOperator) =
            addEq(Operation.ofGetFieldOperator(getFieldOperator))

        /** Alias for calling [addEq] with `Operation.ofConvert(convert)`. */
        fun addEq(convert: ConvertOperation) = addEq(Operation.ofConvert(convert))

        /** Alias for calling [addEq] with `Operation.ofAnd(and)`. */
        fun addEq(and: AndOperation) = addEq(Operation.ofAnd(and))

        /** Alias for calling [addEq] with `Operation.ofOr(or)`. */
        fun addEq(or: OrOperation) = addEq(Operation.ofOr(or))

        /** Alias for calling [addEq] with `Operation.ofNot(not)`. */
        fun addEq(not: NotOperation) = addEq(Operation.ofNot(not))

        /** Alias for calling [addEq] with `Operation.ofEq(eq)`. */
        fun addEq(eq: EqOperation) = addEq(Operation.ofEq(eq))

        /** Alias for calling [addEq] with `Operation.ofGt(gt)`. */
        fun addEq(gt: GtOperation) = addEq(Operation.ofGt(gt))

        /** Alias for calling [addEq] with `Operation.ofGte(gte)`. */
        fun addEq(gte: GteOperation) = addEq(Operation.ofGte(gte))

        /** Alias for calling [addEq] with `Operation.ofInOperation(inOperation)`. */
        fun addEq(inOperation: InOperation) = addEq(Operation.ofInOperation(inOperation))

        /** Alias for calling [addEq] with `Operation.ofContains(contains)`. */
        fun addEq(contains: ContainsOperation) = addEq(Operation.ofContains(contains))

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
         * Returns an immutable instance of [EqOperation].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .eq()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): EqOperation =
            EqOperation(
                checkRequired("eq", eq).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): EqOperation = apply {
        if (validated) {
            return@apply
        }

        eq().forEach { it.validate() }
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
    internal fun validity(): Int = (eq.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is EqOperation &&
            eq == other.eq &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(eq, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "EqOperation{eq=$eq, additionalProperties=$additionalProperties}"
}
