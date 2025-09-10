// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.calls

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
import com.weave.api.models.AndOperation
import com.weave.api.models.ContainsOperation
import com.weave.api.models.EqOperation
import com.weave.api.models.Expr
import com.weave.api.models.GtOperation
import com.weave.api.models.GteOperation
import com.weave.api.models.InOperation
import com.weave.api.models.NotOperation
import com.weave.api.models.OrOperation
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Calls Query Stream */
class CallStreamQueryParams
private constructor(
    private val accept: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun accept(): Optional<String> = Optional.ofNullable(accept)

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun projectId(): String = body.projectId()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun columns(): Optional<List<String>> = body.columns()

    /**
     * Columns to expand, i.e. refs to other objects
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun expandColumns(): Optional<List<String>> = body.expandColumns()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun filter(): Optional<Filter> = body.filter()

    /**
     * Beta, subject to change. If true, the response will include any model costs for each call.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeCosts(): Optional<Boolean> = body.includeCosts()

    /**
     * Beta, subject to change. If true, the response will include feedback for each call.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeFeedback(): Optional<Boolean> = body.includeFeedback()

    /**
     * Beta, subject to change. If true, the response will include the storage size for a call.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeStorageSize(): Optional<Boolean> = body.includeStorageSize()

    /**
     * Beta, subject to change. If true, the response will include the total storage size for a
     * trace.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun includeTotalStorageSize(): Optional<Boolean> = body.includeTotalStorageSize()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun limit(): Optional<Long> = body.limit()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun offset(): Optional<Long> = body.offset()

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun query(): Optional<Query> = body.query()

    /**
     * If true, the response will include raw values for expanded columns. If false, the response
     * expand_columns will only be used for filtering and ordering. This is useful for clients that
     * want to resolve refs themselves, e.g. for performance reasons.
     *
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun returnExpandedColumnValues(): Optional<Boolean> = body.returnExpandedColumnValues()

    /**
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
     * Returns the raw JSON value of [columns].
     *
     * Unlike [columns], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _columns(): JsonField<List<String>> = body._columns()

    /**
     * Returns the raw JSON value of [expandColumns].
     *
     * Unlike [expandColumns], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _expandColumns(): JsonField<List<String>> = body._expandColumns()

    /**
     * Returns the raw JSON value of [filter].
     *
     * Unlike [filter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _filter(): JsonField<Filter> = body._filter()

    /**
     * Returns the raw JSON value of [includeCosts].
     *
     * Unlike [includeCosts], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _includeCosts(): JsonField<Boolean> = body._includeCosts()

    /**
     * Returns the raw JSON value of [includeFeedback].
     *
     * Unlike [includeFeedback], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _includeFeedback(): JsonField<Boolean> = body._includeFeedback()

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

    /**
     * Returns the raw JSON value of [limit].
     *
     * Unlike [limit], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _limit(): JsonField<Long> = body._limit()

    /**
     * Returns the raw JSON value of [offset].
     *
     * Unlike [offset], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _offset(): JsonField<Long> = body._offset()

    /**
     * Returns the raw JSON value of [query].
     *
     * Unlike [query], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _query(): JsonField<Query> = body._query()

    /**
     * Returns the raw JSON value of [returnExpandedColumnValues].
     *
     * Unlike [returnExpandedColumnValues], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _returnExpandedColumnValues(): JsonField<Boolean> = body._returnExpandedColumnValues()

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
         * Returns a mutable builder for constructing an instance of [CallStreamQueryParams].
         *
         * The following fields are required:
         * ```java
         * .projectId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CallStreamQueryParams]. */
    class Builder internal constructor() {

        private var accept: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(callStreamQueryParams: CallStreamQueryParams) = apply {
            accept = callStreamQueryParams.accept
            body = callStreamQueryParams.body.toBuilder()
            additionalHeaders = callStreamQueryParams.additionalHeaders.toBuilder()
            additionalQueryParams = callStreamQueryParams.additionalQueryParams.toBuilder()
        }

        fun accept(accept: String?) = apply { this.accept = accept }

        /** Alias for calling [Builder.accept] with `accept.orElse(null)`. */
        fun accept(accept: Optional<String>) = accept(accept.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [projectId]
         * - [columns]
         * - [expandColumns]
         * - [filter]
         * - [includeCosts]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun projectId(projectId: String) = apply { body.projectId(projectId) }

        /**
         * Sets [Builder.projectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectId(projectId: JsonField<String>) = apply { body.projectId(projectId) }

        fun columns(columns: List<String>?) = apply { body.columns(columns) }

        /** Alias for calling [Builder.columns] with `columns.orElse(null)`. */
        fun columns(columns: Optional<List<String>>) = columns(columns.getOrNull())

        /**
         * Sets [Builder.columns] to an arbitrary JSON value.
         *
         * You should usually call [Builder.columns] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun columns(columns: JsonField<List<String>>) = apply { body.columns(columns) }

        /**
         * Adds a single [String] to [columns].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addColumn(column: String) = apply { body.addColumn(column) }

        /** Columns to expand, i.e. refs to other objects */
        fun expandColumns(expandColumns: List<String>?) = apply {
            body.expandColumns(expandColumns)
        }

        /** Alias for calling [Builder.expandColumns] with `expandColumns.orElse(null)`. */
        fun expandColumns(expandColumns: Optional<List<String>>) =
            expandColumns(expandColumns.getOrNull())

        /**
         * Sets [Builder.expandColumns] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expandColumns] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun expandColumns(expandColumns: JsonField<List<String>>) = apply {
            body.expandColumns(expandColumns)
        }

        /**
         * Adds a single [String] to [expandColumns].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addExpandColumn(expandColumn: String) = apply { body.addExpandColumn(expandColumn) }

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

        /**
         * Beta, subject to change. If true, the response will include any model costs for each
         * call.
         */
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

        /** Beta, subject to change. If true, the response will include feedback for each call. */
        fun includeFeedback(includeFeedback: Boolean?) = apply {
            body.includeFeedback(includeFeedback)
        }

        /**
         * Alias for [Builder.includeFeedback].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun includeFeedback(includeFeedback: Boolean) = includeFeedback(includeFeedback as Boolean?)

        /** Alias for calling [Builder.includeFeedback] with `includeFeedback.orElse(null)`. */
        fun includeFeedback(includeFeedback: Optional<Boolean>) =
            includeFeedback(includeFeedback.getOrNull())

        /**
         * Sets [Builder.includeFeedback] to an arbitrary JSON value.
         *
         * You should usually call [Builder.includeFeedback] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun includeFeedback(includeFeedback: JsonField<Boolean>) = apply {
            body.includeFeedback(includeFeedback)
        }

        /**
         * Beta, subject to change. If true, the response will include the storage size for a call.
         */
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

        /**
         * Beta, subject to change. If true, the response will include the total storage size for a
         * trace.
         */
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

        fun query(query: Query?) = apply { body.query(query) }

        /** Alias for calling [Builder.query] with `query.orElse(null)`. */
        fun query(query: Optional<Query>) = query(query.getOrNull())

        /**
         * Sets [Builder.query] to an arbitrary JSON value.
         *
         * You should usually call [Builder.query] with a well-typed [Query] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun query(query: JsonField<Query>) = apply { body.query(query) }

        /**
         * If true, the response will include raw values for expanded columns. If false, the
         * response expand_columns will only be used for filtering and ordering. This is useful for
         * clients that want to resolve refs themselves, e.g. for performance reasons.
         */
        fun returnExpandedColumnValues(returnExpandedColumnValues: Boolean?) = apply {
            body.returnExpandedColumnValues(returnExpandedColumnValues)
        }

        /**
         * Alias for [Builder.returnExpandedColumnValues].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun returnExpandedColumnValues(returnExpandedColumnValues: Boolean) =
            returnExpandedColumnValues(returnExpandedColumnValues as Boolean?)

        /**
         * Alias for calling [Builder.returnExpandedColumnValues] with
         * `returnExpandedColumnValues.orElse(null)`.
         */
        fun returnExpandedColumnValues(returnExpandedColumnValues: Optional<Boolean>) =
            returnExpandedColumnValues(returnExpandedColumnValues.getOrNull())

        /**
         * Sets [Builder.returnExpandedColumnValues] to an arbitrary JSON value.
         *
         * You should usually call [Builder.returnExpandedColumnValues] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun returnExpandedColumnValues(returnExpandedColumnValues: JsonField<Boolean>) = apply {
            body.returnExpandedColumnValues(returnExpandedColumnValues)
        }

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
         * Returns an immutable instance of [CallStreamQueryParams].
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
        fun build(): CallStreamQueryParams =
            CallStreamQueryParams(
                accept,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                accept?.let { put("accept", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    private constructor(
        private val projectId: JsonField<String>,
        private val columns: JsonField<List<String>>,
        private val expandColumns: JsonField<List<String>>,
        private val filter: JsonField<Filter>,
        private val includeCosts: JsonField<Boolean>,
        private val includeFeedback: JsonField<Boolean>,
        private val includeStorageSize: JsonField<Boolean>,
        private val includeTotalStorageSize: JsonField<Boolean>,
        private val limit: JsonField<Long>,
        private val offset: JsonField<Long>,
        private val query: JsonField<Query>,
        private val returnExpandedColumnValues: JsonField<Boolean>,
        private val sortBy: JsonField<List<SortBy>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("project_id")
            @ExcludeMissing
            projectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("columns")
            @ExcludeMissing
            columns: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("expand_columns")
            @ExcludeMissing
            expandColumns: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("filter") @ExcludeMissing filter: JsonField<Filter> = JsonMissing.of(),
            @JsonProperty("include_costs")
            @ExcludeMissing
            includeCosts: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("include_feedback")
            @ExcludeMissing
            includeFeedback: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("include_storage_size")
            @ExcludeMissing
            includeStorageSize: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("include_total_storage_size")
            @ExcludeMissing
            includeTotalStorageSize: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("limit") @ExcludeMissing limit: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("offset") @ExcludeMissing offset: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("query") @ExcludeMissing query: JsonField<Query> = JsonMissing.of(),
            @JsonProperty("return_expanded_column_values")
            @ExcludeMissing
            returnExpandedColumnValues: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("sort_by")
            @ExcludeMissing
            sortBy: JsonField<List<SortBy>> = JsonMissing.of(),
        ) : this(
            projectId,
            columns,
            expandColumns,
            filter,
            includeCosts,
            includeFeedback,
            includeStorageSize,
            includeTotalStorageSize,
            limit,
            offset,
            query,
            returnExpandedColumnValues,
            sortBy,
            mutableMapOf(),
        )

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun projectId(): String = projectId.getRequired("project_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun columns(): Optional<List<String>> = columns.getOptional("columns")

        /**
         * Columns to expand, i.e. refs to other objects
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun expandColumns(): Optional<List<String>> = expandColumns.getOptional("expand_columns")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun filter(): Optional<Filter> = filter.getOptional("filter")

        /**
         * Beta, subject to change. If true, the response will include any model costs for each
         * call.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeCosts(): Optional<Boolean> = includeCosts.getOptional("include_costs")

        /**
         * Beta, subject to change. If true, the response will include feedback for each call.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeFeedback(): Optional<Boolean> = includeFeedback.getOptional("include_feedback")

        /**
         * Beta, subject to change. If true, the response will include the storage size for a call.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeStorageSize(): Optional<Boolean> =
            includeStorageSize.getOptional("include_storage_size")

        /**
         * Beta, subject to change. If true, the response will include the total storage size for a
         * trace.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun includeTotalStorageSize(): Optional<Boolean> =
            includeTotalStorageSize.getOptional("include_total_storage_size")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun limit(): Optional<Long> = limit.getOptional("limit")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun offset(): Optional<Long> = offset.getOptional("offset")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun query(): Optional<Query> = query.getOptional("query")

        /**
         * If true, the response will include raw values for expanded columns. If false, the
         * response expand_columns will only be used for filtering and ordering. This is useful for
         * clients that want to resolve refs themselves, e.g. for performance reasons.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun returnExpandedColumnValues(): Optional<Boolean> =
            returnExpandedColumnValues.getOptional("return_expanded_column_values")

        /**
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
         * Returns the raw JSON value of [columns].
         *
         * Unlike [columns], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("columns") @ExcludeMissing fun _columns(): JsonField<List<String>> = columns

        /**
         * Returns the raw JSON value of [expandColumns].
         *
         * Unlike [expandColumns], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("expand_columns")
        @ExcludeMissing
        fun _expandColumns(): JsonField<List<String>> = expandColumns

        /**
         * Returns the raw JSON value of [filter].
         *
         * Unlike [filter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("filter") @ExcludeMissing fun _filter(): JsonField<Filter> = filter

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
         * Returns the raw JSON value of [includeFeedback].
         *
         * Unlike [includeFeedback], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("include_feedback")
        @ExcludeMissing
        fun _includeFeedback(): JsonField<Boolean> = includeFeedback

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

        /**
         * Returns the raw JSON value of [limit].
         *
         * Unlike [limit], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("limit") @ExcludeMissing fun _limit(): JsonField<Long> = limit

        /**
         * Returns the raw JSON value of [offset].
         *
         * Unlike [offset], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("offset") @ExcludeMissing fun _offset(): JsonField<Long> = offset

        /**
         * Returns the raw JSON value of [query].
         *
         * Unlike [query], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("query") @ExcludeMissing fun _query(): JsonField<Query> = query

        /**
         * Returns the raw JSON value of [returnExpandedColumnValues].
         *
         * Unlike [returnExpandedColumnValues], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("return_expanded_column_values")
        @ExcludeMissing
        fun _returnExpandedColumnValues(): JsonField<Boolean> = returnExpandedColumnValues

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
            private var columns: JsonField<MutableList<String>>? = null
            private var expandColumns: JsonField<MutableList<String>>? = null
            private var filter: JsonField<Filter> = JsonMissing.of()
            private var includeCosts: JsonField<Boolean> = JsonMissing.of()
            private var includeFeedback: JsonField<Boolean> = JsonMissing.of()
            private var includeStorageSize: JsonField<Boolean> = JsonMissing.of()
            private var includeTotalStorageSize: JsonField<Boolean> = JsonMissing.of()
            private var limit: JsonField<Long> = JsonMissing.of()
            private var offset: JsonField<Long> = JsonMissing.of()
            private var query: JsonField<Query> = JsonMissing.of()
            private var returnExpandedColumnValues: JsonField<Boolean> = JsonMissing.of()
            private var sortBy: JsonField<MutableList<SortBy>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                projectId = body.projectId
                columns = body.columns.map { it.toMutableList() }
                expandColumns = body.expandColumns.map { it.toMutableList() }
                filter = body.filter
                includeCosts = body.includeCosts
                includeFeedback = body.includeFeedback
                includeStorageSize = body.includeStorageSize
                includeTotalStorageSize = body.includeTotalStorageSize
                limit = body.limit
                offset = body.offset
                query = body.query
                returnExpandedColumnValues = body.returnExpandedColumnValues
                sortBy = body.sortBy.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun projectId(projectId: String) = projectId(JsonField.of(projectId))

            /**
             * Sets [Builder.projectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

            fun columns(columns: List<String>?) = columns(JsonField.ofNullable(columns))

            /** Alias for calling [Builder.columns] with `columns.orElse(null)`. */
            fun columns(columns: Optional<List<String>>) = columns(columns.getOrNull())

            /**
             * Sets [Builder.columns] to an arbitrary JSON value.
             *
             * You should usually call [Builder.columns] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun columns(columns: JsonField<List<String>>) = apply {
                this.columns = columns.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [columns].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addColumn(column: String) = apply {
                columns =
                    (columns ?: JsonField.of(mutableListOf())).also {
                        checkKnown("columns", it).add(column)
                    }
            }

            /** Columns to expand, i.e. refs to other objects */
            fun expandColumns(expandColumns: List<String>?) =
                expandColumns(JsonField.ofNullable(expandColumns))

            /** Alias for calling [Builder.expandColumns] with `expandColumns.orElse(null)`. */
            fun expandColumns(expandColumns: Optional<List<String>>) =
                expandColumns(expandColumns.getOrNull())

            /**
             * Sets [Builder.expandColumns] to an arbitrary JSON value.
             *
             * You should usually call [Builder.expandColumns] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun expandColumns(expandColumns: JsonField<List<String>>) = apply {
                this.expandColumns = expandColumns.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [expandColumns].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addExpandColumn(expandColumn: String) = apply {
                expandColumns =
                    (expandColumns ?: JsonField.of(mutableListOf())).also {
                        checkKnown("expandColumns", it).add(expandColumn)
                    }
            }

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

            /**
             * Beta, subject to change. If true, the response will include any model costs for each
             * call.
             */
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

            /**
             * Beta, subject to change. If true, the response will include feedback for each call.
             */
            fun includeFeedback(includeFeedback: Boolean?) =
                includeFeedback(JsonField.ofNullable(includeFeedback))

            /**
             * Alias for [Builder.includeFeedback].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun includeFeedback(includeFeedback: Boolean) =
                includeFeedback(includeFeedback as Boolean?)

            /** Alias for calling [Builder.includeFeedback] with `includeFeedback.orElse(null)`. */
            fun includeFeedback(includeFeedback: Optional<Boolean>) =
                includeFeedback(includeFeedback.getOrNull())

            /**
             * Sets [Builder.includeFeedback] to an arbitrary JSON value.
             *
             * You should usually call [Builder.includeFeedback] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun includeFeedback(includeFeedback: JsonField<Boolean>) = apply {
                this.includeFeedback = includeFeedback
            }

            /**
             * Beta, subject to change. If true, the response will include the storage size for a
             * call.
             */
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

            /**
             * Beta, subject to change. If true, the response will include the total storage size
             * for a trace.
             */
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

            fun query(query: Query?) = query(JsonField.ofNullable(query))

            /** Alias for calling [Builder.query] with `query.orElse(null)`. */
            fun query(query: Optional<Query>) = query(query.getOrNull())

            /**
             * Sets [Builder.query] to an arbitrary JSON value.
             *
             * You should usually call [Builder.query] with a well-typed [Query] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun query(query: JsonField<Query>) = apply { this.query = query }

            /**
             * If true, the response will include raw values for expanded columns. If false, the
             * response expand_columns will only be used for filtering and ordering. This is useful
             * for clients that want to resolve refs themselves, e.g. for performance reasons.
             */
            fun returnExpandedColumnValues(returnExpandedColumnValues: Boolean?) =
                returnExpandedColumnValues(JsonField.ofNullable(returnExpandedColumnValues))

            /**
             * Alias for [Builder.returnExpandedColumnValues].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun returnExpandedColumnValues(returnExpandedColumnValues: Boolean) =
                returnExpandedColumnValues(returnExpandedColumnValues as Boolean?)

            /**
             * Alias for calling [Builder.returnExpandedColumnValues] with
             * `returnExpandedColumnValues.orElse(null)`.
             */
            fun returnExpandedColumnValues(returnExpandedColumnValues: Optional<Boolean>) =
                returnExpandedColumnValues(returnExpandedColumnValues.getOrNull())

            /**
             * Sets [Builder.returnExpandedColumnValues] to an arbitrary JSON value.
             *
             * You should usually call [Builder.returnExpandedColumnValues] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun returnExpandedColumnValues(returnExpandedColumnValues: JsonField<Boolean>) = apply {
                this.returnExpandedColumnValues = returnExpandedColumnValues
            }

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
                    (columns ?: JsonMissing.of()).map { it.toImmutable() },
                    (expandColumns ?: JsonMissing.of()).map { it.toImmutable() },
                    filter,
                    includeCosts,
                    includeFeedback,
                    includeStorageSize,
                    includeTotalStorageSize,
                    limit,
                    offset,
                    query,
                    returnExpandedColumnValues,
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
            columns()
            expandColumns()
            filter().ifPresent { it.validate() }
            includeCosts()
            includeFeedback()
            includeStorageSize()
            includeTotalStorageSize()
            limit()
            offset()
            query().ifPresent { it.validate() }
            returnExpandedColumnValues()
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
                (columns.asKnown().getOrNull()?.size ?: 0) +
                (expandColumns.asKnown().getOrNull()?.size ?: 0) +
                (filter.asKnown().getOrNull()?.validity() ?: 0) +
                (if (includeCosts.asKnown().isPresent) 1 else 0) +
                (if (includeFeedback.asKnown().isPresent) 1 else 0) +
                (if (includeStorageSize.asKnown().isPresent) 1 else 0) +
                (if (includeTotalStorageSize.asKnown().isPresent) 1 else 0) +
                (if (limit.asKnown().isPresent) 1 else 0) +
                (if (offset.asKnown().isPresent) 1 else 0) +
                (query.asKnown().getOrNull()?.validity() ?: 0) +
                (if (returnExpandedColumnValues.asKnown().isPresent) 1 else 0) +
                (sortBy.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                projectId == other.projectId &&
                columns == other.columns &&
                expandColumns == other.expandColumns &&
                filter == other.filter &&
                includeCosts == other.includeCosts &&
                includeFeedback == other.includeFeedback &&
                includeStorageSize == other.includeStorageSize &&
                includeTotalStorageSize == other.includeTotalStorageSize &&
                limit == other.limit &&
                offset == other.offset &&
                query == other.query &&
                returnExpandedColumnValues == other.returnExpandedColumnValues &&
                sortBy == other.sortBy &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                projectId,
                columns,
                expandColumns,
                filter,
                includeCosts,
                includeFeedback,
                includeStorageSize,
                includeTotalStorageSize,
                limit,
                offset,
                query,
                returnExpandedColumnValues,
                sortBy,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{projectId=$projectId, columns=$columns, expandColumns=$expandColumns, filter=$filter, includeCosts=$includeCosts, includeFeedback=$includeFeedback, includeStorageSize=$includeStorageSize, includeTotalStorageSize=$includeTotalStorageSize, limit=$limit, offset=$offset, query=$query, returnExpandedColumnValues=$returnExpandedColumnValues, sortBy=$sortBy, additionalProperties=$additionalProperties}"
    }

    class Filter
    private constructor(
        private val callIds: JsonField<List<String>>,
        private val inputRefs: JsonField<List<String>>,
        private val opNames: JsonField<List<String>>,
        private val outputRefs: JsonField<List<String>>,
        private val parentIds: JsonField<List<String>>,
        private val threadIds: JsonField<List<String>>,
        private val traceIds: JsonField<List<String>>,
        private val traceRootsOnly: JsonField<Boolean>,
        private val turnIds: JsonField<List<String>>,
        private val wbRunIds: JsonField<List<String>>,
        private val wbUserIds: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("call_ids")
            @ExcludeMissing
            callIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("input_refs")
            @ExcludeMissing
            inputRefs: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("op_names")
            @ExcludeMissing
            opNames: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("output_refs")
            @ExcludeMissing
            outputRefs: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("parent_ids")
            @ExcludeMissing
            parentIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("thread_ids")
            @ExcludeMissing
            threadIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("trace_ids")
            @ExcludeMissing
            traceIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("trace_roots_only")
            @ExcludeMissing
            traceRootsOnly: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("turn_ids")
            @ExcludeMissing
            turnIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("wb_run_ids")
            @ExcludeMissing
            wbRunIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("wb_user_ids")
            @ExcludeMissing
            wbUserIds: JsonField<List<String>> = JsonMissing.of(),
        ) : this(
            callIds,
            inputRefs,
            opNames,
            outputRefs,
            parentIds,
            threadIds,
            traceIds,
            traceRootsOnly,
            turnIds,
            wbRunIds,
            wbUserIds,
            mutableMapOf(),
        )

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun callIds(): Optional<List<String>> = callIds.getOptional("call_ids")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun inputRefs(): Optional<List<String>> = inputRefs.getOptional("input_refs")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun opNames(): Optional<List<String>> = opNames.getOptional("op_names")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun outputRefs(): Optional<List<String>> = outputRefs.getOptional("output_refs")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun parentIds(): Optional<List<String>> = parentIds.getOptional("parent_ids")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun threadIds(): Optional<List<String>> = threadIds.getOptional("thread_ids")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun traceIds(): Optional<List<String>> = traceIds.getOptional("trace_ids")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun traceRootsOnly(): Optional<Boolean> = traceRootsOnly.getOptional("trace_roots_only")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun turnIds(): Optional<List<String>> = turnIds.getOptional("turn_ids")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun wbRunIds(): Optional<List<String>> = wbRunIds.getOptional("wb_run_ids")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun wbUserIds(): Optional<List<String>> = wbUserIds.getOptional("wb_user_ids")

        /**
         * Returns the raw JSON value of [callIds].
         *
         * Unlike [callIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("call_ids") @ExcludeMissing fun _callIds(): JsonField<List<String>> = callIds

        /**
         * Returns the raw JSON value of [inputRefs].
         *
         * Unlike [inputRefs], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("input_refs")
        @ExcludeMissing
        fun _inputRefs(): JsonField<List<String>> = inputRefs

        /**
         * Returns the raw JSON value of [opNames].
         *
         * Unlike [opNames], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("op_names") @ExcludeMissing fun _opNames(): JsonField<List<String>> = opNames

        /**
         * Returns the raw JSON value of [outputRefs].
         *
         * Unlike [outputRefs], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("output_refs")
        @ExcludeMissing
        fun _outputRefs(): JsonField<List<String>> = outputRefs

        /**
         * Returns the raw JSON value of [parentIds].
         *
         * Unlike [parentIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("parent_ids")
        @ExcludeMissing
        fun _parentIds(): JsonField<List<String>> = parentIds

        /**
         * Returns the raw JSON value of [threadIds].
         *
         * Unlike [threadIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("thread_ids")
        @ExcludeMissing
        fun _threadIds(): JsonField<List<String>> = threadIds

        /**
         * Returns the raw JSON value of [traceIds].
         *
         * Unlike [traceIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("trace_ids")
        @ExcludeMissing
        fun _traceIds(): JsonField<List<String>> = traceIds

        /**
         * Returns the raw JSON value of [traceRootsOnly].
         *
         * Unlike [traceRootsOnly], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("trace_roots_only")
        @ExcludeMissing
        fun _traceRootsOnly(): JsonField<Boolean> = traceRootsOnly

        /**
         * Returns the raw JSON value of [turnIds].
         *
         * Unlike [turnIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("turn_ids") @ExcludeMissing fun _turnIds(): JsonField<List<String>> = turnIds

        /**
         * Returns the raw JSON value of [wbRunIds].
         *
         * Unlike [wbRunIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("wb_run_ids")
        @ExcludeMissing
        fun _wbRunIds(): JsonField<List<String>> = wbRunIds

        /**
         * Returns the raw JSON value of [wbUserIds].
         *
         * Unlike [wbUserIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("wb_user_ids")
        @ExcludeMissing
        fun _wbUserIds(): JsonField<List<String>> = wbUserIds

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

            private var callIds: JsonField<MutableList<String>>? = null
            private var inputRefs: JsonField<MutableList<String>>? = null
            private var opNames: JsonField<MutableList<String>>? = null
            private var outputRefs: JsonField<MutableList<String>>? = null
            private var parentIds: JsonField<MutableList<String>>? = null
            private var threadIds: JsonField<MutableList<String>>? = null
            private var traceIds: JsonField<MutableList<String>>? = null
            private var traceRootsOnly: JsonField<Boolean> = JsonMissing.of()
            private var turnIds: JsonField<MutableList<String>>? = null
            private var wbRunIds: JsonField<MutableList<String>>? = null
            private var wbUserIds: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(filter: Filter) = apply {
                callIds = filter.callIds.map { it.toMutableList() }
                inputRefs = filter.inputRefs.map { it.toMutableList() }
                opNames = filter.opNames.map { it.toMutableList() }
                outputRefs = filter.outputRefs.map { it.toMutableList() }
                parentIds = filter.parentIds.map { it.toMutableList() }
                threadIds = filter.threadIds.map { it.toMutableList() }
                traceIds = filter.traceIds.map { it.toMutableList() }
                traceRootsOnly = filter.traceRootsOnly
                turnIds = filter.turnIds.map { it.toMutableList() }
                wbRunIds = filter.wbRunIds.map { it.toMutableList() }
                wbUserIds = filter.wbUserIds.map { it.toMutableList() }
                additionalProperties = filter.additionalProperties.toMutableMap()
            }

            fun callIds(callIds: List<String>?) = callIds(JsonField.ofNullable(callIds))

            /** Alias for calling [Builder.callIds] with `callIds.orElse(null)`. */
            fun callIds(callIds: Optional<List<String>>) = callIds(callIds.getOrNull())

            /**
             * Sets [Builder.callIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.callIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun callIds(callIds: JsonField<List<String>>) = apply {
                this.callIds = callIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [callIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCallId(callId: String) = apply {
                callIds =
                    (callIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("callIds", it).add(callId)
                    }
            }

            fun inputRefs(inputRefs: List<String>?) = inputRefs(JsonField.ofNullable(inputRefs))

            /** Alias for calling [Builder.inputRefs] with `inputRefs.orElse(null)`. */
            fun inputRefs(inputRefs: Optional<List<String>>) = inputRefs(inputRefs.getOrNull())

            /**
             * Sets [Builder.inputRefs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.inputRefs] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun inputRefs(inputRefs: JsonField<List<String>>) = apply {
                this.inputRefs = inputRefs.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [inputRefs].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addInputRef(inputRef: String) = apply {
                inputRefs =
                    (inputRefs ?: JsonField.of(mutableListOf())).also {
                        checkKnown("inputRefs", it).add(inputRef)
                    }
            }

            fun opNames(opNames: List<String>?) = opNames(JsonField.ofNullable(opNames))

            /** Alias for calling [Builder.opNames] with `opNames.orElse(null)`. */
            fun opNames(opNames: Optional<List<String>>) = opNames(opNames.getOrNull())

            /**
             * Sets [Builder.opNames] to an arbitrary JSON value.
             *
             * You should usually call [Builder.opNames] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun opNames(opNames: JsonField<List<String>>) = apply {
                this.opNames = opNames.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [opNames].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addOpName(opName: String) = apply {
                opNames =
                    (opNames ?: JsonField.of(mutableListOf())).also {
                        checkKnown("opNames", it).add(opName)
                    }
            }

            fun outputRefs(outputRefs: List<String>?) = outputRefs(JsonField.ofNullable(outputRefs))

            /** Alias for calling [Builder.outputRefs] with `outputRefs.orElse(null)`. */
            fun outputRefs(outputRefs: Optional<List<String>>) = outputRefs(outputRefs.getOrNull())

            /**
             * Sets [Builder.outputRefs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.outputRefs] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun outputRefs(outputRefs: JsonField<List<String>>) = apply {
                this.outputRefs = outputRefs.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [outputRefs].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addOutputRef(outputRef: String) = apply {
                outputRefs =
                    (outputRefs ?: JsonField.of(mutableListOf())).also {
                        checkKnown("outputRefs", it).add(outputRef)
                    }
            }

            fun parentIds(parentIds: List<String>?) = parentIds(JsonField.ofNullable(parentIds))

            /** Alias for calling [Builder.parentIds] with `parentIds.orElse(null)`. */
            fun parentIds(parentIds: Optional<List<String>>) = parentIds(parentIds.getOrNull())

            /**
             * Sets [Builder.parentIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.parentIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun parentIds(parentIds: JsonField<List<String>>) = apply {
                this.parentIds = parentIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [parentIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addParentId(parentId: String) = apply {
                parentIds =
                    (parentIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("parentIds", it).add(parentId)
                    }
            }

            fun threadIds(threadIds: List<String>?) = threadIds(JsonField.ofNullable(threadIds))

            /** Alias for calling [Builder.threadIds] with `threadIds.orElse(null)`. */
            fun threadIds(threadIds: Optional<List<String>>) = threadIds(threadIds.getOrNull())

            /**
             * Sets [Builder.threadIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.threadIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun threadIds(threadIds: JsonField<List<String>>) = apply {
                this.threadIds = threadIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [threadIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addThreadId(threadId: String) = apply {
                threadIds =
                    (threadIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("threadIds", it).add(threadId)
                    }
            }

            fun traceIds(traceIds: List<String>?) = traceIds(JsonField.ofNullable(traceIds))

            /** Alias for calling [Builder.traceIds] with `traceIds.orElse(null)`. */
            fun traceIds(traceIds: Optional<List<String>>) = traceIds(traceIds.getOrNull())

            /**
             * Sets [Builder.traceIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.traceIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun traceIds(traceIds: JsonField<List<String>>) = apply {
                this.traceIds = traceIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [traceIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTraceId(traceId: String) = apply {
                traceIds =
                    (traceIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("traceIds", it).add(traceId)
                    }
            }

            fun traceRootsOnly(traceRootsOnly: Boolean?) =
                traceRootsOnly(JsonField.ofNullable(traceRootsOnly))

            /**
             * Alias for [Builder.traceRootsOnly].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun traceRootsOnly(traceRootsOnly: Boolean) = traceRootsOnly(traceRootsOnly as Boolean?)

            /** Alias for calling [Builder.traceRootsOnly] with `traceRootsOnly.orElse(null)`. */
            fun traceRootsOnly(traceRootsOnly: Optional<Boolean>) =
                traceRootsOnly(traceRootsOnly.getOrNull())

            /**
             * Sets [Builder.traceRootsOnly] to an arbitrary JSON value.
             *
             * You should usually call [Builder.traceRootsOnly] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun traceRootsOnly(traceRootsOnly: JsonField<Boolean>) = apply {
                this.traceRootsOnly = traceRootsOnly
            }

            fun turnIds(turnIds: List<String>?) = turnIds(JsonField.ofNullable(turnIds))

            /** Alias for calling [Builder.turnIds] with `turnIds.orElse(null)`. */
            fun turnIds(turnIds: Optional<List<String>>) = turnIds(turnIds.getOrNull())

            /**
             * Sets [Builder.turnIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.turnIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun turnIds(turnIds: JsonField<List<String>>) = apply {
                this.turnIds = turnIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [turnIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTurnId(turnId: String) = apply {
                turnIds =
                    (turnIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("turnIds", it).add(turnId)
                    }
            }

            fun wbRunIds(wbRunIds: List<String>?) = wbRunIds(JsonField.ofNullable(wbRunIds))

            /** Alias for calling [Builder.wbRunIds] with `wbRunIds.orElse(null)`. */
            fun wbRunIds(wbRunIds: Optional<List<String>>) = wbRunIds(wbRunIds.getOrNull())

            /**
             * Sets [Builder.wbRunIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.wbRunIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun wbRunIds(wbRunIds: JsonField<List<String>>) = apply {
                this.wbRunIds = wbRunIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [wbRunIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addWbRunId(wbRunId: String) = apply {
                wbRunIds =
                    (wbRunIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("wbRunIds", it).add(wbRunId)
                    }
            }

            fun wbUserIds(wbUserIds: List<String>?) = wbUserIds(JsonField.ofNullable(wbUserIds))

            /** Alias for calling [Builder.wbUserIds] with `wbUserIds.orElse(null)`. */
            fun wbUserIds(wbUserIds: Optional<List<String>>) = wbUserIds(wbUserIds.getOrNull())

            /**
             * Sets [Builder.wbUserIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.wbUserIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun wbUserIds(wbUserIds: JsonField<List<String>>) = apply {
                this.wbUserIds = wbUserIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [wbUserIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addWbUserId(wbUserId: String) = apply {
                wbUserIds =
                    (wbUserIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("wbUserIds", it).add(wbUserId)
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
                    (callIds ?: JsonMissing.of()).map { it.toImmutable() },
                    (inputRefs ?: JsonMissing.of()).map { it.toImmutable() },
                    (opNames ?: JsonMissing.of()).map { it.toImmutable() },
                    (outputRefs ?: JsonMissing.of()).map { it.toImmutable() },
                    (parentIds ?: JsonMissing.of()).map { it.toImmutable() },
                    (threadIds ?: JsonMissing.of()).map { it.toImmutable() },
                    (traceIds ?: JsonMissing.of()).map { it.toImmutable() },
                    traceRootsOnly,
                    (turnIds ?: JsonMissing.of()).map { it.toImmutable() },
                    (wbRunIds ?: JsonMissing.of()).map { it.toImmutable() },
                    (wbUserIds ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Filter = apply {
            if (validated) {
                return@apply
            }

            callIds()
            inputRefs()
            opNames()
            outputRefs()
            parentIds()
            threadIds()
            traceIds()
            traceRootsOnly()
            turnIds()
            wbRunIds()
            wbUserIds()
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
            (callIds.asKnown().getOrNull()?.size ?: 0) +
                (inputRefs.asKnown().getOrNull()?.size ?: 0) +
                (opNames.asKnown().getOrNull()?.size ?: 0) +
                (outputRefs.asKnown().getOrNull()?.size ?: 0) +
                (parentIds.asKnown().getOrNull()?.size ?: 0) +
                (threadIds.asKnown().getOrNull()?.size ?: 0) +
                (traceIds.asKnown().getOrNull()?.size ?: 0) +
                (if (traceRootsOnly.asKnown().isPresent) 1 else 0) +
                (turnIds.asKnown().getOrNull()?.size ?: 0) +
                (wbRunIds.asKnown().getOrNull()?.size ?: 0) +
                (wbUserIds.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Filter &&
                callIds == other.callIds &&
                inputRefs == other.inputRefs &&
                opNames == other.opNames &&
                outputRefs == other.outputRefs &&
                parentIds == other.parentIds &&
                threadIds == other.threadIds &&
                traceIds == other.traceIds &&
                traceRootsOnly == other.traceRootsOnly &&
                turnIds == other.turnIds &&
                wbRunIds == other.wbRunIds &&
                wbUserIds == other.wbUserIds &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                callIds,
                inputRefs,
                opNames,
                outputRefs,
                parentIds,
                threadIds,
                traceIds,
                traceRootsOnly,
                turnIds,
                wbRunIds,
                wbUserIds,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Filter{callIds=$callIds, inputRefs=$inputRefs, opNames=$opNames, outputRefs=$outputRefs, parentIds=$parentIds, threadIds=$threadIds, traceIds=$traceIds, traceRootsOnly=$traceRootsOnly, turnIds=$turnIds, wbRunIds=$wbRunIds, wbUserIds=$wbUserIds, additionalProperties=$additionalProperties}"
    }

    class Query
    private constructor(
        private val expr: JsonField<Expr>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("\$expr") @ExcludeMissing expr: JsonField<Expr> = JsonMissing.of()
        ) : this(expr, mutableMapOf())

        /**
         * Logical AND. All conditions must evaluate to true.
         *
         * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]},
         * {"$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun expr(): Expr = expr.getRequired("\$expr")

        /**
         * Returns the raw JSON value of [expr].
         *
         * Unlike [expr], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("\$expr") @ExcludeMissing fun _expr(): JsonField<Expr> = expr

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
             * Returns a mutable builder for constructing an instance of [Query].
             *
             * The following fields are required:
             * ```java
             * .expr()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Query]. */
        class Builder internal constructor() {

            private var expr: JsonField<Expr>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(query: Query) = apply {
                expr = query.expr
                additionalProperties = query.additionalProperties.toMutableMap()
            }

            /**
             * Logical AND. All conditions must evaluate to true.
             *
             * Example: ` { "$and": [ {"$eq": [{"$getField": "op_name"}, {"$literal": "predict"}]},
             * {"$gt": [{"$getField": "summary.usage.tokens"}, {"$literal": 1000}]} ] } `
             */
            fun expr(expr: Expr) = expr(JsonField.of(expr))

            /**
             * Sets [Builder.expr] to an arbitrary JSON value.
             *
             * You should usually call [Builder.expr] with a well-typed [Expr] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun expr(expr: JsonField<Expr>) = apply { this.expr = expr }

            /** Alias for calling [expr] with `Expr.ofAndOperation(andOperation)`. */
            fun expr(andOperation: AndOperation) = expr(Expr.ofAndOperation(andOperation))

            /** Alias for calling [expr] with `Expr.ofOrOperation(orOperation)`. */
            fun expr(orOperation: OrOperation) = expr(Expr.ofOrOperation(orOperation))

            /** Alias for calling [expr] with `Expr.ofNotOperation(notOperation)`. */
            fun expr(notOperation: NotOperation) = expr(Expr.ofNotOperation(notOperation))

            /** Alias for calling [expr] with `Expr.ofEqOperation(eqOperation)`. */
            fun expr(eqOperation: EqOperation) = expr(Expr.ofEqOperation(eqOperation))

            /** Alias for calling [expr] with `Expr.ofGtOperation(gtOperation)`. */
            fun expr(gtOperation: GtOperation) = expr(Expr.ofGtOperation(gtOperation))

            /** Alias for calling [expr] with `Expr.ofGteOperation(gteOperation)`. */
            fun expr(gteOperation: GteOperation) = expr(Expr.ofGteOperation(gteOperation))

            /** Alias for calling [expr] with `Expr.ofInOperation(inOperation)`. */
            fun expr(inOperation: InOperation) = expr(Expr.ofInOperation(inOperation))

            /** Alias for calling [expr] with `Expr.ofContainsOperation(containsOperation)`. */
            fun expr(containsOperation: ContainsOperation) =
                expr(Expr.ofContainsOperation(containsOperation))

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
             * Returns an immutable instance of [Query].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .expr()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Query =
                Query(checkRequired("expr", expr), additionalProperties.toMutableMap())
        }

        private var validated: Boolean = false

        fun validate(): Query = apply {
            if (validated) {
                return@apply
            }

            expr().validate()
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
        @JvmSynthetic internal fun validity(): Int = (expr.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Query &&
                expr == other.expr &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(expr, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Query{expr=$expr, additionalProperties=$additionalProperties}"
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

        return other is CallStreamQueryParams &&
            accept == other.accept &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(accept, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "CallStreamQueryParams{accept=$accept, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
