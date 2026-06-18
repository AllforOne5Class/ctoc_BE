package me.allforone.ctoc.core.domain.chat_room

import jakarta.persistence.*
import me.allforone.ctoc.core.domain.base.BaseEntity

@Entity
@Table(name = "room_message")
class RoomMessage protected constructor(
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    var room: Room,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_member_id", nullable = false)
    var member: RoomMember,

    @Column(name = "text", nullable = false)
    var text: String
) : BaseEntity()
