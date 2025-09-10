// File generated from our OpenAPI spec by Stainless.

package com.weave.api.client

import com.weave.api.core.ClientOptions
import com.weave.api.core.getPackageVersion
import com.weave.api.services.async.CallServiceAsync
import com.weave.api.services.async.CallServiceAsyncImpl
import com.weave.api.services.async.CompletionServiceAsync
import com.weave.api.services.async.CompletionServiceAsyncImpl
import com.weave.api.services.async.CostServiceAsync
import com.weave.api.services.async.CostServiceAsyncImpl
import com.weave.api.services.async.FeedbackServiceAsync
import com.weave.api.services.async.FeedbackServiceAsyncImpl
import com.weave.api.services.async.FileServiceAsync
import com.weave.api.services.async.FileServiceAsyncImpl
import com.weave.api.services.async.ObjectServiceAsync
import com.weave.api.services.async.ObjectServiceAsyncImpl
import com.weave.api.services.async.OtelServiceAsync
import com.weave.api.services.async.OtelServiceAsyncImpl
import com.weave.api.services.async.RefServiceAsync
import com.weave.api.services.async.RefServiceAsyncImpl
import com.weave.api.services.async.ServiceServiceAsync
import com.weave.api.services.async.ServiceServiceAsyncImpl
import com.weave.api.services.async.TableServiceAsync
import com.weave.api.services.async.TableServiceAsyncImpl
import com.weave.api.services.async.ThreadServiceAsync
import com.weave.api.services.async.ThreadServiceAsyncImpl
import java.util.function.Consumer

class WeaveTraceClientAsyncImpl(private val clientOptions: ClientOptions) : WeaveTraceClientAsync {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Java ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val sync: WeaveTraceClient by lazy { WeaveTraceClientImpl(clientOptions) }

    private val withRawResponse: WeaveTraceClientAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val services: ServiceServiceAsync by lazy {
        ServiceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val calls: CallServiceAsync by lazy { CallServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val objects: ObjectServiceAsync by lazy {
        ObjectServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val tables: TableServiceAsync by lazy {
        TableServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val refs: RefServiceAsync by lazy { RefServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val files: FileServiceAsync by lazy { FileServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val costs: CostServiceAsync by lazy { CostServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val feedback: FeedbackServiceAsync by lazy {
        FeedbackServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val otel: OtelServiceAsync by lazy { OtelServiceAsyncImpl(clientOptionsWithUserAgent) }

    private val completions: CompletionServiceAsync by lazy {
        CompletionServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val threads: ThreadServiceAsync by lazy {
        ThreadServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    override fun sync(): WeaveTraceClient = sync

    override fun withRawResponse(): WeaveTraceClientAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): WeaveTraceClientAsync =
        WeaveTraceClientAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun services(): ServiceServiceAsync = services

    override fun calls(): CallServiceAsync = calls

    override fun objects(): ObjectServiceAsync = objects

    override fun tables(): TableServiceAsync = tables

    override fun refs(): RefServiceAsync = refs

    override fun files(): FileServiceAsync = files

    override fun costs(): CostServiceAsync = costs

    override fun feedback(): FeedbackServiceAsync = feedback

    override fun otel(): OtelServiceAsync = otel

    override fun completions(): CompletionServiceAsync = completions

    override fun threads(): ThreadServiceAsync = threads

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        WeaveTraceClientAsync.WithRawResponse {

        private val services: ServiceServiceAsync.WithRawResponse by lazy {
            ServiceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val calls: CallServiceAsync.WithRawResponse by lazy {
            CallServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val objects: ObjectServiceAsync.WithRawResponse by lazy {
            ObjectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val tables: TableServiceAsync.WithRawResponse by lazy {
            TableServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val refs: RefServiceAsync.WithRawResponse by lazy {
            RefServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val files: FileServiceAsync.WithRawResponse by lazy {
            FileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val costs: CostServiceAsync.WithRawResponse by lazy {
            CostServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val feedback: FeedbackServiceAsync.WithRawResponse by lazy {
            FeedbackServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val otel: OtelServiceAsync.WithRawResponse by lazy {
            OtelServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val completions: CompletionServiceAsync.WithRawResponse by lazy {
            CompletionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val threads: ThreadServiceAsync.WithRawResponse by lazy {
            ThreadServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): WeaveTraceClientAsync.WithRawResponse =
            WeaveTraceClientAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun services(): ServiceServiceAsync.WithRawResponse = services

        override fun calls(): CallServiceAsync.WithRawResponse = calls

        override fun objects(): ObjectServiceAsync.WithRawResponse = objects

        override fun tables(): TableServiceAsync.WithRawResponse = tables

        override fun refs(): RefServiceAsync.WithRawResponse = refs

        override fun files(): FileServiceAsync.WithRawResponse = files

        override fun costs(): CostServiceAsync.WithRawResponse = costs

        override fun feedback(): FeedbackServiceAsync.WithRawResponse = feedback

        override fun otel(): OtelServiceAsync.WithRawResponse = otel

        override fun completions(): CompletionServiceAsync.WithRawResponse = completions

        override fun threads(): ThreadServiceAsync.WithRawResponse = threads
    }
}
