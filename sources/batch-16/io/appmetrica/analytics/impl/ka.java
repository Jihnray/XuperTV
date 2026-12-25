package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ka implements Wb {
    @Override // io.appmetrica.analytics.impl.Wb
    public final a9 a(j7 j7Var) {
        a9 a9Var = null;
        if ((j7Var != null ? j7Var.b : null) != null && j7Var.c != null) {
            a9Var = new a9();
            a9Var.b = j7Var.b.doubleValue();
            a9Var.a = j7Var.c.doubleValue();
            Integer num = j7Var.d;
            if (num != null) {
                a9Var.g = num.intValue();
            }
            Integer num2 = j7Var.e;
            if (num2 != null) {
                a9Var.e = num2.intValue();
            }
            Integer num3 = j7Var.f;
            if (num3 != null) {
                a9Var.d = num3.intValue();
            }
            Integer num4 = j7Var.g;
            if (num4 != null) {
                a9Var.f = num4.intValue();
            }
            Long l = j7Var.h;
            if (l != null) {
                a9Var.c = TimeUnit.MILLISECONDS.toSeconds(l.longValue());
            }
            String str = j7Var.i;
            if (str != null) {
                if (kotlin.jvm.internal.k.a(str, "gps")) {
                    a9Var.h = 1;
                } else if (kotlin.jvm.internal.k.a(str, "network")) {
                    a9Var.h = 2;
                }
            }
            String str2 = j7Var.j;
            if (str2 != null) {
                a9Var.i = str2;
            }
        }
        return a9Var;
    }
}
