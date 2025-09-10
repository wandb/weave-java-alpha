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
 * Greater than comparison.
 *
 * Example: ` { "$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
 */
class GtOperation
private constructor(
    private val gt: JsonField<List<Operation>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("\$gt") @ExcludeMissing gt: JsonField<List<Operation>> = JsonMissing.of()
    ) : this(gt, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun gt(): List<Operation> = gt.getRequired("\$gt")

    /**
     * Returns the raw JSON value of [gt].
     *
     * Unlike [gt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("\$gt") @ExcludeMissing fun _gt(): JsonField<List<Operation>> = gt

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
         * Returns a mutable builder for constructing an instance of [GtOperation].
         *
         * The following fields are required:
         * ```java
         * .gt()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [GtOperation]. */
    class Builder internal constructor() {

        private var gt: JsonField<MutableList<Operation>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(gtOperation: GtOperation) = apply {
            gt = gtOperation.gt.map { it.toMutableList() }
            additionalProperties = gtOperation.additionalProperties.toMutableMap()
        }

        fun gt(gt: List<Operation>) = gt(JsonField.of(gt))

        /**
         * Sets [Builder.gt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.gt] with a well-typed `List<Operation>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun gt(gt: JsonField<List<Operation>>) = apply { this.gt = gt.map { it.toMutableList() } }

        /**
         * Adds a single [Operation] to [Builder.gt].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addGt(gt: Operation) = apply {
            this.gt =
                (this.gt ?: JsonField.of(mutableListOf())).also { checkKnown("gt", it).add(gt) }
        }

        /** Alias for calling [addGt] with `Operation.ofLiteral(literal)`. */
        fun addGt(literal: LiteralOperation) = addGt(Operation.ofLiteral(literal))

        /** Alias for calling [addGt] with `Operation.ofGetFieldOperator(getFieldOperator)`. */
        fun addGt(getFieldOperator: GetFieldOperator) =
            addGt(Operation.ofGetFieldOperator(getFieldOperator))

        /** Alias for calling [addGt] with `Operation.ofConvert(convert)`. */
        fun addGt(convert: ConvertOperation) = addGt(Operation.ofConvert(convert))

        /** Alias for calling [addGt] with `Operation.ofAnd(and)`. */
        fun addGt(and: AndOperation) = addGt(Operation.ofAnd(and))

        /** Alias for calling [addGt] with `Operation.ofOr(or)`. */
        fun addGt(or: OrOperation) = addGt(Operation.ofOr(or))

        /** Alias for calling [addGt] with `Operation.ofNot(not)`. */
        fun addGt(not: NotOperation) = addGt(Operation.ofNot(not))

        /** Alias for calling [addGt] with `Operation.ofEq(eq)`. */
        fun addGt(eq: EqOperation) = addGt(Operation.ofEq(eq))

        /** Alias for calling [addGt] with `Operation.ofGt(gt)`. */
        fun addGt(gt: GtOperation) = addGt(Operation.ofGt(gt))

        /** Alias for calling [addGt] with `Operation.ofGte(gte)`. */
        fun addGt(gte: GteOperation) = addGt(Operation.ofGte(gte))

        /** Alias for calling [addGt] with `Operation.ofInOperation(inOperation)`. */
        fun addGt(inOperation: InOperation) = addGt(Operation.ofInOperation(inOperation))

        /** Alias for calling [addGt] with `Operation.ofContains(contains)`. */
        fun addGt(contains: ContainsOperation) = addGt(Operation.ofContains(contains))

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
         * Returns an immutable instance of [GtOperation].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .gt()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): GtOperation =
            GtOperation(
                checkRequired("gt", gt).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): GtOperation = apply {
        if (validated) {
            return@apply
        }

        gt().forEach { it.validate() }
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
    internal fun validity(): Int = (gt.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is GtOperation &&
            gt == other.gt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(gt, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "GtOperation{gt=$gt, additionalProperties=$additionalProperties}"
}
