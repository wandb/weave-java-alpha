// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.models.costs.CostCreateParams
import com.weave.api.models.costs.CostCreateResponse
import com.weave.api.models.costs.CostPurgeParams
import com.weave.api.models.costs.CostPurgeResponse
import com.weave.api.models.costs.CostQueryParams
import com.weave.api.models.costs.CostQueryResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface CostServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CostServiceAsync

    /** Cost Create */
    fun create(params: CostCreateParams): CompletableFuture<CostCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CostCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CostCreateResponse>

    /** Cost Purge */
    fun purge(params: CostPurgeParams): CompletableFuture<CostPurgeResponse> =
        purge(params, RequestOptions.none())

    /** @see purge */
    fun purge(
        params: CostPurgeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CostPurgeResponse>

    /** Cost Query */
    fun query(params: CostQueryParams): CompletableFuture<CostQueryResponse> =
        query(params, RequestOptions.none())

    /** @see query */
    fun query(
        params: CostQueryParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CostQueryResponse>

    /** A view of [CostServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): CostServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /cost/create`, but is otherwise the same as
         * [CostServiceAsync.create].
         */
        fun create(
            params: CostCreateParams
        ): CompletableFuture<HttpResponseFor<CostCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: CostCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CostCreateResponse>>

        /**
         * Returns a raw HTTP response for `post /cost/purge`, but is otherwise the same as
         * [CostServiceAsync.purge].
         */
        fun purge(params: CostPurgeParams): CompletableFuture<HttpResponseFor<CostPurgeResponse>> =
            purge(params, RequestOptions.none())

        /** @see purge */
        fun purge(
            params: CostPurgeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CostPurgeResponse>>

        /**
         * Returns a raw HTTP response for `post /cost/query`, but is otherwise the same as
         * [CostServiceAsync.query].
         */
        fun query(params: CostQueryParams): CompletableFuture<HttpResponseFor<CostQueryResponse>> =
            query(params, RequestOptions.none())

        /** @see query */
        fun query(
            params: CostQueryParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CostQueryResponse>>
    }
}
