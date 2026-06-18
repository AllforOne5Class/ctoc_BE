package me.allforone.ctoc.presentation.asset.metadata.dto

import io.swagger.v3.oas.annotations.media.Schema
import me.allforone.ctoc.core.domain.asset.metadata.AssetMetadata
import java.time.LocalDateTime
import java.util.UUID

data class AssetMetadataDto(
    @Schema(
        description = "Asset Metadata ID",
        required = true
    )
    val id: UUID,

    @Schema(
        description = "Asset Key",
        required = true
    )
    val assetKey: String,

    @Schema(
        description = "Title",
        required = true
    )
    val title: String,

    @Schema(
        description = "Description",
        required = true
    )
    val description: String,

    @Schema(
        description = "생성일시",
        required = true
    )
    val createdAt: LocalDateTime,

    @Schema(
        description = "수정일시",
        required = true
    )
    val updatedAt: LocalDateTime,
) {
    companion object {
        fun fromEntity(e: AssetMetadata): AssetMetadataDto {
            return AssetMetadataDto(
                id = e.id,
                assetKey = e.assetKey,
                title = e.title,
                description = e.description,
                createdAt = e.createdAt,
                updatedAt = e.updatedAt,
            )
        }
    }
}
