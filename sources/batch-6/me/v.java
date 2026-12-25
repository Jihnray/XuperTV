package me;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ud.y;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class v extends u {

    static final class a extends kotlin.jvm.internal.l implements ee.p<CharSequence, Integer, td.l<? extends Integer, ? extends Integer>> {
        final /* synthetic */ char[] e;
        final /* synthetic */ boolean f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(char[] cArr, boolean z) {
            super(2);
            this.e = cArr;
            this.f = z;
        }

        public final td.l<Integer, Integer> b(CharSequence charSequence, int i) {
            kotlin.jvm.internal.k.f(charSequence, "$this$$receiver");
            int iD = v.D(charSequence, this.e, i, this.f);
            if (iD < 0) {
                return null;
            }
            return td.q.a(Integer.valueOf(iD), 1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return b((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.p<CharSequence, Integer, td.l<? extends Integer, ? extends Integer>> {
        final /* synthetic */ List<String> e;
        final /* synthetic */ boolean f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<String> list, boolean z) {
            super(2);
            this.e = list;
            this.f = z;
        }

        public final td.l<Integer, Integer> b(CharSequence charSequence, int i) {
            kotlin.jvm.internal.k.f(charSequence, "$this$$receiver");
            td.l lVarU = v.u(charSequence, this.e, i, this.f, false);
            if (lVarU != null) {
                return td.q.a(lVarU.c(), Integer.valueOf(((String) lVarU.d()).length()));
            }
            return null;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return b((CharSequence) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final td.l<Integer, String> u(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        Object next;
        String str;
        Object next2;
        String str2;
        if (!z && collection.size() == 1) {
            String str3 = (String) ud.j.M(collection);
            int iC = !z2 ? C(charSequence, str3, i, false, 4, null) : H(charSequence, str3, i, false, 4, null);
            if (iC < 0) {
                return null;
            }
            return td.q.a(Integer.valueOf(iC), str3);
        }
        je.a cVar = !z2 ? new je.c(je.d.a(i, 0), charSequence.length()) : je.d.g(je.d.d(i, w(charSequence)), 0);
        if (charSequence instanceof String) {
            int iE = cVar.e();
            int iF = cVar.f();
            int iH = cVar.h();
            if ((iH > 0 && iE <= iF) || (iH < 0 && iF <= iE)) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        str2 = (String) next2;
                    } while (!u.k(str2, 0, (String) charSequence, iE, str2.length(), z));
                    String str4 = (String) next2;
                    if (str4 != null) {
                        return td.q.a(Integer.valueOf(iE), str4);
                    }
                    if (iE != iF) {
                        iE += iH;
                    }
                }
            }
        } else {
            int iE2 = cVar.e();
            int iF2 = cVar.f();
            int iH2 = cVar.h();
            if ((iH2 > 0 && iE2 <= iF2) || (iH2 < 0 && iF2 <= iE2)) {
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        str = (String) next;
                    } while (!N(str, 0, charSequence, iE2, str.length(), z));
                    String str5 = (String) next;
                    if (str5 != null) {
                        return td.q.a(Integer.valueOf(iE2), str5);
                    }
                    if (iE2 != iF2) {
                        iE2 += iH2;
                    }
                }
            }
        }
        return null;
    }

    private static final int z(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        je.a cVar = !z2 ? new je.c(je.d.a(i, 0), je.d.d(i2, charSequence.length())) : je.d.g(je.d.d(i, w(charSequence)), je.d.a(i2, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iE = cVar.e();
            int iF = cVar.f();
            int iH = cVar.h();
            if ((iH <= 0 || iE > iF) && (iH >= 0 || iF > iE)) {
                return -1;
            }
            while (!u.k((String) charSequence2, 0, (String) charSequence, iE, charSequence2.length(), z)) {
                if (iE == iF) {
                    return -1;
                }
                iE += iH;
            }
            return iE;
        }
        int iE2 = cVar.e();
        int iF2 = cVar.f();
        int iH2 = cVar.h();
        if ((iH2 <= 0 || iE2 > iF2) && (iH2 >= 0 || iF2 > iE2)) {
            return -1;
        }
        while (!N(charSequence2, 0, charSequence, iE2, charSequence2.length(), z)) {
            if (iE2 == iF2) {
                return -1;
            }
            iE2 += iH2;
        }
        return iE2;
    }

    static /* synthetic */ int A(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return z(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ int B(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return x(charSequence, c, i, z);
    }

    public static /* synthetic */ int C(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return y(charSequence, str, i, z);
    }

    public static final int D(CharSequence charSequence, char[] cArr, int i, boolean z) {
        boolean z2;
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        kotlin.jvm.internal.k.f(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(ud.d.n(cArr), i);
        }
        y yVarI = new je.c(je.d.a(i, 0), w(charSequence)).i();
        while (yVarI.hasNext()) {
            int iA = yVarI.a();
            char cCharAt = charSequence.charAt(iA);
            int length = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z2 = false;
                    break;
                }
                if (c.f(cArr[i2], cCharAt, z)) {
                    z2 = true;
                    break;
                }
                i2++;
            }
            if (z2) {
                return iA;
            }
        }
        return -1;
    }

    public static final int E(CharSequence charSequence, char c, int i, boolean z) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? I(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static final int F(CharSequence charSequence, String str, int i, boolean z) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        kotlin.jvm.internal.k.f(str, "string");
        return (z || !(charSequence instanceof String)) ? z(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    public static /* synthetic */ int G(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = w(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return E(charSequence, c, i, z);
    }

    public static /* synthetic */ int H(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = w(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return F(charSequence, str, i, z);
    }

    public static final int I(CharSequence charSequence, char[] cArr, int i, boolean z) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        kotlin.jvm.internal.k.f(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(ud.d.n(cArr), i);
        }
        for (int iD = je.d.d(i, w(charSequence)); -1 < iD; iD--) {
            char cCharAt = charSequence.charAt(iD);
            boolean z2 = false;
            for (char c : cArr) {
                if (c.f(c, cCharAt, z)) {
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                return iD;
            }
        }
        return -1;
    }

    static /* synthetic */ le.b L(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return J(charSequence, cArr, i, z, i2);
    }

    static /* synthetic */ le.b M(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return K(charSequence, strArr, i, z, i2);
    }

    public static final boolean N(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        kotlin.jvm.internal.k.f(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!c.f(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static final void O(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    public static final List<String> P(CharSequence charSequence, char[] cArr, boolean z, int i) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        kotlin.jvm.internal.k.f(cArr, "delimiters");
        if (cArr.length == 1) {
            return R(charSequence, String.valueOf(cArr[0]), z, i);
        }
        Iterable iterableE = le.j.e(L(charSequence, cArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(ud.j.m(iterableE, 10));
        Iterator it = iterableE.iterator();
        while (it.hasNext()) {
            arrayList.add(U(charSequence, (je.c) it.next()));
        }
        return arrayList;
    }

    public static final List<String> Q(CharSequence charSequence, String[] strArr, boolean z, int i) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        kotlin.jvm.internal.k.f(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (!(str.length() == 0)) {
                return R(charSequence, str, z, i);
            }
        }
        Iterable iterableE = le.j.e(M(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(ud.j.m(iterableE, 10));
        Iterator it = iterableE.iterator();
        while (it.hasNext()) {
            arrayList.add(U(charSequence, (je.c) it.next()));
        }
        return arrayList;
    }

    public static /* synthetic */ List S(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return P(charSequence, cArr, z, i);
    }

    public static /* synthetic */ List T(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return Q(charSequence, strArr, z, i);
    }

    public static final String U(CharSequence charSequence, je.c cVar) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        kotlin.jvm.internal.k.f(cVar, "range");
        return charSequence.subSequence(cVar.o().intValue(), cVar.m().intValue() + 1).toString();
    }

    public static final String V(String str, char c, String str2) {
        kotlin.jvm.internal.k.f(str, "<this>");
        kotlin.jvm.internal.k.f(str2, "missingDelimiterValue");
        int iB = B(str, c, 0, false, 6, null);
        if (iB == -1) {
            return str2;
        }
        String strSubstring = str.substring(iB + 1, str.length());
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String W(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "<this>");
        kotlin.jvm.internal.k.f(str2, "delimiter");
        kotlin.jvm.internal.k.f(str3, "missingDelimiterValue");
        int iC = C(str, str2, 0, false, 6, null);
        if (iC == -1) {
            return str3;
        }
        String strSubstring = str.substring(iC + str2.length(), str.length());
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String X(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return V(str, c, str2);
    }

    public static /* synthetic */ String Y(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return W(str, str2, str3);
    }

    public static final String Z(String str, char c, String str2) {
        kotlin.jvm.internal.k.f(str, "<this>");
        kotlin.jvm.internal.k.f(str2, "missingDelimiterValue");
        int iG = G(str, c, 0, false, 6, null);
        if (iG == -1) {
            return str2;
        }
        String strSubstring = str.substring(iG + 1, str.length());
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String a0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return Z(str, c, str2);
    }

    public static final String b0(String str, char c, String str2) {
        kotlin.jvm.internal.k.f(str, "<this>");
        kotlin.jvm.internal.k.f(str2, "missingDelimiterValue");
        int iB = B(str, c, 0, false, 6, null);
        if (iB == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iB);
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String c0(String str, String str2, String str3) {
        kotlin.jvm.internal.k.f(str, "<this>");
        kotlin.jvm.internal.k.f(str2, "delimiter");
        kotlin.jvm.internal.k.f(str3, "missingDelimiterValue");
        int iC = C(str, str2, 0, false, 6, null);
        if (iC == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iC);
        kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String d0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return b0(str, c, str2);
    }

    public static /* synthetic */ String e0(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return c0(str, str2, str3);
    }

    public static CharSequence f0(CharSequence charSequence) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = me.b.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static final boolean q(CharSequence charSequence, char c, boolean z) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        return B(charSequence, c, 0, z, 2, null) >= 0;
    }

    public static boolean r(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        kotlin.jvm.internal.k.f(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (C(charSequence, (String) charSequence2, 0, z, 2, null) >= 0) {
                return true;
            }
        } else if (A(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean s(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return q(charSequence, c, z);
    }

    public static /* synthetic */ boolean t(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return r(charSequence, charSequence2, z);
    }

    public static final je.c v(CharSequence charSequence) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        return new je.c(0, charSequence.length() - 1);
    }

    public static final int w(CharSequence charSequence) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int x(CharSequence charSequence, char c, int i, boolean z) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? D(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static final int y(CharSequence charSequence, String str, int i, boolean z) {
        kotlin.jvm.internal.k.f(charSequence, "<this>");
        kotlin.jvm.internal.k.f(str, "string");
        return (z || !(charSequence instanceof String)) ? A(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    private static final le.b<je.c> J(CharSequence charSequence, char[] cArr, int i, boolean z, int i2) {
        O(i2);
        return new e(charSequence, i, i2, new a(cArr, z));
    }

    private static final le.b<je.c> K(CharSequence charSequence, String[] strArr, int i, boolean z, int i2) {
        O(i2);
        return new e(charSequence, i, i2, new b(ud.d.a(strArr), z));
    }

    private static final List<String> R(CharSequence charSequence, String str, boolean z, int i) {
        boolean z2;
        O(i);
        int length = 0;
        int iY = y(charSequence, str, 0, z);
        if (iY != -1 && i != 1) {
            if (i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int iD = 10;
            if (z2) {
                iD = je.d.d(i, 10);
            }
            ArrayList arrayList = new ArrayList(iD);
            do {
                arrayList.add(charSequence.subSequence(length, iY).toString());
                length = str.length() + iY;
                if (z2 && arrayList.size() == i - 1) {
                    break;
                }
                iY = y(charSequence, str, length, z);
            } while (iY != -1);
            arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
            return arrayList;
        }
        return ud.j.b(charSequence.toString());
    }
}
