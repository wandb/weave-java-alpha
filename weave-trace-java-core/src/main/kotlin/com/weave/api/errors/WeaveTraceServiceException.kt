// File generated from our OpenAPI spec by Stainless.

package com.weave.api.errors

import com.weave.api.core.JsonValue
import com.weave.api.core.http.Headers

abstract class WeaveTraceServiceException
protected constructor(message: String, cause: Throwable? = null) :
    WeaveTraceException(message, cause) {

    abstract fun statusCode(): Int

    abstract fun headers(): Headers

    abstract fun body(): JsonValue
}
