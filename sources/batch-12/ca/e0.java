package ca;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class e0 {
    private static b a;
    private static a b;

    public interface b {
        void Z2();

        void k1();
    }

    public static void e() {
        a = null;
    }

    static class a extends BroadcastReceiver {
        final String a = "reason";
        final String b = "homekey";
        final String c = "recentapps";

        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String stringExtra;
            if (e0.a != null && intent.getAction().equals("android.intent.action.CLOSE_SYSTEM_DIALOGS") && (stringExtra = intent.getStringExtra("reason")) != null && e0.a != null) {
                if (stringExtra.equals("homekey")) {
                    e0.a.k1();
                } else if (stringExtra.equals("recentapps")) {
                    e0.a.Z2();
                }
            }
        }
    }

    public static void b(Context context) {
        if (b == null) {
            return;
        }
        try {
            context.getApplicationContext().unregisterReceiver(b);
            b = null;
        } catch (Exception e) {
            o2.b.a(e, "HomeKeyObserver");
        }
    }

    public static void c(b bVar) {
        a = bVar;
    }

    public static void d(Context context) {
        if (b != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        b = new a();
        context.getApplicationContext().registerReceiver(b, intentFilter);
    }
}
