package me.allforone.ctoc.presentation.rooms.rooms.dto

import io.swagger.v3.oas.annotations.media.Schema
import me.allforone.ctoc.core.domain.room.room.Room
import me.allforone.ctoc.presentation.rooms.members.dto.RoomMemberDto
import java.time.LocalDateTime
import java.util.*

data class RoomDto(
    @Schema(
        description = "Room ID",
        required = true
    )
    val id: UUID,

    @Schema(
        description = "Owner ID",
        required = true
    )
    val owner: RoomMemberDto,

    @Schema(
        description = "Members",
        required = true
    )
    val members: List<RoomMemberDto>,

    @Schema(
        description = "공지 메세지",
        required = true
    )
    val notice: String,

    @Schema(
        description = "QRCode Url",
        required = true
    )
    val qrCodeUrl: String,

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
        fun fromEntity(e: Room): RoomDto {
            return RoomDto(
                id = e.id,
                owner = RoomMemberDto.fromEntity(e.findOwner()),
                members = e.members.map(RoomMemberDto::fromEntity),
                notice = e.notice,
                qrCodeUrl = e.qrCodeUrl,
                createdAt = e.createdAt,
                updatedAt = e.updatedAt,
            )

        }
    }
}
