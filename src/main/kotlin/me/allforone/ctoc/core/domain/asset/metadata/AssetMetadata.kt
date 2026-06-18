package me.allforone.ctoc.core.domain.asset.metadata

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import me.allforone.ctoc.core.domain.base.BaseEntity


@Entity
@Table(name = "asset_metadata")
class AssetMetadata protected constructor(
    @Column(
        name = "asset_key",
        nullable = false,
        unique = true
    )
    var assetKey: String,

    @Column(name = "title", nullable = false)
    var title: String,

    @Column(name = "description", nullable = false)
    var description: String,
) : BaseEntity() {
    companion object {
        fun create(
            assetKey: String,
            title: String,
            description: String
        ): AssetMetadata {
            return AssetMetadata(
                assetKey = assetKey,
                title = title,
                description = description
            )

        }
    }
}
