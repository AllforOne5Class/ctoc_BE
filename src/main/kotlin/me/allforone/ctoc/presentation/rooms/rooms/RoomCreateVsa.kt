package me.allforone.ctoc.presentation.rooms.rooms

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import jakarta.validation.constraints.NotEmpty
import me.allforone.ctoc.core.domain.member.MemberRepo
import me.allforone.ctoc.core.domain.room.room.Room
import me.allforone.ctoc.core.domain.room.room.RoomRepo
import me.allforone.ctoc.core.global.exception.CustomForbiddenException
import me.allforone.ctoc.core.global.http.CustomResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController
import java.util.*

data class RoomCreateRequest(
    @Schema(
        description = "식별 코드",
        example = "asdasd"
    )
    @field:NotEmpty
    val memberIdentifierCode: String,

    @Schema(
        description = "식별 코드",
        example = "asdasd"
    )
    @field:NotEmpty
    val notice: String,
)

class RoomCreateResponse(
    @Schema(
        description = "Room ID",
        required = true
    )
    override val data: UUID
) : CustomResponseEntity<UUID>()

@Tag(name = "Room")
@RestController
class RoomCreateVsa(
    private val memberRepo: MemberRepo,
    private val roomRepo: RoomRepo,
) {
    @Operation(summary = "방 생성")
    @PostMapping("/api/v1/rooms")
    fun create(
        @RequestBody @Valid req: RoomCreateRequest
    ): RoomCreateResponse {
        val member = memberRepo.findByIdentifierCode(req.memberIdentifierCode)
            ?: throw CustomForbiddenException()

        if (member.isHost().not()) {
            throw CustomForbiddenException()
        }

        val room = Room.create(
            owner = member,
            notice = req.notice,
        )

        roomRepo.save(room)

        return RoomCreateResponse(data = room.id)
    }
}
