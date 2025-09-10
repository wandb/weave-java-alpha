// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.tables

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
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Table Update */
class TableUpdateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun baseDigest(): String = body.baseDigest()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun projectId(): String = body.projectId()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updates(): List<Update> = body.updates()

    /**
     * Returns the raw JSON value of [baseDigest].
     *
     * Unlike [baseDigest], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _baseDigest(): JsonField<String> = body._baseDigest()

    /**
     * Returns the raw JSON value of [projectId].
     *
     * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _projectId(): JsonField<String> = body._projectId()

    /**
     * Returns the raw JSON value of [updates].
     *
     * Unlike [updates], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _updates(): JsonField<List<Update>> = body._updates()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [TableUpdateParams].
         *
         * The following fields are required:
         * ```java
         * .baseDigest()
         * .projectId()
         * .updates()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TableUpdateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(tableUpdateParams: TableUpdateParams) = apply {
            body = tableUpdateParams.body.toBuilder()
            additionalHeaders = tableUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = tableUpdateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [baseDigest]
         * - [projectId]
         * - [updates]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun baseDigest(baseDigest: String) = apply { body.baseDigest(baseDigest) }

        /**
         * Sets [Builder.baseDigest] to an arbitrary JSON value.
         *
         * You should usually call [Builder.baseDigest] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun baseDigest(baseDigest: JsonField<String>) = apply { body.baseDigest(baseDigest) }

        fun projectId(projectId: String) = apply { body.projectId(projectId) }

        /**
         * Sets [Builder.projectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectId(projectId: JsonField<String>) = apply { body.projectId(projectId) }

        fun updates(updates: List<Update>) = apply { body.updates(updates) }

        /**
         * Sets [Builder.updates] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updates] with a well-typed `List<Update>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun updates(updates: JsonField<List<Update>>) = apply { body.updates(updates) }

        /**
         * Adds a single [Update] to [updates].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addUpdate(update: Update) = apply { body.addUpdate(update) }

        /** Alias for calling [addUpdate] with `Update.ofTableAppendSpec(tableAppendSpec)`. */
        fun addUpdate(tableAppendSpec: Update.TableAppendSpec) = apply {
            body.addUpdate(tableAppendSpec)
        }

        /** Alias for calling [addUpdate] with `Update.ofTablePopSpec(tablePopSpec)`. */
        fun addUpdate(tablePopSpec: Update.TablePopSpec) = apply { body.addUpdate(tablePopSpec) }

        /** Alias for calling [addUpdate] with `Update.ofTableInsertSpec(tableInsertSpec)`. */
        fun addUpdate(tableInsertSpec: Update.TableInsertSpec) = apply {
            body.addUpdate(tableInsertSpec)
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
         * Returns an immutable instance of [TableUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .baseDigest()
         * .projectId()
         * .updates()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): TableUpdateParams =
            TableUpdateParams(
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
        private val baseDigest: JsonField<String>,
        private val projectId: JsonField<String>,
        private val updates: JsonField<List<Update>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("base_digest")
            @ExcludeMissing
            baseDigest: JsonField<String> = JsonMissing.of(),
            @JsonProperty("project_id")
            @ExcludeMissing
            projectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("updates")
            @ExcludeMissing
            updates: JsonField<List<Update>> = JsonMissing.of(),
        ) : this(baseDigest, projectId, updates, mutableMapOf())

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun baseDigest(): String = baseDigest.getRequired("base_digest")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun projectId(): String = projectId.getRequired("project_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun updates(): List<Update> = updates.getRequired("updates")

        /**
         * Returns the raw JSON value of [baseDigest].
         *
         * Unlike [baseDigest], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("base_digest")
        @ExcludeMissing
        fun _baseDigest(): JsonField<String> = baseDigest

        /**
         * Returns the raw JSON value of [projectId].
         *
         * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

        /**
         * Returns the raw JSON value of [updates].
         *
         * Unlike [updates], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("updates") @ExcludeMissing fun _updates(): JsonField<List<Update>> = updates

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
             * .baseDigest()
             * .projectId()
             * .updates()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var baseDigest: JsonField<String>? = null
            private var projectId: JsonField<String>? = null
            private var updates: JsonField<MutableList<Update>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                baseDigest = body.baseDigest
                projectId = body.projectId
                updates = body.updates.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun baseDigest(baseDigest: String) = baseDigest(JsonField.of(baseDigest))

            /**
             * Sets [Builder.baseDigest] to an arbitrary JSON value.
             *
             * You should usually call [Builder.baseDigest] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun baseDigest(baseDigest: JsonField<String>) = apply { this.baseDigest = baseDigest }

            fun projectId(projectId: String) = projectId(JsonField.of(projectId))

            /**
             * Sets [Builder.projectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

            fun updates(updates: List<Update>) = updates(JsonField.of(updates))

            /**
             * Sets [Builder.updates] to an arbitrary JSON value.
             *
             * You should usually call [Builder.updates] with a well-typed `List<Update>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun updates(updates: JsonField<List<Update>>) = apply {
                this.updates = updates.map { it.toMutableList() }
            }

            /**
             * Adds a single [Update] to [updates].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addUpdate(update: Update) = apply {
                updates =
                    (updates ?: JsonField.of(mutableListOf())).also {
                        checkKnown("updates", it).add(update)
                    }
            }

            /** Alias for calling [addUpdate] with `Update.ofTableAppendSpec(tableAppendSpec)`. */
            fun addUpdate(tableAppendSpec: Update.TableAppendSpec) =
                addUpdate(Update.ofTableAppendSpec(tableAppendSpec))

            /** Alias for calling [addUpdate] with `Update.ofTablePopSpec(tablePopSpec)`. */
            fun addUpdate(tablePopSpec: Update.TablePopSpec) =
                addUpdate(Update.ofTablePopSpec(tablePopSpec))

            /** Alias for calling [addUpdate] with `Update.ofTableInsertSpec(tableInsertSpec)`. */
            fun addUpdate(tableInsertSpec: Update.TableInsertSpec) =
                addUpdate(Update.ofTableInsertSpec(tableInsertSpec))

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
             * .baseDigest()
             * .projectId()
             * .updates()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("baseDigest", baseDigest),
                    checkRequired("projectId", projectId),
                    checkRequired("updates", updates).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            baseDigest()
            projectId()
            updates().forEach { it.validate() }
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
            (if (baseDigest.asKnown().isPresent) 1 else 0) +
                (if (projectId.asKnown().isPresent) 1 else 0) +
                (updates.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                baseDigest == other.baseDigest &&
                projectId == other.projectId &&
                updates == other.updates &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(baseDigest, projectId, updates, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{baseDigest=$baseDigest, projectId=$projectId, updates=$updates, additionalProperties=$additionalProperties}"
    }

    @JsonDeserialize(using = Update.Deserializer::class)
    @JsonSerialize(using = Update.Serializer::class)
    class Update
    private constructor(
        private val tableAppendSpec: TableAppendSpec? = null,
        private val tablePopSpec: TablePopSpec? = null,
        private val tableInsertSpec: TableInsertSpec? = null,
        private val _json: JsonValue? = null,
    ) {

        fun tableAppendSpec(): Optional<TableAppendSpec> = Optional.ofNullable(tableAppendSpec)

        fun tablePopSpec(): Optional<TablePopSpec> = Optional.ofNullable(tablePopSpec)

        fun tableInsertSpec(): Optional<TableInsertSpec> = Optional.ofNullable(tableInsertSpec)

        fun isTableAppendSpec(): Boolean = tableAppendSpec != null

        fun isTablePopSpec(): Boolean = tablePopSpec != null

        fun isTableInsertSpec(): Boolean = tableInsertSpec != null

        fun asTableAppendSpec(): TableAppendSpec = tableAppendSpec.getOrThrow("tableAppendSpec")

        fun asTablePopSpec(): TablePopSpec = tablePopSpec.getOrThrow("tablePopSpec")

        fun asTableInsertSpec(): TableInsertSpec = tableInsertSpec.getOrThrow("tableInsertSpec")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        fun <T> accept(visitor: Visitor<T>): T =
            when {
                tableAppendSpec != null -> visitor.visitTableAppendSpec(tableAppendSpec)
                tablePopSpec != null -> visitor.visitTablePopSpec(tablePopSpec)
                tableInsertSpec != null -> visitor.visitTableInsertSpec(tableInsertSpec)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        fun validate(): Update = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitTableAppendSpec(tableAppendSpec: TableAppendSpec) {
                        tableAppendSpec.validate()
                    }

                    override fun visitTablePopSpec(tablePopSpec: TablePopSpec) {
                        tablePopSpec.validate()
                    }

                    override fun visitTableInsertSpec(tableInsertSpec: TableInsertSpec) {
                        tableInsertSpec.validate()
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
                    override fun visitTableAppendSpec(tableAppendSpec: TableAppendSpec) =
                        tableAppendSpec.validity()

                    override fun visitTablePopSpec(tablePopSpec: TablePopSpec) =
                        tablePopSpec.validity()

                    override fun visitTableInsertSpec(tableInsertSpec: TableInsertSpec) =
                        tableInsertSpec.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Update &&
                tableAppendSpec == other.tableAppendSpec &&
                tablePopSpec == other.tablePopSpec &&
                tableInsertSpec == other.tableInsertSpec
        }

        override fun hashCode(): Int = Objects.hash(tableAppendSpec, tablePopSpec, tableInsertSpec)

        override fun toString(): String =
            when {
                tableAppendSpec != null -> "Update{tableAppendSpec=$tableAppendSpec}"
                tablePopSpec != null -> "Update{tablePopSpec=$tablePopSpec}"
                tableInsertSpec != null -> "Update{tableInsertSpec=$tableInsertSpec}"
                _json != null -> "Update{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Update")
            }

        companion object {

            @JvmStatic
            fun ofTableAppendSpec(tableAppendSpec: TableAppendSpec) =
                Update(tableAppendSpec = tableAppendSpec)

            @JvmStatic
            fun ofTablePopSpec(tablePopSpec: TablePopSpec) = Update(tablePopSpec = tablePopSpec)

            @JvmStatic
            fun ofTableInsertSpec(tableInsertSpec: TableInsertSpec) =
                Update(tableInsertSpec = tableInsertSpec)
        }

        /** An interface that defines how to map each variant of [Update] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitTableAppendSpec(tableAppendSpec: TableAppendSpec): T

            fun visitTablePopSpec(tablePopSpec: TablePopSpec): T

            fun visitTableInsertSpec(tableInsertSpec: TableInsertSpec): T

            /**
             * Maps an unknown variant of [Update] to a value of type [T].
             *
             * An instance of [Update] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws WeaveTraceInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw WeaveTraceInvalidDataException("Unknown Update: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Update>(Update::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Update {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<TableAppendSpec>())?.let {
                                Update(tableAppendSpec = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<TablePopSpec>())?.let {
                                Update(tablePopSpec = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<TableInsertSpec>())?.let {
                                Update(tableInsertSpec = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Update(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Update>(Update::class) {

            override fun serialize(
                value: Update,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.tableAppendSpec != null -> generator.writeObject(value.tableAppendSpec)
                    value.tablePopSpec != null -> generator.writeObject(value.tablePopSpec)
                    value.tableInsertSpec != null -> generator.writeObject(value.tableInsertSpec)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Update")
                }
            }
        }

        class TableAppendSpec
        private constructor(
            private val append: JsonField<Append>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("append") @ExcludeMissing append: JsonField<Append> = JsonMissing.of()
            ) : this(append, mutableMapOf())

            /**
             * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun append(): Append = append.getRequired("append")

            /**
             * Returns the raw JSON value of [append].
             *
             * Unlike [append], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("append") @ExcludeMissing fun _append(): JsonField<Append> = append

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
                 * Returns a mutable builder for constructing an instance of [TableAppendSpec].
                 *
                 * The following fields are required:
                 * ```java
                 * .append()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [TableAppendSpec]. */
            class Builder internal constructor() {

                private var append: JsonField<Append>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(tableAppendSpec: TableAppendSpec) = apply {
                    append = tableAppendSpec.append
                    additionalProperties = tableAppendSpec.additionalProperties.toMutableMap()
                }

                fun append(append: Append) = append(JsonField.of(append))

                /**
                 * Sets [Builder.append] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.append] with a well-typed [Append] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun append(append: JsonField<Append>) = apply { this.append = append }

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
                 * Returns an immutable instance of [TableAppendSpec].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .append()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): TableAppendSpec =
                    TableAppendSpec(
                        checkRequired("append", append),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            fun validate(): TableAppendSpec = apply {
                if (validated) {
                    return@apply
                }

                append().validate()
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
            internal fun validity(): Int = (append.asKnown().getOrNull()?.validity() ?: 0)

            class Append
            private constructor(
                private val row: JsonField<Row>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("row") @ExcludeMissing row: JsonField<Row> = JsonMissing.of()
                ) : this(row, mutableMapOf())

                /**
                 * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun row(): Row = row.getRequired("row")

                /**
                 * Returns the raw JSON value of [row].
                 *
                 * Unlike [row], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("row") @ExcludeMissing fun _row(): JsonField<Row> = row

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
                     * Returns a mutable builder for constructing an instance of [Append].
                     *
                     * The following fields are required:
                     * ```java
                     * .row()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Append]. */
                class Builder internal constructor() {

                    private var row: JsonField<Row>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(append: Append) = apply {
                        row = append.row
                        additionalProperties = append.additionalProperties.toMutableMap()
                    }

                    fun row(row: Row) = row(JsonField.of(row))

                    /**
                     * Sets [Builder.row] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.row] with a well-typed [Row] value instead.
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun row(row: JsonField<Row>) = apply { this.row = row }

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
                     * Returns an immutable instance of [Append].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .row()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Append =
                        Append(checkRequired("row", row), additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                fun validate(): Append = apply {
                    if (validated) {
                        return@apply
                    }

                    row().validate()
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
                internal fun validity(): Int = (row.asKnown().getOrNull()?.validity() ?: 0)

                class Row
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

                        /** Returns a mutable builder for constructing an instance of [Row]. */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Row]. */
                    class Builder internal constructor() {

                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(row: Row) = apply {
                            additionalProperties = row.additionalProperties.toMutableMap()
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
                         * Returns an immutable instance of [Row].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): Row = Row(additionalProperties.toImmutable())
                    }

                    private var validated: Boolean = false

                    fun validate(): Row = apply {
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
                        additionalProperties.count { (_, value) ->
                            !value.isNull() && !value.isMissing()
                        }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Row && additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                    override fun hashCode(): Int = hashCode

                    override fun toString() = "Row{additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Append &&
                        row == other.row &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(row, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Append{row=$row, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is TableAppendSpec &&
                    append == other.append &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(append, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "TableAppendSpec{append=$append, additionalProperties=$additionalProperties}"
        }

        class TablePopSpec
        private constructor(
            private val pop: JsonField<Pop>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("pop") @ExcludeMissing pop: JsonField<Pop> = JsonMissing.of()
            ) : this(pop, mutableMapOf())

            /**
             * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun pop(): Pop = pop.getRequired("pop")

            /**
             * Returns the raw JSON value of [pop].
             *
             * Unlike [pop], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("pop") @ExcludeMissing fun _pop(): JsonField<Pop> = pop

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
                 * Returns a mutable builder for constructing an instance of [TablePopSpec].
                 *
                 * The following fields are required:
                 * ```java
                 * .pop()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [TablePopSpec]. */
            class Builder internal constructor() {

                private var pop: JsonField<Pop>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(tablePopSpec: TablePopSpec) = apply {
                    pop = tablePopSpec.pop
                    additionalProperties = tablePopSpec.additionalProperties.toMutableMap()
                }

                fun pop(pop: Pop) = pop(JsonField.of(pop))

                /**
                 * Sets [Builder.pop] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.pop] with a well-typed [Pop] value instead. This
                 * method is primarily for setting the field to an undocumented or not yet supported
                 * value.
                 */
                fun pop(pop: JsonField<Pop>) = apply { this.pop = pop }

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
                 * Returns an immutable instance of [TablePopSpec].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .pop()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): TablePopSpec =
                    TablePopSpec(checkRequired("pop", pop), additionalProperties.toMutableMap())
            }

            private var validated: Boolean = false

            fun validate(): TablePopSpec = apply {
                if (validated) {
                    return@apply
                }

                pop().validate()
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
            internal fun validity(): Int = (pop.asKnown().getOrNull()?.validity() ?: 0)

            class Pop
            private constructor(
                private val index: JsonField<Long>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("index") @ExcludeMissing index: JsonField<Long> = JsonMissing.of()
                ) : this(index, mutableMapOf())

                /**
                 * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun index(): Long = index.getRequired("index")

                /**
                 * Returns the raw JSON value of [index].
                 *
                 * Unlike [index], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("index") @ExcludeMissing fun _index(): JsonField<Long> = index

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
                     * Returns a mutable builder for constructing an instance of [Pop].
                     *
                     * The following fields are required:
                     * ```java
                     * .index()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Pop]. */
                class Builder internal constructor() {

                    private var index: JsonField<Long>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(pop: Pop) = apply {
                        index = pop.index
                        additionalProperties = pop.additionalProperties.toMutableMap()
                    }

                    fun index(index: Long) = index(JsonField.of(index))

                    /**
                     * Sets [Builder.index] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.index] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun index(index: JsonField<Long>) = apply { this.index = index }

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
                     * Returns an immutable instance of [Pop].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .index()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Pop =
                        Pop(checkRequired("index", index), additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                fun validate(): Pop = apply {
                    if (validated) {
                        return@apply
                    }

                    index()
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
                internal fun validity(): Int = (if (index.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Pop &&
                        index == other.index &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(index, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Pop{index=$index, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is TablePopSpec &&
                    pop == other.pop &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(pop, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "TablePopSpec{pop=$pop, additionalProperties=$additionalProperties}"
        }

        class TableInsertSpec
        private constructor(
            private val insert: JsonField<Insert>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("insert") @ExcludeMissing insert: JsonField<Insert> = JsonMissing.of()
            ) : this(insert, mutableMapOf())

            /**
             * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun insert(): Insert = insert.getRequired("insert")

            /**
             * Returns the raw JSON value of [insert].
             *
             * Unlike [insert], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("insert") @ExcludeMissing fun _insert(): JsonField<Insert> = insert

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
                 * Returns a mutable builder for constructing an instance of [TableInsertSpec].
                 *
                 * The following fields are required:
                 * ```java
                 * .insert()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [TableInsertSpec]. */
            class Builder internal constructor() {

                private var insert: JsonField<Insert>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(tableInsertSpec: TableInsertSpec) = apply {
                    insert = tableInsertSpec.insert
                    additionalProperties = tableInsertSpec.additionalProperties.toMutableMap()
                }

                fun insert(insert: Insert) = insert(JsonField.of(insert))

                /**
                 * Sets [Builder.insert] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.insert] with a well-typed [Insert] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun insert(insert: JsonField<Insert>) = apply { this.insert = insert }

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
                 * Returns an immutable instance of [TableInsertSpec].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .insert()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): TableInsertSpec =
                    TableInsertSpec(
                        checkRequired("insert", insert),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            fun validate(): TableInsertSpec = apply {
                if (validated) {
                    return@apply
                }

                insert().validate()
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
            internal fun validity(): Int = (insert.asKnown().getOrNull()?.validity() ?: 0)

            class Insert
            private constructor(
                private val index: JsonField<Long>,
                private val row: JsonField<Row>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("index")
                    @ExcludeMissing
                    index: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("row") @ExcludeMissing row: JsonField<Row> = JsonMissing.of(),
                ) : this(index, row, mutableMapOf())

                /**
                 * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun index(): Long = index.getRequired("index")

                /**
                 * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type
                 *   or is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun row(): Row = row.getRequired("row")

                /**
                 * Returns the raw JSON value of [index].
                 *
                 * Unlike [index], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("index") @ExcludeMissing fun _index(): JsonField<Long> = index

                /**
                 * Returns the raw JSON value of [row].
                 *
                 * Unlike [row], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("row") @ExcludeMissing fun _row(): JsonField<Row> = row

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
                     * Returns a mutable builder for constructing an instance of [Insert].
                     *
                     * The following fields are required:
                     * ```java
                     * .index()
                     * .row()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Insert]. */
                class Builder internal constructor() {

                    private var index: JsonField<Long>? = null
                    private var row: JsonField<Row>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(insert: Insert) = apply {
                        index = insert.index
                        row = insert.row
                        additionalProperties = insert.additionalProperties.toMutableMap()
                    }

                    fun index(index: Long) = index(JsonField.of(index))

                    /**
                     * Sets [Builder.index] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.index] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun index(index: JsonField<Long>) = apply { this.index = index }

                    fun row(row: Row) = row(JsonField.of(row))

                    /**
                     * Sets [Builder.row] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.row] with a well-typed [Row] value instead.
                     * This method is primarily for setting the field to an undocumented or not yet
                     * supported value.
                     */
                    fun row(row: JsonField<Row>) = apply { this.row = row }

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
                     * Returns an immutable instance of [Insert].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .index()
                     * .row()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Insert =
                        Insert(
                            checkRequired("index", index),
                            checkRequired("row", row),
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                fun validate(): Insert = apply {
                    if (validated) {
                        return@apply
                    }

                    index()
                    row().validate()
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
                    (if (index.asKnown().isPresent) 1 else 0) +
                        (row.asKnown().getOrNull()?.validity() ?: 0)

                class Row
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

                        /** Returns a mutable builder for constructing an instance of [Row]. */
                        @JvmStatic fun builder() = Builder()
                    }

                    /** A builder for [Row]. */
                    class Builder internal constructor() {

                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        @JvmSynthetic
                        internal fun from(row: Row) = apply {
                            additionalProperties = row.additionalProperties.toMutableMap()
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
                         * Returns an immutable instance of [Row].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         */
                        fun build(): Row = Row(additionalProperties.toImmutable())
                    }

                    private var validated: Boolean = false

                    fun validate(): Row = apply {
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
                        additionalProperties.count { (_, value) ->
                            !value.isNull() && !value.isMissing()
                        }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Row && additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

                    override fun hashCode(): Int = hashCode

                    override fun toString() = "Row{additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Insert &&
                        index == other.index &&
                        row == other.row &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(index, row, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Insert{index=$index, row=$row, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is TableInsertSpec &&
                    insert == other.insert &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(insert, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "TableInsertSpec{insert=$insert, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TableUpdateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "TableUpdateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
