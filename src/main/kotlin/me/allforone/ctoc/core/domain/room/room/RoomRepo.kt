package me.allforone.ctoc.core.domain.room.room

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface RoomRepo : JpaRepository<Room, UUID> {
    fun findAllByMembersId(
        memberId: UUID,
        pageable: Pageable
    ): Page<Room>

    fun findAllById(
        id: UUID,
        pageable: Pageable
    ): Page<Room>

}
