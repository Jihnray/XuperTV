package ud;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class h extends g {
    public static final <T> boolean g(T[] tArr, T t) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        return j(tArr, t) >= 0;
    }

    public static final <T> int h(T[] tArr) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        return tArr.length - 1;
    }

    public static <T> T i(T[] tArr, int i) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        if (i < 0 || i > h(tArr)) {
            return null;
        }
        return tArr[i];
    }

    public static final <T> int j(T[] tArr, T t) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        int i = 0;
        if (t == null) {
            int length = tArr.length;
            while (i < length) {
                if (tArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i < length2) {
            if (kotlin.jvm.internal.k.a(t, tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T, A extends Appendable> A k(T[] tArr, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, ee.l<? super T, ? extends CharSequence> lVar) throws IOException {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        kotlin.jvm.internal.k.f(a, "buffer");
        kotlin.jvm.internal.k.f(charSequence, "separator");
        kotlin.jvm.internal.k.f(charSequence2, "prefix");
        kotlin.jvm.internal.k.f(charSequence3, "postfix");
        kotlin.jvm.internal.k.f(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (T t : tArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            me.l.a(a, t, lVar);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static <T> String l(T[] tArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, ee.l<? super T, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        kotlin.jvm.internal.k.f(charSequence, "separator");
        kotlin.jvm.internal.k.f(charSequence2, "prefix");
        kotlin.jvm.internal.k.f(charSequence3, "postfix");
        kotlin.jvm.internal.k.f(charSequence4, "truncated");
        String string = ((StringBuilder) k(tArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, lVar)).toString();
        kotlin.jvm.internal.k.e(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public static /* synthetic */ String m(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, ee.l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        return l(objArr, charSequence, charSequence5, charSequence6, i3, charSequence7, lVar);
    }

    public static char n(char[] cArr) {
        kotlin.jvm.internal.k.f(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static <T> T o(T[] tArr) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static final <C extends Collection<? super Integer>> C p(int[] iArr, C c) {
        kotlin.jvm.internal.k.f(iArr, "<this>");
        kotlin.jvm.internal.k.f(c, "destination");
        for (int i : iArr) {
            c.add(Integer.valueOf(i));
        }
        return c;
    }

    public static final <T, C extends Collection<? super T>> C q(T[] tArr, C c) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        kotlin.jvm.internal.k.f(c, "destination");
        for (T t : tArr) {
            c.add(t);
        }
        return c;
    }

    public static HashSet<Integer> r(int[] iArr) {
        kotlin.jvm.internal.k.f(iArr, "<this>");
        return (HashSet) p(iArr, new HashSet(b0.a(iArr.length)));
    }

    public static <T> HashSet<T> s(T[] tArr) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        return (HashSet) q(tArr, new HashSet(b0.a(tArr.length)));
    }

    public static List<Integer> t(int[] iArr) {
        kotlin.jvm.internal.k.f(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? v(iArr) : k.b(Integer.valueOf(iArr[0]));
        }
        return l.e();
    }

    public static <T> List<T> u(T[] tArr) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? w(tArr) : k.b(tArr[0]);
        }
        return l.e();
    }

    public static final List<Integer> v(int[] iArr) {
        kotlin.jvm.internal.k.f(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static final <T> List<T> w(T[] tArr) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        return new ArrayList(l.d(tArr));
    }

    public static final <T> Set<T> x(T[] tArr) {
        kotlin.jvm.internal.k.f(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? (Set) q(tArr, new LinkedHashSet(b0.a(tArr.length))) : g0.a(tArr[0]);
        }
        return h0.b();
    }
}
