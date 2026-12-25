package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ta, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0132ta extends D2 {
    public final Nn a(String str) {
        int length = 0;
        if (str != null) {
            int length2 = str.length();
            int i = ((D2) this).a;
            if (length2 > i) {
                String strSubstring = str.substring(0, i);
                length = str.getBytes().length - strSubstring.getBytes().length;
                str = strSubstring;
            }
        }
        return new Nn(str, new b3(length));
    }

    public C0132ta(int i) {
        super(i);
    }
}
