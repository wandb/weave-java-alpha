// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.models.otel.OtelExportParams
import com.weave.api.models.otel.OtelExportResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface OtelServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): OtelServiceAsync

    /** Export Trace */
    fun export(params: OtelExportParams): CompletableFuture<OtelExportResponse> =
        export(params, RequestOptions.none())

    /** @see export */
    fun export(
        params: OtelExportParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<OtelExportResponse>

    /** A view of [OtelServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): OtelServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /otel/v1/trace`, but is otherwise the same as
         * [OtelServiceAsync.export].
         */
        fun export(
            params: OtelExportParams
        ): CompletableFuture<HttpResponseFor<OtelExportResponse>> =
            export(params, RequestOptions.none())

        /** @see export */
        fun export(
            params: OtelExportParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<OtelExportResponse>>
    }
}
