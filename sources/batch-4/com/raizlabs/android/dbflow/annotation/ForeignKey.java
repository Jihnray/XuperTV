package com.raizlabs.android.dbflow.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.SOURCE)
public @interface ForeignKey {
    boolean deferred() default false;

    boolean deleteForeignKeyModel() default false;

    ForeignKeyAction onDelete() default ForeignKeyAction.NO_ACTION;

    ForeignKeyAction onUpdate() default ForeignKeyAction.NO_ACTION;

    ForeignKeyReference[] references() default {};

    boolean saveForeignKeyModel() default false;

    boolean stubbedRelationship() default false;

    Class<?> tableClass() default Object.class;
}
