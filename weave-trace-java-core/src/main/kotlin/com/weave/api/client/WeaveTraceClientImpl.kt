// File generated from our OpenAPI spec by Stainless.

package com.weave.api.client

import com.weave.api.core.ClientOptions
import com.weave.api.core.getPackageVersion
import com.weave.api.services.blocking.CallService
import com.weave.api.services.blocking.CallServiceImpl
import com.weave.api.services.blocking.CompletionService
import com.weave.api.services.blocking.CompletionServiceImpl
import com.weave.api.services.blocking.CostService
import com.weave.api.services.blocking.CostServiceImpl
import com.weave.api.services.blocking.FeedbackService
import com.weave.api.services.blocking.FeedbackServiceImpl
import com.weave.api.services.blocking.FileService
import com.weave.api.services.blocking.FileServiceImpl
import com.weave.api.services.blocking.ObjectService
import com.weave.api.services.blocking.ObjectServiceImpl
import com.weave.api.services.blocking.OtelService
import com.weave.api.services.blocking.OtelServiceImpl
import com.weave.api.services.blocking.RefService
import com.weave.api.services.blocking.RefServiceImpl
import com.weave.api.services.blocking.ServiceService
import com.weave.api.services.blocking.ServiceServiceImpl
import com.weave.api.services.blocking.TableService
import com.weave.api.services.blocking.TableServiceImpl
import com.weave.api.services.blocking.ThreadService
import com.weave.api.services.blocking.ThreadServiceImpl
import java.util.function.Consumer

class WeaveTraceClientImpl(private val clientOptions: ClientOptions) : WeaveTraceClient {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Java ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val async: WeaveTraceClientAsync by lazy { WeaveTraceClientAsyncImpl(clientOptions) }

    private val withRawResponse: WeaveTraceClient.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val services: ServiceService by lazy { ServiceServiceImpl(clientOptionsWithUserAgent) }

    private val calls: CallService by lazy { CallServiceImpl(clientOptionsWithUserAgent) }

    private val objects: ObjectService by lazy { ObjectServiceImpl(clientOptionsWithUserAgent) }

    private val tables: TableService by lazy { TableServiceImpl(clientOptionsWithUserAgent) }

    private val refs: RefService by lazy { RefServiceImpl(clientOptionsWithUserAgent) }

    private val files: FileService by lazy { FileServiceImpl(clientOptionsWithUserAgent) }

    private val costs: CostService by lazy { CostServiceImpl(clientOptionsWithUserAgent) }

    private val feedback: FeedbackService by lazy {
        FeedbackServiceImpl(clientOptionsWithUserAgent)
    }

    private val otel: OtelService by lazy { OtelServiceImpl(clientOptionsWithUserAgent) }

    private val completions: CompletionService by lazy {
        CompletionServiceImpl(clientOptionsWithUserAgent)
    }

    private val threads: ThreadService by lazy { ThreadServiceImpl(clientOptionsWithUserAgent) }

    override fun async(): WeaveTraceClientAsync = async

    override fun withRawResponse(): WeaveTraceClient.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): WeaveTraceClient =
        WeaveTraceClientImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun services(): ServiceService = services

    override fun calls(): CallService = calls

    override fun objects(): ObjectService = objects

    override fun tables(): TableService = tables

    override fun refs(): RefService = refs

    override fun files(): FileService = files

    override fun costs(): CostService = costs

    override fun feedback(): FeedbackService = feedback

    override fun otel(): OtelService = otel

    override fun completions(): CompletionService = completions

    override fun threads(): ThreadService = threads

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        WeaveTraceClient.WithRawResponse {

        private val services: ServiceService.WithRawResponse by lazy {
            ServiceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val calls: CallService.WithRawResponse by lazy {
            CallServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val objects: ObjectService.WithRawResponse by lazy {
            ObjectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val tables: TableService.WithRawResponse by lazy {
            TableServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val refs: RefService.WithRawResponse by lazy {
            RefServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val files: FileService.WithRawResponse by lazy {
            FileServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val costs: CostService.WithRawResponse by lazy {
            CostServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val feedback: FeedbackService.WithRawResponse by lazy {
            FeedbackServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val otel: OtelService.WithRawResponse by lazy {
            OtelServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val completions: CompletionService.WithRawResponse by lazy {
            CompletionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val threads: ThreadService.WithRawResponse by lazy {
            ThreadServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): WeaveTraceClient.WithRawResponse =
            WeaveTraceClientImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun services(): ServiceService.WithRawResponse = services

        override fun calls(): CallService.WithRawResponse = calls

        override fun objects(): ObjectService.WithRawResponse = objects

        override fun tables(): TableService.WithRawResponse = tables

        override fun refs(): RefService.WithRawResponse = refs

        override fun files(): FileService.WithRawResponse = files

        override fun costs(): CostService.WithRawResponse = costs

        override fun feedback(): FeedbackService.WithRawResponse = feedback

        override fun otel(): OtelService.WithRawResponse = otel

        override fun completions(): CompletionService.WithRawResponse = completions

        override fun threads(): ThreadService.WithRawResponse = threads
    }
}
