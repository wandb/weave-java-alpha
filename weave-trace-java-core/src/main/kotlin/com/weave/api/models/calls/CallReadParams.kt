// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.weave.api.core.ExcludeMissing
import com.weave.api.core.JsonField
import com.weave.api.core.JsonMissing
import com.weave.api.core.JsonValue
import com.weave.api.core.Params
import com.weave.api.core.checkRequired
import com.weave.api.core.http.Headers
import com.weave.api.core.http.QueryParams
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Call Read */
class CallReadParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = body.id()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun projectId(): String = body.projectId()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeCosts(): Optional<Boolean> = body.includeCosts()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeStorageSize(): Optional<Boolean> = body.includeStorageSize()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeTotalStorageSize(): Optional<Boolean> = body.includeTotalStorageSize()

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _id(): JsonField<String> = body._id()

    /**
     * Returns the raw JSON value of [projectId].
     *
     * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _projectId(): JsonField<String> = body._projectId()

    /**
     * Returns the raw JSON value of [includeCosts].
     *
     * Unlike [includeCosts], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _includeCosts(): JsonField<Boolean> = body._includeCosts()

    /**
     * Returns the raw JSON value of [includeStorageSize].
     *
     * Unlike [includeStorageSize], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _includeStorageSize(): JsonField<Boolean> = body._includeStorageSize()

    /**
     * Returns the raw JSON value of [includeTotalStorageSize].
     *
     * Unlike [includeTotalStorageSize], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _includeTotalStorageSize(): JsonField<Boolean> = body._includeTotalStorageSize()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [CallReadParams].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .projectId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CallReadParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(callReadParams: CallReadParams) = apply {
            body = callReadParams.body.toBuilder()
            additionalHeaders = callReadParams.additionalHeaders.toBuilder()
            additionalQueryParams = callReadParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [id]
         * - [projectId]
         * - [includeCosts]
         * - [includeStorageSize]
         * - [includeTotalStorageSize]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun id(id: String) = apply { body.id(id) }

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { body.id(id) }

        fun projectId(projectId: String) = apply { body.projectId(projectId) }

        /**
         * Sets [Builder.projectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectId(projectId: JsonField<String>) = apply { body.projectId(projectId) }

        fun includeCosts(includeCosts: Boolean?) = apply { body.includeCosts(includeCosts) }

        /**
         * Alias for [Builder.includeCosts].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun includeCosts(includeCosts: Boolean) = includeCosts(includeCosts as Boolean?)

        /** Alias for calling [Builder.includeCosts] with `includeCosts.orElse(null)`. */
        fun includeCosts(includeCosts: Optional<Boolean>) = includeCosts(includeCosts.getOrNull())

        /**
         * Sets [Builder.includeCosts] to an arbitrary JSON value.
         *
         * You should usually call [Builder.includeCosts] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun includeCosts(includeCosts: JsonField<Boolean>) = apply {
            body.includeCosts(includeCosts)
        }

        fun includeStorageSize(includeStorageSize: Boolean?) = apply {
            body.includeStorageSize(includeStorageSize)
        }

        /**
         * Alias for [Builder.includeStorageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun includeStorageSize(includeStorageSize: Boolean) =
            includeStorageSize(includeStorageSize as Boolean?)

        /**
         * Alias for calling [Builder.includeStorageSize] with `includeStorageSize.orElse(null)`.
         */
        fun includeStorageSize(includeStorageSize: Optional<Boolean>) =
            includeStorageSize(includeStorageSize.getOrNull())

        /**
         * Sets [Builder.includeStorageSize] to an arbitrary JSON value.
         *
         * You should usually call [Builder.includeStorageSize] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun includeStorageSize(includeStorageSize: JsonField<Boolean>) = apply {
            body.includeStorageSize(includeStorageSize)
        }

        fun includeTotalStorageSize(includeTotalStorageSize: Boolean?) = apply {
            body.includeTotalStorageSize(includeTotalStorageSize)
        }

        /**
         * Alias for [Builder.includeTotalStorageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun includeTotalStorageSize(includeTotalStorageSize: Boolean) =
            includeTotalStorageSize(includeTotalStorageSize as Boolean?)

        /**
         * Alias for calling [Builder.includeTotalStorageSize] with
         * `includeTotalStorageSize.orElse(null)`.
         */
        fun includeTotalStorageSize(includeTotalStorageSize: Optional<Boolean>) =
            includeTotalStorageSize(includeTotalStorageSize.getOrNull())

        /**
         * Sets [Builder.includeTotalStorageSize] to an arbitrary JSON value.
         *
         * You should usually call [Builder.includeTotalStorageSize] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun includeTotalStorageSize(includeTotalStorageSize: JsonField<Boolean>) = apply {
            body.includeTotalStorageSize(includeTotalStorageSize)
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
         * Returns an immutable instance of [CallReadParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .projectId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CallReadParams =
            CallReadParams(body.build(), additionalHeaders.build(), additionalQueryParams.build())
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    private constructor(
        private val id: JsonField<String>,
        private val projectId: JsonField<String>,
        private val includeCosts: JsonField<Boolean>,
        private val includeStorageSize: JsonField<Boolean>,
        private val includeTotalStorageSize: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("project_id")
            @ExcludeMissing
            projectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("include_costs")
            @ExcludeMissing
            includeCosts: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("include_storage_size")
            @ExcludeMissing
            includeStorageSize: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("include_total_storage_size")
            @ExcludeMissing
            includeTotalStorageSize: JsonField<Boolean> = JsonMissing.of(),
        ) : this(
            id,
            projectId,
            includeCosts,
            includeStorageSize,
            includeTotalStorageSize,
            mutableMapOf(),
        )

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun id(): String = id.getRequired("id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun projectId(): String = projectId.getRequired("project_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeCosts(): Optional<Boolean> = includeCosts.getOptional("include_costs")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeStorageSize(): Optional<Boolean> =
            includeStorageSize.getOptional("include_storage_size")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeTotalStorageSize(): Optional<Boolean> =
            includeTotalStorageSize.getOptional("include_total_storage_size")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [projectId].
         *
         * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

        /**
         * Returns the raw JSON value of [includeCosts].
         *
         * Unlike [includeCosts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("include_costs")
        @ExcludeMissing
        fun _includeCosts(): JsonField<Boolean> = includeCosts

        /**
         * Returns the raw JSON value of [includeStorageSize].
         *
         * Unlike [includeStorageSize], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("include_storage_size")
        @ExcludeMissing
        fun _includeStorageSize(): JsonField<Boolean> = includeStorageSize

        /**
         * Returns the raw JSON value of [includeTotalStorageSize].
         *
         * Unlike [includeTotalStorageSize], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("include_total_storage_size")
        @ExcludeMissing
        fun _includeTotalStorageSize(): JsonField<Boolean> = includeTotalStorageSize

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
             * .id()
             * .projectId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var projectId: JsonField<String>? = null
            private var includeCosts: JsonField<Boolean> = JsonMissing.of()
            private var includeStorageSize: JsonField<Boolean> = JsonMissing.of()
            private var includeTotalStorageSize: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                id = body.id
                projectId = body.projectId
                includeCosts = body.includeCosts
                includeStorageSize = body.includeStorageSize
                includeTotalStorageSize = body.includeTotalStorageSize
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            fun projectId(projectId: String) = projectId(JsonField.of(projectId))

            /**
             * Sets [Builder.projectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

            fun includeCosts(includeCosts: Boolean?) =
                includeCosts(JsonField.ofNullable(includeCosts))

            /**
             * Alias for [Builder.includeCosts].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun includeCosts(includeCosts: Boolean) = includeCosts(includeCosts as Boolean?)

            /** Alias for calling [Builder.includeCosts] with `includeCosts.orElse(null)`. */
            fun includeCosts(includeCosts: Optional<Boolean>) =
                includeCosts(includeCosts.getOrNull())

            /**
             * Sets [Builder.includeCosts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.includeCosts] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun includeCosts(includeCosts: JsonField<Boolean>) = apply {
                this.includeCosts = includeCosts
            }

            fun includeStorageSize(includeStorageSize: Boolean?) =
                includeStorageSize(JsonField.ofNullable(includeStorageSize))

            /**
             * Alias for [Builder.includeStorageSize].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun includeStorageSize(includeStorageSize: Boolean) =
                includeStorageSize(includeStorageSize as Boolean?)

            /**
             * Alias for calling [Builder.includeStorageSize] with
             * `includeStorageSize.orElse(null)`.
             */
            fun includeStorageSize(includeStorageSize: Optional<Boolean>) =
                includeStorageSize(includeStorageSize.getOrNull())

            /**
             * Sets [Builder.includeStorageSize] to an arbitrary JSON value.
             *
             * You should usually call [Builder.includeStorageSize] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun includeStorageSize(includeStorageSize: JsonField<Boolean>) = apply {
                this.includeStorageSize = includeStorageSize
            }

            fun includeTotalStorageSize(includeTotalStorageSize: Boolean?) =
                includeTotalStorageSize(JsonField.ofNullable(includeTotalStorageSize))

            /**
             * Alias for [Builder.includeTotalStorageSize].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun includeTotalStorageSize(includeTotalStorageSize: Boolean) =
                includeTotalStorageSize(includeTotalStorageSize as Boolean?)

            /**
             * Alias for calling [Builder.includeTotalStorageSize] with
             * `includeTotalStorageSize.orElse(null)`.
             */
            fun includeTotalStorageSize(includeTotalStorageSize: Optional<Boolean>) =
                includeTotalStorageSize(includeTotalStorageSize.getOrNull())

            /**
             * Sets [Builder.includeTotalStorageSize] to an arbitrary JSON value.
             *
             * You should usually call [Builder.includeTotalStorageSize] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun includeTotalStorageSize(includeTotalStorageSize: JsonField<Boolean>) = apply {
                this.includeTotalStorageSize = includeTotalStorageSize
            }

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
             * .id()
             * .projectId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("id", id),
                    checkRequired("projectId", projectId),
                    includeCosts,
                    includeStorageSize,
                    includeTotalStorageSize,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            id()
            projectId()
            includeCosts()
            includeStorageSize()
            includeTotalStorageSize()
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
                (if (projectId.asKnown().isPresent) 1 else 0) +
                (if (includeCosts.asKnown().isPresent) 1 else 0) +
                (if (includeStorageSize.asKnown().isPresent) 1 else 0) +
                (if (includeTotalStorageSize.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                id == other.id &&
                projectId == other.projectId &&
                includeCosts == other.includeCosts &&
                includeStorageSize == other.includeStorageSize &&
                includeTotalStorageSize == other.includeTotalStorageSize &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                projectId,
                includeCosts,
                includeStorageSize,
                includeTotalStorageSize,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{id=$id, projectId=$projectId, includeCosts=$includeCosts, includeStorageSize=$includeStorageSize, includeTotalStorageSize=$includeTotalStorageSize, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CallReadParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "CallReadParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
