package me.allforone.ctoc.presentation.rooms.members.dto

import io.swagger.v3.oas.annotations.media.Schema
import me.allforone.ctoc.core.domain.member.MemberRole
import me.allforone.ctoc.core.domain.room.room.member.RoomMember
import java.time.LocalDateTime
import java.util.*

data class RoomMemberDto(
    @Schema(
        description = "Chat Member ID",
        required = true
    )
    val id: UUID,

    @Schema(
        description = "Member ID",
        required = true
    )
    val memberId: UUID,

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
        description = "방 참여일시",
        required = true
    )
    val roomJoinedAt: LocalDateTime,
) {
    companion object {
        fun fromEntity(e: RoomMember): RoomMemberDto {
            return RoomMemberDto(
                id = e.id,
                memberId = e.member.id,
                nickname = e.member.nickname,
                profileImageUrl = e.member.profileImageUrl,
                role = e.member.role,
                roomJoinedAt = e.member.createdAt,
            )
        }
    }
}