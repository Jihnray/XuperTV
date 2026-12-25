package yd;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f {
    private static final void a(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    public static final StackTraceElement d(a aVar) {
        String strC;
        kotlin.jvm.internal.k.f(aVar, "<this>");
        e eVarB = b(aVar);
        if (eVarB == null) {
            return null;
        }
        a(1, eVarB.v());
        int iC = c(aVar);
        int i = iC < 0 ? -1 : eVarB.l()[iC];
        String strB = h.a.b(aVar);
        if (strB == null) {
            strC = eVarB.c();
        } else {
            strC = strB + '/' + eVarB.c();
        }
        return new StackTraceElement(strC, eVarB.m(), eVarB.f(), i);
    }

    private static final e b(a aVar) {
        return (e) aVar.getClass().getAnnotation(e.class);
    }

    private static final int c(a aVar) {
        Integer num;
        int iIntValue;
        try {
            Field declaredField = aVar.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(aVar);
            if (obj instanceof Integer) {
                num = (Integer) obj;
            } else {
                num = null;
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            return iIntValue - 1;
        } catch (Exception unused) {
            return -1;
        }
    }
}
