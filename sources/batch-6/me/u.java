package me;

import java.util.Collection;
import java.util.Iterator;
import ud.y;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class u extends t {
    public static int e(String str, String str2, boolean z) {
        kotlin.jvm.internal.k.f(str, "<this>");
        kotlin.jvm.internal.k.f(str2, "other");
        return z ? str.compareToIgnoreCase(str2) : str.compareTo(str2);
    }

    public static boolean f(String str, String str2, boolean z) {
        kotlin.jvm.internal.k.f(str, "<this>");
        kotlin.jvm.internal.k.f(str2, "suffix");
        return !z ? str.endsWith(str2) : k(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean g(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return f(str, str2, z);
    }

    public static boolean h(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static /* synthetic */ boolean i(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return h(str, str2, z);
    }

    public static boolean j(CharSequence charSequence) {
        boolean z;
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable iterableV = v.v(charSequence);
        if ((iterableV instanceof Collection) && ((Collection) iterableV).isEmpty()) {
            z = true;
        } else {
            Iterator it = iterableV.iterator();
            while (it.hasNext()) {
                if (!b.c(charSequence.charAt(((y) it).a()))) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    public static final boolean k(String str, int i, String str2, int i2, int i3, boolean z) {
        kotlin.jvm.internal.k.f(str, "<this>");
        kotlin.jvm.internal.k.f(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static final String l(String str, String str2, String str3, boolean z) {
        kotlin.jvm.internal.k.f(str, "<this>");
        kotlin.jvm.internal.k.f(str2, "oldValue");
        kotlin.jvm.internal.k.f(str3, "newValue");
        int i = 0;
        int iY = v.y(str, str2, 0, z);
        if (iY < 0) {
            return str;
        }
        int length = str2.length();
        int iA = je.d.a(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iY);
            sb.append(str3);
            i = iY + length;
            if (iY >= str.length()) {
                break;
            }
            iY = v.y(str, str2, iY + iA, z);
        } while (iY > 0);
        sb.append((CharSequence) str, i, str.length());
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static /* synthetic */ String m(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return l(str, str2, str3, z);
    }

    public static boolean n(String str, String str2, boolean z) {
        kotlin.jvm.internal.k.f(str, "<this>");
        kotlin.jvm.internal.k.f(str2, "prefix");
        return !z ? str.startsWith(str2) : k(str, 0, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean o(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return n(str, str2, z);
    }
}
