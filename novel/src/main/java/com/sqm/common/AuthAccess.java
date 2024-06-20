package com.sqm.common;


import java.lang.annotation.*;

/**
 * 通过注解的方式放行拦截器
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AuthAccess {

}
