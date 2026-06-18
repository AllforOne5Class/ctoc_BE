package me.allforone.ctoc.core.domain.room.room.message

import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface RoomMessageRepo : JpaRepository<RoomMessage, UUID>
