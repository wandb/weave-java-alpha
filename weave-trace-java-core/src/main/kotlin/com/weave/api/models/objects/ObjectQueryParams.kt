// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.objects

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.weave.api.core.Enum
import com.weave.api.core.ExcludeMissing
import com.weave.api.core.JsonField
import com.weave.api.core.JsonMissing
import com.weave.api.core.JsonValue
import com.weave.api.core.Params
import com.weave.api.core.checkKnown
import com.weave.api.core.checkRequired
import com.weave.api.core.http.Headers
import com.weave.api.core.http.QueryParams
import com.weave.api.core.toImmutable
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Objs Query */
class ObjectQueryParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * The ID of the project to query
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun projectId(): String = body.projectId()

    /**
     * Filter criteria for the query. See `ObjectVersionFilter`
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun filter(): Optional<Filter> = body.filter()

    /**
     * If true, the `size_bytes` column is returned.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeStorageSize(): Optional<Boolean> = body.includeStorageSize()

    /**
     * Maximum number of results to return
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun limit(): Optional<Long> = body.limit()

    /**
     * If true, the `val` column is not read from the database and is empty.All other fields are
     * returned.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun metadataOnly(): Optional<Boolean> = body.metadataOnly()

    /**
     * Number of results to skip before returning
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun offset(): Optional<Long> = body.offset()

    /**
     * Sorting criteria for the query results. Currently only supports 'object_id' and 'created_at'.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sortBy(): Optional<List<SortBy>> = body.sortBy()

    /**
     * Returns the raw JSON value of [projectId].
     *
     * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _projectId(): JsonField<String> = body._projectId()

    /**
     * Returns the raw JSON value of [filter].
     *
     * Unlike [filter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _filter(): JsonField<Filter> = body._filter()

    /**
     * Returns the raw JSON value of [includeStorageSize].
     *
     * Unlike [includeStorageSize], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _includeStorageSize(): JsonField<Boolean> = body._includeStorageSize()

    /**
     * Returns the raw JSON value of [limit].
     *
     * Unlike [limit], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _limit(): JsonField<Long> = body._limit()

    /**
     * Returns the raw JSON value of [metadataOnly].
     *
     * Unlike [metadataOnly], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _metadataOnly(): JsonField<Boolean> = body._metadataOnly()

    /**
     * Returns the raw JSON value of [offset].
     *
     * Unlike [offset], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _offset(): JsonField<Long> = body._offset()

    /**
     * Returns the raw JSON value of [sortBy].
     *
     * Unlike [sortBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _sortBy(): JsonField<List<SortBy>> = body._sortBy()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ObjectQueryParams].
         *
         * The following fields are required:
         * ```java
         * .projectId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ObjectQueryParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(objectQueryParams: ObjectQueryParams) = apply {
            body = objectQueryParams.body.toBuilder()
            additionalHeaders = objectQueryParams.additionalHeaders.toBuilder()
            additionalQueryParams = objectQueryParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [projectId]
         * - [filter]
         * - [includeStorageSize]
         * - [limit]
         * - [metadataOnly]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** The ID of the project to query */
        fun projectId(projectId: String) = apply { body.projectId(projectId) }

        /**
         * Sets [Builder.projectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectId(projectId: JsonField<String>) = apply { body.projectId(projectId) }

        /** Filter criteria for the query. See `ObjectVersionFilter` */
        fun filter(filter: Filter?) = apply { body.filter(filter) }

        /** Alias for calling [Builder.filter] with `filter.orElse(null)`. */
        fun filter(filter: Optional<Filter>) = filter(filter.getOrNull())

        /**
         * Sets [Builder.filter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.filter] with a well-typed [Filter] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun filter(filter: JsonField<Filter>) = apply { body.filter(filter) }

        /** If true, the `size_bytes` column is returned. */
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

        /** Maximum number of results to return */
        fun limit(limit: Long?) = apply { body.limit(limit) }

        /**
         * Alias for [Builder.limit].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun limit(limit: Long) = limit(limit as Long?)

        /** Alias for calling [Builder.limit] with `limit.orElse(null)`. */
        fun limit(limit: Optional<Long>) = limit(limit.getOrNull())

        /**
         * Sets [Builder.limit] to an arbitrary JSON value.
         *
         * You should usually call [Builder.limit] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun limit(limit: JsonField<Long>) = apply { body.limit(limit) }

        /**
         * If true, the `val` column is not read from the database and is empty.All other fields are
         * returned.
         */
        fun metadataOnly(metadataOnly: Boolean?) = apply { body.metadataOnly(metadataOnly) }

        /**
         * Alias for [Builder.metadataOnly].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun metadataOnly(metadataOnly: Boolean) = metadataOnly(metadataOnly as Boolean?)

        /** Alias for calling [Builder.metadataOnly] with `metadataOnly.orElse(null)`. */
        fun metadataOnly(metadataOnly: Optional<Boolean>) = metadataOnly(metadataOnly.getOrNull())

        /**
         * Sets [Builder.metadataOnly] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadataOnly] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadataOnly(metadataOnly: JsonField<Boolean>) = apply {
            body.metadataOnly(metadataOnly)
        }

        /** Number of results to skip before returning */
        fun offset(offset: Long?) = apply { body.offset(offset) }

        /**
         * Alias for [Builder.offset].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun offset(offset: Long) = offset(offset as Long?)

        /** Alias for calling [Builder.offset] with `offset.orElse(null)`. */
        fun offset(offset: Optional<Long>) = offset(offset.getOrNull())

        /**
         * Sets [Builder.offset] to an arbitrary JSON value.
         *
         * You should usually call [Builder.offset] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun offset(offset: JsonField<Long>) = apply { body.offset(offset) }

        /**
         * Sorting criteria for the query results. Currently only supports 'object_id' and
         * 'created_at'.
         */
        fun sortBy(sortBy: List<SortBy>?) = apply { body.sortBy(sortBy) }

        /** Alias for calling [Builder.sortBy] with `sortBy.orElse(null)`. */
        fun sortBy(sortBy: Optional<List<SortBy>>) = sortBy(sortBy.getOrNull())

        /**
         * Sets [Builder.sortBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sortBy] with a well-typed `List<SortBy>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sortBy(sortBy: JsonField<List<SortBy>>) = apply { body.sortBy(sortBy) }

        /**
         * Adds a single [SortBy] to [Builder.sortBy].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSortBy(sortBy: SortBy) = apply { body.addSortBy(sortBy) }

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
         * Returns an immutable instance of [ObjectQueryParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .projectId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ObjectQueryParams =
            ObjectQueryParams(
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
        private val projectId: JsonField<String>,
        private val filter: JsonField<Filter>,
        private val includeStorageSize: JsonField<Boolean>,
        private val limit: JsonField<Long>,
        private val metadataOnly: JsonField<Boolean>,
        private val offset: JsonField<Long>,
        private val sortBy: JsonField<List<SortBy>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("project_id")
            @ExcludeMissing
            projectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("filter") @ExcludeMissing filter: JsonField<Filter> = JsonMissing.of(),
            @JsonProperty("include_storage_size")
            @ExcludeMissing
            includeStorageSize: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("limit") @ExcludeMissing limit: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("metadata_only")
            @ExcludeMissing
            metadataOnly: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("offset") @ExcludeMissing offset: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("sort_by")
            @ExcludeMissing
            sortBy: JsonField<List<SortBy>> = JsonMissing.of(),
        ) : this(
            projectId,
            filter,
            includeStorageSize,
            limit,
            metadataOnly,
            offset,
            sortBy,
            mutableMapOf(),
        )

        /**
         * The ID of the project to query
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun projectId(): String = projectId.getRequired("project_id")

        /**
         * Filter criteria for the query. See `ObjectVersionFilter`
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun filter(): Optional<Filter> = filter.getOptional("filter")

        /**
         * If true, the `size_bytes` column is returned.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeStorageSize(): Optional<Boolean> =
            includeStorageSize.getOptional("include_storage_size")

        /**
         * Maximum number of results to return
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun limit(): Optional<Long> = limit.getOptional("limit")

        /**
         * If true, the `val` column is not read from the database and is empty.All other fields are
         * returned.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun metadataOnly(): Optional<Boolean> = metadataOnly.getOptional("metadata_only")

        /**
         * Number of results to skip before returning
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun offset(): Optional<Long> = offset.getOptional("offset")

        /**
         * Sorting criteria for the query results. Currently only supports 'object_id' and
         * 'created_at'.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun sortBy(): Optional<List<SortBy>> = sortBy.getOptional("sort_by")

        /**
         * Returns the raw JSON value of [projectId].
         *
         * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

        /**
         * Returns the raw JSON value of [filter].
         *
         * Unlike [filter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("filter") @ExcludeMissing fun _filter(): JsonField<Filter> = filter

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
         * Returns the raw JSON value of [limit].
         *
         * Unlike [limit], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("limit") @ExcludeMissing fun _limit(): JsonField<Long> = limit

        /**
         * Returns the raw JSON value of [metadataOnly].
         *
         * Unlike [metadataOnly], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("metadata_only")
        @ExcludeMissing
        fun _metadataOnly(): JsonField<Boolean> = metadataOnly

        /**
         * Returns the raw JSON value of [offset].
         *
         * Unlike [offset], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("offset") @ExcludeMissing fun _offset(): JsonField<Long> = offset

        /**
         * Returns the raw JSON value of [sortBy].
         *
         * Unlike [sortBy], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sort_by") @ExcludeMissing fun _sortBy(): JsonField<List<SortBy>> = sortBy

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
             * .projectId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var projectId: JsonField<String>? = null
            private var filter: JsonField<Filter> = JsonMissing.of()
            private var includeStorageSize: JsonField<Boolean> = JsonMissing.of()
            private var limit: JsonField<Long> = JsonMissing.of()
            private var metadataOnly: JsonField<Boolean> = JsonMissing.of()
            private var offset: JsonField<Long> = JsonMissing.of()
            private var sortBy: JsonField<MutableList<SortBy>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                projectId = body.projectId
                filter = body.filter
                includeStorageSize = body.includeStorageSize
                limit = body.limit
                metadataOnly = body.metadataOnly
                offset = body.offset
                sortBy = body.sortBy.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** The ID of the project to query */
            fun projectId(projectId: String) = projectId(JsonField.of(projectId))

            /**
             * Sets [Builder.projectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

            /** Filter criteria for the query. See `ObjectVersionFilter` */
            fun filter(filter: Filter?) = filter(JsonField.ofNullable(filter))

            /** Alias for calling [Builder.filter] with `filter.orElse(null)`. */
            fun filter(filter: Optional<Filter>) = filter(filter.getOrNull())

            /**
             * Sets [Builder.filter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.filter] with a well-typed [Filter] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun filter(filter: JsonField<Filter>) = apply { this.filter = filter }

            /** If true, the `size_bytes` column is returned. */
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

            /** Maximum number of results to return */
            fun limit(limit: Long?) = limit(JsonField.ofNullable(limit))

            /**
             * Alias for [Builder.limit].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun limit(limit: Long) = limit(limit as Long?)

            /** Alias for calling [Builder.limit] with `limit.orElse(null)`. */
            fun limit(limit: Optional<Long>) = limit(limit.getOrNull())

            /**
             * Sets [Builder.limit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.limit] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun limit(limit: JsonField<Long>) = apply { this.limit = limit }

            /**
             * If true, the `val` column is not read from the database and is empty.All other fields
             * are returned.
             */
            fun metadataOnly(metadataOnly: Boolean?) =
                metadataOnly(JsonField.ofNullable(metadataOnly))

            /**
             * Alias for [Builder.metadataOnly].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun metadataOnly(metadataOnly: Boolean) = metadataOnly(metadataOnly as Boolean?)

            /** Alias for calling [Builder.metadataOnly] with `metadataOnly.orElse(null)`. */
            fun metadataOnly(metadataOnly: Optional<Boolean>) =
                metadataOnly(metadataOnly.getOrNull())

            /**
             * Sets [Builder.metadataOnly] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadataOnly] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadataOnly(metadataOnly: JsonField<Boolean>) = apply {
                this.metadataOnly = metadataOnly
            }

            /** Number of results to skip before returning */
            fun offset(offset: Long?) = offset(JsonField.ofNullable(offset))

            /**
             * Alias for [Builder.offset].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun offset(offset: Long) = offset(offset as Long?)

            /** Alias for calling [Builder.offset] with `offset.orElse(null)`. */
            fun offset(offset: Optional<Long>) = offset(offset.getOrNull())

            /**
             * Sets [Builder.offset] to an arbitrary JSON value.
             *
             * You should usually call [Builder.offset] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun offset(offset: JsonField<Long>) = apply { this.offset = offset }

            /**
             * Sorting criteria for the query results. Currently only supports 'object_id' and
             * 'created_at'.
             */
            fun sortBy(sortBy: List<SortBy>?) = sortBy(JsonField.ofNullable(sortBy))

            /** Alias for calling [Builder.sortBy] with `sortBy.orElse(null)`. */
            fun sortBy(sortBy: Optional<List<SortBy>>) = sortBy(sortBy.getOrNull())

            /**
             * Sets [Builder.sortBy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sortBy] with a well-typed `List<SortBy>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sortBy(sortBy: JsonField<List<SortBy>>) = apply {
                this.sortBy = sortBy.map { it.toMutableList() }
            }

            /**
             * Adds a single [SortBy] to [Builder.sortBy].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSortBy(sortBy: SortBy) = apply {
                this.sortBy =
                    (this.sortBy ?: JsonField.of(mutableListOf())).also {
                        checkKnown("sortBy", it).add(sortBy)
                    }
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
             * .projectId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("projectId", projectId),
                    filter,
                    includeStorageSize,
                    limit,
                    metadataOnly,
                    offset,
                    (sortBy ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            projectId()
            filter().ifPresent { it.validate() }
            includeStorageSize()
            limit()
            metadataOnly()
            offset()
            sortBy().ifPresent { it.forEach { it.validate() } }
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
            (if (projectId.asKnown().isPresent) 1 else 0) +
                (filter.asKnown().getOrNull()?.validity() ?: 0) +
                (if (includeStorageSize.asKnown().isPresent) 1 else 0) +
                (if (limit.asKnown().isPresent) 1 else 0) +
                (if (metadataOnly.asKnown().isPresent) 1 else 0) +
                (if (offset.asKnown().isPresent) 1 else 0) +
                (sortBy.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                projectId == other.projectId &&
                filter == other.filter &&
                includeStorageSize == other.includeStorageSize &&
                limit == other.limit &&
                metadataOnly == other.metadataOnly &&
                offset == other.offset &&
                sortBy == other.sortBy &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                projectId,
                filter,
                includeStorageSize,
                limit,
                metadataOnly,
                offset,
                sortBy,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{projectId=$projectId, filter=$filter, includeStorageSize=$includeStorageSize, limit=$limit, metadataOnly=$metadataOnly, offset=$offset, sortBy=$sortBy, additionalProperties=$additionalProperties}"
    }

    /** Filter criteria for the query. See `ObjectVersionFilter` */
    class Filter
    private constructor(
        private val baseObjectClasses: JsonField<List<String>>,
        private val isOp: JsonField<Boolean>,
        private val latestOnly: JsonField<Boolean>,
        private val leafObjectClasses: JsonField<List<String>>,
        private val objectIds: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("base_object_classes")
            @ExcludeMissing
            baseObjectClasses: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("is_op") @ExcludeMissing isOp: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("latest_only")
            @ExcludeMissing
            latestOnly: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("leaf_object_classes")
            @ExcludeMissing
            leafObjectClasses: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("object_ids")
            @ExcludeMissing
            objectIds: JsonField<List<String>> = JsonMissing.of(),
        ) : this(baseObjectClasses, isOp, latestOnly, leafObjectClasses, objectIds, mutableMapOf())

        /**
         * Filter objects by their base classes
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun baseObjectClasses(): Optional<List<String>> =
            baseObjectClasses.getOptional("base_object_classes")

        /**
         * Filter objects based on whether they are weave.ops or not. `True` will only return ops,
         * `False` will return non-ops, and `None` will return all objects
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun isOp(): Optional<Boolean> = isOp.getOptional("is_op")

        /**
         * If True, return only the latest version of each object. `False` and `None` will return
         * all versions
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun latestOnly(): Optional<Boolean> = latestOnly.getOptional("latest_only")

        /**
         * Filter objects by their leaf classes
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun leafObjectClasses(): Optional<List<String>> =
            leafObjectClasses.getOptional("leaf_object_classes")

        /**
         * Filter objects by their IDs
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun objectIds(): Optional<List<String>> = objectIds.getOptional("object_ids")

        /**
         * Returns the raw JSON value of [baseObjectClasses].
         *
         * Unlike [baseObjectClasses], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("base_object_classes")
        @ExcludeMissing
        fun _baseObjectClasses(): JsonField<List<String>> = baseObjectClasses

        /**
         * Returns the raw JSON value of [isOp].
         *
         * Unlike [isOp], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_op") @ExcludeMissing fun _isOp(): JsonField<Boolean> = isOp

        /**
         * Returns the raw JSON value of [latestOnly].
         *
         * Unlike [latestOnly], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("latest_only")
        @ExcludeMissing
        fun _latestOnly(): JsonField<Boolean> = latestOnly

        /**
         * Returns the raw JSON value of [leafObjectClasses].
         *
         * Unlike [leafObjectClasses], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("leaf_object_classes")
        @ExcludeMissing
        fun _leafObjectClasses(): JsonField<List<String>> = leafObjectClasses

        /**
         * Returns the raw JSON value of [objectIds].
         *
         * Unlike [objectIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("object_ids")
        @ExcludeMissing
        fun _objectIds(): JsonField<List<String>> = objectIds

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

            /** Returns a mutable builder for constructing an instance of [Filter]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Filter]. */
        class Builder internal constructor() {

            private var baseObjectClasses: JsonField<MutableList<String>>? = null
            private var isOp: JsonField<Boolean> = JsonMissing.of()
            private var latestOnly: JsonField<Boolean> = JsonMissing.of()
            private var leafObjectClasses: JsonField<MutableList<String>>? = null
            private var objectIds: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(filter: Filter) = apply {
                baseObjectClasses = filter.baseObjectClasses.map { it.toMutableList() }
                isOp = filter.isOp
                latestOnly = filter.latestOnly
                leafObjectClasses = filter.leafObjectClasses.map { it.toMutableList() }
                objectIds = filter.objectIds.map { it.toMutableList() }
                additionalProperties = filter.additionalProperties.toMutableMap()
            }

            /** Filter objects by their base classes */
            fun baseObjectClasses(baseObjectClasses: List<String>?) =
                baseObjectClasses(JsonField.ofNullable(baseObjectClasses))

            /**
             * Alias for calling [Builder.baseObjectClasses] with `baseObjectClasses.orElse(null)`.
             */
            fun baseObjectClasses(baseObjectClasses: Optional<List<String>>) =
                baseObjectClasses(baseObjectClasses.getOrNull())

            /**
             * Sets [Builder.baseObjectClasses] to an arbitrary JSON value.
             *
             * You should usually call [Builder.baseObjectClasses] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun baseObjectClasses(baseObjectClasses: JsonField<List<String>>) = apply {
                this.baseObjectClasses = baseObjectClasses.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [baseObjectClasses].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addBaseObjectClass(baseObjectClass: String) = apply {
                baseObjectClasses =
                    (baseObjectClasses ?: JsonField.of(mutableListOf())).also {
                        checkKnown("baseObjectClasses", it).add(baseObjectClass)
                    }
            }

            /**
             * Filter objects based on whether they are weave.ops or not. `True` will only return
             * ops, `False` will return non-ops, and `None` will return all objects
             */
            fun isOp(isOp: Boolean?) = isOp(JsonField.ofNullable(isOp))

            /**
             * Alias for [Builder.isOp].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun isOp(isOp: Boolean) = isOp(isOp as Boolean?)

            /** Alias for calling [Builder.isOp] with `isOp.orElse(null)`. */
            fun isOp(isOp: Optional<Boolean>) = isOp(isOp.getOrNull())

            /**
             * Sets [Builder.isOp] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isOp] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isOp(isOp: JsonField<Boolean>) = apply { this.isOp = isOp }

            /**
             * If True, return only the latest version of each object. `False` and `None` will
             * return all versions
             */
            fun latestOnly(latestOnly: Boolean?) = latestOnly(JsonField.ofNullable(latestOnly))

            /**
             * Alias for [Builder.latestOnly].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun latestOnly(latestOnly: Boolean) = latestOnly(latestOnly as Boolean?)

            /** Alias for calling [Builder.latestOnly] with `latestOnly.orElse(null)`. */
            fun latestOnly(latestOnly: Optional<Boolean>) = latestOnly(latestOnly.getOrNull())

            /**
             * Sets [Builder.latestOnly] to an arbitrary JSON value.
             *
             * You should usually call [Builder.latestOnly] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun latestOnly(latestOnly: JsonField<Boolean>) = apply { this.latestOnly = latestOnly }

            /** Filter objects by their leaf classes */
            fun leafObjectClasses(leafObjectClasses: List<String>?) =
                leafObjectClasses(JsonField.ofNullable(leafObjectClasses))

            /**
             * Alias for calling [Builder.leafObjectClasses] with `leafObjectClasses.orElse(null)`.
             */
            fun leafObjectClasses(leafObjectClasses: Optional<List<String>>) =
                leafObjectClasses(leafObjectClasses.getOrNull())

            /**
             * Sets [Builder.leafObjectClasses] to an arbitrary JSON value.
             *
             * You should usually call [Builder.leafObjectClasses] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun leafObjectClasses(leafObjectClasses: JsonField<List<String>>) = apply {
                this.leafObjectClasses = leafObjectClasses.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [leafObjectClasses].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addLeafObjectClass(leafObjectClass: String) = apply {
                leafObjectClasses =
                    (leafObjectClasses ?: JsonField.of(mutableListOf())).also {
                        checkKnown("leafObjectClasses", it).add(leafObjectClass)
                    }
            }

            /** Filter objects by their IDs */
            fun objectIds(objectIds: List<String>?) = objectIds(JsonField.ofNullable(objectIds))

            /** Alias for calling [Builder.objectIds] with `objectIds.orElse(null)`. */
            fun objectIds(objectIds: Optional<List<String>>) = objectIds(objectIds.getOrNull())

            /**
             * Sets [Builder.objectIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.objectIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun objectIds(objectIds: JsonField<List<String>>) = apply {
                this.objectIds = objectIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [objectIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addObjectId(objectId: String) = apply {
                objectIds =
                    (objectIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("objectIds", it).add(objectId)
                    }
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
             * Returns an immutable instance of [Filter].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Filter =
                Filter(
                    (baseObjectClasses ?: JsonMissing.of()).map { it.toImmutable() },
                    isOp,
                    latestOnly,
                    (leafObjectClasses ?: JsonMissing.of()).map { it.toImmutable() },
                    (objectIds ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Filter = apply {
            if (validated) {
                return@apply
            }

            baseObjectClasses()
            isOp()
            latestOnly()
            leafObjectClasses()
            objectIds()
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
            (baseObjectClasses.asKnown().getOrNull()?.size ?: 0) +
                (if (isOp.asKnown().isPresent) 1 else 0) +
                (if (latestOnly.asKnown().isPresent) 1 else 0) +
                (leafObjectClasses.asKnown().getOrNull()?.size ?: 0) +
                (objectIds.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Filter &&
                baseObjectClasses == other.baseObjectClasses &&
                isOp == other.isOp &&
                latestOnly == other.latestOnly &&
                leafObjectClasses == other.leafObjectClasses &&
                objectIds == other.objectIds &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                baseObjectClasses,
                isOp,
                latestOnly,
                leafObjectClasses,
                objectIds,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Filter{baseObjectClasses=$baseObjectClasses, isOp=$isOp, latestOnly=$latestOnly, leafObjectClasses=$leafObjectClasses, objectIds=$objectIds, additionalProperties=$additionalProperties}"
    }

    class SortBy
    private constructor(
        private val direction: JsonField<Direction>,
        private val field: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("direction")
            @ExcludeMissing
            direction: JsonField<Direction> = JsonMissing.of(),
            @JsonProperty("field") @ExcludeMissing field: JsonField<String> = JsonMissing.of(),
        ) : this(direction, field, mutableMapOf())

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun direction(): Direction = direction.getRequired("direction")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun field(): String = field.getRequired("field")

        /**
         * Returns the raw JSON value of [direction].
         *
         * Unlike [direction], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("direction")
        @ExcludeMissing
        fun _direction(): JsonField<Direction> = direction

        /**
         * Returns the raw JSON value of [field].
         *
         * Unlike [field], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("field") @ExcludeMissing fun _field(): JsonField<String> = field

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
             * Returns a mutable builder for constructing an instance of [SortBy].
             *
             * The following fields are required:
             * ```java
             * .direction()
             * .field()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SortBy]. */
        class Builder internal constructor() {

            private var direction: JsonField<Direction>? = null
            private var field: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(sortBy: SortBy) = apply {
                direction = sortBy.direction
                field = sortBy.field
                additionalProperties = sortBy.additionalProperties.toMutableMap()
            }

            fun direction(direction: Direction) = direction(JsonField.of(direction))

            /**
             * Sets [Builder.direction] to an arbitrary JSON value.
             *
             * You should usually call [Builder.direction] with a well-typed [Direction] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun direction(direction: JsonField<Direction>) = apply { this.direction = direction }

            fun field(field: String) = field(JsonField.of(field))

            /**
             * Sets [Builder.field] to an arbitrary JSON value.
             *
             * You should usually call [Builder.field] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun field(field: JsonField<String>) = apply { this.field = field }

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
             * Returns an immutable instance of [SortBy].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .direction()
             * .field()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SortBy =
                SortBy(
                    checkRequired("direction", direction),
                    checkRequired("field", field),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): SortBy = apply {
            if (validated) {
                return@apply
            }

            direction().validate()
            field()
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
            (direction.asKnown().getOrNull()?.validity() ?: 0) +
                (if (field.asKnown().isPresent) 1 else 0)

        class Direction @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ASC = of("asc")

                @JvmField val DESC = of("desc")

                @JvmStatic fun of(value: String) = Direction(JsonField.of(value))
            }

            /** An enum containing [Direction]'s known values. */
            enum class Known {
                ASC,
                DESC,
            }

            /**
             * An enum containing [Direction]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Direction] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ASC,
                DESC,
                /**
                 * An enum member indicating that [Direction] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ASC -> Value.ASC
                    DESC -> Value.DESC
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws WeaveTraceInvalidDataException if this class instance's value is a not a
             *   known member.
             */
            fun known(): Known =
                when (this) {
                    ASC -> Known.ASC
                    DESC -> Known.DESC
                    else -> throw WeaveTraceInvalidDataException("Unknown Direction: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws WeaveTraceInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    WeaveTraceInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            fun validate(): Direction = apply {
                if (validated) {
                    return@apply
                }

                known()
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
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Direction && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SortBy &&
                direction == other.direction &&
                field == other.field &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(direction, field, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SortBy{direction=$direction, field=$field, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ObjectQueryParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ObjectQueryParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
