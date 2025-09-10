package com.weave.api.errors

class WeaveTraceIoException
@JvmOverloads
constructor(message: String? = null, cause: Throwable? = null) :
    WeaveTraceException(message, cause)
