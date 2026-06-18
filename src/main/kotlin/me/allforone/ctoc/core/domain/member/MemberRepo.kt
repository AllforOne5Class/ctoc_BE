package me.allforone.ctoc.core.domain.member

import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface MemberRepo : JpaRepository<Member, UUID> {
    fun findByNickname(nickname: String): Member?
    fun findByIdentifierCode(identifierCode: String): Member?
    fun findAllByRole(role: MemberRole): List<Member>
}