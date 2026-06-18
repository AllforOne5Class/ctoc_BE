package me.allforone.ctoc.core.domain.room.room.message

import jakarta.persistence.*
import me.allforone.ctoc.core.domain.base.BaseEntity
import me.allforone.ctoc.core.domain.room.room.Room
import me.allforone.ctoc.core.domain.room.room.member.RoomMember
import org.hibernate.annotations.OnDelete
import org.hibernate.annotations.OnDeleteAction

@Entity
@Table(name = "room_message")
class RoomMessage protected constructor(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "room_id",
        nullable = false
    )
    @OnDelete(OnDeleteAction.CASCADE)
    var room: Room,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_member_id", nullable = false)
    @OnDelete(OnDeleteAction.CASCADE)
    var member: RoomMember,

    @Column(name = "text", nullable = false)
    var text: String
) : BaseEntity() {
    companion object {
        fun create(
            room: Room,
            member: RoomMember,
            text: String
        ): RoomMessage {
            return RoomMessage(
                room = room,
                member = member,
                text = text
            )
        }
    }
}