package c;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private final Set<b> a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Context f351b;

    public void b() {
        this.f351b = null;
    }

    public void a(b bVar) {
        if (this.f351b != null) {
            bVar.a(this.f351b);
        }
        this.a.add(bVar);
    }

    public void c(Context context) {
        this.f351b = context;
        Iterator<b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(context);
        }
    }
}
