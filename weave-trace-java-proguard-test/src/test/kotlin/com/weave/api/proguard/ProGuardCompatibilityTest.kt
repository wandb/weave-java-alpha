// File generated from our OpenAPI spec by Stainless.

package com.weave.api.proguard

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.client.okhttp.WeaveTraceOkHttpClient
import com.weave.api.core.jsonMapper
import com.weave.api.models.AndOperation
import com.weave.api.models.Expr
import com.weave.api.models.LiteralOperation
import com.weave.api.models.objects.ObjectCreateResponse
import kotlin.reflect.full.memberFunctions
import kotlin.reflect.jvm.javaMethod
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProGuardCompatibilityTest {

    companion object {

        @JvmStatic
        fun main(args: Array<String>) {
            // To debug that we're using the right JAR.
            val jarPath = this::class.java.getProtectionDomain().codeSource.location
            println("JAR being used: $jarPath")

            // We have to manually run the test methods instead of using the JUnit runner because it
            // seems impossible to get working with R8.
            val test = ProGuardCompatibilityTest()
            test::class
                .memberFunctions
                .asSequence()
                .filter { function ->
                    function.javaMethod?.isAnnotationPresent(Test::class.java) == true
                }
                .forEach { it.call(test) }
        }
    }

    @Test
    fun proguardRules() {
        val rulesFile =
            javaClass.classLoader.getResourceAsStream("META-INF/proguard/weave-trace-java-core.pro")

        assertThat(rulesFile).isNotNull()
    }

    @Test
    fun client() {
        val client =
            WeaveTraceOkHttpClient.builder().username("My Username").password("My Password").build()

        assertThat(client).isNotNull()
        assertThat(client.services()).isNotNull()
        assertThat(client.calls()).isNotNull()
        assertThat(client.objects()).isNotNull()
        assertThat(client.tables()).isNotNull()
        assertThat(client.refs()).isNotNull()
        assertThat(client.files()).isNotNull()
        assertThat(client.costs()).isNotNull()
        assertThat(client.feedback()).isNotNull()
        assertThat(client.otel()).isNotNull()
        assertThat(client.completions()).isNotNull()
    }

    @Test
    fun objectCreateResponseRoundtrip() {
        val jsonMapper = jsonMapper()
        val objectCreateResponse = ObjectCreateResponse.builder().digest("digest").build()

        val roundtrippedObjectCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(objectCreateResponse),
                jacksonTypeRef<ObjectCreateResponse>(),
            )

        assertThat(roundtrippedObjectCreateResponse).isEqualTo(objectCreateResponse)
    }

    @Test
    fun exprRoundtrip() {
        val jsonMapper = jsonMapper()
        val expr =
            Expr.ofAndOperation(
                AndOperation.builder()
                    .addAnd(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedExpr =
            jsonMapper.readValue(jsonMapper.writeValueAsString(expr), jacksonTypeRef<Expr>())

        assertThat(roundtrippedExpr).isEqualTo(expr)
    }
}
