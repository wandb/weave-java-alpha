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
 * Logical AND. All conditions must evaluate to true.
 *
 * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]}, {"$gt":
 * [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
 */
class AndOperation
private constructor(
    private val and: JsonField<List<Operation>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("\$and") @ExcludeMissing and: JsonField<List<Operation>> = JsonMissing.of()
    ) : this(and, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun and(): List<Operation> = and.getRequired("\$and")

    /**
     * Returns the raw JSON value of [and].
     *
     * Unlike [and], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("\$and") @ExcludeMissing fun _and(): JsonField<List<Operation>> = and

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
         * Returns a mutable builder for constructing an instance of [AndOperation].
         *
         * The following fields are required:
         * ```java
         * .and()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AndOperation]. */
    class Builder internal constructor() {

        private var and: JsonField<MutableList<Operation>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(andOperation: AndOperation) = apply {
            and = andOperation.and.map { it.toMutableList() }
            additionalProperties = andOperation.additionalProperties.toMutableMap()
        }

        fun and(and: List<Operation>) = and(JsonField.of(and))

        /**
         * Sets [Builder.and] to an arbitrary JSON value.
         *
         * You should usually call [Builder.and] with a well-typed `List<Operation>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun and(and: JsonField<List<Operation>>) = apply {
            this.and = and.map { it.toMutableList() }
        }

        /**
         * Adds a single [Operation] to [Builder.and].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAnd(and: Operation) = apply {
            this.and =
                (this.and ?: JsonField.of(mutableListOf())).also { checkKnown("and", it).add(and) }
        }

        /** Alias for calling [addAnd] with `Operation.ofLiteral(literal)`. */
        fun addAnd(literal: LiteralOperation) = addAnd(Operation.ofLiteral(literal))

        /** Alias for calling [addAnd] with `Operation.ofGetFieldOperator(getFieldOperator)`. */
        fun addAnd(getFieldOperator: GetFieldOperator) =
            addAnd(Operation.ofGetFieldOperator(getFieldOperator))

        /** Alias for calling [addAnd] with `Operation.ofConvert(convert)`. */
        fun addAnd(convert: ConvertOperation) = addAnd(Operation.ofConvert(convert))

        /** Alias for calling [addAnd] with `Operation.ofAnd(and)`. */
        fun addAnd(and: AndOperation) = addAnd(Operation.ofAnd(and))

        /** Alias for calling [addAnd] with `Operation.ofOr(or)`. */
        fun addAnd(or: OrOperation) = addAnd(Operation.ofOr(or))

        /** Alias for calling [addAnd] with `Operation.ofNot(not)`. */
        fun addAnd(not: NotOperation) = addAnd(Operation.ofNot(not))

        /** Alias for calling [addAnd] with `Operation.ofEq(eq)`. */
        fun addAnd(eq: EqOperation) = addAnd(Operation.ofEq(eq))

        /** Alias for calling [addAnd] with `Operation.ofGt(gt)`. */
        fun addAnd(gt: GtOperation) = addAnd(Operation.ofGt(gt))

        /** Alias for calling [addAnd] with `Operation.ofGte(gte)`. */
        fun addAnd(gte: GteOperation) = addAnd(Operation.ofGte(gte))

        /** Alias for calling [addAnd] with `Operation.ofInOperation(inOperation)`. */
        fun addAnd(inOperation: InOperation) = addAnd(Operation.ofInOperation(inOperation))

        /** Alias for calling [addAnd] with `Operation.ofContains(contains)`. */
        fun addAnd(contains: ContainsOperation) = addAnd(Operation.ofContains(contains))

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
         * Returns an immutable instance of [AndOperation].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .and()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AndOperation =
            AndOperation(
                checkRequired("and", and).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): AndOperation = apply {
        if (validated) {
            return@apply
        }

        and().forEach { it.validate() }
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
    internal fun validity(): Int = (and.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AndOperation &&
            and == other.and &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(and, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "AndOperation{and=$and, additionalProperties=$additionalProperties}"
}
