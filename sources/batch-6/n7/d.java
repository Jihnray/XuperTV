package n7;

import android.os.MessageQueue;
import com.live.ui.activity.MatchDetailActivity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class d implements MessageQueue.IdleHandler {
    public final /* synthetic */ MatchDetailActivity a;

    public /* synthetic */ d(MatchDetailActivity matchDetailActivity) {
        this.a = matchDetailActivity;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        return MatchDetailActivity.X5(this.a);
    }
}
