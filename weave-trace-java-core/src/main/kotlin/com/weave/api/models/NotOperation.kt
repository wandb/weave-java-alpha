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
 * Logical NOT. Inverts the condition.
 *
 * Example: ` { "$not": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "debug"}]} ] } `
 */
class NotOperation
private constructor(
    private val not: JsonField<List<Operation>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("\$not") @ExcludeMissing not: JsonField<List<Operation>> = JsonMissing.of()
    ) : this(not, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun not(): List<Operation> = not.getRequired("\$not")

    /**
     * Returns the raw JSON value of [not].
     *
     * Unlike [not], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("\$not") @ExcludeMissing fun _not(): JsonField<List<Operation>> = not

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
         * Returns a mutable builder for constructing an instance of [NotOperation].
         *
         * The following fields are required:
         * ```java
         * .not()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [NotOperation]. */
    class Builder internal constructor() {

        private var not: JsonField<MutableList<Operation>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(notOperation: NotOperation) = apply {
            not = notOperation.not.map { it.toMutableList() }
            additionalProperties = notOperation.additionalProperties.toMutableMap()
        }

        fun not(not: List<Operation>) = not(JsonField.of(not))

        /**
         * Sets [Builder.not] to an arbitrary JSON value.
         *
         * You should usually call [Builder.not] with a well-typed `List<Operation>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun not(not: JsonField<List<Operation>>) = apply {
            this.not = not.map { it.toMutableList() }
        }

        /**
         * Adds a single [Operation] to [Builder.not].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addNot(not: Operation) = apply {
            this.not =
                (this.not ?: JsonField.of(mutableListOf())).also { checkKnown("not", it).add(not) }
        }

        /** Alias for calling [addNot] with `Operation.ofLiteral(literal)`. */
        fun addNot(literal: LiteralOperation) = addNot(Operation.ofLiteral(literal))

        /** Alias for calling [addNot] with `Operation.ofGetFieldOperator(getFieldOperator)`. */
        fun addNot(getFieldOperator: GetFieldOperator) =
            addNot(Operation.ofGetFieldOperator(getFieldOperator))

        /** Alias for calling [addNot] with `Operation.ofConvert(convert)`. */
        fun addNot(convert: ConvertOperation) = addNot(Operation.ofConvert(convert))

        /** Alias for calling [addNot] with `Operation.ofAnd(and)`. */
        fun addNot(and: AndOperation) = addNot(Operation.ofAnd(and))

        /** Alias for calling [addNot] with `Operation.ofOr(or)`. */
        fun addNot(or: OrOperation) = addNot(Operation.ofOr(or))

        /** Alias for calling [addNot] with `Operation.ofNot(not)`. */
        fun addNot(not: NotOperation) = addNot(Operation.ofNot(not))

        /** Alias for calling [addNot] with `Operation.ofEq(eq)`. */
        fun addNot(eq: EqOperation) = addNot(Operation.ofEq(eq))

        /** Alias for calling [addNot] with `Operation.ofGt(gt)`. */
        fun addNot(gt: GtOperation) = addNot(Operation.ofGt(gt))

        /** Alias for calling [addNot] with `Operation.ofGte(gte)`. */
        fun addNot(gte: GteOperation) = addNot(Operation.ofGte(gte))

        /** Alias for calling [addNot] with `Operation.ofInOperation(inOperation)`. */
        fun addNot(inOperation: InOperation) = addNot(Operation.ofInOperation(inOperation))

        /** Alias for calling [addNot] with `Operation.ofContains(contains)`. */
        fun addNot(contains: ContainsOperation) = addNot(Operation.ofContains(contains))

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
         * Returns an immutable instance of [NotOperation].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .not()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): NotOperation =
            NotOperation(
                checkRequired("not", not).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): NotOperation = apply {
        if (validated) {
            return@apply
        }

        not().forEach { it.validate() }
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
    internal fun validity(): Int = (not.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NotOperation &&
            not == other.not &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(not, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "NotOperation{not=$not, additionalProperties=$additionalProperties}"
}
