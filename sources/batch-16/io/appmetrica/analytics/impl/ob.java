package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ob implements Function, Consumer {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final kb apply(File file) {
        String strA = Ka.a(file);
        if (!TextUtils.isEmpty(strA)) {
            try {
                return new kb(strA);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final void consume(File file) {
        try {
            file.delete();
        } catch (Throwable unused) {
        }
    }
}
