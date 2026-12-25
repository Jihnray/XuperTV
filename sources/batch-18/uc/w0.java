package uc;

import android.os.MessageQueue;
import com.vod.ui.activity.VodCategoryActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class w0 implements MessageQueue.IdleHandler {
    public final /* synthetic */ VodCategoryActivity a;

    public /* synthetic */ w0(VodCategoryActivity vodCategoryActivity) {
        this.a = vodCategoryActivity;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        return VodCategoryActivity.o6(this.a);
    }
}
