package a2;

import f2.j;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import m1.i;
import m1.t;
import y1.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t<?, ?, ?> f35c = new t<>(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.emptyList(), new g(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l.a<j, t<?, ?, ?>> f36a = new l.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<j> f37b = new AtomicReference<>();

    private j b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        j andSet = this.f37b.getAndSet(null);
        if (andSet == null) {
            andSet = new j();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public boolean c(t<?, ?, ?> tVar) {
        return f35c.equals(tVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, t<?, ?, ?> tVar) {
        synchronized (this.f36a) {
            l.a<j, t<?, ?, ?>> aVar = this.f36a;
            j jVar = new j(cls, cls2, cls3);
            if (tVar == null) {
                tVar = f35c;
            }
            aVar.put(jVar, tVar);
        }
    }

    public <Data, TResource, Transcode> t<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        t<Data, TResource, Transcode> tVar;
        j jVarB = b(cls, cls2, cls3);
        synchronized (this.f36a) {
            tVar = (t) this.f36a.get(jVarB);
        }
        this.f37b.set(jVarB);
        return tVar;
    }
}
