package com.weave.api.errors

class WeaveTraceInvalidDataException
@JvmOverloads
constructor(message: String? = null, cause: Throwable? = null) :
    WeaveTraceException(message, cause)
