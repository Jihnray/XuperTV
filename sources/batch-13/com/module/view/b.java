package com.module.view;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.module.R;
import ia.l;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends Handler {
    final /* synthetic */ MFInfoBar a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b(Looper looper, MFInfoBar mFInfoBar) {
        super(looper);
        this.a = mFInfoBar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        k.f(message, "msg");
        if (message.what == this.a.b) {
            MFInfoBar.E(this.a);
            if (l.P0.a()) {
                return;
            }
            ((ThumbnailSeekBar) this.a.z(R.id.mSeekBar)).e();
            this.a.U();
            this.a.setSettingVisibility(false);
        }
    }
}
