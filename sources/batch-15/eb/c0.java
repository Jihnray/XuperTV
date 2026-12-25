package eb;

import android.text.TextUtils;
import android.util.Pair;
import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c0 {
    public static final c0 a;
    private static final String b;
    private static String c;
    private static String d;
    private static boolean e;
    private static String f;

    private c0() {
    }

    private final char a(int i) {
        if (i < 0 || i > 255) {
            return (char) 0;
        }
        return (char) i;
    }

    static {
        c0 c0Var = new c0();
        a = c0Var;
        b = c0Var.getClass().getSimpleName();
        c = "";
        d = "";
        f = "";
    }

    private final String e(String str) {
        String str2 = "";
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            StringBuilder sb = new StringBuilder();
            int i3 = i + 1;
            String strSubstring = str.substring(i, i3);
            kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            i += 2;
            String strSubstring2 = str.substring(i3, i);
            kotlin.jvm.internal.k.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring2);
            String string = sb.toString();
            if (!TextUtils.isEmpty(string)) {
                i2 = Integer.parseInt(string, 16);
            }
            str2 = str2 + a(i2);
        }
        return str2;
    }

    public final String b(String str) {
        kotlin.jvm.internal.k.f(str, "str");
        char[] charArray = str.toCharArray();
        kotlin.jvm.internal.k.e(charArray, "this as java.lang.String).toCharArray()");
        StringBuffer stringBuffer = new StringBuffer();
        for (char c2 : charArray) {
            stringBuffer.append(Integer.toHexString(c2));
        }
        String string = stringBuffer.toString();
        kotlin.jvm.internal.k.e(string, "hex.toString()");
        return string;
    }

    public final String c(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "user");
        kotlin.jvm.internal.k.f(str2, "pwd");
        String strB = b(str);
        String strA = m2.j.a(str2);
        kotlin.jvm.internal.k.e(strA, "encryptpwd");
        String strA2 = m2.j.a(e(strA) + strB);
        kotlin.jvm.internal.k.e(strA2, "MD5(hexchar2bin_encryptpwd + userto16)");
        return strA2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ce */
    public final Pair<String, String> d() {
        String strC;
        String str;
        String str2 = "";
        try {
            str = "v3";
            if (TextUtils.isEmpty(d) || TextUtils.isEmpty(c)) {
                String strA = gf.a.a();
                if (TextUtils.isEmpty(strA) || strA.length() <= 4) {
                    str = "";
                } else {
                    kotlin.jvm.internal.k.e(strA, "helloVersion");
                    String strSubstring = strA.substring(4, strA.length());
                    kotlin.jvm.internal.k.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    kotlin.jvm.internal.k.e(strSubstring, "helloVersion");
                    int i = Integer.parseInt(me.l.m(strSubstring, ".", "", false, 4, null));
                    if (i > 100) {
                        gf.b bVar = new gf.b();
                        String strA2 = gf.b.a();
                        if (!TextUtils.isEmpty(strA2)) {
                            kotlin.jvm.internal.k.e(strA2, "authenticationInfo");
                            str2 = "v2";
                            if (i > 104) {
                                try {
                                    e = true;
                                } catch (Exception unused) {
                                    str2 = "v3";
                                    strC = strA2;
                                    str = str2;
                                    str2 = strC;
                                }
                            } else {
                                try {
                                    e = false;
                                    str = "v2";
                                } catch (Exception unused2) {
                                    strC = strA2;
                                    str = str2;
                                    str2 = strC;
                                }
                            }
                            str2 = strA2;
                        } else if (bVar.d() != null) {
                            gf.b.a aVarD = bVar.d();
                            if (TextUtils.isEmpty(aVarD.a) || TextUtils.isEmpty(aVarD.b)) {
                                str = "";
                            } else {
                                String str3 = aVarD.a;
                                String str4 = aVarD.b;
                                if (TextUtils.isEmpty("")) {
                                    c0 c0Var = a;
                                    kotlin.jvm.internal.k.e(str3, "user");
                                    kotlin.jvm.internal.k.e(str4, "pwd");
                                    strC = c0Var.c(str3, str4);
                                    str2 = "v1";
                                    str = str2;
                                    str2 = strC;
                                } else {
                                    str = "";
                                }
                            }
                        } else {
                            str = "";
                        }
                    } else {
                        str = "";
                    }
                }
            } else {
                strC = d;
                try {
                    str2 = c;
                    if (kotlin.jvm.internal.k.a(str2, "v3") && !e) {
                        e = true;
                    }
                } catch (Exception unused3) {
                }
                str = str2;
                str2 = strC;
            }
        } catch (Exception unused4) {
            strC = str2;
        }
        return new Pair<>(str, TextUtils.isEmpty(str2) ? CellularNetworkTypeExtractor.UNKNOWN_NETWORK_TYPE_VALUE : me.l.f0(str2).toString());
    }

    public final boolean f() {
        return e;
    }
}
