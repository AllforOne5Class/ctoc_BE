package me.allforone.ctoc.presentation.members.signin


import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import jakarta.validation.constraints.NotEmpty
import me.allforone.ctoc.core.domain.member.MemberRepo
import me.allforone.ctoc.core.domain.member.NotFoundMemberException
import me.allforone.ctoc.core.global.http.CustomResponseEntity
import me.allforone.ctoc.core.global.http.swagger.CustomApiExceptions
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

data class MemberSigninRequest(
    @Schema(
        description = "식별 코드",
        example = "asdasd"
    )
    @field:NotEmpty
    val identifierCode: String,
)

class MemberSigninResponse(
    @Schema(
        description = "데이터",
        required = true
    )
    override val data: Boolean
) : CustomResponseEntity<Boolean>()

@Tag(name = "Member Signin")
@RestController
class MemberSigninVSA(
    private val memberRepo: MemberRepo,
) {
    @Operation(summary = "멤버 로그인")
    @CustomApiExceptions(NotFoundMemberException::class)
    @PostMapping("/api/v1/members/signin")
    fun signin(
        @RequestBody @Valid req: MemberSigninRequest
    ): MemberSigninResponse {
        // 이미 가입된 회원인지 확인
        memberRepo.run {
            findByIdentifierCode(req.identifierCode)?.let {
                throw NotFoundMemberException()
            }
        }

        return MemberSigninResponse(data = true)
    }
}