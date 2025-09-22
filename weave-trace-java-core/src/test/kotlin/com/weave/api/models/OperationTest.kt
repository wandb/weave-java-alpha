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

internal class OperationTest {

    @Test
    fun ofLiteral() {
        val literal = LiteralOperation.builder().literal("string").build()

        val operation = Operation.ofLiteral(literal)

        assertThat(operation.literal()).contains(literal)
        assertThat(operation.getFieldOperator()).isEmpty
        assertThat(operation.convert()).isEmpty
        assertThat(operation.and()).isEmpty
        assertThat(operation.or()).isEmpty
        assertThat(operation.not()).isEmpty
        assertThat(operation.eq()).isEmpty
        assertThat(operation.gt()).isEmpty
        assertThat(operation.gte()).isEmpty
        assertThat(operation.inOperation()).isEmpty
        assertThat(operation.contains()).isEmpty
    }

    @Test
    fun ofLiteralRoundtrip() {
        val jsonMapper = jsonMapper()
        val operation = Operation.ofLiteral(LiteralOperation.builder().literal("string").build())

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
    }

    @Test
    fun ofGetFieldOperator() {
        val getFieldOperator = GetFieldOperator.builder().getField("\$getField").build()

        val operation = Operation.ofGetFieldOperator(getFieldOperator)

        assertThat(operation.literal()).isEmpty
        assertThat(operation.getFieldOperator()).contains(getFieldOperator)
        assertThat(operation.convert()).isEmpty
        assertThat(operation.and()).isEmpty
        assertThat(operation.or()).isEmpty
        assertThat(operation.not()).isEmpty
        assertThat(operation.eq()).isEmpty
        assertThat(operation.gt()).isEmpty
        assertThat(operation.gte()).isEmpty
        assertThat(operation.inOperation()).isEmpty
        assertThat(operation.contains()).isEmpty
    }

    @Test
    fun ofGetFieldOperatorRoundtrip() {
        val jsonMapper = jsonMapper()
        val operation =
            Operation.ofGetFieldOperator(GetFieldOperator.builder().getField("\$getField").build())

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
    }

    @Test
    fun ofConvert() {
        val convert =
            ConvertOperation.builder()
                .convert(
                    ConvertSpec.builder()
                        .input(LiteralOperation.builder().literal("string").build())
                        .to(ConvertSpec.To.DOUBLE)
                        .build()
                )
                .build()

        val operation = Operation.ofConvert(convert)

        assertThat(operation.literal()).isEmpty
        assertThat(operation.getFieldOperator()).isEmpty
        assertThat(operation.convert()).contains(convert)
        assertThat(operation.and()).isEmpty
        assertThat(operation.or()).isEmpty
        assertThat(operation.not()).isEmpty
        assertThat(operation.eq()).isEmpty
        assertThat(operation.gt()).isEmpty
        assertThat(operation.gte()).isEmpty
        assertThat(operation.inOperation()).isEmpty
        assertThat(operation.contains()).isEmpty
    }

    @Test
    fun ofConvertRoundtrip() {
        val jsonMapper = jsonMapper()
        val operation =
            Operation.ofConvert(
                ConvertOperation.builder()
                    .convert(
                        ConvertSpec.builder()
                            .input(LiteralOperation.builder().literal("string").build())
                            .to(ConvertSpec.To.DOUBLE)
                            .build()
                    )
                    .build()
            )

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
    }

    @Test
    fun ofAnd() {
        val and =
            AndOperation.builder()
                .addAnd(LiteralOperation.builder().literal("string").build())
                .build()

        val operation = Operation.ofAnd(and)

        assertThat(operation.literal()).isEmpty
        assertThat(operation.getFieldOperator()).isEmpty
        assertThat(operation.convert()).isEmpty
        assertThat(operation.and()).contains(and)
        assertThat(operation.or()).isEmpty
        assertThat(operation.not()).isEmpty
        assertThat(operation.eq()).isEmpty
        assertThat(operation.gt()).isEmpty
        assertThat(operation.gte()).isEmpty
        assertThat(operation.inOperation()).isEmpty
        assertThat(operation.contains()).isEmpty
    }

