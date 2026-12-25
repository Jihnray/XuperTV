package me;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class j implements Serializable {
    public static final a b = new a(null);
    private final Pattern a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public j(Pattern pattern) {
        kotlin.jvm.internal.k.f(pattern, "nativePattern");
        this.a = pattern;
    }

    public static /* synthetic */ h b(j jVar, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return jVar.a(charSequence, i);
    }

    public final h a(CharSequence charSequence, int i) {
        kotlin.jvm.internal.k.f(charSequence, "input");
        Matcher matcher = this.a.matcher(charSequence);
        kotlin.jvm.internal.k.e(matcher, "nativePattern.matcher(input)");
        return k.d(matcher, i, charSequence);
    }

    public final boolean c(CharSequence charSequence) {
        kotlin.jvm.internal.k.f(charSequence, "input");
        return this.a.matcher(charSequence).matches();
    }

    public final String d(CharSequence charSequence, ee.l<? super h, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.k.f(charSequence, "input");
        kotlin.jvm.internal.k.f(lVar, "transform");
        int iIntValue = 0;
        h hVarB = b(this, charSequence, 0, 2, null);
        if (hVarB == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, iIntValue, hVarB.b().o().intValue());
            sb.append((CharSequence) lVar.invoke(hVarB));
            iIntValue = hVarB.b().m().intValue() + 1;
            hVarB = hVarB.next();
            if (iIntValue >= length) {
                break;
            }
        } while (hVarB != null);
        if (iIntValue < length) {
            sb.append(charSequence, iIntValue, length);
        }
        String string = sb.toString();
        kotlin.jvm.internal.k.e(string, "sb.toString()");
        return string;
    }

    public final String e(CharSequence charSequence, String str) {
        kotlin.jvm.internal.k.f(charSequence, "input");
        kotlin.jvm.internal.k.f(str, "replacement");
        String strReplaceAll = this.a.matcher(charSequence).replaceAll(str);
        kotlin.jvm.internal.k.e(strReplaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return strReplaceAll;
    }

    public final List<String> f(CharSequence charSequence, int i) {
        kotlin.jvm.internal.k.f(charSequence, "input");
        v.O(i);
        Matcher matcher = this.a.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return ud.j.b(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? je.d.d(i, 10) : 10);
        int i2 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.a.toString();
        kotlin.jvm.internal.k.e(string, "nativePattern.toString()");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(String str) {
        kotlin.jvm.internal.k.f(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        kotlin.jvm.internal.k.e(patternCompile, "compile(pattern)");
        this(patternCompile);
    }
}
