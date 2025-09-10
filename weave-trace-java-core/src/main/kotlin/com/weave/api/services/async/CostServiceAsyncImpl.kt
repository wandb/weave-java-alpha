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
import com.weave.api.models.costs.CostCreateParams
import com.weave.api.models.costs.CostCreateResponse
import com.weave.api.models.costs.CostPurgeParams
import com.weave.api.models.costs.CostPurgeResponse
import com.weave.api.models.costs.CostQueryParams
import com.weave.api.models.costs.CostQueryResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class CostServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    CostServiceAsync {

    private val withRawResponse: CostServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): CostServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): CostServiceAsync =
        CostServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: CostCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CostCreateResponse> =
        // post /cost/create
        withRawResponse().create(params, requestOptions).thenApply { it.parse() }

    override fun purge(
        params: CostPurgeParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CostPurgeResponse> =
        // post /cost/purge
        withRawResponse().purge(params, requestOptions).thenApply { it.parse() }

    override fun query(
        params: CostQueryParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CostQueryResponse> =
        // post /cost/query
        withRawResponse().query(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        CostServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CostServiceAsync.WithRawResponse =
            CostServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<CostCreateResponse> =
            jsonHandler<CostCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: CostCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CostCreateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("cost", "create")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val purgeHandler: Handler<CostPurgeResponse> =
            jsonHandler<CostPurgeResponse>(clientOptions.jsonMapper)

        override fun purge(
            params: CostPurgeParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CostPurgeResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("cost", "purge")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { purgeHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val queryHandler: Handler<CostQueryResponse> =
            jsonHandler<CostQueryResponse>(clientOptions.jsonMapper)

        override fun query(
            params: CostQueryParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CostQueryResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("cost", "query")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { queryHandler.handle(it) }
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
