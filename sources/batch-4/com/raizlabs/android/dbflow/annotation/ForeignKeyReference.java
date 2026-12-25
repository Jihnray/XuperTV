package com.raizlabs.android.dbflow.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface ForeignKeyReference {
    String columnName();

    String foreignKeyColumnName();

    NotNull notNull() default @NotNull(onNullConflict = ConflictAction.NONE);
}
