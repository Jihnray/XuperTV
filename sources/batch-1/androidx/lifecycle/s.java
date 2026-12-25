package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f1732a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Closeable> f1733b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f1734c = false;

    final void a() {
        this.f1734c = true;
        Map<String, Object> map = this.f1732a;
        if (map != null) {
            synchronized (map) {
                Iterator<Object> it = this.f1732a.values().iterator();
                while (it.hasNext()) {
                    b(it.next());
                }
            }
        }
        Set<Closeable> set = this.f1733b;
        if (set != null) {
            synchronized (set) {
                Iterator<Closeable> it2 = this.f1733b.iterator();
                while (it2.hasNext()) {
                    b(it2.next());
                }
            }
        }
        d();
    }

    protected void d() {
    }

    private static void b(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    <T> T c(String str) {
        T t2;
        Map<String, Object> map = this.f1732a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t2 = (T) this.f1732a.get(str);
        }
        return t2;
    }
}
