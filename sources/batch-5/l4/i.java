package l4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i extends androidx.core.content.a {
    @Deprecated
    public static Intent l(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        int i8;
        if (g.a()) {
            if (true != g.a()) {
                i8 = 0;
            } else {
                i8 = 2;
            }
            return context.registerReceiver(broadcastReceiver, intentFilter, i8);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
