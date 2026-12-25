package com.bumptech.glide;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import m1.t;
import m1.v;
import q1.p;
import q1.q;
import q1.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i {
    private final r a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a2.a f415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a2.e f416c;
    private final a2.f d;
    private final com.bumptech.glide.load.data.f e;
    private final y1.f f;
    private final a2.b g;
    private final a2.d h = new a2.d();
    private final a2.c i = new a2.c();
    private final w.d<List<Throwable>> j;

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> c(M m, List<p<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    private <Data, TResource, Transcode> List<m1.i<Data, TResource, Transcode>> f(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f416c.d(cls, cls2)) {
            for (Class cls5 : this.f.b(cls4, cls3)) {
                arrayList.add(new m1.i(cls, cls4, cls5, this.f416c.b(cls, cls4), this.f.a(cls4, cls5), this.j));
            }
        }
        return arrayList;
    }

    public <Data, TResource> i a(Class<Data> cls, Class<TResource> cls2, k1.j<Data, TResource> jVar) {
        e("legacy_append", cls, cls2, jVar);
        return this;
    }

    public <Model, Data> i b(Class<Model> cls, Class<Data> cls2, q<Model, Data> qVar) {
        this.a.a(cls, cls2, qVar);
        return this;
    }

    public <Data> i c(Class<Data> cls, k1.d<Data> dVar) {
        this.f415b.a(cls, dVar);
        return this;
    }

    public <TResource> i d(Class<TResource> cls, k1.k<TResource> kVar) {
        this.d.a(cls, kVar);
        return this;
    }

    public <Data, TResource> i e(String str, Class<Data> cls, Class<TResource> cls2, k1.j<Data, TResource> jVar) {
        this.f416c.a(str, jVar, cls, cls2);
        return this;
    }

    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.g.b();
        if (listB.isEmpty()) {
            throw new b();
        }
        return listB;
    }

    public <Data, TResource, Transcode> t<Data, TResource, Transcode> h(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        t<Data, TResource, Transcode> tVarA = this.i.a(cls, cls2, cls3);
        if (this.i.c(tVarA)) {
            return null;
        }
        if (tVarA == null) {
            List<m1.i<Data, TResource, Transcode>> listF = f(cls, cls2, cls3);
            tVarA = listF.isEmpty() ? null : new t<>(cls, cls2, cls3, listF, this.j);
            this.i.d(cls, cls2, cls3, tVarA);
        }
        return tVarA;
    }

    public <Model> List<p<Model, ?>> i(Model model) {
        return this.a.d(model);
    }

    public <Model, TResource, Transcode> List<Class<?>> j(Class<Model> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        List<Class<?>> listA = this.h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator it = this.a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f416c.d((Class) it.next(), cls2)) {
                    if (!this.f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public <X> k1.k<X> k(v<X> vVar) {
        k1.k<X> kVarB = this.d.b(vVar.c());
        if (kVarB != null) {
            return kVarB;
        }
        throw new d(vVar.c());
    }

    public <X> com.bumptech.glide.load.data.e<X> l(X x3) {
        return this.e.a(x3);
    }

    public <X> k1.d<X> m(X x3) {
        k1.d<X> dVarB = this.f415b.b(x3.getClass());
        if (dVarB != null) {
            return dVarB;
        }
        throw new e(x3.getClass());
    }

    public boolean n(v<?> vVar) {
        return this.d.b(vVar.c()) != null;
    }

    public i o(ImageHeaderParser imageHeaderParser) {
        this.g.a(imageHeaderParser);
        return this;
    }

    public i p(com.bumptech.glide.load.data.e.a<?> aVar) {
        this.e.b(aVar);
        return this;
    }

    public <TResource, Transcode> i q(Class<TResource> cls, Class<Transcode> cls2, y1.e<TResource, Transcode> eVar) {
        this.f.c(cls, cls2, eVar);
        return this;
    }

    public <Model, Data> i r(Class<Model> cls, Class<Data> cls2, q<? extends Model, ? extends Data> qVar) {
        this.a.f(cls, cls2, qVar);
        return this;
    }

    public final i s(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.f416c.e(arrayList);
        return this;
    }

    public i() {
        w.d<List<Throwable>> dVarE = g2.a.e();
        this.j = dVarE;
        this.a = new r(dVarE);
        this.f415b = new a2.a();
        this.f416c = new a2.e();
        this.d = new a2.f();
        this.e = new com.bumptech.glide.load.data.f();
        this.f = new y1.f();
        this.g = new a2.b();
        s(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }
}
