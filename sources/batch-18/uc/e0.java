package uc;

import android.os.MessageQueue;
import com.vod.ui.activity.KidsCategoryActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e0 implements MessageQueue.IdleHandler {
    public final /* synthetic */ KidsCategoryActivity a;

    public /* synthetic */ e0(KidsCategoryActivity kidsCategoryActivity) {
        this.a = kidsCategoryActivity;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        return KidsCategoryActivity.U5(this.a);
    }
}
