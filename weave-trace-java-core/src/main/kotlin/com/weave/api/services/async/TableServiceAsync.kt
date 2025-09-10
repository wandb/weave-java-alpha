// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.models.tables.TableCreateParams
import com.weave.api.models.tables.TableCreateResponse
import com.weave.api.models.tables.TableQueryParams
import com.weave.api.models.tables.TableQueryResponse
import com.weave.api.models.tables.TableQueryStatsParams
import com.weave.api.models.tables.TableQueryStatsResponse
import com.weave.api.models.tables.TableUpdateParams
import com.weave.api.models.tables.TableUpdateResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface TableServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TableServiceAsync

    /** Table Create */
    fun create(params: TableCreateParams): CompletableFuture<TableCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: TableCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TableCreateResponse>

    /** Table Update */
    fun update(params: TableUpdateParams): CompletableFuture<TableUpdateResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: TableUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TableUpdateResponse>

    /** Table Query */
    fun query(params: TableQueryParams): CompletableFuture<TableQueryResponse> =
        query(params, RequestOptions.none())

    /** @see query */
    fun query(
        params: TableQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TableQueryResponse>

    /** Table Query Stats */
    fun queryStats(params: TableQueryStatsParams): CompletableFuture<TableQueryStatsResponse> =
        queryStats(params, RequestOptions.none())

    /** @see queryStats */
    fun queryStats(
        params: TableQueryStatsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TableQueryStatsResponse>

    /** A view of [TableServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TableServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /table/create`, but is otherwise the same as
         * [TableServiceAsync.create].
         */
        fun create(
            params: TableCreateParams
        ): CompletableFuture<HttpResponseFor<TableCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: TableCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TableCreateResponse>>

        /**
         * Returns a raw HTTP response for `post /table/update`, but is otherwise the same as
         * [TableServiceAsync.update].
         */
        fun update(
            params: TableUpdateParams
        ): CompletableFuture<HttpResponseFor<TableUpdateResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: TableUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TableUpdateResponse>>

        /**
         * Returns a raw HTTP response for `post /table/query`, but is otherwise the same as
         * [TableServiceAsync.query].
         */
        fun query(
            params: TableQueryParams
        ): CompletableFuture<HttpResponseFor<TableQueryResponse>> =
            query(params, RequestOptions.none())

        /** @see query */
        fun query(
            params: TableQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TableQueryResponse>>

        /**
         * Returns a raw HTTP response for `post /table/query_stats`, but is otherwise the same as
         * [TableServiceAsync.queryStats].
         */
        fun queryStats(
            params: TableQueryStatsParams
        ): CompletableFuture<HttpResponseFor<TableQueryStatsResponse>> =
            queryStats(params, RequestOptions.none())

        /** @see queryStats */
        fun queryStats(
            params: TableQueryStatsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TableQueryStatsResponse>>
    }
}
