package io.appmetrica.analytics.impl;

import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ce implements InterfaceC0035l2 {
    public final int a = 10;
    public final int b = 13;
    public final me.j c = new me.j("^[0-9()\\-+\\s]+$");

    @Override // io.appmetrica.analytics.impl.InterfaceC0035l2
    public final String a(String str) throws IOException {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        int length2 = string.length();
        Character chH0 = me.l.h0(str);
        Character chH1 = me.l.h0(string);
        if (length2 < this.a || length2 > this.b || ((chH1 != null && chH1.charValue() == '0') || !this.c.c(str))) {
            return null;
        }
        if (length2 == 10 && (chH0 == null || chH0.charValue() != '+')) {
            return "7".concat(string);
        }
        if (length2 == 11) {
            if (chH0 != null && chH0.charValue() == '+' && chH1 != null && chH1.charValue() == '8') {
                return null;
            }
            if (chH1 != null && chH1.charValue() == '8') {
                return "7" + string.substring(1);
            }
        }
        if (length2 < 12 || chH0 == null || chH0.charValue() != '+' || chH1 == null || chH1.charValue() != '7') {
            return string;
        }
        return null;
    }
}
