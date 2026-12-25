package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0200w8 implements l2 {
    public final int a = 5;
    public final int b = 100;
    public final int c = 255;
    public final int d = 2;
    public final int e = 63;
    public final int f = 1;
    public final int g = 2;
    public final int h = 1;
    public final int i = 64;
    public final me.j j = new me.j("^[a-zA-Z0-9'!#$%&*+-/=?^_`{|}~]+$");
    public final me.j k = new me.j("(?:^|\\.)(?:(ya\\.ru)|(?:yandex)\\.(\\w+|com?\\.\\w+))$");
    public final List l = ud.j.h(new String[]{"ru", "by", "kz", "az", "kg", "lv", "md", "tj", "tm", "uz", "ee", "fr", "lt", "com", "co.il", "com.ge", "com.am", "com.tr", "com.ru"});
    public final String m = "yandex.ru";
    public final String n = "gmail.com";
    public final String o = "googlemail.com";

    /* JADX WARN: Code duplicated, block: B:103:0x01df */
    /* JADX WARN: Code duplicated, block: B:108:0x01ea */
    /* JADX WARN: Code duplicated, block: B:111:0x0145 */
    /* JADX WARN: Code duplicated, block: B:113:0x01bf */
    /* JADX WARN: Code duplicated, block: B:115:0x01ee */
    /* JADX WARN: Code duplicated, block: B:116:? */
    /* JADX WARN: Code duplicated, block: B:130:? */
    /* JADX WARN: Code duplicated, block: B:56:0x00df */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:64:0x0108 */
    /* JADX WARN: Code duplicated, block: B:67:0x0112 */
    /* JADX WARN: Code duplicated, block: B:72:0x012e */
    /* JADX WARN: Code duplicated, block: B:77:0x013b */
    /* JADX WARN: Code duplicated, block: B:81:0x0159 */
    /* JADX WARN: Code duplicated, block: B:83:0x016f */
    /* JADX WARN: Code duplicated, block: B:86:0x0178 */
    /* JADX WARN: Code duplicated, block: B:91:0x0188 */
    /* JADX WARN: Code duplicated, block: B:92:0x0197 */
    /* JADX WARN: Code duplicated, block: B:94:0x019f */
    /* JADX WARN: Code duplicated, block: B:97:0x01b4 */
    /* JADX WARN: Code duplicated, block: B:99:0x01bc */
    public final String a(String str) {
        Character chJ0;
        List listT;
        List listU;
        Iterator it;
        String str2;
        int i;
        String strM;
        me.h hVarB;
        int length;
        int i2;
        String str3;
        String str4;
        String lowerCase = new me.j("^\\++").e(me.l.f0(str).toString(), "").toLowerCase(Locale.ROOT);
        int iG = me.l.G(lowerCase, '@', 0, false, 6, null);
        if (iG == -1) {
            return null;
        }
        String strSubstring = lowerCase.substring(0, iG);
        String strSubstring2 = lowerCase.substring(iG + 1);
        int length2 = strSubstring.length();
        if (length2 >= this.h && length2 <= this.i) {
            List<String> listS = me.l.S(strSubstring, new char[]{'.'}, false, 0, 6, null);
            if (!(listS instanceof Collection) || !listS.isEmpty()) {
                for (String str5 : listS) {
                    int length3 = str5.length();
                    if (length3 >= this.h) {
                        Character chH0 = me.l.h0(str5);
                        if (chH0 != null && chH0.charValue() == '\"' && (chJ0 = me.l.j0(str5)) != null && chJ0.charValue() == '\"' && length3 > 2) {
                            int i3 = 1;
                            while (true) {
                                int i4 = i3 + 2;
                                if (i4 >= str5.length()) {
                                    break;
                                }
                                char cCharAt = str5.charAt(i3);
                                if (cCharAt >= ' ' && cCharAt != '\"' && cCharAt <= '~') {
                                    if (cCharAt == '\\') {
                                        if (i4 != str5.length()) {
                                            i3++;
                                            if (str5.charAt(i3) < ' ') {
                                            }
                                        }
                                    }
                                    i3++;
                                }
                            }
                        } else if (!this.j.c(str5)) {
                        }
                    }
                }
                if (strSubstring2.length() <= this.c) {
                    listT = me.l.T(strSubstring2, new String[]{"."}, false, 0, 6, null);
                    if (listT.size() >= this.d) {
                        listU = ud.j.u(listT, 1);
                        if ((listU instanceof Collection) || !listU.isEmpty()) {
                            it = listU.iterator();
                            while (it.hasNext()) {
                                if (!b((String) it.next())) {
                                }
                            }
                            str2 = (String) ud.j.H(listT);
                            if (str2.length() >= this.g && b(str2)) {
                                for (i = 0; i < str2.length(); i++) {
                                    if (!Character.isDigit(str2.charAt(i))) {
                                        strM = me.l.m(strSubstring2, this.o, this.n, false, 4, null);
                                        hVarB = me.j.b(this.k, strM, 0, 2, null);
                                        if (hVarB != null) {
                                            List listA = hVarB.a();
                                            String str6 = (String) listA.get(1);
                                            str4 = (String) listA.get(2);
                                            if (str4.length() > 0 ? str6.length() > 0 : this.l.contains(str4)) {
                                            }
                                        }
                                        if (kotlin.jvm.internal.k.a(strM, this.m)) {
                                            strSubstring = me.l.m(strSubstring, ".", "-", false, 4, null);
                                        } else if (kotlin.jvm.internal.k.a(strM, this.n)) {
                                            strSubstring = me.l.m(strSubstring, ".", "", false, 4, null);
                                        }
                                        length = strSubstring.length();
                                        for (i2 = 0; i2 < length; i2++) {
                                            if (strSubstring.charAt(i2) != '+') {
                                                strSubstring = strSubstring.substring(0, i2);
                                                break;
                                            }
                                        }
                                        str3 = strSubstring + '@' + strM;
                                        if (str3.length() >= this.a || str3.length() > this.b) {
                                            return null;
                                        }
                                        return str3;
                                    }
                                }
                            }
                        } else {
                            str2 = (String) ud.j.H(listT);
                            if (str2.length() >= this.g) {
                                while (i < str2.length()) {
                                    if (!Character.isDigit(str2.charAt(i))) {
                                        strM = me.l.m(strSubstring2, this.o, this.n, false, 4, null);
                                        hVarB = me.j.b(this.k, strM, 0, 2, null);
                                        if (hVarB != null) {
                                            List listA2 = hVarB.a();
                                            String str7 = (String) listA2.get(1);
                                            str4 = (String) listA2.get(2);
                                            strM = str4.length() > 0 ? this.m : this.m;
                                        }
                                        if (kotlin.jvm.internal.k.a(strM, this.m)) {
                                            strSubstring = me.l.m(strSubstring, ".", "-", false, 4, null);
                                        } else if (kotlin.jvm.internal.k.a(strM, this.n)) {
                                            strSubstring = me.l.m(strSubstring, ".", "", false, 4, null);
                                        }
                                        length = strSubstring.length();
                                        while (i2 < length) {
                                            if (strSubstring.charAt(i2) != '+') {
                                                strSubstring = strSubstring.substring(0, i2);
                                                break;
                                            }
                                        }
                                        str3 = strSubstring + '@' + strM;
                                        if (str3.length() >= this.a) {
                                            return null;
                                        }
                                        return null;
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (strSubstring2.length() <= this.c) {
                listT = me.l.T(strSubstring2, new String[]{"."}, false, 0, 6, null);
                if (listT.size() >= this.d) {
                    listU = ud.j.u(listT, 1);
                    if (listU instanceof Collection) {
                        it = listU.iterator();
                        while (it.hasNext()) {
                            if (!b((String) it.next())) {
                            }
                        }
                        str2 = (String) ud.j.H(listT);
                        if (str2.length() >= this.g) {
                            while (i < str2.length()) {
                                if (!Character.isDigit(str2.charAt(i))) {
                                    strM = me.l.m(strSubstring2, this.o, this.n, false, 4, null);
                                    hVarB = me.j.b(this.k, strM, 0, 2, null);
                                    if (hVarB != null) {
                                        List listA3 = hVarB.a();
                                        String str8 = (String) listA3.get(1);
                                        str4 = (String) listA3.get(2);
                                        if (str4.length() > 0) {
                                        }
                                    }
                                    if (kotlin.jvm.internal.k.a(strM, this.m)) {
                                        strSubstring = me.l.m(strSubstring, ".", "-", false, 4, null);
                                    } else if (kotlin.jvm.internal.k.a(strM, this.n)) {
                                        strSubstring = me.l.m(strSubstring, ".", "", false, 4, null);
                                    }
                                    length = strSubstring.length();
                                    while (i2 < length) {
                                        if (strSubstring.charAt(i2) != '+') {
                                            strSubstring = strSubstring.substring(0, i2);
                                            break;
                                        }
                                    }
                                    str3 = strSubstring + '@' + strM;
                                    if (str3.length() >= this.a) {
                                        return null;
                                    }
                                    return null;
                                }
                            }
                        }
                    } else {
                        it = listU.iterator();
                        while (it.hasNext()) {
                            if (!b((String) it.next())) {
                            }
                        }
                        str2 = (String) ud.j.H(listT);
                        if (str2.length() >= this.g) {
                            while (i < str2.length()) {
                                if (!Character.isDigit(str2.charAt(i))) {
                                    strM = me.l.m(strSubstring2, this.o, this.n, false, 4, null);
                                    hVarB = me.j.b(this.k, strM, 0, 2, null);
                                    if (hVarB != null) {
                                        List listA4 = hVarB.a();
                                        String str9 = (String) listA4.get(1);
                                        str4 = (String) listA4.get(2);
                                        if (str4.length() > 0) {
                                        }
                                    }
                                    if (kotlin.jvm.internal.k.a(strM, this.m)) {
                                        strSubstring = me.l.m(strSubstring, ".", "-", false, 4, null);
                                    } else if (kotlin.jvm.internal.k.a(strM, this.n)) {
                                        strSubstring = me.l.m(strSubstring, ".", "", false, 4, null);
                                    }
                                    length = strSubstring.length();
                                    while (i2 < length) {
                                        if (strSubstring.charAt(i2) != '+') {
                                            strSubstring = strSubstring.substring(0, i2);
                                            break;
                                        }
                                    }
                                    str3 = strSubstring + '@' + strM;
                                    if (str3.length() >= this.a) {
                                        return null;
                                    }
                                    return null;
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final boolean b(String str) {
        if (str.length() > this.e || str.length() < this.f || !Character.isLetterOrDigit(me.l.g0(str)) || !Character.isLetterOrDigit(me.l.i0(str))) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '-') {
                return false;
            }
        }
        return true;
    }
}
