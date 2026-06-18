package me.allforone.ctoc.core.system

import me.allforone.ctoc.core.domain.member.Member
import me.allforone.ctoc.core.domain.member.MemberRepo
import me.allforone.ctoc.core.domain.member.MemberRole
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.stereotype.Component

@Component
class CustomApplicationRunner(
    private val defaultHostMemberInitializer: DefaultHostMemberInitializer
) : ApplicationRunner {
    override fun run(args: ApplicationArguments) {
        defaultHostMemberInitializer.init()
    }
}

@Component
class DefaultHostMemberInitializer(
    private val memberRepo: MemberRepo
) {
    fun init() {
        val hosts = this.memberRepo.findAllByRole(MemberRole.HOST)
        if (hosts.isNotEmpty()) {
            return
        }

        // 초기 Host Member
        val newHosts = listOf(
            Member.create(
                nickname = "홍길동",
                profileImageUrl = "https://plus.unsplash.com/premium_photo-1671656349322-41de944d259b?q=80",
                role = MemberRole.HOST
            ),
            Member.create(
                nickname = "김철수",
                profileImageUrl = "https://plus.unsplash.com/premium_photo-1671656333460-793292581bc6?q=80",
                role = MemberRole.GUEST
            )
        )

        memberRepo.saveAll(newHosts)
    }
}