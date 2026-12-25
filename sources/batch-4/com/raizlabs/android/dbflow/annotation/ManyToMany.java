package com.raizlabs.android.dbflow.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.SOURCE)
public @interface ManyToMany {
    boolean generateAutoIncrement() default true;

    String generatedTableClassName() default "";

    Class<?> referencedTable();

    String referencedTableColumnName() default "";

    boolean saveForeignKeyModels() default false;

    String thisTableColumnName() default "";
}
