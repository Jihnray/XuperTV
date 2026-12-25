package x1;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import k1.k;
import m1.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d implements k<c> {
    public k1.c b(k1.h hVar) {
        return k1.c.a;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public boolean a(v<c> vVar, File file, k1.h hVar) {
        try {
            f2.a.f(((c) vVar.get()).c(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
