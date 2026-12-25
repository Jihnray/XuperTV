package com.raizlabs.android.dbflow.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.CLASS)
public @interface ColumnMapReference {
    String columnMapFieldName();

    String columnName();

    NotNull notNull() default @NotNull(onNullConflict = ConflictAction.NONE);
}
