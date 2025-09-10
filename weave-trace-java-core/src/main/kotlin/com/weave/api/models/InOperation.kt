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
 * Membership check.
 *
 * Returns true if the left operand is in the list provided as the second operand.
 *
 * Example: ` { "$in":
 * [ {"$getField": "op_name"}, [{"$literal": "predict"}, {"$literal": "generate"}] ] } `
 */
class InOperation
private constructor(
    private val in_: JsonField<List<Operation>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("\$in") @ExcludeMissing in_: JsonField<List<Operation>> = JsonMissing.of()
    ) : this(in_, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun in_(): List<Operation> = in_.getRequired("\$in")

    /**
     * Returns the raw JSON value of [in_].
     *
     * Unlike [in_], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("\$in") @ExcludeMissing fun _in_(): JsonField<List<Operation>> = in_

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
         * Returns a mutable builder for constructing an instance of [InOperation].
         *
         * The following fields are required:
         * ```java
         * .in_()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [InOperation]. */
    class Builder internal constructor() {

        private var in_: JsonField<MutableList<Operation>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(inOperation: InOperation) = apply {
            in_ = inOperation.in_.map { it.toMutableList() }
            additionalProperties = inOperation.additionalProperties.toMutableMap()
        }

        fun in_(in_: List<Operation>) = in_(JsonField.of(in_))

        /**
         * Sets [Builder.in_] to an arbitrary JSON value.
         *
         * You should usually call [Builder.in_] with a well-typed `List<Operation>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun in_(in_: JsonField<List<Operation>>) = apply {
            this.in_ = in_.map { it.toMutableList() }
        }

        /**
         * Adds a single [Operation] to [Builder.in_].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addIn(in_: Operation) = apply {
            this.in_ =
                (this.in_ ?: JsonField.of(mutableListOf())).also { checkKnown("in_", it).add(in_) }
        }

        /** Alias for calling [addIn] with `Operation.ofLiteral(literal)`. */
        fun addIn(literal: LiteralOperation) = addIn(Operation.ofLiteral(literal))

        /** Alias for calling [addIn] with `Operation.ofGetFieldOperator(getFieldOperator)`. */
        fun addIn(getFieldOperator: GetFieldOperator) =
            addIn(Operation.ofGetFieldOperator(getFieldOperator))

        /** Alias for calling [addIn] with `Operation.ofConvert(convert)`. */
        fun addIn(convert: ConvertOperation) = addIn(Operation.ofConvert(convert))

        /** Alias for calling [addIn] with `Operation.ofAnd(and)`. */
        fun addIn(and: AndOperation) = addIn(Operation.ofAnd(and))

        /** Alias for calling [addIn] with `Operation.ofOr(or)`. */
        fun addIn(or: OrOperation) = addIn(Operation.ofOr(or))

        /** Alias for calling [addIn] with `Operation.ofNot(not)`. */
        fun addIn(not: NotOperation) = addIn(Operation.ofNot(not))

        /** Alias for calling [addIn] with `Operation.ofEq(eq)`. */
        fun addIn(eq: EqOperation) = addIn(Operation.ofEq(eq))

        /** Alias for calling [addIn] with `Operation.ofGt(gt)`. */
        fun addIn(gt: GtOperation) = addIn(Operation.ofGt(gt))

        /** Alias for calling [addIn] with `Operation.ofGte(gte)`. */
        fun addIn(gte: GteOperation) = addIn(Operation.ofGte(gte))

        /** Alias for calling [addIn] with `Operation.ofInOperation(inOperation)`. */
        fun addIn(inOperation: InOperation) = addIn(Operation.ofInOperation(inOperation))

        /** Alias for calling [addIn] with `Operation.ofContains(contains)`. */
        fun addIn(contains: ContainsOperation) = addIn(Operation.ofContains(contains))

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
         * Returns an immutable instance of [InOperation].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .in_()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): InOperation =
            InOperation(
                checkRequired("in_", in_).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): InOperation = apply {
        if (validated) {
            return@apply
        }

        in_().forEach { it.validate() }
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
    internal fun validity(): Int = (in_.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is InOperation &&
            in_ == other.in_ &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(in_, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "InOperation{in_=$in_, additionalProperties=$additionalProperties}"
}
