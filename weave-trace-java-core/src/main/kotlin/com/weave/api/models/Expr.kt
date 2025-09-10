// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.BaseDeserializer
import com.weave.api.core.BaseSerializer
import com.weave.api.core.JsonValue
import com.weave.api.core.allMaxBy
import com.weave.api.core.getOrThrow
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.util.Objects
import java.util.Optional

/**
 * Logical AND. All conditions must evaluate to true.
 *
 * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]}, {"$gt":
 * [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
 */
@JsonDeserialize(using = Expr.Deserializer::class)
@JsonSerialize(using = Expr.Serializer::class)
class Expr
private constructor(
    private val andOperation: AndOperation? = null,
    private val orOperation: OrOperation? = null,
    private val notOperation: NotOperation? = null,
    private val eqOperation: EqOperation? = null,
    private val gtOperation: GtOperation? = null,
    private val gteOperation: GteOperation? = null,
    private val inOperation: InOperation? = null,
    private val containsOperation: ContainsOperation? = null,
    private val _json: JsonValue? = null,
) {

    /**
     * Logical AND. All conditions must evaluate to true.
     *
     * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]}, {"$gt":
     * [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
     */
    fun andOperation(): Optional<AndOperation> = Optional.ofNullable(andOperation)

    /**
     * Logical OR. At least one condition must be true.
     *
     * Example: ` { "$or": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "a"}]}, {"$eq":
     * [{"$getField": "op_name"}, {"$literal": "b"}]} ] } `
     */
    fun orOperation(): Optional<OrOperation> = Optional.ofNullable(orOperation)

    /**
     * Logical NOT. Inverts the condition.
     *
     * Example: ` { "$not": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "debug"}]} ] } `
     */
    fun notOperation(): Optional<NotOperation> = Optional.ofNullable(notOperation)

    /**
     * Equality check between two operands.
     *
     * Example: ` { "$eq": [{"$getField": "op_name"}, {"$literal": "predict"}] } `
     */
    fun eqOperation(): Optional<EqOperation> = Optional.ofNullable(eqOperation)

    /**
     * Greater than comparison.
     *
     * Example: ` { "$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
     */
    fun gtOperation(): Optional<GtOperation> = Optional.ofNullable(gtOperation)

    /**
     * Greater than or equal comparison.
     *
     * Example: ` { "$gte": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
     */
    fun gteOperation(): Optional<GteOperation> = Optional.ofNullable(gteOperation)

    /**
     * Membership check.
     *
     * Returns true if the left operand is in the list provided as the second operand.
     *
     * Example: ` { "$in":
     * [ {"$getField": "op_name"}, [{"$literal": "predict"}, {"$literal": "generate"}] ] } `
     */
    fun inOperation(): Optional<InOperation> = Optional.ofNullable(inOperation)

    /**
     * Case-insensitive substring match.
     *
     * Not part of MongoDB. Weave-specific addition.
     *
     * Example: ` { "$contains": { "input": {"$getField": "display_name"}, "substr": {"$literal":
     * "llm"}, "case_insensitive": true } } `
     */
    fun containsOperation(): Optional<ContainsOperation> = Optional.ofNullable(containsOperation)

    fun isAndOperation(): Boolean = andOperation != null

    fun isOrOperation(): Boolean = orOperation != null

    fun isNotOperation(): Boolean = notOperation != null

    fun isEqOperation(): Boolean = eqOperation != null

    fun isGtOperation(): Boolean = gtOperation != null

    fun isGteOperation(): Boolean = gteOperation != null

    fun isInOperation(): Boolean = inOperation != null

    fun isContainsOperation(): Boolean = containsOperation != null

    /**
     * Logical AND. All conditions must evaluate to true.
     *
     * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]}, {"$gt":
     * [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
     */
    fun asAndOperation(): AndOperation = andOperation.getOrThrow("andOperation")

    /**
     * Logical OR. At least one condition must be true.
     *
     * Example: ` { "$or": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "a"}]}, {"$eq":
     * [{"$getField": "op_name"}, {"$literal": "b"}]} ] } `
     */
    fun asOrOperation(): OrOperation = orOperation.getOrThrow("orOperation")

    /**
     * Logical NOT. Inverts the condition.
     *
     * Example: ` { "$not": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "debug"}]} ] } `
     */
    fun asNotOperation(): NotOperation = notOperation.getOrThrow("notOperation")

    /**
     * Equality check between two operands.
     *
     * Example: ` { "$eq": [{"$getField": "op_name"}, {"$literal": "predict"}] } `
     */
    fun asEqOperation(): EqOperation = eqOperation.getOrThrow("eqOperation")

    /**
     * Greater than comparison.
     *
     * Example: ` { "$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
     */
    fun asGtOperation(): GtOperation = gtOperation.getOrThrow("gtOperation")

    /**
     * Greater than or equal comparison.
     *
     * Example: ` { "$gte": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
     */
    fun asGteOperation(): GteOperation = gteOperation.getOrThrow("gteOperation")

    /**
     * Membership check.
     *
     * Returns true if the left operand is in the list provided as the second operand.
     *
     * Example: ` { "$in":
     * [ {"$getField": "op_name"}, [{"$literal": "predict"}, {"$literal": "generate"}] ] } `
     */
    fun asInOperation(): InOperation = inOperation.getOrThrow("inOperation")

    /**
     * Case-insensitive substring match.
     *
     * Not part of MongoDB. Weave-specific addition.
     *
     * Example: ` { "$contains": { "input": {"$getField": "display_name"}, "substr": {"$literal":
     * "llm"}, "case_insensitive": true } } `
     */
    fun asContainsOperation(): ContainsOperation = containsOperation.getOrThrow("containsOperation")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    fun <T> accept(visitor: Visitor<T>): T =
        when {
            andOperation != null -> visitor.visitAndOperation(andOperation)
            orOperation != null -> visitor.visitOrOperation(orOperation)
            notOperation != null -> visitor.visitNotOperation(notOperation)
            eqOperation != null -> visitor.visitEqOperation(eqOperation)
            gtOperation != null -> visitor.visitGtOperation(gtOperation)
            gteOperation != null -> visitor.visitGteOperation(gteOperation)
            inOperation != null -> visitor.visitInOperation(inOperation)
            containsOperation != null -> visitor.visitContainsOperation(containsOperation)
            else -> visitor.unknown(_json)
        }

    private var validated: Boolean = false

    fun validate(): Expr = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitAndOperation(andOperation: AndOperation) {
                    andOperation.validate()
                }

                override fun visitOrOperation(orOperation: OrOperation) {
                    orOperation.validate()
                }

                override fun visitNotOperation(notOperation: NotOperation) {
                    notOperation.validate()
                }

                override fun visitEqOperation(eqOperation: EqOperation) {
                    eqOperation.validate()
                }

                override fun visitGtOperation(gtOperation: GtOperation) {
                    gtOperation.validate()
                }

                override fun visitGteOperation(gteOperation: GteOperation) {
                    gteOperation.validate()
                }

                override fun visitInOperation(inOperation: InOperation) {
                    inOperation.validate()
                }

                override fun visitContainsOperation(containsOperation: ContainsOperation) {
                    containsOperation.validate()
                }
            }
        )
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
        accept(
            object : Visitor<Int> {
                override fun visitAndOperation(andOperation: AndOperation) = andOperation.validity()

                override fun visitOrOperation(orOperation: OrOperation) = orOperation.validity()

                override fun visitNotOperation(notOperation: NotOperation) = notOperation.validity()

                override fun visitEqOperation(eqOperation: EqOperation) = eqOperation.validity()

                override fun visitGtOperation(gtOperation: GtOperation) = gtOperation.validity()

                override fun visitGteOperation(gteOperation: GteOperation) = gteOperation.validity()

                override fun visitInOperation(inOperation: InOperation) = inOperation.validity()

                override fun visitContainsOperation(containsOperation: ContainsOperation) =
                    containsOperation.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Expr &&
            andOperation == other.andOperation &&
            orOperation == other.orOperation &&
            notOperation == other.notOperation &&
            eqOperation == other.eqOperation &&
            gtOperation == other.gtOperation &&
            gteOperation == other.gteOperation &&
            inOperation == other.inOperation &&
            containsOperation == other.containsOperation
    }

    override fun hashCode(): Int =
        Objects.hash(
            andOperation,
            orOperation,
            notOperation,
            eqOperation,
            gtOperation,
            gteOperation,
            inOperation,
            containsOperation,
        )

    override fun toString(): String =
        when {
            andOperation != null -> "Expr{andOperation=$andOperation}"
            orOperation != null -> "Expr{orOperation=$orOperation}"
            notOperation != null -> "Expr{notOperation=$notOperation}"
            eqOperation != null -> "Expr{eqOperation=$eqOperation}"
            gtOperation != null -> "Expr{gtOperation=$gtOperation}"
            gteOperation != null -> "Expr{gteOperation=$gteOperation}"
            inOperation != null -> "Expr{inOperation=$inOperation}"
            containsOperation != null -> "Expr{containsOperation=$containsOperation}"
            _json != null -> "Expr{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid Expr")
        }

    companion object {

        /**
         * Logical AND. All conditions must evaluate to true.
         *
         * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]},
         * {"$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
         */
        @JvmStatic
        fun ofAndOperation(andOperation: AndOperation) = Expr(andOperation = andOperation)

        /**
         * Logical OR. At least one condition must be true.
         *
         * Example: ` { "$or": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "a"}]}, {"$eq":
         * [{"$getField": "op_name"}, {"$literal": "b"}]} ] } `
         */
        @JvmStatic fun ofOrOperation(orOperation: OrOperation) = Expr(orOperation = orOperation)

        /**
         * Logical NOT. Inverts the condition.
         *
         * Example: ` { "$not": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "debug"}]} ] } `
         */
        @JvmStatic
        fun ofNotOperation(notOperation: NotOperation) = Expr(notOperation = notOperation)

        /**
         * Equality check between two operands.
         *
         * Example: ` { "$eq": [{"$getField": "op_name"}, {"$literal": "predict"}] } `
         */
        @JvmStatic fun ofEqOperation(eqOperation: EqOperation) = Expr(eqOperation = eqOperation)

        /**
         * Greater than comparison.
         *
         * Example: ` { "$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
         */
        @JvmStatic fun ofGtOperation(gtOperation: GtOperation) = Expr(gtOperation = gtOperation)

        /**
         * Greater than or equal comparison.
         *
         * Example: ` { "$gte": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
         */
        @JvmStatic
        fun ofGteOperation(gteOperation: GteOperation) = Expr(gteOperation = gteOperation)

        /**
         * Membership check.
         *
         * Returns true if the left operand is in the list provided as the second operand.
         *
         * Example: ` { "$in":
         * [ {"$getField": "op_name"}, [{"$literal": "predict"}, {"$literal": "generate"}] ] } `
         */
        @JvmStatic fun ofInOperation(inOperation: InOperation) = Expr(inOperation = inOperation)

        /**
         * Case-insensitive substring match.
         *
         * Not part of MongoDB. Weave-specific addition.
         *
         * Example: ` { "$contains": { "input": {"$getField": "display_name"}, "substr":
         * {"$literal": "llm"}, "case_insensitive": true } } `
         */
        @JvmStatic
        fun ofContainsOperation(containsOperation: ContainsOperation) =
            Expr(containsOperation = containsOperation)
    }

    /** An interface that defines how to map each variant of [Expr] to a value of type [T]. */
    interface Visitor<out T> {

        /**
         * Logical AND. All conditions must evaluate to true.
         *
         * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]},
         * {"$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
         */
        fun visitAndOperation(andOperation: AndOperation): T

        /**
         * Logical OR. At least one condition must be true.
         *
         * Example: ` { "$or": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "a"}]}, {"$eq":
         * [{"$getField": "op_name"}, {"$literal": "b"}]} ] } `
         */
        fun visitOrOperation(orOperation: OrOperation): T

        /**
         * Logical NOT. Inverts the condition.
         *
         * Example: ` { "$not": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "debug"}]} ] } `
         */
        fun visitNotOperation(notOperation: NotOperation): T

        /**
         * Equality check between two operands.
         *
         * Example: ` { "$eq": [{"$getField": "op_name"}, {"$literal": "predict"}] } `
         */
        fun visitEqOperation(eqOperation: EqOperation): T

        /**
         * Greater than comparison.
         *
         * Example: ` { "$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
         */
        fun visitGtOperation(gtOperation: GtOperation): T

        /**
         * Greater than or equal comparison.
         *
         * Example: ` { "$gte": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
         */
        fun visitGteOperation(gteOperation: GteOperation): T

        /**
         * Membership check.
         *
         * Returns true if the left operand is in the list provided as the second operand.
         *
         * Example: ` { "$in":
         * [ {"$getField": "op_name"}, [{"$literal": "predict"}, {"$literal": "generate"}] ] } `
         */
        fun visitInOperation(inOperation: InOperation): T

        /**
         * Case-insensitive substring match.
         *
         * Not part of MongoDB. Weave-specific addition.
         *
         * Example: ` { "$contains": { "input": {"$getField": "display_name"}, "substr":
         * {"$literal": "llm"}, "case_insensitive": true } } `
         */
        fun visitContainsOperation(containsOperation: ContainsOperation): T

        /**
         * Maps an unknown variant of [Expr] to a value of type [T].
         *
         * An instance of [Expr] can contain an unknown variant if it was deserialized from data
         * that doesn't match any known variant. For example, if the SDK is on an older version than
         * the API, then the API may respond with new variants that the SDK is unaware of.
         *
         * @throws WeaveTraceInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw WeaveTraceInvalidDataException("Unknown Expr: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<Expr>(Expr::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): Expr {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<AndOperation>())?.let {
                            Expr(andOperation = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<OrOperation>())?.let {
                            Expr(orOperation = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<NotOperation>())?.let {
                            Expr(notOperation = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<EqOperation>())?.let {
                            Expr(eqOperation = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<GtOperation>())?.let {
                            Expr(gtOperation = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<GteOperation>())?.let {
                            Expr(gteOperation = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<InOperation>())?.let {
                            Expr(inOperation = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ContainsOperation>())?.let {
                            Expr(containsOperation = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> Expr(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer : BaseSerializer<Expr>(Expr::class) {

        override fun serialize(
            value: Expr,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.andOperation != null -> generator.writeObject(value.andOperation)
                value.orOperation != null -> generator.writeObject(value.orOperation)
                value.notOperation != null -> generator.writeObject(value.notOperation)
                value.eqOperation != null -> generator.writeObject(value.eqOperation)
                value.gtOperation != null -> generator.writeObject(value.gtOperation)
                value.gteOperation != null -> generator.writeObject(value.gteOperation)
                value.inOperation != null -> generator.writeObject(value.inOperation)
                value.containsOperation != null -> generator.writeObject(value.containsOperation)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid Expr")
            }
        }
    }
}
