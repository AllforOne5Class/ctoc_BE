package me.allforone.ctoc.core.domain.asset.metadata

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository

interface AssetMetadataRepo : JpaRepository<AssetMetadata, Long> {
    fun findAllByAssetKey(
        assetKey: String,
        pageable: Pageable
    ): Page<AssetMetadata>

    fun findAllByAssetKeyIn(assetKeys: Collection<String>): List<AssetMetadata>
}
