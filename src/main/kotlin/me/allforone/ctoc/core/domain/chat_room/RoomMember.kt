package me.allforone.ctoc.core.domain.chat_room

import jakarta.persistence.*
import me.allforone.ctoc.core.domain.base.BaseEntity
import me.allforone.ctoc.core.domain.member.Member

@Entity
@Table(name = "room_member")
class RoomMember protected constructor(
    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    var member: Member,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    var room: Room
) : BaseEntity()
