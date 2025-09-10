// File generated from our OpenAPI spec by Stainless.

package com.weave.api.services.blocking

import com.weave.api.core.ClientOptions
import com.weave.api.core.RequestOptions
import com.weave.api.core.handlers.errorBodyHandler
import com.weave.api.core.handlers.errorHandler
import com.weave.api.core.handlers.jsonlHandler
import com.weave.api.core.http.HttpMethod
import com.weave.api.core.http.HttpRequest
import com.weave.api.core.http.HttpResponse
import com.weave.api.core.http.HttpResponse.Handler
import com.weave.api.core.http.HttpResponseFor
import com.weave.api.core.http.StreamResponse
import com.weave.api.core.http.json
import com.weave.api.core.http.map
import com.weave.api.core.http.parseable
import com.weave.api.core.prepare
import com.weave.api.models.threads.ThreadStreamQueryParams
import com.weave.api.models.threads.ThreadStreamQueryResponse
import java.util.function.Consumer

class ThreadServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ThreadService {

    private val withRawResponse: ThreadService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ThreadService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ThreadService =
        ThreadServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun streamQueryStreaming(
        params: ThreadStreamQueryParams,
        requestOptions: RequestOptions,
    ): StreamResponse<List<ThreadStreamQueryResponse>> =
        // post /threads/stream_query
        withRawResponse().streamQueryStreaming(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ThreadService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ThreadService.WithRawResponse =
            ThreadServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val streamQueryStreamingHandler:
            Handler<StreamResponse<List<ThreadStreamQueryResponse>>> =
            jsonlHandler<List<ThreadStreamQueryResponse>>(clientOptions.jsonMapper)

        override fun streamQueryStreaming(
            params: ThreadStreamQueryParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<StreamResponse<List<ThreadStreamQueryResponse>>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("threads", "stream_query")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .let { streamQueryStreamingHandler.handle(it) }
                    .let { streamResponse ->
                        if (requestOptions.responseValidation!!) {
                            streamResponse.map { it.forEach { it.validate() } }
                        } else {
                            streamResponse
                        }
                    }
            }
        }
    }
}
