package me.allforone.ctoc.core.global.http.swagger

import me.allforone.ctoc.core.global.exception.BaseException
import kotlin.reflect.KClass

@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class CustomApiExceptions(
    vararg val value: KClass<out BaseException>
)