package com.raizlabs.android.dbflow.annotation.provider;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.SOURCE)
public @interface ContentUri {
    boolean deleteEnabled() default true;

    boolean insertEnabled() default true;

    String path();

    boolean queryEnabled() default true;

    PathSegment[] segments() default {};

    String type();

    boolean updateEnabled() default true;
}