    @Test
    fun ofAndRoundtrip() {
        val jsonMapper = jsonMapper()
        val operation =
            Operation.ofAnd(
                AndOperation.builder()
                    .addAnd(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
    }

    @Test
    fun ofOr() {
        val or =
            OrOperation.builder()
                .addOr(LiteralOperation.builder().literal("string").build())
                .build()

        val operation = Operation.ofOr(or)

        assertThat(operation.literal()).isEmpty
        assertThat(operation.getFieldOperator()).isEmpty
        assertThat(operation.convert()).isEmpty
        assertThat(operation.and()).isEmpty
        assertThat(operation.or()).contains(or)
        assertThat(operation.not()).isEmpty
        assertThat(operation.eq()).isEmpty
        assertThat(operation.gt()).isEmpty
        assertThat(operation.gte()).isEmpty
        assertThat(operation.inOperation()).isEmpty
        assertThat(operation.contains()).isEmpty
    }

    @Test
    fun ofOrRoundtrip() {
        val jsonMapper = jsonMapper()
        val operation =
            Operation.ofOr(
                OrOperation.builder()
                    .addOr(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
    }

    @Test
    fun ofNot() {
        val not =
            NotOperation.builder()
                .addNot(LiteralOperation.builder().literal("string").build())
                .build()

        val operation = Operation.ofNot(not)

        assertThat(operation.literal()).isEmpty
        assertThat(operation.getFieldOperator()).isEmpty
        assertThat(operation.convert()).isEmpty
        assertThat(operation.and()).isEmpty
        assertThat(operation.or()).isEmpty
        assertThat(operation.not()).contains(not)
        assertThat(operation.eq()).isEmpty
        assertThat(operation.gt()).isEmpty
        assertThat(operation.gte()).isEmpty
        assertThat(operation.inOperation()).isEmpty
        assertThat(operation.contains()).isEmpty
    }

    @Test
    fun ofNotRoundtrip() {
        val jsonMapper = jsonMapper()
        val operation =
            Operation.ofNot(
                NotOperation.builder()
                    .addNot(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
    }

    @Test
    fun ofEq() {
        val eq =
            EqOperation.builder()
                .addEq(LiteralOperation.builder().literal("string").build())
                .addEq(LiteralOperation.builder().literal("string").build())
                .build()

        val operation = Operation.ofEq(eq)

        assertThat(operation.literal()).isEmpty
        assertThat(operation.getFieldOperator()).isEmpty
        assertThat(operation.convert()).isEmpty
        assertThat(operation.and()).isEmpty
        assertThat(operation.or()).isEmpty
        assertThat(operation.not()).isEmpty
        assertThat(operation.eq()).contains(eq)
        assertThat(operation.gt()).isEmpty
        assertThat(operation.gte()).isEmpty
        assertThat(operation.inOperation()).isEmpty
        assertThat(operation.contains()).isEmpty
    }

    @Test
    fun ofEqRoundtrip() {
        val jsonMapper = jsonMapper()
        val operation =
            Operation.ofEq(
                EqOperation.builder()
                    .addEq(LiteralOperation.builder().literal("string").build())
                    .addEq(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
    }

    @Test
    fun ofGt() {
        val gt =
            GtOperation.builder()
                .addGt(LiteralOperation.builder().literal("string").build())
                .addGt(LiteralOperation.builder().literal("string").build())
                .build()

        val operation = Operation.ofGt(gt)

        assertThat(operation.literal()).isEmpty
        assertThat(operation.getFieldOperator()).isEmpty
        assertThat(operation.convert()).isEmpty
        assertThat(operation.and()).isEmpty
        assertThat(operation.or()).isEmpty
        assertThat(operation.not()).isEmpty
        assertThat(operation.eq()).isEmpty
        assertThat(operation.gt()).contains(gt)
        assertThat(operation.gte()).isEmpty
        assertThat(operation.inOperation()).isEmpty
        assertThat(operation.contains()).isEmpty
    }

    @Test
    fun ofGtRoundtrip() {
        val jsonMapper = jsonMapper()
        val operation =
            Operation.ofGt(
                GtOperation.builder()
                    .addGt(LiteralOperation.builder().literal("string").build())
                    .addGt(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
    }

    @Test
    fun ofGte() {
        val gte =
            GteOperation.builder()
                .addGte(LiteralOperation.builder().literal("string").build())
                .addGte(LiteralOperation.builder().literal("string").build())
                .build()

        val operation = Operation.ofGte(gte)

        assertThat(operation.literal()).isEmpty
        assertThat(operation.getFieldOperator()).isEmpty
        assertThat(operation.convert()).isEmpty
        assertThat(operation.and()).isEmpty
        assertThat(operation.or()).isEmpty
        assertThat(operation.not()).isEmpty
        assertThat(operation.eq()).isEmpty
        assertThat(operation.gt()).isEmpty
        assertThat(operation.gte()).contains(gte)
        assertThat(operation.inOperation()).isEmpty
        assertThat(operation.contains()).isEmpty
    }

    @Test
    fun ofGteRoundtrip() {
        val jsonMapper = jsonMapper()
        val operation =
            Operation.ofGte(
                GteOperation.builder()
                    .addGte(LiteralOperation.builder().literal("string").build())
                    .addGte(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
    }

    @Test
    fun ofInOperation() {
        val inOperation =
            InOperation.builder()
                .addIn(LiteralOperation.builder().literal("string").build())
                .addIn(LiteralOperation.builder().literal("string").build())
                .build()

        val operation = Operation.ofInOperation(inOperation)

        assertThat(operation.literal()).isEmpty
        assertThat(operation.getFieldOperator()).isEmpty
        assertThat(operation.convert()).isEmpty
        assertThat(operation.and()).isEmpty
        assertThat(operation.or()).isEmpty
        assertThat(operation.not()).isEmpty
        assertThat(operation.eq()).isEmpty
        assertThat(operation.gt()).isEmpty
        assertThat(operation.gte()).isEmpty
        assertThat(operation.inOperation()).contains(inOperation)
        assertThat(operation.contains()).isEmpty
    }

    @Test
    fun ofInOperationRoundtrip() {
        val jsonMapper = jsonMapper()
        val operation =
            Operation.ofInOperation(
                InOperation.builder()
                    .addIn(LiteralOperation.builder().literal("string").build())
                    .addIn(LiteralOperation.builder().literal("string").build())
                    .build()
            )

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
    }

    @Test
    fun ofContains() {
        val contains =
            ContainsOperation.builder()
                .contains(
                    ContainsSpec.builder()
                        .input(LiteralOperation.builder().literal("string").build())
                        .substr(LiteralOperation.builder().literal("string").build())
                        .caseInsensitive(true)
                        .build()
                )
                .build()

        val operation = Operation.ofContains(contains)

        assertThat(operation.literal()).isEmpty
        assertThat(operation.getFieldOperator()).isEmpty
        assertThat(operation.convert()).isEmpty
        assertThat(operation.and()).isEmpty
        assertThat(operation.or()).isEmpty
        assertThat(operation.not()).isEmpty
        assertThat(operation.eq()).isEmpty
        assertThat(operation.gt()).isEmpty
        assertThat(operation.gte()).isEmpty
        assertThat(operation.inOperation()).isEmpty
        assertThat(operation.contains()).contains(contains)
    }

    @Test
    fun ofContainsRoundtrip() {
        val jsonMapper = jsonMapper()
        val operation =
            Operation.ofContains(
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

        val roundtrippedOperation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(operation),
                jacksonTypeRef<Operation>(),
            )

        assertThat(roundtrippedOperation).isEqualTo(operation)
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
        val operation = jsonMapper().convertValue(testCase.value, jacksonTypeRef<Operation>())

        val e = assertThrows<WeaveTraceInvalidDataException> { operation.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
