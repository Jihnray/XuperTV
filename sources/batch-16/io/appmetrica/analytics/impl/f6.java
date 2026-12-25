package io.appmetrica.analytics.impl;

import android.os.FileObserver;
import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f6 extends FileObserver {
    public final Consumer a;
    public final File b;
    public final ba c;

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        if (i != 8 || TextUtils.isEmpty(str)) {
            return;
        }
        Consumer consumer = this.a;
        ba baVar = this.c;
        File file = this.b;
        baVar.getClass();
        consumer.consume(new File(file, str));
    }

    public f6(File file, h6 h6Var, ba baVar) {
        super(file.getAbsolutePath(), 8);
        this.a = h6Var;
        this.b = file;
        this.c = baVar;
    }
}
