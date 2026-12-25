package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.manager.o;
import com.bumptech.glide.manager.p;
import com.bumptech.glide.manager.u;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class l implements ComponentCallbacks2, com.bumptech.glide.manager.k {
    private static final b2.i m = (b2.i) b2.i.t0(Bitmap.class).V();
    private static final b2.i n = (b2.i) b2.i.t0(x1.c.class).V();
    private static final b2.i o = (b2.i) ((b2.i) b2.i.u0(m1.j.c).e0(h.d)).m0(true);
    protected final com.bumptech.glide.c a;
    protected final Context b;
    final com.bumptech.glide.manager.j c;
    private final p d;
    private final o e;
    private final u f;
    private final Runnable g;
    private final com.bumptech.glide.manager.b h;
    private final CopyOnWriteArrayList<b2.h<Object>> i;
    private b2.i j;
    private boolean k;
    private boolean l;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = l.this;
            lVar.c.d(lVar);
        }
    }

    private class c implements com.bumptech.glide.manager.b.a {
        private final p a;

        c(p pVar) {
            this.a = pVar;
        }

        @Override // com.bumptech.glide.manager.b.a
        public void a(boolean z) {
            if (z) {
                synchronized (l.this) {
                    this.a.e();
                }
            }
        }
    }

    public l(com.bumptech.glide.c cVar, com.bumptech.glide.manager.j jVar, o oVar, Context context) {
        this(cVar, jVar, oVar, new p(), cVar.h(), context);
    }

    private synchronized void g() {
        Iterator<c2.j<?>> it = this.f.b().iterator();
        while (it.hasNext()) {
            f(it.next());
        }
        this.f.a();
    }

    synchronized b2.i j() {
        return this.j;
    }

    public synchronized void n() {
        this.d.c();
    }

    public synchronized void o() {
        n();
        Iterator<l> it = this.e.a().iterator();
        while (it.hasNext()) {
            it.next().n();
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    public synchronized void onDestroy() {
        this.f.onDestroy();
        g();
        this.d.b();
        this.c.e(this);
        this.c.e(this.h);
        f2.l.x(this.g);
        this.a.t(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    public synchronized void onStart() {
        q();
        this.f.onStart();
    }

    public synchronized void onStop() {
        this.f.onStop();
        if (this.l) {
            g();
        } else {
            p();
        }
    }

    public synchronized void p() {
        this.d.d();
    }

    public synchronized void q() {
        this.d.f();
    }

    protected synchronized void r(b2.i iVar) {
        this.j = (b2.i) ((b2.i) iVar.c()).b();
    }

    synchronized void s(c2.j<?> jVar, b2.e eVar) {
        this.f.c(jVar);
        this.d.g(eVar);
    }

    synchronized boolean t(c2.j<?> jVar) {
        b2.e request = jVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.d.a(request)) {
            return false;
        }
        this.f.d(jVar);
        jVar.setRequest(null);
        return true;
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + "}";
    }

    private static class b extends c2.d<View, Object> {
        protected void d(Drawable drawable) {
        }

        public void onLoadFailed(Drawable drawable) {
        }

        public void onResourceReady(Object obj, d2.b<? super Object> bVar) {
        }

        b(View view) {
            super(view);
        }
    }

    public <ResourceType> k<ResourceType> a(Class<ResourceType> cls) {
        return new k<>(this.a, this, cls, this.b);
    }

    public k<Bitmap> b() {
        return a(Bitmap.class).a(m);
    }

    public k<Drawable> c() {
        return a(Drawable.class);
    }

    public k<x1.c> d() {
        return a(x1.c.class).a(n);
    }

    public void e(View view) {
        f(new b(view));
    }

    public void f(c2.j<?> jVar) {
        if (jVar == null) {
            return;
        }
        u(jVar);
    }

    public k<File> h() {
        return a(File.class).a(o);
    }

    List<b2.h<Object>> i() {
        return this.i;
    }

    <T> m<?, T> k(Class<T> cls) {
        return this.a.j().e(cls);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.k) {
            o();
        }
    }

    private void u(c2.j<?> jVar) {
        boolean zT = t(jVar);
        b2.e request = jVar.getRequest();
        if (!zT && !this.a.q(jVar) && request != null) {
            jVar.setRequest(null);
            request.clear();
        }
    }

    public k<Drawable> l(File file) {
        return c().G0(file);
    }

    public k<Drawable> m(Object obj) {
        return c().H0(obj);
    }

    l(com.bumptech.glide.c cVar, com.bumptech.glide.manager.j jVar, o oVar, p pVar, com.bumptech.glide.manager.c cVar2, Context context) {
        this.f = new u();
        a aVar = new a();
        this.g = aVar;
        this.a = cVar;
        this.c = jVar;
        this.e = oVar;
        this.d = pVar;
        this.b = context;
        com.bumptech.glide.manager.b bVarA = cVar2.a(context.getApplicationContext(), new c(pVar));
        this.h = bVarA;
        cVar.p(this);
        if (f2.l.s()) {
            f2.l.w(aVar);
        } else {
            jVar.d(this);
        }
        jVar.d(bVarA);
        this.i = new CopyOnWriteArrayList<>(cVar.j().c());
        r(cVar.j().d());
    }
}
