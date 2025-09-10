// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.models.services.ServerInfoRes
import com.weave.api.models.services.ServiceHealthCheckParams
import com.weave.api.models.services.ServiceHealthCheckResponse
import com.weave.api.models.services.ServiceServerInfoParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ServiceServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ServiceServiceAsync

    /** Read Root */
    fun healthCheck(): CompletableFuture<ServiceHealthCheckResponse> =
        healthCheck(ServiceHealthCheckParams.none())

    /** @see healthCheck */
    fun healthCheck(
        params: ServiceHealthCheckParams = ServiceHealthCheckParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ServiceHealthCheckResponse>

    /** @see healthCheck */
    fun healthCheck(
        params: ServiceHealthCheckParams = ServiceHealthCheckParams.none()
    ): CompletableFuture<ServiceHealthCheckResponse> = healthCheck(params, RequestOptions.none())

    /** @see healthCheck */
    fun healthCheck(requestOptions: RequestOptions): CompletableFuture<ServiceHealthCheckResponse> =
        healthCheck(ServiceHealthCheckParams.none(), requestOptions)

    /** Server Info */
    fun serverInfo(): CompletableFuture<ServerInfoRes> = serverInfo(ServiceServerInfoParams.none())

    /** @see serverInfo */
    fun serverInfo(
        params: ServiceServerInfoParams = ServiceServerInfoParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ServerInfoRes>

    /** @see serverInfo */
    fun serverInfo(
        params: ServiceServerInfoParams = ServiceServerInfoParams.none()
    ): CompletableFuture<ServerInfoRes> = serverInfo(params, RequestOptions.none())

    /** @see serverInfo */
    fun serverInfo(requestOptions: RequestOptions): CompletableFuture<ServerInfoRes> =
        serverInfo(ServiceServerInfoParams.none(), requestOptions)

    /**
     * A view of [ServiceServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ServiceServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /health`, but is otherwise the same as
         * [ServiceServiceAsync.healthCheck].
         */
        fun healthCheck(): CompletableFuture<HttpResponseFor<ServiceHealthCheckResponse>> =
            healthCheck(ServiceHealthCheckParams.none())

        /** @see healthCheck */
        fun healthCheck(
            params: ServiceHealthCheckParams = ServiceHealthCheckParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ServiceHealthCheckResponse>>

        /** @see healthCheck */
        fun healthCheck(
            params: ServiceHealthCheckParams = ServiceHealthCheckParams.none()
        ): CompletableFuture<HttpResponseFor<ServiceHealthCheckResponse>> =
            healthCheck(params, RequestOptions.none())

        /** @see healthCheck */
        fun healthCheck(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ServiceHealthCheckResponse>> =
            healthCheck(ServiceHealthCheckParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /server_info`, but is otherwise the same as
         * [ServiceServiceAsync.serverInfo].
         */
        fun serverInfo(): CompletableFuture<HttpResponseFor<ServerInfoRes>> =
            serverInfo(ServiceServerInfoParams.none())

        /** @see serverInfo */
        fun serverInfo(
            params: ServiceServerInfoParams = ServiceServerInfoParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ServerInfoRes>>

        /** @see serverInfo */
        fun serverInfo(
            params: ServiceServerInfoParams = ServiceServerInfoParams.none()
        ): CompletableFuture<HttpResponseFor<ServerInfoRes>> =
            serverInfo(params, RequestOptions.none())

        /** @see serverInfo */
        fun serverInfo(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ServerInfoRes>> =
            serverInfo(ServiceServerInfoParams.none(), requestOptions)
    }
}
