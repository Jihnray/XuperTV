package io.appmetrica.analytics.coreutils.internal;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import nd.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class WrapUtils {
    public static <T> T getOrDefault(T t, T t2) {
        return t == null ? t2 : t;
    }

    public static <T> T getOrDefaultNullable(T t, T t2) {
        return t == null ? t2 : t;
    }

    public static double getFiniteDoubleOrDefaultNullable(Double d, double d2) {
        return d == null ? d2 : getFiniteDoubleOrDefault(d.doubleValue(), d2);
    }

    public static long getMillisOrDefault(Long l, TimeUnit timeUnit, long j) {
        return l == null ? j : timeUnit.toMillis(l.longValue());
    }

    public static <T> String wrapToTag(T t) {
        if (t == null) {
            return "<null>";
        }
        return t.toString().isEmpty() ? "<empty>" : t.toString();
    }

    public static double getFiniteDoubleOrDefault(double d, double d2) {
        if (!a.a(d)) {
            return d2;
        }
        return d;
    }

    public static String getOrDefaultIfEmpty(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str;
    }

    public static String getOrDefaultNullableIfEmpty(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str;
    }
}
