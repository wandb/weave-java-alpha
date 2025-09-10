// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.BaseDeserializer
import com.weave.api.core.BaseSerializer
import com.weave.api.core.ExcludeMissing
import com.weave.api.core.JsonField
import com.weave.api.core.JsonMissing
import com.weave.api.core.JsonValue
import com.weave.api.core.allMaxBy
import com.weave.api.core.checkRequired
import com.weave.api.core.getOrThrow
import com.weave.api.core.toImmutable
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Represents a constant value in the query language.
 *
 * This can be any standard JSON-serializable value.
 *
 * Example: ` {"$literal": "predict"} `
 */
class LiteralOperation
private constructor(
    private val literal: JsonField<Literal>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("\$literal") @ExcludeMissing literal: JsonField<Literal> = JsonMissing.of()
    ) : this(literal, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun literal(): Optional<Literal> = literal.getOptional("\$literal")

    /**
     * Returns the raw JSON value of [literal].
     *
     * Unlike [literal], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("\$literal") @ExcludeMissing fun _literal(): JsonField<Literal> = literal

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
         * Returns a mutable builder for constructing an instance of [LiteralOperation].
         *
         * The following fields are required:
         * ```java
         * .literal()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LiteralOperation]. */
    class Builder internal constructor() {

        private var literal: JsonField<Literal>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(literalOperation: LiteralOperation) = apply {
            literal = literalOperation.literal
            additionalProperties = literalOperation.additionalProperties.toMutableMap()
        }

        fun literal(literal: Literal?) = literal(JsonField.ofNullable(literal))

        /** Alias for calling [Builder.literal] with `literal.orElse(null)`. */
        fun literal(literal: Optional<Literal>) = literal(literal.getOrNull())

        /**
         * Sets [Builder.literal] to an arbitrary JSON value.
         *
         * You should usually call [Builder.literal] with a well-typed [Literal] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun literal(literal: JsonField<Literal>) = apply { this.literal = literal }

        /** Alias for calling [literal] with `Literal.ofString(string)`. */
        fun literal(string: String) = literal(Literal.ofString(string))

        /** Alias for calling [literal] with `Literal.ofNumber(number)`. */
        fun literal(number: Double) = literal(Literal.ofNumber(number))

        /** Alias for calling [literal] with `Literal.ofBool(bool)`. */
        fun literal(bool: Boolean) = literal(Literal.ofBool(bool))

        /** Alias for calling [literal] with `Literal.ofUnionMember3(unionMember3)`. */
        fun literal(unionMember3: Literal.UnionMember3) =
            literal(Literal.ofUnionMember3(unionMember3))

        /** Alias for calling [literal] with `Literal.ofOperations(operations)`. */
        fun literalOfOperations(operations: List<LiteralOperation>) =
            literal(Literal.ofOperations(operations))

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
         * Returns an immutable instance of [LiteralOperation].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .literal()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): LiteralOperation =
            LiteralOperation(checkRequired("literal", literal), additionalProperties.toMutableMap())
    }

    private var validated: Boolean = false

    fun validate(): LiteralOperation = apply {
        if (validated) {
            return@apply
        }

        literal().ifPresent { it.validate() }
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
    @JvmSynthetic internal fun validity(): Int = (literal.asKnown().getOrNull()?.validity() ?: 0)

    @JsonDeserialize(using = Literal.Deserializer::class)
    @JsonSerialize(using = Literal.Serializer::class)
    class Literal
    private constructor(
        private val string: String? = null,
        private val number: Double? = null,
        private val bool: Boolean? = null,
        private val unionMember3: UnionMember3? = null,
        private val operations: List<LiteralOperation>? = null,
        private val _json: JsonValue? = null,
    ) {

        fun string(): Optional<String> = Optional.ofNullable(string)

        fun number(): Optional<Double> = Optional.ofNullable(number)

        fun bool(): Optional<Boolean> = Optional.ofNullable(bool)

        fun unionMember3(): Optional<UnionMember3> = Optional.ofNullable(unionMember3)

        fun operations(): Optional<List<LiteralOperation>> = Optional.ofNullable(operations)

        fun isString(): Boolean = string != null

        fun isNumber(): Boolean = number != null

        fun isBool(): Boolean = bool != null

        fun isUnionMember3(): Boolean = unionMember3 != null

        fun isOperations(): Boolean = operations != null

        fun asString(): String = string.getOrThrow("string")

        fun asNumber(): Double = number.getOrThrow("number")

        fun asBool(): Boolean = bool.getOrThrow("bool")

        fun asUnionMember3(): UnionMember3 = unionMember3.getOrThrow("unionMember3")

        fun asOperations(): List<LiteralOperation> = operations.getOrThrow("operations")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        fun <T> accept(visitor: Visitor<T>): T =
            when {
                string != null -> visitor.visitString(string)
                number != null -> visitor.visitNumber(number)
                bool != null -> visitor.visitBool(bool)
                unionMember3 != null -> visitor.visitUnionMember3(unionMember3)
                operations != null -> visitor.visitOperations(operations)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        fun validate(): Literal = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitString(string: String) {}

                    override fun visitNumber(number: Double) {}

                    override fun visitBool(bool: Boolean) {}

                    override fun visitUnionMember3(unionMember3: UnionMember3) {
                        unionMember3.validate()
                    }

                    override fun visitOperations(operations: List<LiteralOperation>) {
                        operations.forEach { it.validate() }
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            accept(
                object : Visitor<Int> {
                    override fun visitString(string: String) = 1

                    override fun visitNumber(number: Double) = 1

                    override fun visitBool(bool: Boolean) = 1

                    override fun visitUnionMember3(unionMember3: UnionMember3) =
                        unionMember3.validity()

                    override fun visitOperations(operations: List<LiteralOperation>) =
                        operations.sumOf { it.validity().toInt() }

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Literal &&
                string == other.string &&
                number == other.number &&
                bool == other.bool &&
                unionMember3 == other.unionMember3 &&
                operations == other.operations
        }

        override fun hashCode(): Int = Objects.hash(string, number, bool, unionMember3, operations)

        override fun toString(): String =
            when {
                string != null -> "Literal{string=$string}"
                number != null -> "Literal{number=$number}"
                bool != null -> "Literal{bool=$bool}"
                unionMember3 != null -> "Literal{unionMember3=$unionMember3}"
                operations != null -> "Literal{operations=$operations}"
                _json != null -> "Literal{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Literal")
            }

        companion object {

            @JvmStatic fun ofString(string: String) = Literal(string = string)

            @JvmStatic fun ofNumber(number: Double) = Literal(number = number)

            @JvmStatic fun ofBool(bool: Boolean) = Literal(bool = bool)

            @JvmStatic
            fun ofUnionMember3(unionMember3: UnionMember3) = Literal(unionMember3 = unionMember3)

            @JvmStatic
            fun ofOperations(operations: List<LiteralOperation>) =
                Literal(operations = operations.toImmutable())
        }

        /**
         * An interface that defines how to map each variant of [Literal] to a value of type [T].
         */
        interface Visitor<out T> {

            fun visitString(string: String): T

            fun visitNumber(number: Double): T

            fun visitBool(bool: Boolean): T

            fun visitUnionMember3(unionMember3: UnionMember3): T

            fun visitOperations(operations: List<LiteralOperation>): T

            /**
             * Maps an unknown variant of [Literal] to a value of type [T].
             *
             * An instance of [Literal] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws WeaveTraceInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw WeaveTraceInvalidDataException("Unknown Literal: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Literal>(Literal::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Literal {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<UnionMember3>())?.let {
                                Literal(unionMember3 = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<String>())?.let {
                                Literal(string = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<Double>())?.let {
                                Literal(number = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<Boolean>())?.let {
                                Literal(bool = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<List<LiteralOperation>>())?.let {
                                Literal(operations = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants.
                    0 -> Literal(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Literal>(Literal::class) {

            override fun serialize(
                value: Literal,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.string != null -> generator.writeObject(value.string)
                    value.number != null -> generator.writeObject(value.number)
                    value.bool != null -> generator.writeObject(value.bool)
                    value.unionMember3 != null -> generator.writeObject(value.unionMember3)
                    value.operations != null -> generator.writeObject(value.operations)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Literal")
                }
            }
        }

        class UnionMember3
        @JsonCreator
        private constructor(
            @com.fasterxml.jackson.annotation.JsonValue
            private val additionalProperties: Map<String, JsonValue>
        ) {

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [UnionMember3]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [UnionMember3]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(unionMember3: UnionMember3) = apply {
                    additionalProperties = unionMember3.additionalProperties.toMutableMap()
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [UnionMember3].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): UnionMember3 = UnionMember3(additionalProperties.toImmutable())
            }

            private var validated: Boolean = false

            fun validate(): UnionMember3 = apply {
                if (validated) {
                    return@apply
                }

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
            @JvmSynthetic
            internal fun validity(): Int =
                additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is UnionMember3 && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "UnionMember3{additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LiteralOperation &&
            literal == other.literal &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(literal, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "LiteralOperation{literal=$literal, additionalProperties=$additionalProperties}"
}
