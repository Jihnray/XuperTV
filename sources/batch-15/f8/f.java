package f8;

import android.os.MessageQueue;
import com.main.ui.activity.HomeActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class f implements MessageQueue.IdleHandler {
    public final /* synthetic */ HomeActivity a;

    public /* synthetic */ f(HomeActivity homeActivity) {
        this.a = homeActivity;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        return HomeActivity.W5(this.a);
    }
}
