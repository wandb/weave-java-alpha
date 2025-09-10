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
 * Greater than or equal comparison.
 *
 * Example: ` { "$gte": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
 */
class GteOperation
private constructor(
    private val gte: JsonField<List<Operation>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("\$gte") @ExcludeMissing gte: JsonField<List<Operation>> = JsonMissing.of()
    ) : this(gte, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun gte(): List<Operation> = gte.getRequired("\$gte")

    /**
     * Returns the raw JSON value of [gte].
     *
     * Unlike [gte], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("\$gte") @ExcludeMissing fun _gte(): JsonField<List<Operation>> = gte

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
         * Returns a mutable builder for constructing an instance of [GteOperation].
         *
         * The following fields are required:
         * ```java
         * .gte()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [GteOperation]. */
    class Builder internal constructor() {

        private var gte: JsonField<MutableList<Operation>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(gteOperation: GteOperation) = apply {
            gte = gteOperation.gte.map { it.toMutableList() }
            additionalProperties = gteOperation.additionalProperties.toMutableMap()
        }

        fun gte(gte: List<Operation>) = gte(JsonField.of(gte))

        /**
         * Sets [Builder.gte] to an arbitrary JSON value.
         *
         * You should usually call [Builder.gte] with a well-typed `List<Operation>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun gte(gte: JsonField<List<Operation>>) = apply {
            this.gte = gte.map { it.toMutableList() }
        }

        /**
         * Adds a single [Operation] to [Builder.gte].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addGte(gte: Operation) = apply {
            this.gte =
                (this.gte ?: JsonField.of(mutableListOf())).also { checkKnown("gte", it).add(gte) }
        }

        /** Alias for calling [addGte] with `Operation.ofLiteral(literal)`. */
        fun addGte(literal: LiteralOperation) = addGte(Operation.ofLiteral(literal))

        /** Alias for calling [addGte] with `Operation.ofGetFieldOperator(getFieldOperator)`. */
        fun addGte(getFieldOperator: GetFieldOperator) =
            addGte(Operation.ofGetFieldOperator(getFieldOperator))

        /** Alias for calling [addGte] with `Operation.ofConvert(convert)`. */
        fun addGte(convert: ConvertOperation) = addGte(Operation.ofConvert(convert))

        /** Alias for calling [addGte] with `Operation.ofAnd(and)`. */
        fun addGte(and: AndOperation) = addGte(Operation.ofAnd(and))

        /** Alias for calling [addGte] with `Operation.ofOr(or)`. */
        fun addGte(or: OrOperation) = addGte(Operation.ofOr(or))

        /** Alias for calling [addGte] with `Operation.ofNot(not)`. */
        fun addGte(not: NotOperation) = addGte(Operation.ofNot(not))

        /** Alias for calling [addGte] with `Operation.ofEq(eq)`. */
        fun addGte(eq: EqOperation) = addGte(Operation.ofEq(eq))

        /** Alias for calling [addGte] with `Operation.ofGt(gt)`. */
        fun addGte(gt: GtOperation) = addGte(Operation.ofGt(gt))

        /** Alias for calling [addGte] with `Operation.ofGte(gte)`. */
        fun addGte(gte: GteOperation) = addGte(Operation.ofGte(gte))

        /** Alias for calling [addGte] with `Operation.ofInOperation(inOperation)`. */
        fun addGte(inOperation: InOperation) = addGte(Operation.ofInOperation(inOperation))

        /** Alias for calling [addGte] with `Operation.ofContains(contains)`. */
        fun addGte(contains: ContainsOperation) = addGte(Operation.ofContains(contains))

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
         * Returns an immutable instance of [GteOperation].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .gte()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): GteOperation =
            GteOperation(
                checkRequired("gte", gte).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): GteOperation = apply {
        if (validated) {
            return@apply
        }

        gte().forEach { it.validate() }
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
    internal fun validity(): Int = (gte.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is GteOperation &&
            gte == other.gte &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(gte, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "GteOperation{gte=$gte, additionalProperties=$additionalProperties}"
}
