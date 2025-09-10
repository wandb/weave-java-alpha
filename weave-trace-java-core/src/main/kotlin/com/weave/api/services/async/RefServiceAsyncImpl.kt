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
import com.weave.api.models.refs.RefReadBatchParams
import com.weave.api.models.refs.RefReadBatchResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class RefServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    RefServiceAsync {

    private val withRawResponse: RefServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): RefServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): RefServiceAsync =
        RefServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun readBatch(
        params: RefReadBatchParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RefReadBatchResponse> =
        // post /refs/read_batch
        withRawResponse().readBatch(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        RefServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): RefServiceAsync.WithRawResponse =
            RefServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val readBatchHandler: Handler<RefReadBatchResponse> =
            jsonHandler<RefReadBatchResponse>(clientOptions.jsonMapper)

        override fun readBatch(
            params: RefReadBatchParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RefReadBatchResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("refs", "read_batch")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { readBatchHandler.handle(it) }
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
