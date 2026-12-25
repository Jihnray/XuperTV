package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Nm extends Sm {
    public final IBinaryDataHelper a(Context context) {
        return C0026oa.I.B().b(context);
    }

    public final IBinaryDataHelper b(Context context) {
        IBinaryDataHelper iBinaryDataHelperA;
        C0281zk c0281zkB = C0026oa.I.B();
        synchronized (c0281zkB) {
            iBinaryDataHelperA = c0281zkB.a(context);
        }
        return iBinaryDataHelperA;
    }

    public final ProtobufStateStorage a(Context context, IBinaryDataHelper iBinaryDataHelper) {
        byte[] bArrA;
        byte[] bArrA2;
        C0266z3 c0266z3 = new C0266z3();
        try {
            bArrA = hj.a(context.getPackageName());
        } catch (Throwable unused) {
            bArrA = new byte[16];
        }
        try {
            bArrA2 = hj.a(new StringBuilder(context.getPackageName()).reverse().toString());
        } catch (Throwable unused2) {
            bArrA2 = new byte[16];
        }
        return new Nf("clids_info", iBinaryDataHelper, new B8(c0266z3, new AESEncrypter("AES/CBC/PKCS5Padding", bArrA, bArrA2)), new C0149u3());
    }
}
