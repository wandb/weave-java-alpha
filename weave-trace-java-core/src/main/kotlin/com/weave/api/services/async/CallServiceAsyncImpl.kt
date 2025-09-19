// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.async

import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.handlers.errorBodyHandler
import com.weave.api.core.handlers.errorHandler
import com.weave.api.core.handlers.jsonHandler
import com.weave.api.core.handlers.jsonlHandler
import com.weave.api.core.http.AsyncStreamResponse
import com.weave.api.core.http.HttpMethod
import com.weave.api.core.http.HttpRequest
import com.weave.api.core.http.HttpResponse
import com.weave.api.core.http.HttpResponse.Handler
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.core.http.StreamResponse
import com.weave.api.core.http.json
import com.weave.api.core.http.map
import com.weave.api.core.http.parseable
import com.weave.api.core.http.toAsync
import com.weave.api.core.prepareAsync
import com.weave.api.models.calls.CallDeleteParams
import com.weave.api.models.calls.CallDeleteResponse
import com.weave.api.models.calls.CallEndParams
import com.weave.api.models.calls.CallEndResponse
import com.weave.api.models.calls.CallQueryStatsParams
import com.weave.api.models.calls.CallQueryStatsResponse
import com.weave.api.models.calls.CallReadParams
import com.weave.api.models.calls.CallReadResponse
import com.weave.api.models.calls.CallStartParams
import com.weave.api.models.calls.CallStartResponse
import com.weave.api.models.calls.CallStreamQueryParams
import com.weave.api.models.calls.CallStreamQueryResponse
import com.weave.api.models.calls.CallUpdateParams
import com.weave.api.models.calls.CallUpdateResponse
import com.weave.api.models.calls.CallUpsertBatchParams
import com.weave.api.models.calls.CallUpsertBatchResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class CallServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    CallServiceAsync {

    private val withRawResponse: CallServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): CallServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): CallServiceAsync =
        CallServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun update(
        params: CallUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CallUpdateResponse> =
        // post /call/update
        withRawResponse().update(params, requestOptions).thenApply { it.parse() }

    override fun delete(
        params: CallDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CallDeleteResponse> =
        // post /calls/delete
        withRawResponse().delete(params, requestOptions).thenApply { it.parse() }

    override fun end(
        params: CallEndParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CallEndResponse> =
        // post /call/end
        withRawResponse().end(params, requestOptions).thenApply { it.parse() }

    override fun queryStats(
        params: CallQueryStatsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CallQueryStatsResponse> =
        // post /calls/query_stats
        withRawResponse().queryStats(params, requestOptions).thenApply { it.parse() }

    override fun read(
        params: CallReadParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CallReadResponse> =
        // post /call/read
        withRawResponse().read(params, requestOptions).thenApply { it.parse() }

    override fun start(
        params: CallStartParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CallStartResponse> =
        // post /call/start
        withRawResponse().start(params, requestOptions).thenApply { it.parse() }

    override fun streamQueryStreaming(
        params: CallStreamQueryParams,
        requestOptions: RequestOptions,
    ): AsyncStreamResponse<List<CallStreamQueryResponse>> =
        // post /calls/stream_query
        withRawResponse()
            .streamQueryStreaming(params, requestOptions)
            .thenApply { it.parse() }
            .toAsync(clientOptions.streamHandlerExecutor)

    override fun upsertBatch(
        params: CallUpsertBatchParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CallUpsertBatchResponse> =
        // post /call/upsert_batch
        withRawResponse().upsertBatch(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        CallServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CallServiceAsync.WithRawResponse =
            CallServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val updateHandler: Handler<CallUpdateResponse> =
            jsonHandler<CallUpdateResponse>(clientOptions.jsonMapper)

        override fun update(
            params: CallUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CallUpdateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("call", "update")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { updateHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val deleteHandler: Handler<CallDeleteResponse> =
            jsonHandler<CallDeleteResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: CallDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CallDeleteResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("calls", "delete")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { deleteHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val endHandler: Handler<CallEndResponse> =
            jsonHandler<CallEndResponse>(clientOptions.jsonMapper)

        override fun end(
            params: CallEndParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CallEndResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("call", "end")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { endHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val queryStatsHandler: Handler<CallQueryStatsResponse> =
            jsonHandler<CallQueryStatsResponse>(clientOptions.jsonMapper)

        override fun queryStats(
            params: CallQueryStatsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CallQueryStatsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("calls", "query_stats")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { queryStatsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val readHandler: Handler<CallReadResponse> =
            jsonHandler<CallReadResponse>(clientOptions.jsonMapper)

        override fun read(
            params: CallReadParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CallReadResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("call", "read")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { readHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val startHandler: Handler<CallStartResponse> =
            jsonHandler<CallStartResponse>(clientOptions.jsonMapper)

        override fun start(
            params: CallStartParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CallStartResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("call", "start")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { startHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val streamQueryStreamingHandler:
            Handler<StreamResponse<List<CallStreamQueryResponse>>> =
            jsonlHandler<List<CallStreamQueryResponse>>(clientOptions.jsonMapper)

        override fun streamQueryStreaming(
            params: CallStreamQueryParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<StreamResponse<List<CallStreamQueryResponse>>>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("calls", "stream_query")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .let { streamQueryStreamingHandler.handle(it) }
                            .let { streamResponse ->
                                if (requestOptions.responseValidation!!) {
                                    streamResponse.map {
                                        it.forEach { it.validate() }
                                        it
                                    }
                                } else {
                                    streamResponse
                                }
                            }
                    }
                }
        }

        private val upsertBatchHandler: Handler<CallUpsertBatchResponse> =
            jsonHandler<CallUpsertBatchResponse>(clientOptions.jsonMapper)

        override fun upsertBatch(
            params: CallUpsertBatchParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CallUpsertBatchResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("call", "upsert_batch")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { upsertBatchHandler.handle(it) }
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
