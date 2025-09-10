// File generated from our OpenAPI spec by Stainless.

package com.weave.api.models.objects

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.weave.api.core.ExcludeMissing
import com.weave.api.core.JsonField
import com.weave.api.core.JsonMissing
import com.weave.api.core.JsonValue
import com.weave.api.core.checkKnown
import com.weave.api.core.checkRequired
import com.weave.api.core.toImmutable
import com.weave.api.errors.WeaveTraceInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class ObjectQueryResponse
private constructor(
    private val objs: JsonField<List<Obj>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("objs") @ExcludeMissing objs: JsonField<List<Obj>> = JsonMissing.of()
    ) : this(objs, mutableMapOf())

    /**
     * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun objs(): List<Obj> = objs.getRequired("objs")

    /**
     * Returns the raw JSON value of [objs].
     *
     * Unlike [objs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("objs") @ExcludeMissing fun _objs(): JsonField<List<Obj>> = objs

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ObjectQueryResponse].
         *
         * The following fields are required:
         * ```java
         * .objs()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ObjectQueryResponse]. */
    class Builder internal constructor() {

        private var objs: JsonField<MutableList<Obj>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(objectQueryResponse: ObjectQueryResponse) = apply {
            objs = objectQueryResponse.objs.map { it.toMutableList() }
            additionalProperties = objectQueryResponse.additionalProperties.toMutableMap()
        }

        fun objs(objs: List<Obj>) = objs(JsonField.of(objs))

        /**
         * Sets [Builder.objs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.objs] with a well-typed `List<Obj>` value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun objs(objs: JsonField<List<Obj>>) = apply { this.objs = objs.map { it.toMutableList() } }

        /**
         * Adds a single [Obj] to [objs].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addObj(obj: Obj) = apply {
            objs = (objs ?: JsonField.of(mutableListOf())).also { checkKnown("objs", it).add(obj) }
        }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [ObjectQueryResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .objs()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ObjectQueryResponse =
            ObjectQueryResponse(
                checkRequired("objs", objs).map { it.toImmutable() },
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    fun validate(): ObjectQueryResponse = apply {
        if (validated) {
            return@apply
        }

        objs().forEach { it.validate() }
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: WeaveTraceInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (objs.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    class Obj
    private constructor(
        private val baseObjectClass: JsonField<String>,
        private val createdAt: JsonField<OffsetDateTime>,
        private val digest: JsonField<String>,
        private val isLatest: JsonField<Long>,
        private val kind: JsonField<String>,
        private val objectId: JsonField<String>,
        private val projectId: JsonField<String>,
        private val val_: JsonValue,
        private val versionIndex: JsonField<Long>,
        private val deletedAt: JsonField<OffsetDateTime>,
        private val leafObjectClass: JsonField<String>,
        private val sizeBytes: JsonField<Long>,
        private val wbUserId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("base_object_class")
            @ExcludeMissing
            baseObjectClass: JsonField<String> = JsonMissing.of(),
            @JsonProperty("created_at")
            @ExcludeMissing
            createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("digest") @ExcludeMissing digest: JsonField<String> = JsonMissing.of(),
            @JsonProperty("is_latest") @ExcludeMissing isLatest: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("kind") @ExcludeMissing kind: JsonField<String> = JsonMissing.of(),
            @JsonProperty("object_id")
            @ExcludeMissing
            objectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("project_id")
            @ExcludeMissing
            projectId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("val") @ExcludeMissing val_: JsonValue = JsonMissing.of(),
            @JsonProperty("version_index")
            @ExcludeMissing
            versionIndex: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("deleted_at")
            @ExcludeMissing
            deletedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("leaf_object_class")
            @ExcludeMissing
            leafObjectClass: JsonField<String> = JsonMissing.of(),
            @JsonProperty("size_bytes")
            @ExcludeMissing
            sizeBytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("wb_user_id")
            @ExcludeMissing
            wbUserId: JsonField<String> = JsonMissing.of(),
        ) : this(
            baseObjectClass,
            createdAt,
            digest,
            isLatest,
            kind,
            objectId,
            projectId,
            val_,
            versionIndex,
            deletedAt,
            leafObjectClass,
            sizeBytes,
            wbUserId,
            mutableMapOf(),
        )

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun baseObjectClass(): Optional<String> = baseObjectClass.getOptional("base_object_class")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun digest(): String = digest.getRequired("digest")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun isLatest(): Long = isLatest.getRequired("is_latest")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun kind(): String = kind.getRequired("kind")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun objectId(): String = objectId.getRequired("object_id")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun projectId(): String = projectId.getRequired("project_id")

        @JsonProperty("val") @ExcludeMissing fun _val_(): JsonValue = val_

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun versionIndex(): Long = versionIndex.getRequired("version_index")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun deletedAt(): Optional<OffsetDateTime> = deletedAt.getOptional("deleted_at")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun leafObjectClass(): Optional<String> = leafObjectClass.getOptional("leaf_object_class")

        /**
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun sizeBytes(): Optional<Long> = sizeBytes.getOptional("size_bytes")

        /**
         * Do not set directly. Server will automatically populate this field.
         *
         * @throws WeaveTraceInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun wbUserId(): Optional<String> = wbUserId.getOptional("wb_user_id")

        /**
         * Returns the raw JSON value of [baseObjectClass].
         *
         * Unlike [baseObjectClass], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("base_object_class")
        @ExcludeMissing
        fun _baseObjectClass(): JsonField<String> = baseObjectClass

        /**
         * Returns the raw JSON value of [createdAt].
         *
         * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("created_at")
        @ExcludeMissing
        fun _createdAt(): JsonField<OffsetDateTime> = createdAt

        /**
         * Returns the raw JSON value of [digest].
         *
         * Unlike [digest], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("digest") @ExcludeMissing fun _digest(): JsonField<String> = digest

        /**
         * Returns the raw JSON value of [isLatest].
         *
         * Unlike [isLatest], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_latest") @ExcludeMissing fun _isLatest(): JsonField<Long> = isLatest

        /**
         * Returns the raw JSON value of [kind].
         *
         * Unlike [kind], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("kind") @ExcludeMissing fun _kind(): JsonField<String> = kind

        /**
         * Returns the raw JSON value of [objectId].
         *
         * Unlike [objectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("object_id") @ExcludeMissing fun _objectId(): JsonField<String> = objectId

        /**
         * Returns the raw JSON value of [projectId].
         *
         * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

        /**
         * Returns the raw JSON value of [versionIndex].
         *
         * Unlike [versionIndex], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("version_index")
        @ExcludeMissing
        fun _versionIndex(): JsonField<Long> = versionIndex

        /**
         * Returns the raw JSON value of [deletedAt].
         *
         * Unlike [deletedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("deleted_at")
        @ExcludeMissing
        fun _deletedAt(): JsonField<OffsetDateTime> = deletedAt

        /**
         * Returns the raw JSON value of [leafObjectClass].
         *
         * Unlike [leafObjectClass], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("leaf_object_class")
        @ExcludeMissing
        fun _leafObjectClass(): JsonField<String> = leafObjectClass

        /**
         * Returns the raw JSON value of [sizeBytes].
         *
         * Unlike [sizeBytes], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("size_bytes") @ExcludeMissing fun _sizeBytes(): JsonField<Long> = sizeBytes

        /**
         * Returns the raw JSON value of [wbUserId].
         *
         * Unlike [wbUserId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("wb_user_id") @ExcludeMissing fun _wbUserId(): JsonField<String> = wbUserId

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Obj].
             *
             * The following fields are required:
             * ```java
             * .baseObjectClass()
             * .createdAt()
             * .digest()
             * .isLatest()
             * .kind()
             * .objectId()
             * .projectId()
             * .val_()
             * .versionIndex()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Obj]. */
        class Builder internal constructor() {

            private var baseObjectClass: JsonField<String>? = null
            private var createdAt: JsonField<OffsetDateTime>? = null
            private var digest: JsonField<String>? = null
            private var isLatest: JsonField<Long>? = null
            private var kind: JsonField<String>? = null
            private var objectId: JsonField<String>? = null
            private var projectId: JsonField<String>? = null
            private var val_: JsonValue? = null
            private var versionIndex: JsonField<Long>? = null
            private var deletedAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var leafObjectClass: JsonField<String> = JsonMissing.of()
            private var sizeBytes: JsonField<Long> = JsonMissing.of()
            private var wbUserId: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(obj: Obj) = apply {
                baseObjectClass = obj.baseObjectClass
                createdAt = obj.createdAt
                digest = obj.digest
                isLatest = obj.isLatest
                kind = obj.kind
                objectId = obj.objectId
                projectId = obj.projectId
                val_ = obj.val_
                versionIndex = obj.versionIndex
                deletedAt = obj.deletedAt
                leafObjectClass = obj.leafObjectClass
                sizeBytes = obj.sizeBytes
                wbUserId = obj.wbUserId
                additionalProperties = obj.additionalProperties.toMutableMap()
            }

            fun baseObjectClass(baseObjectClass: String?) =
                baseObjectClass(JsonField.ofNullable(baseObjectClass))

            /** Alias for calling [Builder.baseObjectClass] with `baseObjectClass.orElse(null)`. */
            fun baseObjectClass(baseObjectClass: Optional<String>) =
                baseObjectClass(baseObjectClass.getOrNull())

            /**
             * Sets [Builder.baseObjectClass] to an arbitrary JSON value.
             *
             * You should usually call [Builder.baseObjectClass] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun baseObjectClass(baseObjectClass: JsonField<String>) = apply {
                this.baseObjectClass = baseObjectClass
            }

            fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

            /**
             * Sets [Builder.createdAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                this.createdAt = createdAt
            }

            fun digest(digest: String) = digest(JsonField.of(digest))

            /**
             * Sets [Builder.digest] to an arbitrary JSON value.
             *
             * You should usually call [Builder.digest] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun digest(digest: JsonField<String>) = apply { this.digest = digest }

            fun isLatest(isLatest: Long) = isLatest(JsonField.of(isLatest))

            /**
             * Sets [Builder.isLatest] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isLatest] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isLatest(isLatest: JsonField<Long>) = apply { this.isLatest = isLatest }

            fun kind(kind: String) = kind(JsonField.of(kind))

            /**
             * Sets [Builder.kind] to an arbitrary JSON value.
             *
             * You should usually call [Builder.kind] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun kind(kind: JsonField<String>) = apply { this.kind = kind }

            fun objectId(objectId: String) = objectId(JsonField.of(objectId))

            /**
             * Sets [Builder.objectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.objectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun objectId(objectId: JsonField<String>) = apply { this.objectId = objectId }

            fun projectId(projectId: String) = projectId(JsonField.of(projectId))

            /**
             * Sets [Builder.projectId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.projectId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

            fun val_(val_: JsonValue) = apply { this.val_ = val_ }

            fun versionIndex(versionIndex: Long) = versionIndex(JsonField.of(versionIndex))

            /**
             * Sets [Builder.versionIndex] to an arbitrary JSON value.
             *
             * You should usually call [Builder.versionIndex] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun versionIndex(versionIndex: JsonField<Long>) = apply {
                this.versionIndex = versionIndex
            }

            fun deletedAt(deletedAt: OffsetDateTime?) = deletedAt(JsonField.ofNullable(deletedAt))

            /** Alias for calling [Builder.deletedAt] with `deletedAt.orElse(null)`. */
            fun deletedAt(deletedAt: Optional<OffsetDateTime>) = deletedAt(deletedAt.getOrNull())

            /**
             * Sets [Builder.deletedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deletedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun deletedAt(deletedAt: JsonField<OffsetDateTime>) = apply {
                this.deletedAt = deletedAt
            }

            fun leafObjectClass(leafObjectClass: String?) =
                leafObjectClass(JsonField.ofNullable(leafObjectClass))

            /** Alias for calling [Builder.leafObjectClass] with `leafObjectClass.orElse(null)`. */
            fun leafObjectClass(leafObjectClass: Optional<String>) =
                leafObjectClass(leafObjectClass.getOrNull())

            /**
             * Sets [Builder.leafObjectClass] to an arbitrary JSON value.
             *
             * You should usually call [Builder.leafObjectClass] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun leafObjectClass(leafObjectClass: JsonField<String>) = apply {
                this.leafObjectClass = leafObjectClass
            }

            fun sizeBytes(sizeBytes: Long?) = sizeBytes(JsonField.ofNullable(sizeBytes))

            /**
             * Alias for [Builder.sizeBytes].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun sizeBytes(sizeBytes: Long) = sizeBytes(sizeBytes as Long?)

            /** Alias for calling [Builder.sizeBytes] with `sizeBytes.orElse(null)`. */
            fun sizeBytes(sizeBytes: Optional<Long>) = sizeBytes(sizeBytes.getOrNull())

            /**
             * Sets [Builder.sizeBytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sizeBytes] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sizeBytes(sizeBytes: JsonField<Long>) = apply { this.sizeBytes = sizeBytes }

            /** Do not set directly. Server will automatically populate this field. */
            fun wbUserId(wbUserId: String?) = wbUserId(JsonField.ofNullable(wbUserId))

            /** Alias for calling [Builder.wbUserId] with `wbUserId.orElse(null)`. */
            fun wbUserId(wbUserId: Optional<String>) = wbUserId(wbUserId.getOrNull())

            /**
             * Sets [Builder.wbUserId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.wbUserId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun wbUserId(wbUserId: JsonField<String>) = apply { this.wbUserId = wbUserId }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Obj].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .baseObjectClass()
             * .createdAt()
             * .digest()
             * .isLatest()
             * .kind()
             * .objectId()
             * .projectId()
             * .val_()
             * .versionIndex()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Obj =
                Obj(
                    checkRequired("baseObjectClass", baseObjectClass),
                    checkRequired("createdAt", createdAt),
                    checkRequired("digest", digest),
                    checkRequired("isLatest", isLatest),
                    checkRequired("kind", kind),
                    checkRequired("objectId", objectId),
                    checkRequired("projectId", projectId),
                    checkRequired("val_", val_),
                    checkRequired("versionIndex", versionIndex),
                    deletedAt,
                    leafObjectClass,
                    sizeBytes,
                    wbUserId,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        fun validate(): Obj = apply {
            if (validated) {
                return@apply
            }

            baseObjectClass()
            createdAt()
            digest()
            isLatest()
            kind()
            objectId()
            projectId()
            versionIndex()
            deletedAt()
            leafObjectClass()
            sizeBytes()
            wbUserId()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: WeaveTraceInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (baseObjectClass.asKnown().isPresent) 1 else 0) +
                (if (createdAt.asKnown().isPresent) 1 else 0) +
                (if (digest.asKnown().isPresent) 1 else 0) +
                (if (isLatest.asKnown().isPresent) 1 else 0) +
                (if (kind.asKnown().isPresent) 1 else 0) +
                (if (objectId.asKnown().isPresent) 1 else 0) +
                (if (projectId.asKnown().isPresent) 1 else 0) +
                (if (versionIndex.asKnown().isPresent) 1 else 0) +
                (if (deletedAt.asKnown().isPresent) 1 else 0) +
                (if (leafObjectClass.asKnown().isPresent) 1 else 0) +
                (if (sizeBytes.asKnown().isPresent) 1 else 0) +
                (if (wbUserId.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Obj &&
                baseObjectClass == other.baseObjectClass &&
                createdAt == other.createdAt &&
                digest == other.digest &&
                isLatest == other.isLatest &&
                kind == other.kind &&
                objectId == other.objectId &&
                projectId == other.projectId &&
                val_ == other.val_ &&
                versionIndex == other.versionIndex &&
                deletedAt == other.deletedAt &&
                leafObjectClass == other.leafObjectClass &&
                sizeBytes == other.sizeBytes &&
                wbUserId == other.wbUserId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                baseObjectClass,
                createdAt,
                digest,
                isLatest,
                kind,
                objectId,
                projectId,
                val_,
                versionIndex,
                deletedAt,
                leafObjectClass,
                sizeBytes,
                wbUserId,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Obj{baseObjectClass=$baseObjectClass, createdAt=$createdAt, digest=$digest, isLatest=$isLatest, kind=$kind, objectId=$objectId, projectId=$projectId, val_=$val_, versionIndex=$versionIndex, deletedAt=$deletedAt, leafObjectClass=$leafObjectClass, sizeBytes=$sizeBytes, wbUserId=$wbUserId, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ObjectQueryResponse &&
            objs == other.objs &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(objs, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ObjectQueryResponse{objs=$objs, additionalProperties=$additionalProperties}"
}
