package io.appmetrica.analytics.impl;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class In {
    /* JADX WARN: Code duplicated, block: B:16:0x0042 */
    public static Hn a(Throwable th, int i, int i2) {
        StackTraceElement[] stackTrace;
        Hn hnA;
        ArrayList arrayList;
        String name = th.getClass().getName();
        String message = th.getMessage();
        try {
            stackTrace = th.getStackTrace();
        } catch (Throwable unused) {
            stackTrace = new StackTraceElement[0];
        }
        ArrayList arrayList2 = new ArrayList(stackTrace.length);
        for (StackTraceElement stackTraceElement : stackTrace) {
            arrayList2.add(new El(stackTraceElement));
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            if (i2 >= i) {
                cause = null;
            }
            if (cause != null) {
                hnA = a(cause, 30, i2 + 1);
            } else {
                hnA = null;
            }
        } else {
            hnA = null;
        }
        if (i2 < i) {
            Throwable[] suppressed = th.getSuppressed();
            arrayList = new ArrayList(suppressed.length);
            for (Throwable th2 : suppressed) {
                arrayList.add(a(th2, 1, i2));
            }
        } else {
            arrayList = null;
        }
        return new Hn(name, message, arrayList2, hnA, arrayList);
    }
}
