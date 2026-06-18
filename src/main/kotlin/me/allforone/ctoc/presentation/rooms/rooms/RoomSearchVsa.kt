package me.allforone.ctoc.presentation.rooms.rooms

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import me.allforone.ctoc.core.domain.room.room.RoomRepo
import me.allforone.ctoc.core.global.http.CustomResponseEntity
import me.allforone.ctoc.core.global.pagination.OffsetPage
import me.allforone.ctoc.presentation.rooms.rooms.dto.RoomDto
import org.springdoc.core.annotations.ParameterObject
import org.springframework.data.domain.PageRequest
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import java.util.*

data class RoomSearchRequest(
    @Schema(description = "Page index", defaultValue = "0")
    val page: Int,

    @Schema(description = "Page size", defaultValue = "10")
    val size: Int,

    @Schema(
        description = "Member ID",
        required = false,
        example = "123e4567-e89b-12d3-a456-426614174000"
    )
    val memberId: String? = null,

    @Schema(
        description = "Room ID",
        required = false,
        example = "123e4567-e89b-12d3-a456-426614174000"
    )
    val roomId: String? = null
)

class RoomSearchResponse(
    @Schema(
        description = "Data",
        required = true
    )
    override val data: OffsetPage<List<RoomDto>>
) : CustomResponseEntity<OffsetPage<List<RoomDto>>>()

@Tag(name = "Room")
@RestController
class RoomSearchVsa(
    private val roomRepo: RoomRepo,
) {
    @Operation(summary = "방 검색")
    @GetMapping("/api/v1/rooms")
    fun search(
        @ParameterObject @Valid req: RoomSearchRequest
    ): RoomSearchResponse {
        val pageable = PageRequest.of(req.page, req.size)

        val r = when {
            req.memberId != null ->
                roomRepo.findAllByMembersId(
                    memberId = UUID.fromString(req.memberId),
                    pageable = pageable
                )

            req.roomId != null ->
                roomRepo.findAllById(
                    UUID.fromString(req.roomId),
                    pageable = pageable
                )

            else ->
                roomRepo.findAll(pageable)
        }.map(RoomDto::fromEntity)
            .let { OffsetPage.create(it) }

        return RoomSearchResponse(
            data = r
        )
    }
}
