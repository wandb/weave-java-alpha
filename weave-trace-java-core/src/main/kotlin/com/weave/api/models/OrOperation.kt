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
 * Logical OR. At least one condition must be true.
 *
 * Example: ` { "$or": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "a"}]}, {"$eq":
 * [{"$getField": "op_name"}, {"$literal": "b"}]} ] } `
 */
class OrOperation
private constructor(
    private val or: JsonField<List<Operation>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("\$or") @ExcludeMissing or: JsonField<List<Operation>> = JsonMissing.of()
    ) : this(or, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun or(): List<Operation> = or.getRequired("\$or")

    /**
     * Returns the raw JSON value of [or].
     *
     * Unlike [or], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("\$or") @ExcludeMissing fun _or(): JsonField<List<Operation>> = or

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
         * Returns a mutable builder for constructing an instance of [OrOperation].
         *
         * The following fields are required:
         * ```java
         * .or()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [OrOperation]. */
    class Builder internal constructor() {

        private var or: JsonField<MutableList<Operation>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(orOperation: OrOperation) = apply {
            or = orOperation.or.map { it.toMutableList() }
            additionalProperties = orOperation.additionalProperties.toMutableMap()
        }

        fun or(or: List<Operation>) = or(JsonField.of(or))

        /**
         * Sets [Builder.or] to an arbitrary JSON value.
         *
         * You should usually call [Builder.or] with a well-typed `List<Operation>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun or(or: JsonField<List<Operation>>) = apply { this.or = or.map { it.toMutableList() } }

        /**
         * Adds a single [Operation] to [Builder.or].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addOr(or: Operation) = apply {
            this.or =
                (this.or ?: JsonField.of(mutableListOf())).also { checkKnown("or", it).add(or) }
        }

        /** Alias for calling [addOr] with `Operation.ofLiteral(literal)`. */
        fun addOr(literal: LiteralOperation) = addOr(Operation.ofLiteral(literal))

        /** Alias for calling [addOr] with `Operation.ofGetFieldOperator(getFieldOperator)`. */
        fun addOr(getFieldOperator: GetFieldOperator) =
            addOr(Operation.ofGetFieldOperator(getFieldOperator))

        /** Alias for calling [addOr] with `Operation.ofConvert(convert)`. */
        fun addOr(convert: ConvertOperation) = addOr(Operation.ofConvert(convert))

        /** Alias for calling [addOr] with `Operation.ofAnd(and)`. */
        fun addOr(and: AndOperation) = addOr(Operation.ofAnd(and))

        /** Alias for calling [addOr] with `Operation.ofOr(or)`. */
        fun addOr(or: OrOperation) = addOr(Operation.ofOr(or))

        /** Alias for calling [addOr] with `Operation.ofNot(not)`. */
        fun addOr(not: NotOperation) = addOr(Operation.ofNot(not))

        /** Alias for calling [addOr] with `Operation.ofEq(eq)`. */
        fun addOr(eq: EqOperation) = addOr(Operation.ofEq(eq))

        /** Alias for calling [addOr] with `Operation.ofGt(gt)`. */
        fun addOr(gt: GtOperation) = addOr(Operation.ofGt(gt))

        /** Alias for calling [addOr] with `Operation.ofGte(gte)`. */
        fun addOr(gte: GteOperation) = addOr(Operation.ofGte(gte))

        /** Alias for calling [addOr] with `Operation.ofInOperation(inOperation)`. */
        fun addOr(inOperation: InOperation) = addOr(Operation.ofInOperation(inOperation))

        /** Alias for calling [addOr] with `Operation.ofContains(contains)`. */
        fun addOr(contains: ContainsOperation) = addOr(Operation.ofContains(contains))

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
         * Returns an immutable instance of [OrOperation].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .or()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): OrOperation =
            OrOperation(
                checkRequired("or", or).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): OrOperation = apply {
        if (validated) {
            return@apply
        }

        or().forEach { it.validate() }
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
    internal fun validity(): Int = (or.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is OrOperation &&
            or == other.or &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(or, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "OrOperation{or=$or, additionalProperties=$additionalProperties}"
}
