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
import com.weave.api.models.feedback.FeedbackCreateParams
import com.weave.api.models.feedback.FeedbackCreateResponse
import com.weave.api.models.feedback.FeedbackPurgeParams
import com.weave.api.models.feedback.FeedbackPurgeResponse
import com.weave.api.models.feedback.FeedbackQueryParams
import com.weave.api.models.feedback.FeedbackQueryResponse
import com.weave.api.models.feedback.FeedbackReplaceParams
import com.weave.api.models.feedback.FeedbackReplaceResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class FeedbackServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    FeedbackServiceAsync {

    private val withRawResponse: FeedbackServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): FeedbackServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): FeedbackServiceAsync =
        FeedbackServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: FeedbackCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<FeedbackCreateResponse> =
        // post /feedback/create
        withRawResponse().create(params, requestOptions).thenApply { it.parse() }

    override fun purge(
        params: FeedbackPurgeParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<FeedbackPurgeResponse> =
        // post /feedback/purge
        withRawResponse().purge(params, requestOptions).thenApply { it.parse() }

    override fun query(
        params: FeedbackQueryParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<FeedbackQueryResponse> =
        // post /feedback/query
        withRawResponse().query(params, requestOptions).thenApply { it.parse() }

    override fun replace(
        params: FeedbackReplaceParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<FeedbackReplaceResponse> =
        // post /feedback/replace
        withRawResponse().replace(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        FeedbackServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): FeedbackServiceAsync.WithRawResponse =
            FeedbackServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<FeedbackCreateResponse> =
            jsonHandler<FeedbackCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: FeedbackCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FeedbackCreateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("feedback", "create")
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

        private val purgeHandler: Handler<FeedbackPurgeResponse> =
            jsonHandler<FeedbackPurgeResponse>(clientOptions.jsonMapper)

        override fun purge(
            params: FeedbackPurgeParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FeedbackPurgeResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("feedback", "purge")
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

        private val queryHandler: Handler<FeedbackQueryResponse> =
            jsonHandler<FeedbackQueryResponse>(clientOptions.jsonMapper)

        override fun query(
            params: FeedbackQueryParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FeedbackQueryResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("feedback", "query")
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

        private val replaceHandler: Handler<FeedbackReplaceResponse> =
            jsonHandler<FeedbackReplaceResponse>(clientOptions.jsonMapper)

        override fun replace(
            params: FeedbackReplaceParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FeedbackReplaceResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("feedback", "replace")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { replaceHandler.handle(it) }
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
