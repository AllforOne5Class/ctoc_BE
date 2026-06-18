package me.allforone.ctoc.presentation.rooms.messages

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.transaction.Transactional
import jakarta.validation.Valid
import jakarta.validation.constraints.NotEmpty
import me.allforone.ctoc.core.domain.member.MemberRepo
import me.allforone.ctoc.core.domain.room.room.RoomRepo
import me.allforone.ctoc.core.domain.room.room.message.RoomMessage
import me.allforone.ctoc.core.domain.room.room.message.RoomMessageRepo
import me.allforone.ctoc.core.global.exception.CustomBadRequestException
import me.allforone.ctoc.core.global.exception.CustomForbiddenException
import me.allforone.ctoc.core.global.http.CustomResponseEntity
import me.allforone.ctoc.presentation.rooms.messages.dto.RoomMessageDto
import org.springframework.data.repository.findByIdOrNull
import org.springframework.messaging.simp.SimpMessagingTemplate
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import java.util.*


data class RoomMessagesCreateRequest(
    @Schema(
        description = "식별 코드",
        example = "asdasd"
    )
    @field:NotEmpty
    val memberIdentifierCode: String,

    @Schema(
        description = "채팅 메세지 텍스트",
        example = "asdasd"
    )
    @field:NotEmpty
    val text: String,
)


class RoomMessagesCreateResponse(
    @Schema(
        description = "Room Message ID",
        required = true
    )
    override val data: UUID
) : CustomResponseEntity<UUID>()

@Tag(name = "Room")
@RestController
class RoomMessagesCreateVsa(
    private val memberRepo: MemberRepo,
    private val roomRepo: RoomRepo,
    private val roomMessageRepo: RoomMessageRepo,
    private val messagingTemplate: SimpMessagingTemplate
) {
    @Operation(summary = "방 채팅 메세지 생성")
    @PostMapping("/api/v1/rooms/{roomId}/messages")
    @Transactional
    fun create(
        @PathVariable roomId: UUID,
        @RequestBody @Valid req: RoomMessagesCreateRequest
    ): RoomMessagesCreateResponse {
        val room = roomRepo.findByIdOrNull(roomId)
            ?: throw CustomBadRequestException()

        val member = memberRepo.findByIdentifierCode(req.memberIdentifierCode)
            ?: throw CustomForbiddenException()

        if (room.isMember(member.id).not()) {
            room.addMember(member)
        }

        val newRoomMessage = RoomMessage.create(
            room = room,
            member = room.members.find { it.member.id == member.id }!!,
            text = req.text
        )

        this.roomRepo.save(room)
        this.roomMessageRepo.save(newRoomMessage)

        messagingTemplate.convertAndSend(
            "/rooms/$roomId",
            RoomMessageDto.fromEntity(newRoomMessage)
        )

        return RoomMessagesCreateResponse(data = newRoomMessage.id)
    }
}