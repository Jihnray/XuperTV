package h3;

import android.content.Context;
import javax.inject.Inject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class i {
    private final Context a;
    private final r3.a b;
    private final r3.a c;

    h a(String str) {
        return h.a(this.a, this.b, this.c, str);
    }

    @Inject
    i(Context context, r3.a aVar, r3.a aVar2) {
        this.a = context;
        this.b = aVar;
        this.c = aVar2;
    }
}
