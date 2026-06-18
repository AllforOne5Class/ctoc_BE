package me.allforone.ctoc.core.domain.chat_room

import jakarta.persistence.*
import me.allforone.ctoc.core.domain.base.BaseEntity
import me.allforone.ctoc.core.domain.member.Member

@Entity
@Table(name = "room")
class Room protected constructor(
    @ManyToOne(
        fetch = FetchType.LAZY
    )
    @JoinColumn(
        name = "owner_id",
        nullable = false,
    )
    var owner: Member,

    @OneToMany(
        mappedBy = "room",
        cascade = [CascadeType.ALL],
        orphanRemoval = true
    )
    var members: MutableList<RoomMember> = mutableListOf(),
    @OneToMany(
        mappedBy = "room",
        cascade = [CascadeType.ALL],
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    var messages: MutableList<RoomMessage> = mutableListOf(),

    @Column(
        name = "notice",
        nullable = false
    )
    var notice: String,

    @Column(
        name = "qrcode_url",
        nullable = false
    )
    var qrCodeUrl: String,
) : BaseEntity()
