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
 * Represents a constant value in the query language.
 *
 * This can be any standard JSON-serializable value.
 *
 * Example: ` {"$literal": "predict"} `
 */
@JsonDeserialize(using = Operation.Deserializer::class)
@JsonSerialize(using = Operation.Serializer::class)
class Operation
private constructor(
    private val literal: LiteralOperation? = null,
    private val getFieldOperator: GetFieldOperator? = null,
    private val convert: ConvertOperation? = null,
    private val and: AndOperation? = null,
    private val or: OrOperation? = null,
    private val not: NotOperation? = null,
    private val eq: EqOperation? = null,
    private val gt: GtOperation? = null,
    private val gte: GteOperation? = null,
    private val inOperation: InOperation? = null,
    private val contains: ContainsOperation? = null,
    private val _json: JsonValue? = null,
) {

    /**
     * Represents a constant value in the query language.
     *
     * This can be any standard JSON-serializable value.
     *
     * Example: ` {"$literal": "predict"} `
     */
    fun literal(): Optional<LiteralOperation> = Optional.ofNullable(literal)

    /**
     * Access a field on the traced call.
     *
     * Supports dot notation for nested access, e.g. `summary.usage.tokens`.
     *
     * Only works on fields present in the `CallSchema`, including:
     * - Top-level fields like `op_name`, `trace_id`, `started_at`
     * - Nested fields like `inputs.input_name`, `summary.usage.tokens`, etc.
     *
     * Example: ` {"$getField": "op_name"} `
     */
    fun getFieldOperator(): Optional<GetFieldOperator> = Optional.ofNullable(getFieldOperator)

    /**
     * Convert the input value to a specific type (e.g., `int`, `bool`, `string`).
     *
     * Example: ` { "$convert": { "input": {"$getField": "inputs.value"}, "to": "int" } } `
     */
    fun convert(): Optional<ConvertOperation> = Optional.ofNullable(convert)

    /**
     * Logical AND. All conditions must evaluate to true.
     *
     * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]}, {"$gt":
     * [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
     */
    fun and(): Optional<AndOperation> = Optional.ofNullable(and)

    /**
     * Logical OR. At least one condition must be true.
     *
     * Example: ` { "$or": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "a"}]}, {"$eq":
     * [{"$getField": "op_name"}, {"$literal": "b"}]} ] } `
     */
    fun or(): Optional<OrOperation> = Optional.ofNullable(or)

    /**
     * Logical NOT. Inverts the condition.
     *
     * Example: ` { "$not": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "debug"}]} ] } `
     */
    fun not(): Optional<NotOperation> = Optional.ofNullable(not)

    /**
     * Equality check between two operands.
     *
     * Example: ` { "$eq": [{"$getField": "op_name"}, {"$literal": "predict"}] } `
     */
    fun eq(): Optional<EqOperation> = Optional.ofNullable(eq)

    /**
     * Greater than comparison.
     *
     * Example: ` { "$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
     */
    fun gt(): Optional<GtOperation> = Optional.ofNullable(gt)

    /**
     * Greater than or equal comparison.
     *
     * Example: ` { "$gte": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
     */
    fun gte(): Optional<GteOperation> = Optional.ofNullable(gte)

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
    fun contains(): Optional<ContainsOperation> = Optional.ofNullable(contains)

    fun isLiteral(): Boolean = literal != null

    fun isGetFieldOperator(): Boolean = getFieldOperator != null

    fun isConvert(): Boolean = convert != null

    fun isAnd(): Boolean = and != null

    fun isOr(): Boolean = or != null

    fun isNot(): Boolean = not != null

    fun isEq(): Boolean = eq != null

    fun isGt(): Boolean = gt != null

    fun isGte(): Boolean = gte != null

    fun isInOperation(): Boolean = inOperation != null

    fun isContains(): Boolean = contains != null

    /**
     * Represents a constant value in the query language.
     *
     * This can be any standard JSON-serializable value.
     *
     * Example: ` {"$literal": "predict"} `
     */
    fun asLiteral(): LiteralOperation = literal.getOrThrow("literal")

    /**
     * Access a field on the traced call.
     *
     * Supports dot notation for nested access, e.g. `summary.usage.tokens`.
     *
     * Only works on fields present in the `CallSchema`, including:
     * - Top-level fields like `op_name`, `trace_id`, `started_at`
     * - Nested fields like `inputs.input_name`, `summary.usage.tokens`, etc.
     *
     * Example: ` {"$getField": "op_name"} `
     */
    fun asGetFieldOperator(): GetFieldOperator = getFieldOperator.getOrThrow("getFieldOperator")

    /**
     * Convert the input value to a specific type (e.g., `int`, `bool`, `string`).
     *
     * Example: ` { "$convert": { "input": {"$getField": "inputs.value"}, "to": "int" } } `
     */
    fun asConvert(): ConvertOperation = convert.getOrThrow("convert")

    /**
     * Logical AND. All conditions must evaluate to true.
     *
     * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]}, {"$gt":
     * [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
     */
    fun asAnd(): AndOperation = and.getOrThrow("and")

    /**
     * Logical OR. At least one condition must be true.
     *
     * Example: ` { "$or": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "a"}]}, {"$eq":
     * [{"$getField": "op_name"}, {"$literal": "b"}]} ] } `
     */
    fun asOr(): OrOperation = or.getOrThrow("or")

    /**
     * Logical NOT. Inverts the condition.
     *
     * Example: ` { "$not": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "debug"}]} ] } `
     */
    fun asNot(): NotOperation = not.getOrThrow("not")

    /**
     * Equality check between two operands.
     *
     * Example: ` { "$eq": [{"$getField": "op_name"}, {"$literal": "predict"}] } `
     */
    fun asEq(): EqOperation = eq.getOrThrow("eq")

    /**
     * Greater than comparison.
     *
     * Example: ` { "$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
     */
    fun asGt(): GtOperation = gt.getOrThrow("gt")

    /**
     * Greater than or equal comparison.
     *
     * Example: ` { "$gte": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
     */
    fun asGte(): GteOperation = gte.getOrThrow("gte")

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
    fun asContains(): ContainsOperation = contains.getOrThrow("contains")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    fun <T> accept(visitor: Visitor<T>): T =
        when {
            literal != null -> visitor.visitLiteral(literal)
            getFieldOperator != null -> visitor.visitGetFieldOperator(getFieldOperator)
            convert != null -> visitor.visitConvert(convert)
            and != null -> visitor.visitAnd(and)
            or != null -> visitor.visitOr(or)
            not != null -> visitor.visitNot(not)
            eq != null -> visitor.visitEq(eq)
            gt != null -> visitor.visitGt(gt)
            gte != null -> visitor.visitGte(gte)
            inOperation != null -> visitor.visitInOperation(inOperation)
            contains != null -> visitor.visitContains(contains)
            else -> visitor.unknown(_json)
        }

    private var validated: Boolean = false

    fun validate(): Operation = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitLiteral(literal: LiteralOperation) {
                    literal.validate()
                }

                override fun visitGetFieldOperator(getFieldOperator: GetFieldOperator) {
                    getFieldOperator.validate()
                }

                override fun visitConvert(convert: ConvertOperation) {
                    convert.validate()
                }

                override fun visitAnd(and: AndOperation) {
                    and.validate()
                }

                override fun visitOr(or: OrOperation) {
                    or.validate()
                }

                override fun visitNot(not: NotOperation) {
                    not.validate()
                }

                override fun visitEq(eq: EqOperation) {
                    eq.validate()
                }

                override fun visitGt(gt: GtOperation) {
                    gt.validate()
                }

                override fun visitGte(gte: GteOperation) {
                    gte.validate()
                }

                override fun visitInOperation(inOperation: InOperation) {
                    inOperation.validate()
                }

                override fun visitContains(contains: ContainsOperation) {
                    contains.validate()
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
                override fun visitLiteral(literal: LiteralOperation) = literal.validity()

                override fun visitGetFieldOperator(getFieldOperator: GetFieldOperator) =
                    getFieldOperator.validity()

                override fun visitConvert(convert: ConvertOperation) = convert.validity()

                override fun visitAnd(and: AndOperation) = and.validity()

                override fun visitOr(or: OrOperation) = or.validity()

                override fun visitNot(not: NotOperation) = not.validity()

                override fun visitEq(eq: EqOperation) = eq.validity()

                override fun visitGt(gt: GtOperation) = gt.validity()

                override fun visitGte(gte: GteOperation) = gte.validity()

                override fun visitInOperation(inOperation: InOperation) = inOperation.validity()

                override fun visitContains(contains: ContainsOperation) = contains.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Operation &&
            literal == other.literal &&
            getFieldOperator == other.getFieldOperator &&
            convert == other.convert &&
            and == other.and &&
            or == other.or &&
            not == other.not &&
            eq == other.eq &&
            gt == other.gt &&
            gte == other.gte &&
            inOperation == other.inOperation &&
            contains == other.contains
    }

    override fun hashCode(): Int =
        Objects.hash(
            literal,
            getFieldOperator,
            convert,
            and,
            or,
            not,
            eq,
            gt,
            gte,
            inOperation,
            contains,
        )

    override fun toString(): String =
        when {
            literal != null -> "Operation{literal=$literal}"
            getFieldOperator != null -> "Operation{getFieldOperator=$getFieldOperator}"
            convert != null -> "Operation{convert=$convert}"
            and != null -> "Operation{and=$and}"
            or != null -> "Operation{or=$or}"
            not != null -> "Operation{not=$not}"
            eq != null -> "Operation{eq=$eq}"
            gt != null -> "Operation{gt=$gt}"
            gte != null -> "Operation{gte=$gte}"
            inOperation != null -> "Operation{inOperation=$inOperation}"
            contains != null -> "Operation{contains=$contains}"
            _json != null -> "Operation{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid Operation")
        }

    companion object {

        /**
         * Represents a constant value in the query language.
         *
         * This can be any standard JSON-serializable value.
         *
         * Example: ` {"$literal": "predict"} `
         */
        @JvmStatic fun ofLiteral(literal: LiteralOperation) = Operation(literal = literal)

        /**
         * Access a field on the traced call.
         *
         * Supports dot notation for nested access, e.g. `summary.usage.tokens`.
         *
         * Only works on fields present in the `CallSchema`, including:
         * - Top-level fields like `op_name`, `trace_id`, `started_at`
         * - Nested fields like `inputs.input_name`, `summary.usage.tokens`, etc.
         *
         * Example: ` {"$getField": "op_name"} `
         */
        @JvmStatic
        fun ofGetFieldOperator(getFieldOperator: GetFieldOperator) =
            Operation(getFieldOperator = getFieldOperator)

        /**
         * Convert the input value to a specific type (e.g., `int`, `bool`, `string`).
         *
         * Example: ` { "$convert": { "input": {"$getField": "inputs.value"}, "to": "int" } } `
         */
        @JvmStatic fun ofConvert(convert: ConvertOperation) = Operation(convert = convert)

        /**
         * Logical AND. All conditions must evaluate to true.
         *
         * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]},
         * {"$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
         */
        @JvmStatic fun ofAnd(and: AndOperation) = Operation(and = and)

        /**
         * Logical OR. At least one condition must be true.
         *
         * Example: ` { "$or": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "a"}]}, {"$eq":
         * [{"$getField": "op_name"}, {"$literal": "b"}]} ] } `
         */
        @JvmStatic fun ofOr(or: OrOperation) = Operation(or = or)

        /**
         * Logical NOT. Inverts the condition.
         *
         * Example: ` { "$not": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "debug"}]} ] } `
         */
        @JvmStatic fun ofNot(not: NotOperation) = Operation(not = not)

        /**
         * Equality check between two operands.
         *
         * Example: ` { "$eq": [{"$getField": "op_name"}, {"$literal": "predict"}] } `
         */
        @JvmStatic fun ofEq(eq: EqOperation) = Operation(eq = eq)

        /**
         * Greater than comparison.
         *
         * Example: ` { "$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
         */
        @JvmStatic fun ofGt(gt: GtOperation) = Operation(gt = gt)

        /**
         * Greater than or equal comparison.
         *
         * Example: ` { "$gte": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
         */
        @JvmStatic fun ofGte(gte: GteOperation) = Operation(gte = gte)

        /**
         * Membership check.
         *
         * Returns true if the left operand is in the list provided as the second operand.
         *
         * Example: ` { "$in":
         * [ {"$getField": "op_name"}, [{"$literal": "predict"}, {"$literal": "generate"}] ] } `
         */
        @JvmStatic
        fun ofInOperation(inOperation: InOperation) = Operation(inOperation = inOperation)

        /**
         * Case-insensitive substring match.
         *
         * Not part of MongoDB. Weave-specific addition.
         *
         * Example: ` { "$contains": { "input": {"$getField": "display_name"}, "substr":
         * {"$literal": "llm"}, "case_insensitive": true } } `
         */
        @JvmStatic fun ofContains(contains: ContainsOperation) = Operation(contains = contains)
    }

    /** An interface that defines how to map each variant of [Operation] to a value of type [T]. */
    interface Visitor<out T> {

        /**
         * Represents a constant value in the query language.
         *
         * This can be any standard JSON-serializable value.
         *
         * Example: ` {"$literal": "predict"} `
         */
        fun visitLiteral(literal: LiteralOperation): T

        /**
         * Access a field on the traced call.
         *
         * Supports dot notation for nested access, e.g. `summary.usage.tokens`.
         *
         * Only works on fields present in the `CallSchema`, including:
         * - Top-level fields like `op_name`, `trace_id`, `started_at`
         * - Nested fields like `inputs.input_name`, `summary.usage.tokens`, etc.
         *
         * Example: ` {"$getField": "op_name"} `
         */
        fun visitGetFieldOperator(getFieldOperator: GetFieldOperator): T

        /**
         * Convert the input value to a specific type (e.g., `int`, `bool`, `string`).
         *
         * Example: ` { "$convert": { "input": {"$getField": "inputs.value"}, "to": "int" } } `
         */
        fun visitConvert(convert: ConvertOperation): T

        /**
         * Logical AND. All conditions must evaluate to true.
         *
         * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]},
         * {"$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
         */
        fun visitAnd(and: AndOperation): T

        /**
         * Logical OR. At least one condition must be true.
         *
         * Example: ` { "$or": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "a"}]}, {"$eq":
         * [{"$getField": "op_name"}, {"$literal": "b"}]} ] } `
         */
        fun visitOr(or: OrOperation): T

        /**
         * Logical NOT. Inverts the condition.
         *
         * Example: ` { "$not": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "debug"}]} ] } `
         */
        fun visitNot(not: NotOperation): T

        /**
         * Equality check between two operands.
         *
         * Example: ` { "$eq": [{"$getField": "op_name"}, {"$literal": "predict"}] } `
         */
        fun visitEq(eq: EqOperation): T

        /**
         * Greater than comparison.
         *
         * Example: ` { "$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
         */
        fun visitGt(gt: GtOperation): T

        /**
         * Greater than or equal comparison.
         *
         * Example: ` { "$gte": [{"$getField": "summary.usage.tokens"}, {"$literal": 100}] } `
         */
        fun visitGte(gte: GteOperation): T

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
        fun visitContains(contains: ContainsOperation): T

        /**
         * Maps an unknown variant of [Operation] to a value of type [T].
         *
         * An instance of [Operation] can contain an unknown variant if it was deserialized from
         * data that doesn't match any known variant. For example, if the SDK is on an older version
         * than the API, then the API may respond with new variants that the SDK is unaware of.
         *
         * @throws WeaveTraceInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw WeaveTraceInvalidDataException("Unknown Operation: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<Operation>(Operation::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): Operation {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<LiteralOperation>())?.let {
                            Operation(literal = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<GetFieldOperator>())?.let {
                            Operation(getFieldOperator = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ConvertOperation>())?.let {
                            Operation(convert = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<AndOperation>())?.let {
                            Operation(and = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<OrOperation>())?.let {
                            Operation(or = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<NotOperation>())?.let {
                            Operation(not = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<EqOperation>())?.let {
                            Operation(eq = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<GtOperation>())?.let {
                            Operation(gt = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<GteOperation>())?.let {
                            Operation(gte = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<InOperation>())?.let {
                            Operation(inOperation = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ContainsOperation>())?.let {
                            Operation(contains = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> Operation(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer : BaseSerializer<Operation>(Operation::class) {

        override fun serialize(
            value: Operation,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.literal != null -> generator.writeObject(value.literal)
                value.getFieldOperator != null -> generator.writeObject(value.getFieldOperator)
                value.convert != null -> generator.writeObject(value.convert)
                value.and != null -> generator.writeObject(value.and)
                value.or != null -> generator.writeObject(value.or)
                value.not != null -> generator.writeObject(value.not)
                value.eq != null -> generator.writeObject(value.eq)
                value.gt != null -> generator.writeObject(value.gt)
                value.gte != null -> generator.writeObject(value.gte)
                value.inOperation != null -> generator.writeObject(value.inOperation)
                value.contains != null -> generator.writeObject(value.contains)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid Operation")
            }
        }
    }
}
