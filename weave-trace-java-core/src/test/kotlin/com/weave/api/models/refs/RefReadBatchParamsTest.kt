// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.refs

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RefReadBatchParamsTest {

    @Test
    fun create() {
        RefReadBatchParams.builder().addRef("string").build()
    }

    @Test
    fun body() {
        val params = RefReadBatchParams.builder().addRef("string").build()

        val body = params._body()

        assertThat(body.refs()).containsExactly("string")
    }
}
