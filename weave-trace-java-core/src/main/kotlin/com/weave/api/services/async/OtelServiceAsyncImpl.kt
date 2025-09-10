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
import com.weave.api.core.http.json
import com.weave.api.core.http.parseable
import com.weave.api.core.prepareAsync
import com.weave.api.models.otel.OtelExportParams
import com.weave.api.models.otel.OtelExportResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class OtelServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    OtelServiceAsync {

    private val withRawResponse: OtelServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): OtelServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): OtelServiceAsync =
        OtelServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun export(
        params: OtelExportParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<OtelExportResponse> =
        // post /otel/v1/trace
        withRawResponse().export(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        OtelServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): OtelServiceAsync.WithRawResponse =
            OtelServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val exportHandler: Handler<OtelExportResponse> =
            jsonHandler<OtelExportResponse>(clientOptions.jsonMapper)

        override fun export(
            params: OtelExportParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<OtelExportResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("otel", "v1", "trace")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { exportHandler.handle(it) }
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
