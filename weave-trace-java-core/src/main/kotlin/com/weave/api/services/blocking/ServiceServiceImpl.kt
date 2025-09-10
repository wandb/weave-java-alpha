// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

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
import com.weave.api.core.prepare
import com.weave.api.models.services.ServerInfoRes
import com.weave.api.models.services.ServiceHealthCheckParams
import com.weave.api.models.services.ServiceHealthCheckResponse
import com.weave.api.models.services.ServiceServerInfoParams
import java.util.function.Consumer

class ServiceServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ServiceService {

    private val withRawResponse: ServiceService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ServiceService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ServiceService =
        ServiceServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun healthCheck(
        params: ServiceHealthCheckParams,
        requestOptions: RequestOptions,
    ): ServiceHealthCheckResponse =
        // get /health
        withRawResponse().healthCheck(params, requestOptions).parse()

    override fun serverInfo(
        params: ServiceServerInfoParams,
        requestOptions: RequestOptions,
    ): ServerInfoRes =
        // get /server_info
        withRawResponse().serverInfo(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ServiceService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ServiceService.WithRawResponse =
            ServiceServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val healthCheckHandler: Handler<ServiceHealthCheckResponse> =
            jsonHandler<ServiceHealthCheckResponse>(clientOptions.jsonMapper)

        override fun healthCheck(
            params: ServiceHealthCheckParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ServiceHealthCheckResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("health")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { healthCheckHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val serverInfoHandler: Handler<ServerInfoRes> =
            jsonHandler<ServerInfoRes>(clientOptions.jsonMapper)

        override fun serverInfo(
            params: ServiceServerInfoParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ServerInfoRes> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("server_info")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
