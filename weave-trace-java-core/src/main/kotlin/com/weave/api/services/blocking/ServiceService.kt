// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.models.services.ServerInfoRes
import com.weave.api.models.services.ServiceHealthCheckParams
import com.weave.api.models.services.ServiceHealthCheckResponse
import com.weave.api.models.services.ServiceServerInfoParams
import java.util.function.Consumer

interface ServiceService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ServiceService

    /** Read Root */
    fun healthCheck(): ServiceHealthCheckResponse = healthCheck(ServiceHealthCheckParams.none())

    /** @see healthCheck */
    fun healthCheck(
        params: ServiceHealthCheckParams = ServiceHealthCheckParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ServiceHealthCheckResponse

    /** @see healthCheck */
    fun healthCheck(
        params: ServiceHealthCheckParams = ServiceHealthCheckParams.none()
    ): ServiceHealthCheckResponse = healthCheck(params, RequestOptions.none())

    /** @see healthCheck */
    fun healthCheck(requestOptions: RequestOptions): ServiceHealthCheckResponse =
        healthCheck(ServiceHealthCheckParams.none(), requestOptions)

    /** Server Info */
    fun serverInfo(): ServerInfoRes = serverInfo(ServiceServerInfoParams.none())

    /** @see serverInfo */
    fun serverInfo(
        params: ServiceServerInfoParams = ServiceServerInfoParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ServerInfoRes

    /** @see serverInfo */
    fun serverInfo(
        params: ServiceServerInfoParams = ServiceServerInfoParams.none()
    ): ServerInfoRes = serverInfo(params, RequestOptions.none())

    /** @see serverInfo */
    fun serverInfo(requestOptions: RequestOptions): ServerInfoRes =
        serverInfo(ServiceServerInfoParams.none(), requestOptions)

    /** A view of [ServiceService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ServiceService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /health`, but is otherwise the same as
         * [ServiceService.healthCheck].
         */
        @MustBeClosed
        fun healthCheck(): HttpResponseFor<ServiceHealthCheckResponse> =
            healthCheck(ServiceHealthCheckParams.none())

        /** @see healthCheck */
        @MustBeClosed
        fun healthCheck(
            params: ServiceHealthCheckParams = ServiceHealthCheckParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ServiceHealthCheckResponse>

        /** @see healthCheck */
        @MustBeClosed
        fun healthCheck(
            params: ServiceHealthCheckParams = ServiceHealthCheckParams.none()
        ): HttpResponseFor<ServiceHealthCheckResponse> = healthCheck(params, RequestOptions.none())

        /** @see healthCheck */
        @MustBeClosed
        fun healthCheck(
            requestOptions: RequestOptions
        ): HttpResponseFor<ServiceHealthCheckResponse> =
            healthCheck(ServiceHealthCheckParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /server_info`, but is otherwise the same as
         * [ServiceService.serverInfo].
         */
        @MustBeClosed
        fun serverInfo(): HttpResponseFor<ServerInfoRes> =
            serverInfo(ServiceServerInfoParams.none())

        /** @see serverInfo */
        @MustBeClosed
        fun serverInfo(
            params: ServiceServerInfoParams = ServiceServerInfoParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ServerInfoRes>

        /** @see serverInfo */
        @MustBeClosed
        fun serverInfo(
            params: ServiceServerInfoParams = ServiceServerInfoParams.none()
        ): HttpResponseFor<ServerInfoRes> = serverInfo(params, RequestOptions.none())

        /** @see serverInfo */
        @MustBeClosed
        fun serverInfo(requestOptions: RequestOptions): HttpResponseFor<ServerInfoRes> =
            serverInfo(ServiceServerInfoParams.none(), requestOptions)
    }
}
