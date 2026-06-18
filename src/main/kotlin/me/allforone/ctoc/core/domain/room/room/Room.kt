package me.allforone.ctoc.core.domain.room.room

import jakarta.persistence.*
import me.allforone.ctoc.core.domain.base.BaseEntity
import me.allforone.ctoc.core.domain.member.Member
import me.allforone.ctoc.core.domain.room.room.member.RoomMember
import me.allforone.ctoc.core.domain.room.room.message.RoomMessage
import org.hibernate.annotations.OnDelete
import org.hibernate.annotations.OnDeleteAction
import java.util.*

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
    @OnDelete(OnDeleteAction.CASCADE)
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
) : BaseEntity() {
    companion object {
        fun create(
            owner: Member,
            notice: String,
        ): Room {
            val room = Room(
                owner = owner,
                members = mutableListOf(),
                messages = mutableListOf(),
                notice = notice,
                qrCodeUrl = ""
            ).apply {
                members.add(
                    RoomMember.create(
                        member = owner,
                        room = this
                    )
                )

                qrCodeUrl =
                    "https://quickchart.io/qr?text=https://allforone-mauve.vercel.app?roomId=${this.id}"
            }

            return room
        }
    }

    fun findOwner(): RoomMember {
        return members.find { it.isHost() }!!
    }

    fun isMember(memberId: UUID): Boolean {
        return members.any { it.member.id == memberId }
    }

    fun addMember(member: Member) {
        members.add(
            RoomMember.create(
                member = member,
                room = this
            )
        )
    }
}
