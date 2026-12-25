package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e extends ContextWrapper {
    static final m<?, ?> k = new b();
    private final n1.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2.f.b<i> f409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c2.g f410c;
    private final c.a d;
    private final List<b2.h<Object>> e;
    private final Map<Class<?>, m<?, ?>> f;
    private final m1.k g;
    private final f h;
    private final int i;
    private b2.i j;

    public synchronized b2.i d() {
        if (this.j == null) {
            this.j = this.d.a().V();
        }
        return this.j;
    }

    public <X> c2.k<ImageView, X> a(ImageView imageView, Class<X> cls) {
        return this.f410c.a(imageView, cls);
    }

    public n1.b b() {
        return this.a;
    }

    public List<b2.h<Object>> c() {
        return this.e;
    }

    public <T> m<?, T> e(Class<T> cls) {
        m<?, T> mVar = (m) this.f.get(cls);
        if (mVar == null) {
            for (Map.Entry<Class<?>, m<?, ?>> entry : this.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    mVar = (m) entry.getValue();
                }
            }
        }
        return mVar == null ? (m<?, T>) k : mVar;
    }

    public m1.k f() {
        return this.g;
    }

    public f g() {
        return this.h;
    }

    public int h() {
        return this.i;
    }

    public i i() {
        return (i) this.f409b.get();
    }

    public e(Context context, n1.b bVar, f2.f.b<i> bVar2, c2.g gVar, c.a aVar, Map<Class<?>, m<?, ?>> map, List<b2.h<Object>> list, m1.k kVar, f fVar, int i) {
        super(context.getApplicationContext());
        this.a = bVar;
        this.f410c = gVar;
        this.d = aVar;
        this.e = list;
        this.f = map;
        this.g = kVar;
        this.h = fVar;
        this.i = i;
        this.f409b = f2.f.a(bVar2);
    }
}
