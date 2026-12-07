package com.bulletclient.client.compat.anubis.event;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
@Environment(EnvType.CLIENT)
public @interface bsxubcxqdnuuobulofm {
   bqvfnbleutdmpguxhqn priority() default bqvfnbleutdmpguxhqn.NORMAL;

   bjbuqboszjjecjhwvtr stage() default bjbuqboszjjecjhwvtr.PRE;
}
