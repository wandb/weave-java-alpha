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
import com.weave.api.core.Params
import com.weave.api.core.allMaxBy
import com.weave.api.core.checkKnown
import com.weave.api.core.checkRequired
import com.weave.api.core.getOrThrow
import com.weave.api.core.http.Headers
import com.weave.api.core.http.QueryParams
import com.weave.api.core.toImmutable
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Call Start Batch */
class CallUpsertBatchParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun batch(): List<Batch> = body.batch()

    /**
     * Returns the raw JSON value of [batch].
     *
     * Unlike [batch], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _batch(): JsonField<List<Batch>> = body._batch()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [CallUpsertBatchParams].
         *
         * The following fields are required:
         * ```java
         * .batch()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CallUpsertBatchParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(callUpsertBatchParams: CallUpsertBatchParams) = apply {
            body = callUpsertBatchParams.body.toBuilder()
            additionalHeaders = callUpsertBatchParams.additionalHeaders.toBuilder()
            additionalQueryParams = callUpsertBatchParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [batch]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun batch(batch: List<Batch>) = apply { body.batch(batch) }

        /**
         * Sets [Builder.batch] to an arbitrary JSON value.
         *
         * You should usually call [Builder.batch] with a well-typed `List<Batch>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun batch(batch: JsonField<List<Batch>>) = apply { body.batch(batch) }

        /**
         * Adds a single [Batch] to [Builder.batch].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBatch(batch: Batch) = apply { body.addBatch(batch) }

        /** Alias for calling [addBatch] with `Batch.ofCallBatchStartMode(callBatchStartMode)`. */
        fun addBatch(callBatchStartMode: Batch.CallBatchStartMode) = apply {
            body.addBatch(callBatchStartMode)
        }

        /** Alias for calling [addBatch] with `Batch.ofCallBatchEndMode(callBatchEndMode)`. */
        fun addBatch(callBatchEndMode: Batch.CallBatchEndMode) = apply {
            body.addBatch(callBatchEndMode)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [CallUpsertBatchParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .batch()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CallUpsertBatchParams =
            CallUpsertBatchParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    private constructor(
        private val batch: JsonField<List<Batch>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("batch") @ExcludeMissing batch: JsonField<List<Batch>> = JsonMissing.of()
        ) : this(batch, mutableMapOf())

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun batch(): List<Batch> = batch.getRequired("batch")

        /**
         * Returns the raw JSON value of [batch].
         *
         * Unlike [batch], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("batch") @ExcludeMissing fun _batch(): JsonField<List<Batch>> = batch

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .batch()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var batch: JsonField<MutableList<Batch>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                batch = body.batch.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun batch(batch: List<Batch>) = batch(JsonField.of(batch))

            /**
             * Sets [Builder.batch] to an arbitrary JSON value.
             *
             * You should usually call [Builder.batch] with a well-typed `List<Batch>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun batch(batch: JsonField<List<Batch>>) = apply {
                this.batch = batch.map { it.toMutableList() }
            }

            /**
             * Adds a single [Batch] to [Builder.batch].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addBatch(batch: Batch) = apply {
                this.batch =
                    (this.batch ?: JsonField.of(mutableListOf())).also {
                        checkKnown("batch", it).add(batch)
                    }
            }

            /**
             * Alias for calling [addBatch] with `Batch.ofCallBatchStartMode(callBatchStartMode)`.
             */
            fun addBatch(callBatchStartMode: Batch.CallBatchStartMode) =
                addBatch(Batch.ofCallBatchStartMode(callBatchStartMode))

            /** Alias for calling [addBatch] with `Batch.ofCallBatchEndMode(callBatchEndMode)`. */
            fun addBatch(callBatchEndMode: Batch.CallBatchEndMode) =
                addBatch(Batch.ofCallBatchEndMode(callBatchEndMode))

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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .batch()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("batch", batch).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            batch().forEach { it.validate() }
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
            (batch.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                batch == other.batch &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(batch, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Body{batch=$batch, additionalProperties=$additionalProperties}"
    }

    @JsonDeserialize(using = Batch.Deserializer::class)
    @JsonSerialize(using = Batch.Serializer::class)
    class Batch
    private constructor(
        private val callBatchStartMode: CallBatchStartMode? = null,
        private val callBatchEndMode: CallBatchEndMode? = null,
        private val _json: JsonValue? = null,
    ) {

        fun callBatchStartMode(): Optional<CallBatchStartMode> =
            Optional.ofNullable(callBatchStartMode)

        fun callBatchEndMode(): Optional<CallBatchEndMode> = Optional.ofNullable(callBatchEndMode)

        fun isCallBatchStartMode(): Boolean = callBatchStartMode != null

        fun isCallBatchEndMode(): Boolean = callBatchEndMode != null

        fun asCallBatchStartMode(): CallBatchStartMode =
            callBatchStartMode.getOrThrow("callBatchStartMode")

        fun asCallBatchEndMode(): CallBatchEndMode = callBatchEndMode.getOrThrow("callBatchEndMode")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        fun <T> accept(visitor: Visitor<T>): T =
            when {
                callBatchStartMode != null -> visitor.visitCallBatchStartMode(callBatchStartMode)
                callBatchEndMode != null -> visitor.visitCallBatchEndMode(callBatchEndMode)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        fun validate(): Batch = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitCallBatchStartMode(callBatchStartMode: CallBatchStartMode) {
                        callBatchStartMode.validate()
                    }

                    override fun visitCallBatchEndMode(callBatchEndMode: CallBatchEndMode) {
                        callBatchEndMode.validate()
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
                    override fun visitCallBatchStartMode(callBatchStartMode: CallBatchStartMode) =
                        callBatchStartMode.validity()

                    override fun visitCallBatchEndMode(callBatchEndMode: CallBatchEndMode) =
                        callBatchEndMode.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Batch &&
                callBatchStartMode == other.callBatchStartMode &&
                callBatchEndMode == other.callBatchEndMode
        }

        override fun hashCode(): Int = Objects.hash(callBatchStartMode, callBatchEndMode)

        override fun toString(): String =
            when {
                callBatchStartMode != null -> "Batch{callBatchStartMode=$callBatchStartMode}"
                callBatchEndMode != null -> "Batch{callBatchEndMode=$callBatchEndMode}"
                _json != null -> "Batch{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Batch")
            }

        companion object {

            @JvmStatic
            fun ofCallBatchStartMode(callBatchStartMode: CallBatchStartMode) =
                Batch(callBatchStartMode = callBatchStartMode)

            @JvmStatic
            fun ofCallBatchEndMode(callBatchEndMode: CallBatchEndMode) =
                Batch(callBatchEndMode = callBatchEndMode)
        }

        /** An interface that defines how to map each variant of [Batch] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitCallBatchStartMode(callBatchStartMode: CallBatchStartMode): T

            fun visitCallBatchEndMode(callBatchEndMode: CallBatchEndMode): T

            /**
             * Maps an unknown variant of [Batch] to a value of type [T].
             *
             * An instance of [Batch] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws WeaveTraceInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw WeaveTraceInvalidDataException("Unknown Batch: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Batch>(Batch::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Batch {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<CallBatchStartMode>())?.let {
                                Batch(callBatchStartMode = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<CallBatchEndMode>())?.let {
                                Batch(callBatchEndMode = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Batch(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Batch>(Batch::class) {

            override fun serialize(
                value: Batch,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.callBatchStartMode != null ->
                        generator.writeObject(value.callBatchStartMode)
                    value.callBatchEndMode != null -> generator.writeObject(value.callBatchEndMode)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Batch")
                }
            }
        }

        class CallBatchStartMode
        private constructor(
            private val req: JsonField<Req>,
            private val mode: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("req") @ExcludeMissing req: JsonField<Req> = JsonMissing.of(),
                @JsonProperty("mode") @ExcludeMissing mode: JsonField<String> = JsonMissing.of(),
            ) : this(req, mode, mutableMapOf())

            /**
             * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun req(): Req = req.getRequired("req")

            /**
             * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun mode(): Optional<String> = mode.getOptional("mode")

            /**
             * Returns the raw JSON value of [req].
             *
             * Unlike [req], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("req") @ExcludeMissing fun _req(): JsonField<Req> = req

            /**
             * Returns the raw JSON value of [mode].
             *
             * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<String> = mode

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
                 * Returns a mutable builder for constructing an instance of [CallBatchStartMode].
                 *
                 * The following fields are required:
                 * ```java
                 * .req()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [CallBatchStartMode]. */
            class Builder internal constructor() {

                private var req: JsonField<Req>? = null
                private var mode: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(callBatchStartMode: CallBatchStartMode) = apply {
                    req = callBatchStartMode.req
                    mode = callBatchStartMode.mode
                    additionalProperties = callBatchStartMode.additionalProperties.toMutableMap()
                }

                fun req(req: Req) = req(JsonField.of(req))

                /**
                 * Sets [Builder.req] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.req] with a well-typed [Req] value instead. This
                 * method is primarily for setting the field to an undocumented or not yet supported
                 * value.
                 */
                fun req(req: JsonField<Req>) = apply { this.req = req }

                fun mode(mode: String) = mode(JsonField.of(mode))

                /**
                 * Sets [Builder.mode] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.mode] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun mode(mode: JsonField<String>) = apply { this.mode = mode }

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
                 * Returns an immutable instance of [CallBatchStartMode].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .req()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): CallBatchStartMode =
                    CallBatchStartMode(
                        checkRequired("req", req),
                        mode,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            fun validate(): CallBatchStartMode = apply {
                if (validated) {
                    return@apply
                }

                req().validate()
                mode()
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
                (req.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (mode.asKnown().isPresent) 1 else 0)

            class Req
            private constructor(
                private val start: JsonField<Start>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("start")
                    @ExcludeMissing
                    start: JsonField<Start> = JsonMissing.of()
                ) : this(start, mutableMapOf())

                /**
                 * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun start(): Start = start.getRequired("start")

                /**
                 * Returns the raw JSON value of [start].
                 *
                 * Unlike [start], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("start") @ExcludeMissing fun _start(): JsonField<Start> = start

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
                     * Returns a mutable builder for constructing an instance of [Req].
                     *
                     * The following fields are required:
                     * ```java
                     * .start()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Req]. */
                class Builder internal constructor() {

                    private var start: JsonField<Start>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(req: Req) = apply {
                        start = req.start
                        additionalProperties = req.additionalProperties.toMutableMap()
                    }

                    fun start(start: Start) = start(JsonField.of(start))

                    /**
                     * Sets [Builder.start] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.start] with a well-typed [Start] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun start(start: JsonField<Start>) = apply { this.start = start }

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
                     * Returns an immutable instance of [Req].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .start()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Req =
                        Req(checkRequired("start", start), additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                fun validate(): Req = apply {
                    if (validated) {
                        return@apply
                    }

                    start().validate()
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
                internal fun validity(): Int = (start.asKnown().getOrNull()?.validity() ?: 0)

                class Start
                private constructor(
                    private val attributes: JsonField<Attributes>,
                    private val inputs: JsonField<Inputs>,
                    private val opName: JsonField<String>,
                    private val projectId: JsonField<String>,
                    private val startedAt: JsonField<OffsetDateTime>,
                    private val id: JsonField<String>,
                    private val displayName: JsonField<String>,
                    private val parentId: JsonField<String>,
                    private val threadId: JsonField<String>,
                    private val traceId: JsonField<String>,
                    private val turnId: JsonField<String>,
                    private val wbRunId: JsonField<String>,
                    private val wbRunStep: JsonField<Long>,
                    private val wbUserId: JsonField<String>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("attributes")
                        @ExcludeMissing
                        attributes: JsonField<Attributes> = JsonMissing.of(),
                        @JsonProperty("inputs")
                        @ExcludeMissing
                        inputs: JsonField<Inputs> = JsonMissing.of(),
                        @JsonProperty("op_name")
                        @ExcludeMissing
                        opName: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("project_id")
                        @ExcludeMissing
                        projectId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("started_at")
                        @ExcludeMissing
                        startedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                        @JsonProperty("id")
                        @ExcludeMissing
                        id: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("display_name")
                        @ExcludeMissing
                        displayName: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("parent_id")
                        @ExcludeMissing
                        parentId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("thread_id")
                        @ExcludeMissing
                        threadId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("trace_id")
                        @ExcludeMissing
                        traceId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("turn_id")
                        @ExcludeMissing
                        turnId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("wb_run_id")
                        @ExcludeMissing
                        wbRunId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("wb_run_step")
                        @ExcludeMissing
                        wbRunStep: JsonField<Long> = JsonMissing.of(),
                        @JsonProperty("wb_user_id")
                        @ExcludeMissing
                        wbUserId: JsonField<String> = JsonMissing.of(),
                    ) : this(
                        attributes,
                        inputs,
                        opName,
                        projectId,
                        startedAt,
                        id,
                        displayName,
                        parentId,
                        threadId,
                        traceId,
                        turnId,
                        wbRunId,
                        wbRunStep,
                        wbUserId,
                        mutableMapOf(),
                    )

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun attributes(): Attributes = attributes.getRequired("attributes")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun inputs(): Inputs = inputs.getRequired("inputs")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun opName(): String = opName.getRequired("op_name")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun projectId(): String = projectId.getRequired("project_id")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun startedAt(): OffsetDateTime = startedAt.getRequired("started_at")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun id(): Optional<String> = id.getOptional("id")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun displayName(): Optional<String> = displayName.getOptional("display_name")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun parentId(): Optional<String> = parentId.getOptional("parent_id")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun threadId(): Optional<String> = threadId.getOptional("thread_id")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun traceId(): Optional<String> = traceId.getOptional("trace_id")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun turnId(): Optional<String> = turnId.getOptional("turn_id")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun wbRunId(): Optional<String> = wbRunId.getOptional("wb_run_id")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun wbRunStep(): Optional<Long> = wbRunStep.getOptional("wb_run_step")

                    /**
                     * Do not set directly. Server will automatically populate this field.
                     *
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun wbUserId(): Optional<String> = wbUserId.getOptional("wb_user_id")

                    /**
                     * Returns the raw JSON value of [attributes].
                     *
                     * Unlike [attributes], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("attributes")
                    @ExcludeMissing
                    fun _attributes(): JsonField<Attributes> = attributes

                    /**
                     * Returns the raw JSON value of [inputs].
                     *
                     * Unlike [inputs], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("inputs")
                    @ExcludeMissing
                    fun _inputs(): JsonField<Inputs> = inputs

                    /**
                     * Returns the raw JSON value of [opName].
                     *
                     * Unlike [opName], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("op_name")
                    @ExcludeMissing
                    fun _opName(): JsonField<String> = opName

                    /**
                     * Returns the raw JSON value of [projectId].
                     *
                     * Unlike [projectId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    fun _projectId(): JsonField<String> = projectId

                    /**
                     * Returns the raw JSON value of [startedAt].
                     *
                     * Unlike [startedAt], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("started_at")
                    @ExcludeMissing
                    fun _startedAt(): JsonField<OffsetDateTime> = startedAt

                    /**
                     * Returns the raw JSON value of [id].
                     *
                     * Unlike [id], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

                    /**
                     * Returns the raw JSON value of [displayName].
                     *
                     * Unlike [displayName], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("display_name")
                    @ExcludeMissing
                    fun _displayName(): JsonField<String> = displayName

                    /**
                     * Returns the raw JSON value of [parentId].
                     *
                     * Unlike [parentId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("parent_id")
                    @ExcludeMissing
                    fun _parentId(): JsonField<String> = parentId

                    /**
                     * Returns the raw JSON value of [threadId].
                     *
                     * Unlike [threadId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("thread_id")
                    @ExcludeMissing
                    fun _threadId(): JsonField<String> = threadId

                    /**
                     * Returns the raw JSON value of [traceId].
                     *
                     * Unlike [traceId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("trace_id")
                    @ExcludeMissing
                    fun _traceId(): JsonField<String> = traceId

                    /**
                     * Returns the raw JSON value of [turnId].
                     *
                     * Unlike [turnId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("turn_id")
                    @ExcludeMissing
                    fun _turnId(): JsonField<String> = turnId

                    /**
                     * Returns the raw JSON value of [wbRunId].
                     *
                     * Unlike [wbRunId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("wb_run_id")
                    @ExcludeMissing
                    fun _wbRunId(): JsonField<String> = wbRunId

                    /**
                     * Returns the raw JSON value of [wbRunStep].
                     *
                     * Unlike [wbRunStep], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("wb_run_step")
                    @ExcludeMissing
                    fun _wbRunStep(): JsonField<Long> = wbRunStep

                    /**
                     * Returns the raw JSON value of [wbUserId].
                     *
                     * Unlike [wbUserId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("wb_user_id")
                    @ExcludeMissing
                    fun _wbUserId(): JsonField<String> = wbUserId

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
                         * Returns a mutable builder for constructing an instance of [Start].
                         *
                         * The following fields are required:
                         * ```java
                         * .attributes()
                         * .inputs()
                         * .opName()
                         * .projectId()
                         * .startedAt()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Start]. */
                    class Builder internal constructor() {

                        private var attributes: JsonField<Attributes>? = null
                        private var inputs: JsonField<Inputs>? = null
                        private var opName: JsonField<String>? = null
                        private var projectId: JsonField<String>? = null
                        private var startedAt: JsonField<OffsetDateTime>? = null
                        private var id: JsonField<String> = JsonMissing.of()
                        private var displayName: JsonField<String> = JsonMissing.of()
                        private var parentId: JsonField<String> = JsonMissing.of()
                        private var threadId: JsonField<String> = JsonMissing.of()
                        private var traceId: JsonField<String> = JsonMissing.of()
                        private var turnId: JsonField<String> = JsonMissing.of()
                        private var wbRunId: JsonField<String> = JsonMissing.of()
                        private var wbRunStep: JsonField<Long> = JsonMissing.of()
                        private var wbUserId: JsonField<String> = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(start: Start) = apply {
                            attributes = start.attributes
                            inputs = start.inputs
                            opName = start.opName
                            projectId = start.projectId
                            startedAt = start.startedAt
                            id = start.id
                            displayName = start.displayName
                            parentId = start.parentId
                            threadId = start.threadId
                            traceId = start.traceId
                            turnId = start.turnId
                            wbRunId = start.wbRunId
                            wbRunStep = start.wbRunStep
                            wbUserId = start.wbUserId
                            additionalProperties = start.additionalProperties.toMutableMap()
                        }

                        fun attributes(attributes: Attributes) =
                            attributes(JsonField.of(attributes))

                        /**
                         * Sets [Builder.attributes] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.attributes] with a well-typed
                         * [Attributes] value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun attributes(attributes: JsonField<Attributes>) = apply {
                            this.attributes = attributes
                        }

                        fun inputs(inputs: Inputs) = inputs(JsonField.of(inputs))

                        /**
                         * Sets [Builder.inputs] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.inputs] with a well-typed [Inputs] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun inputs(inputs: JsonField<Inputs>) = apply { this.inputs = inputs }

                        fun opName(opName: String) = opName(JsonField.of(opName))

                        /**
                         * Sets [Builder.opName] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.opName] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun opName(opName: JsonField<String>) = apply { this.opName = opName }

                        fun projectId(projectId: String) = projectId(JsonField.of(projectId))

                        /**
                         * Sets [Builder.projectId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.projectId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun projectId(projectId: JsonField<String>) = apply {
                            this.projectId = projectId
                        }

                        fun startedAt(startedAt: OffsetDateTime) =
                            startedAt(JsonField.of(startedAt))

                        /**
                         * Sets [Builder.startedAt] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.startedAt] with a well-typed
                         * [OffsetDateTime] value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun startedAt(startedAt: JsonField<OffsetDateTime>) = apply {
                            this.startedAt = startedAt
                        }

                        fun id(id: String?) = id(JsonField.ofNullable(id))

                        /** Alias for calling [Builder.id] with `id.orElse(null)`. */
                        fun id(id: Optional<String>) = id(id.getOrNull())

                        /**
                         * Sets [Builder.id] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.id] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun id(id: JsonField<String>) = apply { this.id = id }

                        fun displayName(displayName: String?) =
                            displayName(JsonField.ofNullable(displayName))

                        /**
                         * Alias for calling [Builder.displayName] with `displayName.orElse(null)`.
                         */
                        fun displayName(displayName: Optional<String>) =
                            displayName(displayName.getOrNull())

                        /**
                         * Sets [Builder.displayName] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.displayName] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun displayName(displayName: JsonField<String>) = apply {
                            this.displayName = displayName
                        }

                        fun parentId(parentId: String?) = parentId(JsonField.ofNullable(parentId))

                        /** Alias for calling [Builder.parentId] with `parentId.orElse(null)`. */
                        fun parentId(parentId: Optional<String>) = parentId(parentId.getOrNull())

                        /**
                         * Sets [Builder.parentId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.parentId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun parentId(parentId: JsonField<String>) = apply {
                            this.parentId = parentId
                        }

                        fun threadId(threadId: String?) = threadId(JsonField.ofNullable(threadId))

                        /** Alias for calling [Builder.threadId] with `threadId.orElse(null)`. */
                        fun threadId(threadId: Optional<String>) = threadId(threadId.getOrNull())

                        /**
                         * Sets [Builder.threadId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.threadId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun threadId(threadId: JsonField<String>) = apply {
                            this.threadId = threadId
                        }

                        fun traceId(traceId: String?) = traceId(JsonField.ofNullable(traceId))

                        /** Alias for calling [Builder.traceId] with `traceId.orElse(null)`. */
                        fun traceId(traceId: Optional<String>) = traceId(traceId.getOrNull())

                        /**
                         * Sets [Builder.traceId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.traceId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun traceId(traceId: JsonField<String>) = apply { this.traceId = traceId }

                        fun turnId(turnId: String?) = turnId(JsonField.ofNullable(turnId))

                        /** Alias for calling [Builder.turnId] with `turnId.orElse(null)`. */
                        fun turnId(turnId: Optional<String>) = turnId(turnId.getOrNull())

                        /**
                         * Sets [Builder.turnId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.turnId] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun turnId(turnId: JsonField<String>) = apply { this.turnId = turnId }

                        fun wbRunId(wbRunId: String?) = wbRunId(JsonField.ofNullable(wbRunId))

                        /** Alias for calling [Builder.wbRunId] with `wbRunId.orElse(null)`. */
                        fun wbRunId(wbRunId: Optional<String>) = wbRunId(wbRunId.getOrNull())

                        /**
                         * Sets [Builder.wbRunId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.wbRunId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun wbRunId(wbRunId: JsonField<String>) = apply { this.wbRunId = wbRunId }

                        fun wbRunStep(wbRunStep: Long?) = wbRunStep(JsonField.ofNullable(wbRunStep))

                        /**
                         * Alias for [Builder.wbRunStep].
                         *
                         * This unboxed primitive overload exists for backwards compatibility.
                         */
                        fun wbRunStep(wbRunStep: Long) = wbRunStep(wbRunStep as Long?)

                        /** Alias for calling [Builder.wbRunStep] with `wbRunStep.orElse(null)`. */
                        fun wbRunStep(wbRunStep: Optional<Long>) = wbRunStep(wbRunStep.getOrNull())

                        /**
                         * Sets [Builder.wbRunStep] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.wbRunStep] with a well-typed [Long]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun wbRunStep(wbRunStep: JsonField<Long>) = apply {
                            this.wbRunStep = wbRunStep
                        }

                        /** Do not set directly. Server will automatically populate this field. */
                        fun wbUserId(wbUserId: String?) = wbUserId(JsonField.ofNullable(wbUserId))

                        /** Alias for calling [Builder.wbUserId] with `wbUserId.orElse(null)`. */
                        fun wbUserId(wbUserId: Optional<String>) = wbUserId(wbUserId.getOrNull())

                        /**
                         * Sets [Builder.wbUserId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.wbUserId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun wbUserId(wbUserId: JsonField<String>) = apply {
                            this.wbUserId = wbUserId
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [Start].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .attributes()
                         * .inputs()
                         * .opName()
                         * .projectId()
                         * .startedAt()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): Start =
                            Start(
                                checkRequired("attributes", attributes),
                                checkRequired("inputs", inputs),
                                checkRequired("opName", opName),
                                checkRequired("projectId", projectId),
                                checkRequired("startedAt", startedAt),
                                id,
                                displayName,
                                parentId,
                                threadId,
                                traceId,
                                turnId,
                                wbRunId,
                                wbRunStep,
                                wbUserId,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    fun validate(): Start = apply {
                        if (validated) {
                            return@apply
                        }

                        attributes().validate()
                        inputs().validate()
                        opName()
                        projectId()
                        startedAt()
                        id()
                        displayName()
                        parentId()
                        threadId()
                        traceId()
                        turnId()
                        wbRunId()
                        wbRunStep()
                        wbUserId()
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
                        (attributes.asKnown().getOrNull()?.validity() ?: 0) +
                            (inputs.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (opName.asKnown().isPresent) 1 else 0) +
                            (if (projectId.asKnown().isPresent) 1 else 0) +
                            (if (startedAt.asKnown().isPresent) 1 else 0) +
                            (if (id.asKnown().isPresent) 1 else 0) +
                            (if (displayName.asKnown().isPresent) 1 else 0) +
                            (if (parentId.asKnown().isPresent) 1 else 0) +
                            (if (threadId.asKnown().isPresent) 1 else 0) +
                            (if (traceId.asKnown().isPresent) 1 else 0) +
                            (if (turnId.asKnown().isPresent) 1 else 0) +
                            (if (wbRunId.asKnown().isPresent) 1 else 0) +
                            (if (wbRunStep.asKnown().isPresent) 1 else 0) +
                            (if (wbUserId.asKnown().isPresent) 1 else 0)

                    class Attributes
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

                            /**
                             * Returns a mutable builder for constructing an instance of
                             * [Attributes].
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [Attributes]. */
                        class Builder internal constructor() {

                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(attributes: Attributes) = apply {
                                additionalProperties =
                                    attributes.additionalProperties.toMutableMap()
                            }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [Attributes].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             */
                            fun build(): Attributes = Attributes(additionalProperties.toImmutable())
                        }

                        private var validated: Boolean = false

                        fun validate(): Attributes = apply {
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            additionalProperties.count { (_, value) ->
                                !value.isNull() && !value.isMissing()
                            }

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Attributes &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "Attributes{additionalProperties=$additionalProperties}"
                    }

                    class Inputs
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

                            /**
                             * Returns a mutable builder for constructing an instance of [Inputs].
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [Inputs]. */
                        class Builder internal constructor() {

                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(inputs: Inputs) = apply {
                                additionalProperties = inputs.additionalProperties.toMutableMap()
                            }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [Inputs].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             */
                            fun build(): Inputs = Inputs(additionalProperties.toImmutable())
                        }

                        private var validated: Boolean = false

                        fun validate(): Inputs = apply {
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            additionalProperties.count { (_, value) ->
                                !value.isNull() && !value.isMissing()
                            }

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Inputs &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "Inputs{additionalProperties=$additionalProperties}"
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Start &&
                            attributes == other.attributes &&
                            inputs == other.inputs &&
                            opName == other.opName &&
                            projectId == other.projectId &&
                            startedAt == other.startedAt &&
                            id == other.id &&
                            displayName == other.displayName &&
                            parentId == other.parentId &&
                            threadId == other.threadId &&
                            traceId == other.traceId &&
                            turnId == other.turnId &&
                            wbRunId == other.wbRunId &&
                            wbRunStep == other.wbRunStep &&
                            wbUserId == other.wbUserId &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            attributes,
                            inputs,
                            opName,
                            projectId,
                            startedAt,
                            id,
                            displayName,
                            parentId,
                            threadId,
                            traceId,
                            turnId,
                            wbRunId,
                            wbRunStep,
                            wbUserId,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "Start{attributes=$attributes, inputs=$inputs, opName=$opName, projectId=$projectId, startedAt=$startedAt, id=$id, displayName=$displayName, parentId=$parentId, threadId=$threadId, traceId=$traceId, turnId=$turnId, wbRunId=$wbRunId, wbRunStep=$wbRunStep, wbUserId=$wbUserId, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Req &&
                        start == other.start &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(start, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Req{start=$start, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CallBatchStartMode &&
                    req == other.req &&
                    mode == other.mode &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(req, mode, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "CallBatchStartMode{req=$req, mode=$mode, additionalProperties=$additionalProperties}"
        }

        class CallBatchEndMode
        private constructor(
            private val req: JsonField<Req>,
            private val mode: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("req") @ExcludeMissing req: JsonField<Req> = JsonMissing.of(),
                @JsonProperty("mode") @ExcludeMissing mode: JsonField<String> = JsonMissing.of(),
            ) : this(req, mode, mutableMapOf())

            /**
             * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun req(): Req = req.getRequired("req")

            /**
             * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun mode(): Optional<String> = mode.getOptional("mode")

            /**
             * Returns the raw JSON value of [req].
             *
             * Unlike [req], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("req") @ExcludeMissing fun _req(): JsonField<Req> = req

            /**
             * Returns the raw JSON value of [mode].
             *
             * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<String> = mode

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
                 * Returns a mutable builder for constructing an instance of [CallBatchEndMode].
                 *
                 * The following fields are required:
                 * ```java
                 * .req()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [CallBatchEndMode]. */
            class Builder internal constructor() {

                private var req: JsonField<Req>? = null
                private var mode: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(callBatchEndMode: CallBatchEndMode) = apply {
                    req = callBatchEndMode.req
                    mode = callBatchEndMode.mode
                    additionalProperties = callBatchEndMode.additionalProperties.toMutableMap()
                }

                fun req(req: Req) = req(JsonField.of(req))

                /**
                 * Sets [Builder.req] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.req] with a well-typed [Req] value instead. This
                 * method is primarily for setting the field to an undocumented or not yet supported
                 * value.
                 */
                fun req(req: JsonField<Req>) = apply { this.req = req }

                fun mode(mode: String) = mode(JsonField.of(mode))

                /**
                 * Sets [Builder.mode] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.mode] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun mode(mode: JsonField<String>) = apply { this.mode = mode }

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
                 * Returns an immutable instance of [CallBatchEndMode].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .req()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): CallBatchEndMode =
                    CallBatchEndMode(
                        checkRequired("req", req),
                        mode,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            fun validate(): CallBatchEndMode = apply {
                if (validated) {
                    return@apply
                }

                req().validate()
                mode()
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
                (req.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (mode.asKnown().isPresent) 1 else 0)

            class Req
            private constructor(
                private val end: JsonField<End>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("end") @ExcludeMissing end: JsonField<End> = JsonMissing.of()
                ) : this(end, mutableMapOf())

                /**
                 * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun end(): End = end.getRequired("end")

                /**
                 * Returns the raw JSON value of [end].
                 *
                 * Unlike [end], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("end") @ExcludeMissing fun _end(): JsonField<End> = end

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
                     * Returns a mutable builder for constructing an instance of [Req].
                     *
                     * The following fields are required:
                     * ```java
                     * .end()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Req]. */
                class Builder internal constructor() {

                    private var end: JsonField<End>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(req: Req) = apply {
                        end = req.end
                        additionalProperties = req.additionalProperties.toMutableMap()
                    }

                    fun end(end: End) = end(JsonField.of(end))

                    /**
                     * Sets [Builder.end] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.end] with a well-typed [End] value instead.
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun end(end: JsonField<End>) = apply { this.end = end }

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
                     * Returns an immutable instance of [Req].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .end()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Req =
                        Req(checkRequired("end", end), additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                fun validate(): Req = apply {
                    if (validated) {
                        return@apply
                    }

                    end().validate()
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
                internal fun validity(): Int = (end.asKnown().getOrNull()?.validity() ?: 0)

                class End
                private constructor(
                    private val id: JsonField<String>,
                    private val endedAt: JsonField<OffsetDateTime>,
                    private val projectId: JsonField<String>,
                    private val summary: JsonField<Summary>,
                    private val exception: JsonField<String>,
                    private val output: JsonValue,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("id")
                        @ExcludeMissing
                        id: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("ended_at")
                        @ExcludeMissing
                        endedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                        @JsonProperty("project_id")
                        @ExcludeMissing
                        projectId: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("summary")
                        @ExcludeMissing
                        summary: JsonField<Summary> = JsonMissing.of(),
                        @JsonProperty("exception")
                        @ExcludeMissing
                        exception: JsonField<String> = JsonMissing.of(),
                        @JsonProperty("output") @ExcludeMissing output: JsonValue = JsonMissing.of(),
                    ) : this(id, endedAt, projectId, summary, exception, output, mutableMapOf())

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun id(): String = id.getRequired("id")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun endedAt(): OffsetDateTime = endedAt.getRequired("ended_at")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun projectId(): String = projectId.getRequired("project_id")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type or is unexpectedly missing or null (e.g. if the server responded with
                     *   an unexpected value).
                     */
                    fun summary(): Summary = summary.getRequired("summary")

                    /**
                     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected
                     *   type (e.g. if the server responded with an unexpected value).
                     */
                    fun exception(): Optional<String> = exception.getOptional("exception")

                    @JsonProperty("output") @ExcludeMissing fun _output(): JsonValue = output

                    /**
                     * Returns the raw JSON value of [id].
                     *
                     * Unlike [id], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

                    /**
                     * Returns the raw JSON value of [endedAt].
                     *
                     * Unlike [endedAt], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("ended_at")
                    @ExcludeMissing
                    fun _endedAt(): JsonField<OffsetDateTime> = endedAt

                    /**
                     * Returns the raw JSON value of [projectId].
                     *
                     * Unlike [projectId], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("project_id")
                    @ExcludeMissing
                    fun _projectId(): JsonField<String> = projectId

                    /**
                     * Returns the raw JSON value of [summary].
                     *
                     * Unlike [summary], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("summary")
                    @ExcludeMissing
                    fun _summary(): JsonField<Summary> = summary

                    /**
                     * Returns the raw JSON value of [exception].
                     *
                     * Unlike [exception], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("exception")
                    @ExcludeMissing
                    fun _exception(): JsonField<String> = exception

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
                         * Returns a mutable builder for constructing an instance of [End].
                         *
                         * The following fields are required:
                         * ```java
                         * .id()
                         * .endedAt()
                         * .projectId()
                         * .summary()
                         * ```
                         */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [End]. */
                    class Builder internal constructor() {

                        private var id: JsonField<String>? = null
                        private var endedAt: JsonField<OffsetDateTime>? = null
                        private var projectId: JsonField<String>? = null
                        private var summary: JsonField<Summary>? = null
                        private var exception: JsonField<String> = JsonMissing.of()
                        private var output: JsonValue = JsonMissing.of()
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(end: End) = apply {
                            id = end.id
                            endedAt = end.endedAt
                            projectId = end.projectId
                            summary = end.summary
                            exception = end.exception
                            output = end.output
                            additionalProperties = end.additionalProperties.toMutableMap()
                        }

                        fun id(id: String) = id(JsonField.of(id))

                        /**
                         * Sets [Builder.id] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.id] with a well-typed [String] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun id(id: JsonField<String>) = apply { this.id = id }

                        fun endedAt(endedAt: OffsetDateTime) = endedAt(JsonField.of(endedAt))

                        /**
                         * Sets [Builder.endedAt] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.endedAt] with a well-typed
                         * [OffsetDateTime] value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun endedAt(endedAt: JsonField<OffsetDateTime>) = apply {
                            this.endedAt = endedAt
                        }

                        fun projectId(projectId: String) = projectId(JsonField.of(projectId))

                        /**
                         * Sets [Builder.projectId] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.projectId] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun projectId(projectId: JsonField<String>) = apply {
                            this.projectId = projectId
                        }

                        fun summary(summary: Summary) = summary(JsonField.of(summary))

                        /**
                         * Sets [Builder.summary] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.summary] with a well-typed [Summary]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun summary(summary: JsonField<Summary>) = apply { this.summary = summary }

                        fun exception(exception: String?) =
                            exception(JsonField.ofNullable(exception))

                        /** Alias for calling [Builder.exception] with `exception.orElse(null)`. */
                        fun exception(exception: Optional<String>) =
                            exception(exception.getOrNull())

                        /**
                         * Sets [Builder.exception] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.exception] with a well-typed [String]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun exception(exception: JsonField<String>) = apply {
                            this.exception = exception
                        }

                        fun output(output: JsonValue) = apply { this.output = output }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [End].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```java
                         * .id()
                         * .endedAt()
                         * .projectId()
                         * .summary()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): End =
                            End(
                                checkRequired("id", id),
                                checkRequired("endedAt", endedAt),
                                checkRequired("projectId", projectId),
                                checkRequired("summary", summary),
                                exception,
                                output,
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    fun validate(): End = apply {
                        if (validated) {
                            return@apply
                        }

                        id()
                        endedAt()
                        projectId()
                        summary().validate()
                        exception()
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
                        (if (id.asKnown().isPresent) 1 else 0) +
                            (if (endedAt.asKnown().isPresent) 1 else 0) +
                            (if (projectId.asKnown().isPresent) 1 else 0) +
                            (summary.asKnown().getOrNull()?.validity() ?: 0) +
                            (if (exception.asKnown().isPresent) 1 else 0)

                    class Summary
                    private constructor(
                        private val statusCounts: JsonField<StatusCounts>,
                        private val usage: JsonField<Usage>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("status_counts")
                            @ExcludeMissing
                            statusCounts: JsonField<StatusCounts> = JsonMissing.of(),
                            @JsonProperty("usage")
                            @ExcludeMissing
                            usage: JsonField<Usage> = JsonMissing.of(),
                        ) : this(statusCounts, usage, mutableMapOf())

                        /**
                         * @throws WeaveTraceInvalidDataException if the JSON field has an
                         *   unexpected type (e.g. if the server responded with an unexpected
                         *   value).
                         */
                        fun statusCounts(): Optional<StatusCounts> =
                            statusCounts.getOptional("status_counts")

                        /**
                         * @throws WeaveTraceInvalidDataException if the JSON field has an
                         *   unexpected type (e.g. if the server responded with an unexpected
                         *   value).
                         */
                        fun usage(): Optional<Usage> = usage.getOptional("usage")

                        /**
                         * Returns the raw JSON value of [statusCounts].
                         *
                         * Unlike [statusCounts], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("status_counts")
                        @ExcludeMissing
                        fun _statusCounts(): JsonField<StatusCounts> = statusCounts

                        /**
                         * Returns the raw JSON value of [usage].
                         *
                         * Unlike [usage], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("usage")
                        @ExcludeMissing
                        fun _usage(): JsonField<Usage> = usage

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
                             * Returns a mutable builder for constructing an instance of [Summary].
                             */
                            @JvmStatic fun builder() = Builder()
                        }

                        /** A builder for [Summary]. */
                        class Builder internal constructor() {

                            private var statusCounts: JsonField<StatusCounts> = JsonMissing.of()
                            private var usage: JsonField<Usage> = JsonMissing.of()
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            @JvmSynthetic
                            internal fun from(summary: Summary) = apply {
                                statusCounts = summary.statusCounts
                                usage = summary.usage
                                additionalProperties = summary.additionalProperties.toMutableMap()
                            }

                            fun statusCounts(statusCounts: StatusCounts) =
                                statusCounts(JsonField.of(statusCounts))

                            /**
                             * Sets [Builder.statusCounts] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.statusCounts] with a well-typed
                             * [StatusCounts] value instead. This method is primarily for setting
                             * the field to an undocumented or not yet supported value.
                             */
                            fun statusCounts(statusCounts: JsonField<StatusCounts>) = apply {
                                this.statusCounts = statusCounts
                            }

                            fun usage(usage: Usage) = usage(JsonField.of(usage))

                            /**
                             * Sets [Builder.usage] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.usage] with a well-typed [Usage]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun usage(usage: JsonField<Usage>) = apply { this.usage = usage }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [Summary].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             */
                            fun build(): Summary =
                                Summary(statusCounts, usage, additionalProperties.toMutableMap())
                        }

                        private var validated: Boolean = false

                        fun validate(): Summary = apply {
                            if (validated) {
                                return@apply
                            }

                            statusCounts().ifPresent { it.validate() }
                            usage().ifPresent { it.validate() }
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
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        @JvmSynthetic
                        internal fun validity(): Int =
                            (statusCounts.asKnown().getOrNull()?.validity() ?: 0) +
                                (usage.asKnown().getOrNull()?.validity() ?: 0)

                        class StatusCounts
                        @JsonCreator
                        private constructor(
                            @com.fasterxml.jackson.annotation.JsonValue
                            private val additionalProperties: Map<String, JsonValue>
                        ) {

                            @JsonAnyGetter
                            @ExcludeMissing
                            fun _additionalProperties(): Map<String, JsonValue> =
                                additionalProperties

                            fun toBuilder() = Builder().from(this)

                            companion object {

                                /**
                                 * Returns a mutable builder for constructing an instance of
                                 * [StatusCounts].
                                 */
                                @JvmStatic fun builder() = Builder()
                            }

                            /** A builder for [StatusCounts]. */
                            class Builder internal constructor() {

                                private var additionalProperties: MutableMap<String, JsonValue> =
                                    mutableMapOf()

                                @JvmSynthetic
                                internal fun from(statusCounts: StatusCounts) = apply {
                                    additionalProperties =
                                        statusCounts.additionalProperties.toMutableMap()
                                }

                                fun additionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                    additionalProperties.put(key, value)
                                }

                                fun putAllAdditionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply { this.additionalProperties.putAll(additionalProperties) }

                                fun removeAdditionalProperty(key: String) = apply {
                                    additionalProperties.remove(key)
                                }

                                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                    keys.forEach(::removeAdditionalProperty)
                                }

                                /**
                                 * Returns an immutable instance of [StatusCounts].
                                 *
                                 * Further updates to this [Builder] will not mutate the returned
                                 * instance.
                                 */
                                fun build(): StatusCounts =
                                    StatusCounts(additionalProperties.toImmutable())
                            }

                            private var validated: Boolean = false

                            fun validate(): StatusCounts = apply {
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int =
                                additionalProperties.count { (_, value) ->
                                    !value.isNull() && !value.isMissing()
                                }

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is StatusCounts &&
                                    additionalProperties == other.additionalProperties
                            }

                            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                            override fun hashCode(): Int = hashCode

                            override fun toString() =
                                "StatusCounts{additionalProperties=$additionalProperties}"
                        }

                        class Usage
                        @JsonCreator
                        private constructor(
                            @com.fasterxml.jackson.annotation.JsonValue
                            private val additionalProperties: Map<String, JsonValue>
                        ) {

                            @JsonAnyGetter
                            @ExcludeMissing
                            fun _additionalProperties(): Map<String, JsonValue> =
                                additionalProperties

                            fun toBuilder() = Builder().from(this)

                            companion object {

                                /**
                                 * Returns a mutable builder for constructing an instance of
                                 * [Usage].
                                 */
                                @JvmStatic fun builder() = Builder()
                            }

                            /** A builder for [Usage]. */
                            class Builder internal constructor() {

                                private var additionalProperties: MutableMap<String, JsonValue> =
                                    mutableMapOf()

                                @JvmSynthetic
                                internal fun from(usage: Usage) = apply {
                                    additionalProperties = usage.additionalProperties.toMutableMap()
                                }

                                fun additionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                    additionalProperties.put(key, value)
                                }

                                fun putAllAdditionalProperties(
                                    additionalProperties: Map<String, JsonValue>
                                ) = apply { this.additionalProperties.putAll(additionalProperties) }

                                fun removeAdditionalProperty(key: String) = apply {
                                    additionalProperties.remove(key)
                                }

                                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                    keys.forEach(::removeAdditionalProperty)
                                }

                                /**
                                 * Returns an immutable instance of [Usage].
                                 *
                                 * Further updates to this [Builder] will not mutate the returned
                                 * instance.
                                 */
                                fun build(): Usage = Usage(additionalProperties.toImmutable())
                            }

                            private var validated: Boolean = false

                            fun validate(): Usage = apply {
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
                             * Returns a score indicating how many valid values are contained in
                             * this object recursively.
                             *
                             * Used for best match union deserialization.
                             */
                            @JvmSynthetic
                            internal fun validity(): Int =
                                additionalProperties.count { (_, value) ->
                                    !value.isNull() && !value.isMissing()
                                }

                            override fun equals(other: Any?): Boolean {
                                if (this === other) {
                                    return true
                                }

                                return other is Usage &&
                                    additionalProperties == other.additionalProperties
                            }

                            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                            override fun hashCode(): Int = hashCode

                            override fun toString() =
                                "Usage{additionalProperties=$additionalProperties}"
                        }

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Summary &&
                                statusCounts == other.statusCounts &&
                                usage == other.usage &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(statusCounts, usage, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "Summary{statusCounts=$statusCounts, usage=$usage, additionalProperties=$additionalProperties}"
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is End &&
                            id == other.id &&
                            endedAt == other.endedAt &&
                            projectId == other.projectId &&
                            summary == other.summary &&
                            exception == other.exception &&
                            output == other.output &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            id,
                            endedAt,
                            projectId,
                            summary,
                            exception,
                            output,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "End{id=$id, endedAt=$endedAt, projectId=$projectId, summary=$summary, exception=$exception, output=$output, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Req &&
                        end == other.end &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(end, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Req{end=$end, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CallBatchEndMode &&
                    req == other.req &&
                    mode == other.mode &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(req, mode, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "CallBatchEndMode{req=$req, mode=$mode, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CallUpsertBatchParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "CallUpsertBatchParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
