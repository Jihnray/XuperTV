package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import com.bumptech.glide.manager.n;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c implements ComponentCallbacks2 {
    private static volatile c k;
    private static volatile boolean l;
    private final m1.k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n1.d f403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o1.i f404c;
    private final e d;
    private final n1.b e;
    private final n f;
    private final com.bumptech.glide.manager.c g;
    private final a i;
    private final List<l> h = new ArrayList();
    private g j = g.NORMAL;

    public interface a {
        b2.i a();
    }

    c(Context context, m1.k kVar, o1.i iVar, n1.d dVar, n1.b bVar, n nVar, com.bumptech.glide.manager.c cVar, int i, a aVar, Map<Class<?>, m<?, ?>> map, List<b2.h<Object>> list, List<z1.b> list2, z1.a aVar2, f fVar) {
        this.a = kVar;
        this.f403b = dVar;
        this.e = bVar;
        this.f404c = iVar;
        this.f = nVar;
        this.g = cVar;
        this.i = aVar;
        this.d = new e(context, bVar, j.d(this, list2, aVar2), new c2.g(), aVar, map, list, kVar, fVar, i);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (l) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        l = true;
        try {
            n(context, generatedAppGlideModule);
        } finally {
            l = false;
        }
    }

    public static c d(Context context) {
        if (k == null) {
            GeneratedAppGlideModule generatedAppGlideModuleE = e(context.getApplicationContext());
            synchronized (c.class) {
                if (k == null) {
                    a(context, generatedAppGlideModuleE);
                }
            }
        }
        return k;
    }

    private static GeneratedAppGlideModule e(Context context) {
        try {
            return (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            r(e);
            return null;
        } catch (InstantiationException e2) {
            r(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            r(e3);
            return null;
        } catch (InvocationTargetException e4) {
            r(e4);
            return null;
        }
    }

    private static n m(Context context) {
        f2.k.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return d(context).l();
    }

    private static void n(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        o(context, new d(), generatedAppGlideModule);
    }

    private static void r(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public n1.b f() {
        return this.e;
    }

    public n1.d g() {
        return this.f403b;
    }

    com.bumptech.glide.manager.c h() {
        return this.g;
    }

    public Context i() {
        return this.d.getBaseContext();
    }

    e j() {
        return this.d;
    }

    public i k() {
        return this.d.i();
    }

    public n l() {
        return this.f;
    }

    void p(l lVar) {
        synchronized (this.h) {
            if (this.h.contains(lVar)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            this.h.add(lVar);
        }
    }

    boolean q(c2.j<?> jVar) {
        synchronized (this.h) {
            Iterator<l> it = this.h.iterator();
            while (it.hasNext()) {
                if (it.next().t(jVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    void t(l lVar) {
        synchronized (this.h) {
            if (!this.h.contains(lVar)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            this.h.remove(lVar);
        }
    }

    private static void o(Context context, d dVar, GeneratedAppGlideModule generatedAppGlideModule) {
        n.b bVarE;
        Context applicationContext = context.getApplicationContext();
        List listEmptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listEmptyList = new z1.d(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> setD = generatedAppGlideModule.d();
            Iterator<z1.b> it = listEmptyList.iterator();
            while (it.hasNext()) {
                z1.b next = it.next();
                if (setD.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<z1.b> it2 = listEmptyList.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        if (generatedAppGlideModule != null) {
            bVarE = generatedAppGlideModule.e();
        } else {
            bVarE = null;
        }
        dVar.h(bVarE);
        Iterator<z1.b> it3 = listEmptyList.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, dVar);
        }
        c cVarA = dVar.a(applicationContext, listEmptyList, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(cVarA);
        k = cVarA;
    }

    public static l u(Context context) {
        return m(context).f(context);
    }

    public static l v(View view) {
        return m(view.getContext()).g(view);
    }

    public static l w(androidx.fragment.app.e eVar) {
        return m(eVar).i(eVar);
    }

    public void b() {
        f2.l.a();
        this.a.e();
    }

    public void c() {
        f2.l.b();
        this.f404c.b();
        this.f403b.b();
        this.e.b();
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        s(i);
    }

    public void s(int i) {
        f2.l.b();
        synchronized (this.h) {
            Iterator<l> it = this.h.iterator();
            while (it.hasNext()) {
                it.next().onTrimMemory(i);
            }
        }
        this.f404c.a(i);
        this.f403b.a(i);
        this.e.a(i);
    }
}
