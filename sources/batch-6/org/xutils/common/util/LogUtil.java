package org.xutils.common.util;

import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import org.xutils.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class LogUtil {
    public static String customTagPrefix = "x_log";

    public static void d(String str) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.d(generateTag(), str);
    }

    public static void e(String str) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.e(generateTag(), str);
    }

    public static void i(String str) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i(generateTag(), str);
    }

    public static void v(String str) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.v(generateTag(), str);
    }

    public static void w(String str) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.w(generateTag(), str);
    }

    public static void wtf(String str) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.wtf(generateTag(), str);
    }

    private static String generateTag() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        String className = stackTraceElement.getClassName();
        String str = String.format(Locale.getDefault(), "%s.%s(L:%d)", className.substring(className.lastIndexOf(".") + 1), stackTraceElement.getMethodName(), Integer.valueOf(stackTraceElement.getLineNumber()));
        if (TextUtils.isEmpty(customTagPrefix)) {
            return str;
        }
        return customTagPrefix + ":" + str;
    }

    private LogUtil() {
    }

    public static void d(String str, Throwable th) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.d(generateTag(), str, th);
    }

    public static void e(String str, Throwable th) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.e(generateTag(), str, th);
    }

    public static void i(String str, Throwable th) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i(generateTag(), str, th);
    }

    public static void v(String str, Throwable th) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.v(generateTag(), str, th);
    }

    public static void w(String str, Throwable th) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.w(generateTag(), str, th);
    }

    public static void wtf(String str, Throwable th) {
        if (!x.isDebug() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.wtf(generateTag(), str, th);
    }

    public static void w(Throwable th) {
        if (x.isDebug()) {
            Log.w(generateTag(), th);
        }
    }

    public static void wtf(Throwable th) {
        if (x.isDebug()) {
            Log.wtf(generateTag(), th);
        }
    }
}
