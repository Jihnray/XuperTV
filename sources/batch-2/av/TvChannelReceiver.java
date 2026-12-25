package av;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class TvChannelReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null || !"android.media.tv.action.INITIALIZE_PROGRAMS".equals(intent.getAction())) {
            return;
        }
        a aVar = new a(goAsync(), 0);
        Uri uri = x0.a;
        x0.h.execute(new o(context.getApplicationContext(), aVar, 2));
    }
}
