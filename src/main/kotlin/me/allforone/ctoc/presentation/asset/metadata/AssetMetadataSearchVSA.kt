package me.allforone.ctoc.presentation.asset.metadata

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import me.allforone.ctoc.core.domain.asset.metadata.AssetMetadataRepo
import me.allforone.ctoc.core.global.http.CustomResponseEntity
import me.allforone.ctoc.core.global.pagination.OffsetPage
import me.allforone.ctoc.presentation.asset.metadata.dto.AssetMetadataDto
import org.springdoc.core.annotations.ParameterObject
import org.springframework.data.domain.PageRequest
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

data class AssetMetadataSearchRequest(
    @Schema(description = "Page index", defaultValue = "0")
    val page: Int,

    @Schema(description = "Page size", defaultValue = "10")
    val size: Int,

    @Schema(
        description = "Asset key",
        example = "asdasd"
    )
    val assetKey: String?
)

class AssetMetadataSearchResponse(
    @Schema(
        description = "Data",
        required = true
    )
    override val data: OffsetPage<List<AssetMetadataDto>>
) : CustomResponseEntity<OffsetPage<List<AssetMetadataDto>>>()

@Tag(name = "AssetMetadata")
@RestController
class AssetMetadataSearchVSA(
    private val assetMetadataRepo: AssetMetadataRepo,
) {
    @Operation(summary = "Asset metadata search")
    @GetMapping("/api/v1/asset-metadata")
    fun search(
        @ParameterObject @Valid req: AssetMetadataSearchRequest
    ): AssetMetadataSearchResponse {
        val pageable = PageRequest.of(req.page, req.size)

        val r = when {
            req.assetKey != null ->
                assetMetadataRepo.findAllByAssetKey(
                    assetKey = req.assetKey,
                    pageable = pageable
                )

            else ->
                assetMetadataRepo.findAll(pageable)
        }
            .map(AssetMetadataDto::fromEntity)
            .let { OffsetPage.create(it) }

        return AssetMetadataSearchResponse(
            data = r
        )
    }
}
