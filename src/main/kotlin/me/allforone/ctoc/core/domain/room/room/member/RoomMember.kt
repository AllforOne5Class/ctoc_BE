package me.allforone.ctoc.core.domain.room.room.member

import jakarta.persistence.*
import me.allforone.ctoc.core.domain.base.BaseEntity
import me.allforone.ctoc.core.domain.member.Member
import me.allforone.ctoc.core.domain.room.room.Room
import org.hibernate.annotations.OnDelete
import org.hibernate.annotations.OnDeleteAction

@Entity
@Table(name = "room_member")
class RoomMember protected constructor(
    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    @OnDelete(OnDeleteAction.CASCADE)
    var member: Member,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    @OnDelete(OnDeleteAction.CASCADE)
    var room: Room
) : BaseEntity() {
    companion object {
        fun create(member: Member, room: Room): RoomMember {
            return RoomMember(
                member = member,
                room = room
            )
        }
    }

    fun isHost(): Boolean {
        return member.isHost()
    }
}