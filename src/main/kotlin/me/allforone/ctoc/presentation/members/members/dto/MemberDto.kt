package me.allforone.ctoc.presentation.members.members.dto

import io.swagger.v3.oas.annotations.media.Schema
import me.allforone.ctoc.core.domain.member.Member
import me.allforone.ctoc.core.domain.member.MemberRole
import java.time.LocalDateTime
import java.util.*

data class MemberDto(
    @Schema(
        description = "Member ID",
        required = true
    )
    val id: UUID,

    @Schema(
        description = "Nickname",
        required = true
    )
    val nickname: String,

    @Schema(
        description = "Profile Image Url",
        required = true
    )
    val profileImageUrl: String,

    @Schema(
        description = "Member Role",
        required = true
    )
    val role: MemberRole,

    @Schema(
        description = "생성일시",
        required = true
    )
    val createdAt: LocalDateTime,
) {
    companion object {
        fun fromEntity(e: Member): MemberDto {
            return MemberDto(
                id = e.id,
                nickname = e.nickname,
                profileImageUrl = e.profileImageUrl,
                role = e.role,
                createdAt = e.createdAt
            )
        }
    }
}
