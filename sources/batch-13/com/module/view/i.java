package com.module.view;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.TextView;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i extends Handler {
    final /* synthetic */ VodSelectionView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(VodSelectionView vodSelectionView, Looper looper) {
        super(looper);
        this.a = vodSelectionView;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        k.f(message, "msg");
        if (message.what == this.a.a) {
            Object obj = message.obj;
            k.d(obj, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) obj).setSelected(true);
        }
    }
}
