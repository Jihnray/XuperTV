package n3;

import android.content.Context;
import android.os.Build;
import o3.p;
import o3.r0;
import o3.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class h {
    static r0 a(Context context, p3.d dVar, z zVar, r3.a aVar) {
        return Build.VERSION.SDK_INT >= 21 ? new p(context, dVar, zVar) : new o3.a(context, dVar, aVar, zVar);
    }
}
