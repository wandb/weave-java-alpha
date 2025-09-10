// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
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
import java.util.function.Consumer

interface TableService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TableService

    /** Table Create */
    fun create(params: TableCreateParams): TableCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: TableCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TableCreateResponse

    /** Table Update */
    fun update(params: TableUpdateParams): TableUpdateResponse =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: TableUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TableUpdateResponse

    /** Table Query */
    fun query(params: TableQueryParams): TableQueryResponse = query(params, RequestOptions.none())

    /** @see query */
    fun query(
        params: TableQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TableQueryResponse

    /** Table Query Stats */
    fun queryStats(params: TableQueryStatsParams): TableQueryStatsResponse =
        queryStats(params, RequestOptions.none())

    /** @see queryStats */
    fun queryStats(
        params: TableQueryStatsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TableQueryStatsResponse

    /** A view of [TableService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): TableService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /table/create`, but is otherwise the same as
         * [TableService.create].
         */
        @MustBeClosed
        fun create(params: TableCreateParams): HttpResponseFor<TableCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: TableCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TableCreateResponse>

        /**
         * Returns a raw HTTP response for `post /table/update`, but is otherwise the same as
         * [TableService.update].
         */
        @MustBeClosed
        fun update(params: TableUpdateParams): HttpResponseFor<TableUpdateResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: TableUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TableUpdateResponse>

        /**
         * Returns a raw HTTP response for `post /table/query`, but is otherwise the same as
         * [TableService.query].
         */
        @MustBeClosed
        fun query(params: TableQueryParams): HttpResponseFor<TableQueryResponse> =
            query(params, RequestOptions.none())

        /** @see query */
        @MustBeClosed
        fun query(
            params: TableQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TableQueryResponse>

        /**
         * Returns a raw HTTP response for `post /table/query_stats`, but is otherwise the same as
         * [TableService.queryStats].
         */
        @MustBeClosed
        fun queryStats(params: TableQueryStatsParams): HttpResponseFor<TableQueryStatsResponse> =
            queryStats(params, RequestOptions.none())

        /** @see queryStats */
        @MustBeClosed
        fun queryStats(
            params: TableQueryStatsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TableQueryStatsResponse>
    }
}
