// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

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
import com.weave.api.core.checkKnown
import com.weave.api.core.checkRequired
import com.weave.api.core.getOrThrow
import com.weave.api.core.toImmutable
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class CallUpsertBatchResponse
private constructor(
    private val res: JsonField<List<Re>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("res") @ExcludeMissing res: JsonField<List<Re>> = JsonMissing.of()
    ) : this(res, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun res(): List<Re> = res.getRequired("res")

    /**
     * Returns the raw JSON value of [res].
     *
     * Unlike [res], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("res") @ExcludeMissing fun _res(): JsonField<List<Re>> = res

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
         * Returns a mutable builder for constructing an instance of [CallUpsertBatchResponse].
         *
         * The following fields are required:
         * ```java
         * .res()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CallUpsertBatchResponse]. */
    class Builder internal constructor() {

        private var res: JsonField<MutableList<Re>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(callUpsertBatchResponse: CallUpsertBatchResponse) = apply {
            res = callUpsertBatchResponse.res.map { it.toMutableList() }
            additionalProperties = callUpsertBatchResponse.additionalProperties.toMutableMap()
        }

        fun res(res: List<Re>) = res(JsonField.of(res))

        /**
         * Sets [Builder.res] to an arbitrary JSON value.
         *
         * You should usually call [Builder.res] with a well-typed `List<Re>` value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun res(res: JsonField<List<Re>>) = apply { this.res = res.map { it.toMutableList() } }

        /**
         * Adds a single [Re] to [res].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRe(re: Re) = apply {
            res = (res ?: JsonField.of(mutableListOf())).also { checkKnown("res", it).add(re) }
        }

        /** Alias for calling [addRe] with `Re.ofCallStartRes(callStartRes)`. */
        fun addRe(callStartRes: Re.CallStartRes) = addRe(Re.ofCallStartRes(callStartRes))

        /** Alias for calling [addRe] with `Re.ofCallEndRes(callEndRes)`. */
        fun addRe(callEndRes: JsonValue) = addRe(Re.ofCallEndRes(callEndRes))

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
         * Returns an immutable instance of [CallUpsertBatchResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .res()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CallUpsertBatchResponse =
            CallUpsertBatchResponse(
                checkRequired("res", res).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): CallUpsertBatchResponse = apply {
        if (validated) {
            return@apply
        }

        res().forEach { it.validate() }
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
    internal fun validity(): Int = (res.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    @JsonDeserialize(using = Re.Deserializer::class)
    @JsonSerialize(using = Re.Serializer::class)
    class Re
    private constructor(
        private val callStartRes: CallStartRes? = null,
        private val callEndRes: JsonValue? = null,
        private val _json: JsonValue? = null,
    ) {

        fun callStartRes(): Optional<CallStartRes> = Optional.ofNullable(callStartRes)

        fun callEndRes(): Optional<JsonValue> = Optional.ofNullable(callEndRes)

        fun isCallStartRes(): Boolean = callStartRes != null

        fun isCallEndRes(): Boolean = callEndRes != null

        fun asCallStartRes(): CallStartRes = callStartRes.getOrThrow("callStartRes")

        fun asCallEndRes(): JsonValue = callEndRes.getOrThrow("callEndRes")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        fun <T> accept(visitor: Visitor<T>): T =
            when {
                callStartRes != null -> visitor.visitCallStartRes(callStartRes)
                callEndRes != null -> visitor.visitCallEndRes(callEndRes)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        fun validate(): Re = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitCallStartRes(callStartRes: CallStartRes) {
                        callStartRes.validate()
                    }

                    override fun visitCallEndRes(callEndRes: JsonValue) {}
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
                    override fun visitCallStartRes(callStartRes: CallStartRes) =
                        callStartRes.validity()

                    override fun visitCallEndRes(callEndRes: JsonValue) = 1

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Re &&
                callStartRes == other.callStartRes &&
                callEndRes == other.callEndRes
        }

        override fun hashCode(): Int = Objects.hash(callStartRes, callEndRes)

        override fun toString(): String =
            when {
                callStartRes != null -> "Re{callStartRes=$callStartRes}"
                callEndRes != null -> "Re{callEndRes=$callEndRes}"
                _json != null -> "Re{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Re")
            }

        companion object {

            @JvmStatic
            fun ofCallStartRes(callStartRes: CallStartRes) = Re(callStartRes = callStartRes)

            @JvmStatic fun ofCallEndRes(callEndRes: JsonValue) = Re(callEndRes = callEndRes)
        }

        /** An interface that defines how to map each variant of [Re] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitCallStartRes(callStartRes: CallStartRes): T

            fun visitCallEndRes(callEndRes: JsonValue): T

            /**
             * Maps an unknown variant of [Re] to a value of type [T].
             *
             * An instance of [Re] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version
             * than the API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws WeaveTraceInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw WeaveTraceInvalidDataException("Unknown Re: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Re>(Re::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Re {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<CallStartRes>())?.let {
                                Re(callStartRes = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<JsonValue>())?.let {
                                Re(callEndRes = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants.
                    0 -> Re(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Re>(Re::class) {

            override fun serialize(
                value: Re,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.callStartRes != null -> generator.writeObject(value.callStartRes)
                    value.callEndRes != null -> generator.writeObject(value.callEndRes)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Re")
                }
            }
        }

        class CallStartRes
        private constructor(
            private val id: JsonField<String>,
            private val traceId: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("trace_id")
                @ExcludeMissing
                traceId: JsonField<String> = JsonMissing.of(),
            ) : this(id, traceId, mutableMapOf())

            /**
             * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun traceId(): String = traceId.getRequired("trace_id")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [traceId].
             *
             * Unlike [traceId], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("trace_id") @ExcludeMissing fun _traceId(): JsonField<String> = traceId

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
                 * Returns a mutable builder for constructing an instance of [CallStartRes].
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .traceId()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [CallStartRes]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var traceId: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(callStartRes: CallStartRes) = apply {
                    id = callStartRes.id
                    traceId = callStartRes.traceId
                    additionalProperties = callStartRes.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun traceId(traceId: String) = traceId(JsonField.of(traceId))

                /**
                 * Sets [Builder.traceId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.traceId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun traceId(traceId: JsonField<String>) = apply { this.traceId = traceId }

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
                 * Returns an immutable instance of [CallStartRes].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .traceId()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): CallStartRes =
                    CallStartRes(
                        checkRequired("id", id),
                        checkRequired("traceId", traceId),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            fun validate(): CallStartRes = apply {
                if (validated) {
                    return@apply
                }

                id()
                traceId()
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
                (if (id.asKnown().isPresent) 1 else 0) + (if (traceId.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CallStartRes &&
                    id == other.id &&
                    traceId == other.traceId &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(id, traceId, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "CallStartRes{id=$id, traceId=$traceId, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CallUpsertBatchResponse &&
            res == other.res &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(res, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CallUpsertBatchResponse{res=$res, additionalProperties=$additionalProperties}"
}
