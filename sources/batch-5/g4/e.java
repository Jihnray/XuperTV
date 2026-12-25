package g4;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {
    private static e b = new e();
    private d a = null;

    public final synchronized d b(Context context) {
        if (this.a == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.a = new d(context);
        }
        return this.a;
    }

    public static d a(Context context) {
        return b.b(context);
    }
}
