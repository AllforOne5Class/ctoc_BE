package me.allforone.ctoc.core.system

import com.fasterxml.jackson.databind.ObjectMapper
import me.allforone.ctoc.core.domain.asset.metadata.AssetMetadata
import me.allforone.ctoc.core.domain.asset.metadata.AssetMetadataRepo
import me.allforone.ctoc.core.domain.member.Member
import me.allforone.ctoc.core.domain.member.MemberRepo
import me.allforone.ctoc.core.domain.member.MemberRole
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.core.io.Resource
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional

@Component
class CustomApplicationRunner(
    private val defaultHostMemberInitializer: DefaultHostMemberInitializer
) : ApplicationRunner {
    override fun run(args: ApplicationArguments) {
        defaultHostMemberInitializer.init()
    }
}

@Component
class DefaultHostMemberInitializer(
    private val memberRepo: MemberRepo,
    private val assetMetadataRepo: AssetMetadataRepo,

    @Value("classpath:asset-metadata.json")
    private val assetMetadataJson: Resource,
) {
    fun init() {
        initMembers()
        initAssetMetadataList()
    }

    @Transactional
    fun initMembers() {
        val hosts = this.memberRepo.findAllByRole(MemberRole.HOST)
        if (hosts.isNotEmpty()) {
            return
        }

        // 초기 Host Member
        val newHosts = listOf(
            Member.create(
                nickname = "홍길동",
                profileImageUrl = "https://plus.unsplash.com/premium_photo-1671656349322-41de944d259b?q=80",
                role = MemberRole.HOST
            ),
            Member.create(
                nickname = "김철수",
                profileImageUrl = "https://plus.unsplash.com/premium_photo-1671656333460-793292581bc6?q=80",
                role = MemberRole.GUEST
            )
        )

        memberRepo.saveAll(newHosts)
    }

    @Transactional
    fun initAssetMetadataList() {
        val root = ObjectMapper().readTree(assetMetadataJson.inputStream)
        if (!root.isArray) {
            return
        }

        val items = root.mapNotNull { node ->
            val assetKey = node["id"]?.asText()?.trim().orEmpty()
            val title = node["nameKo"]?.asText()?.trim().orEmpty()
            val description = node["description"]?.asText()?.trim().orEmpty()

            if (assetKey.isBlank() || title.isBlank() || description.isBlank()) {
                null
            } else {
                AssetMetadata.create(
                    assetKey = assetKey,
                    title = title,
                    description = description
                )
            }
        }

        assetMetadataRepo.deleteAllInBatch()
        assetMetadataRepo.saveAll(items)
    }
}
