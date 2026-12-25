package uc;

import android.os.MessageQueue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class q1 implements MessageQueue.IdleHandler {
    public final /* synthetic */ v1 a;

    public /* synthetic */ q1(v1 v1Var) {
        this.a = v1Var;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        return v1.W5(this.a);
    }
}
