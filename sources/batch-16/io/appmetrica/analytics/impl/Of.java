package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Base64;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Of implements uo {
    public final byte[] a(O8 o8, lh lhVar) {
        if (!TextUtils.isEmpty(o8.b)) {
            try {
                byte[] bArrDecode = Base64.decode(o8.b, 0);
                C0031og c0031og = (bArrDecode == null || bArrDecode.length == 0) ? null : new C0031og(bArrDecode);
                Wf wf = new Wf();
                String str = c0031og.a;
                wf.a = str == null ? new byte[0] : str.getBytes();
                wf.c = c0031og.b;
                wf.b = c0031og.c;
                int iOrdinal = c0031og.d.ordinal();
                int i = 1;
                if (iOrdinal != 1) {
                    i = 2;
                    if (iOrdinal != 2) {
                        i = 0;
                    }
                }
                wf.d = i;
                return MessageNano.toByteArray(wf);
            } catch (Throwable unused) {
            }
        }
        return new byte[0];
    }
}
