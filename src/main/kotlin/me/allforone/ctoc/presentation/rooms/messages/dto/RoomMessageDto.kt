package me.allforone.ctoc.presentation.rooms.messages.dto

import io.swagger.v3.oas.annotations.media.Schema
import me.allforone.ctoc.core.domain.room.room.message.RoomMessage
import me.allforone.ctoc.presentation.rooms.members.dto.RoomMemberDto
import java.time.LocalDateTime
import java.util.*

data class RoomMessageDto(
    @Schema(
        description = "Chat Message ID",
        required = true
    )
    val id: UUID,

    @Schema(
        description = "Writer",
        required = true
    )
    val writer: RoomMemberDto,

    @Schema(
        description = "채팅 메세지 텍스트",
        required = true
    )
    val text: String,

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
        fun fromEntity(e: RoomMessage): RoomMessageDto {
            return RoomMessageDto(
                id = e.id,
                writer = RoomMemberDto.fromEntity(e.member),
                text = e.text,
                createdAt = e.createdAt,
                updatedAt = e.updatedAt
            )
        }
    }
}