// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.weave.api.core.JsonValue
import com.weave.api.core.jsonMapper
import com.weave.api.errors.WeaveTraceInvalidDataException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ExprTest {

    @Test
    fun ofAndOperation() {
        val andOperation =
            AndOperation.builder()
                .addAnd(LiteralOperation.builder().literal("string").build())
                .build()

        val expr = Expr.ofAndOperation(andOperation)

        assertThat(expr.andOperation()).contains(andOperation)
        assertThat(expr.orOperation()).isEmpty
        assertThat(expr.notOperation()).isEmpty
        assertThat(expr.eqOperation()).isEmpty
        assertThat(expr.gtOperation()).isEmpty
        assertThat(expr.gteOperation()).isEmpty
        assertThat(expr.inOperation()).isEmpty
        assertThat(expr.containsOperation()).isEmpty
    }

    @Test
    fun ofAndOperationRoundtrip() {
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

    @Test
    fun ofOrOperation() {
        val orOperation =
            OrOperation.builder()
                .addOr(LiteralOperation.builder().literal("string").build())
                .build()

        val expr = Expr.ofOrOperation(orOperation)

        assertThat(expr.andOperation()).isEmpty
        assertThat(expr.orOperation()).contains(orOperation)
        assertThat(expr.notOperation()).isEmpty
        assertThat(expr.eqOperation()).isEmpty
        assertThat(expr.gtOperation()).isEmpty
        assertThat(expr.gteOperation()).isEmpty
        assertThat(expr.inOperation()).isEmpty
        assertThat(expr.containsOperation()).isEmpty
    }

    @Test
    fun ofOrOperationRoundtrip() {
        val jsonMapper = jsonMapper()
        val expr =
            Expr.ofOrOperation(
                OrOperation.builder()
                    .addOr(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedExpr =
            jsonMapper.readValue(jsonMapper.writeValueAsString(expr), jacksonTypeRef<Expr>())

        assertThat(roundtrippedExpr).isEqualTo(expr)
    }

    @Test
    fun ofNotOperation() {
        val notOperation =
            NotOperation.builder()
                .addNot(LiteralOperation.builder().literal("string").build())
                .build()

        val expr = Expr.ofNotOperation(notOperation)

        assertThat(expr.andOperation()).isEmpty
        assertThat(expr.orOperation()).isEmpty
        assertThat(expr.notOperation()).contains(notOperation)
        assertThat(expr.eqOperation()).isEmpty
        assertThat(expr.gtOperation()).isEmpty
        assertThat(expr.gteOperation()).isEmpty
        assertThat(expr.inOperation()).isEmpty
        assertThat(expr.containsOperation()).isEmpty
    }

    @Test
    fun ofNotOperationRoundtrip() {
        val jsonMapper = jsonMapper()
        val expr =
            Expr.ofNotOperation(
                NotOperation.builder()
                    .addNot(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedExpr =
            jsonMapper.readValue(jsonMapper.writeValueAsString(expr), jacksonTypeRef<Expr>())

        assertThat(roundtrippedExpr).isEqualTo(expr)
    }

    @Test
    fun ofEqOperation() {
        val eqOperation =
            EqOperation.builder()
                .addEq(LiteralOperation.builder().literal("string").build())
                .addEq(LiteralOperation.builder().literal("string").build())
                .build()

        val expr = Expr.ofEqOperation(eqOperation)

        assertThat(expr.andOperation()).isEmpty
        assertThat(expr.orOperation()).isEmpty
        assertThat(expr.notOperation()).isEmpty
        assertThat(expr.eqOperation()).contains(eqOperation)
        assertThat(expr.gtOperation()).isEmpty
        assertThat(expr.gteOperation()).isEmpty
        assertThat(expr.inOperation()).isEmpty
        assertThat(expr.containsOperation()).isEmpty
    }

    @Test
    fun ofEqOperationRoundtrip() {
        val jsonMapper = jsonMapper()
        val expr =
            Expr.ofEqOperation(
                EqOperation.builder()
                    .addEq(LiteralOperation.builder().literal("string").build())
                    .addEq(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedExpr =
            jsonMapper.readValue(jsonMapper.writeValueAsString(expr), jacksonTypeRef<Expr>())

        assertThat(roundtrippedExpr).isEqualTo(expr)
    }

    @Test
    fun ofGtOperation() {
        val gtOperation =
            GtOperation.builder()
                .addGt(LiteralOperation.builder().literal("string").build())
                .addGt(LiteralOperation.builder().literal("string").build())
                .build()

        val expr = Expr.ofGtOperation(gtOperation)

        assertThat(expr.andOperation()).isEmpty
        assertThat(expr.orOperation()).isEmpty
        assertThat(expr.notOperation()).isEmpty
        assertThat(expr.eqOperation()).isEmpty
        assertThat(expr.gtOperation()).contains(gtOperation)
        assertThat(expr.gteOperation()).isEmpty
        assertThat(expr.inOperation()).isEmpty
        assertThat(expr.containsOperation()).isEmpty
    }

    @Test
    fun ofGtOperationRoundtrip() {
        val jsonMapper = jsonMapper()
        val expr =
            Expr.ofGtOperation(
                GtOperation.builder()
                    .addGt(LiteralOperation.builder().literal("string").build())
                    .addGt(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedExpr =
            jsonMapper.readValue(jsonMapper.writeValueAsString(expr), jacksonTypeRef<Expr>())

        assertThat(roundtrippedExpr).isEqualTo(expr)
    }

    @Test
    fun ofGteOperation() {
        val gteOperation =
            GteOperation.builder()
                .addGte(LiteralOperation.builder().literal("string").build())
                .addGte(LiteralOperation.builder().literal("string").build())
                .build()

        val expr = Expr.ofGteOperation(gteOperation)

        assertThat(expr.andOperation()).isEmpty
        assertThat(expr.orOperation()).isEmpty
        assertThat(expr.notOperation()).isEmpty
        assertThat(expr.eqOperation()).isEmpty
        assertThat(expr.gtOperation()).isEmpty
        assertThat(expr.gteOperation()).contains(gteOperation)
        assertThat(expr.inOperation()).isEmpty
        assertThat(expr.containsOperation()).isEmpty
    }

    @Test
    fun ofGteOperationRoundtrip() {
        val jsonMapper = jsonMapper()
        val expr =
            Expr.ofGteOperation(
                GteOperation.builder()
                    .addGte(LiteralOperation.builder().literal("string").build())
                    .addGte(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedExpr =
            jsonMapper.readValue(jsonMapper.writeValueAsString(expr), jacksonTypeRef<Expr>())

        assertThat(roundtrippedExpr).isEqualTo(expr)
    }

    @Test
    fun ofInOperation() {
        val inOperation =
            InOperation.builder()
                .addIn(LiteralOperation.builder().literal("string").build())
                .addIn(LiteralOperation.builder().literal("string").build())
                .build()

        val expr = Expr.ofInOperation(inOperation)

        assertThat(expr.andOperation()).isEmpty
        assertThat(expr.orOperation()).isEmpty
        assertThat(expr.notOperation()).isEmpty
        assertThat(expr.eqOperation()).isEmpty
        assertThat(expr.gtOperation()).isEmpty
        assertThat(expr.gteOperation()).isEmpty
        assertThat(expr.inOperation()).contains(inOperation)
        assertThat(expr.containsOperation()).isEmpty
    }

    @Test
    fun ofInOperationRoundtrip() {
        val jsonMapper = jsonMapper()
        val expr =
            Expr.ofInOperation(
                InOperation.builder()
                    .addIn(LiteralOperation.builder().literal("string").build())
                    .addIn(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedExpr =
            jsonMapper.readValue(jsonMapper.writeValueAsString(expr), jacksonTypeRef<Expr>())

        assertThat(roundtrippedExpr).isEqualTo(expr)
    }

    @Test
    fun ofContainsOperation() {
        val containsOperation =
            ContainsOperation.builder()
                .contains(
                    ContainsSpec.builder()
                        .input(LiteralOperation.builder().literal("string").build())
                        .substr(LiteralOperation.builder().literal("string").build())
                        .caseInsensitive(true)
                        .build()
                )
                .build()

        val expr = Expr.ofContainsOperation(containsOperation)

        assertThat(expr.andOperation()).isEmpty
        assertThat(expr.orOperation()).isEmpty
        assertThat(expr.notOperation()).isEmpty
        assertThat(expr.eqOperation()).isEmpty
        assertThat(expr.gtOperation()).isEmpty
        assertThat(expr.gteOperation()).isEmpty
        assertThat(expr.inOperation()).isEmpty
        assertThat(expr.containsOperation()).contains(containsOperation)
    }

    @Test
    fun ofContainsOperationRoundtrip() {
        val jsonMapper = jsonMapper()
        val expr =
            Expr.ofContainsOperation(
                ContainsOperation.builder()
                    .contains(
                        ContainsSpec.builder()
                            .input(LiteralOperation.builder().literal("string").build())
                            .substr(LiteralOperation.builder().literal("string").build())
                            .caseInsensitive(true)
                            .build()
                    )
                    .build()
            )

        val roundtrippedExpr =
            jsonMapper.readValue(jsonMapper.writeValueAsString(expr), jacksonTypeRef<Expr>())

        assertThat(roundtrippedExpr).isEqualTo(expr)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val expr = jsonMapper().convertValue(testCase.value, jacksonTypeRef<Expr>())

        val e = assertThrows<WeaveTraceInvalidDataException> { expr.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
