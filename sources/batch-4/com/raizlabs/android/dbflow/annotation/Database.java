package com.raizlabs.android.dbflow.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.SOURCE)
public @interface Database {
    boolean backupEnabled() default false;

    boolean consistencyCheckEnabled() default false;

    @Deprecated
    String databaseExtension() default "";

    boolean foreignKeyConstraintsEnforced() default false;

    @Deprecated
    String generatedClassSeparator() default "_";

    @Deprecated
    boolean inMemory() default false;

    ConflictAction insertConflict() default ConflictAction.NONE;

    @Deprecated
    String name() default "";

    ConflictAction updateConflict() default ConflictAction.NONE;

    int version();
}
