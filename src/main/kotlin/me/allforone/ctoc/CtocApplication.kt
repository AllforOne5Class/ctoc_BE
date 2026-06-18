package me.allforone.ctoc

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CtocApplication

fun main(args: Array<String>) {
    runApplication<CtocApplication>(*args)
}
