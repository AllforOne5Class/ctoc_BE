package me.allforone.ctoc.core.domain.member

import com.aventrix.jnanoid.jnanoid.NanoIdUtils
import jakarta.persistence.*
import me.allforone.ctoc.core.domain.base.BaseEntity


@Entity
@Table(name = "member")
class Member protected constructor(
    @Column(name = "nickname", nullable = false)
    var nickname: String,

    @Column(name = "profile_image_url", nullable = false)
    var profileImageUrl: String,

    @Column(name = "identifier_code", nullable = false, unique = true)
    var identifierCode: String,

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    var role: MemberRole
) : BaseEntity() {
    companion object {
        fun create(
            nickname: String,
            profileImageUrl: String,
            role: MemberRole
        ): Member {
            val identifierCode = NanoIdUtils.randomNanoId()

            return Member(
                nickname = nickname,
                profileImageUrl = profileImageUrl,
                identifierCode = identifierCode,
                role = role
            )
        }
    }

    fun isHost(): Boolean {
        return role == MemberRole.HOST
    }
}
