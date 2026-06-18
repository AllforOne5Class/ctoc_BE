package me.allforone.ctoc.presentation.members.signup


import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.Size
import me.allforone.ctoc.core.domain.member.AlreadyExistsMemberNicknameException
import me.allforone.ctoc.core.domain.member.Member
import me.allforone.ctoc.core.domain.member.MemberRepo
import me.allforone.ctoc.core.domain.member.MemberRole
import me.allforone.ctoc.core.global.http.CustomResponseEntity
import me.allforone.ctoc.core.global.http.swagger.CustomApiExceptions
import org.hibernate.validator.constraints.URL
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

data class MemberSignupRequest(
    @Schema(
        description = "프로필 이미지 URL",
        example = "https://picsum.photos/seed/picsum/200/300"
    )
    @field:URL
    val profileImageUrl: String,

    @Schema(
        description = "닉네임",
        example = "asd"
    )
    @field:NotEmpty
    @field:Size(min = 1, max = 12)
    val nickname: String,
)

class MemberSignupResponse(
    @Schema(
        description = "Identifier Code",
        required = true
    )
    override val data: String
) : CustomResponseEntity<String>()

@Tag(name = "Member Signup")
@RestController
class MemberSignupVSA(
    private val memberRepo: MemberRepo,
) {
    @Operation(summary = "멤버 회원가입")
    @CustomApiExceptions(AlreadyExistsMemberNicknameException::class)
    @PostMapping("/api/v1/members/signup")
    fun signup(
        @RequestBody @Valid req: MemberSignupRequest
    ): MemberSignupResponse {
        // 이미 가입된 회원인지 확인
        memberRepo.run {
            findByNickname(req.nickname)?.let {
                throw AlreadyExistsMemberNicknameException()
            }
        }

        // 신규 멤버 생성
        val newMember = Member.create(
            nickname = req.nickname,
            profileImageUrl = req.profileImageUrl,
            role = MemberRole.GUEST,
        )

        // 저장
        memberRepo.save(newMember)

        return MemberSignupResponse(data = newMember.identifierCode)
    }
}