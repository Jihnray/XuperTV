package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Function;
import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Gd implements Function {
    public final Id a;
    public final Fd b;

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Function
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final String apply(File file) {
        byte[] bArrC;
        FileInputStream fileInputStream;
        try {
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                try {
                    fileInputStream = new FileInputStream(new File(absolutePath));
                    try {
                        bArrC = ce.a.c(fileInputStream);
                        mo.a(fileInputStream);
                    } catch (Throwable unused) {
                        mo.a(fileInputStream);
                        bArrC = null;
                    }
                } catch (Throwable unused2) {
                    fileInputStream = null;
                }
            } else {
                bArrC = null;
            }
            if (bArrC == null) {
                return null;
            }
            if (!(!(bArrC.length == 0))) {
                bArrC = null;
            }
            if (bArrC != null) {
                return Base64Utils.compressBase64(MessageNano.toByteArray(this.b.fromModel(new Ld(bArrC, this.a))));
            }
            return null;
        } catch (Throwable unused3) {
            return null;
        }
    }

    public Gd(Id id2, Fd fd2) {
        this.a = id2;
        this.b = fd2;
    }
}
