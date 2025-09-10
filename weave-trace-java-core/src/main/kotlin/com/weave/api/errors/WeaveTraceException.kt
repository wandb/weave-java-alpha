package com.weave.api.errors

open class WeaveTraceException
@JvmOverloads
constructor(message: String? = null, cause: Throwable? = null) : RuntimeException(message, cause)
