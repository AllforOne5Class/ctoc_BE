package me.allforone.ctoc.presentation.members.members


import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import jakarta.validation.constraints.NotEmpty
import me.allforone.ctoc.core.domain.member.MemberRepo
import me.allforone.ctoc.core.domain.member.NotFoundMemberException
import me.allforone.ctoc.core.global.http.CustomResponseEntity
import me.allforone.ctoc.core.global.http.swagger.CustomApiExceptions
import me.allforone.ctoc.presentation.members.members.dto.MemberDto
import org.springdoc.core.annotations.ParameterObject
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

data class MemberMeRequest(
    @Schema(
        description = "식별 코드",
        example = "asdasd"
    )
    @field:NotEmpty
    val identifierCode: String,
)

class MemberMeResponse(
    @Schema(
        description = "멤버 정보",
        required = true
    )
    override val data: MemberDto
) : CustomResponseEntity<MemberDto>()

@Tag(name = "Member")
@RestController
class MemberMeVSA(
    private val memberRepo: MemberRepo,
) {
    @Operation(summary = "멤버 내 정보")
    @CustomApiExceptions(NotFoundMemberException::class)
    @GetMapping("/api/v1/members/me")
    fun findMe(
        @ParameterObject @Valid req: MemberMeRequest
    ): MemberMeResponse {
        // 이미 가입된 회원인지 확인
        val member = memberRepo.run {
            findByIdentifierCode(req.identifierCode)
                ?: throw NotFoundMemberException()
        }

        return MemberMeResponse(
            data = MemberDto.fromEntity(member)
        )
    }
}