// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.handlers.errorBodyHandler
import com.weave.api.core.handlers.errorHandler
import com.weave.api.core.handlers.jsonHandler
import com.weave.api.core.http.HttpMethod
import com.weave.api.core.http.HttpRequest
import com.weave.api.core.http.HttpResponse
import com.weave.api.core.http.HttpResponse.Handler
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.core.http.parseable
import com.weave.api.core.prepareAsync
import com.weave.api.models.services.ServerInfoRes
import com.weave.api.models.services.ServiceHealthCheckParams
import com.weave.api.models.services.ServiceHealthCheckResponse
import com.weave.api.models.services.ServiceServerInfoParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class ServiceServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ServiceServiceAsync {

    private val withRawResponse: ServiceServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ServiceServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ServiceServiceAsync =
        ServiceServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun healthCheck(
        params: ServiceHealthCheckParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ServiceHealthCheckResponse> =
        // get /health
        withRawResponse().healthCheck(params, requestOptions).thenApply { it.parse() }

    override fun serverInfo(
        params: ServiceServerInfoParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ServerInfoRes> =
        // get /server_info
        withRawResponse().serverInfo(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ServiceServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ServiceServiceAsync.WithRawResponse =
            ServiceServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val healthCheckHandler: Handler<ServiceHealthCheckResponse> =
            jsonHandler<ServiceHealthCheckResponse>(clientOptions.jsonMapper)

        override fun healthCheck(
            params: ServiceHealthCheckParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ServiceHealthCheckResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("health")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { healthCheckHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val serverInfoHandler: Handler<ServerInfoRes> =
            jsonHandler<ServerInfoRes>(clientOptions.jsonMapper)

        override fun serverInfo(
            params: ServiceServerInfoParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ServerInfoRes>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("server_info")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { serverInfoHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
