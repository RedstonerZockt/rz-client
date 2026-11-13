package de.redstoner_zockt.rz_client.module.impl;

import de.redstoner_zockt.rz_client.module.ModuleCategory;
import de.redstoner_zockt.rz_client.util.Flag;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface Module {
    String id();
    ModuleCategory category();
    Flag flag() default Flag.NONE;
    boolean toggled() default false;
    boolean load() default true;
}
