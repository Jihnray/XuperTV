package com.bumptech.glide.manager;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.Collection;
import java.util.Map;
import t1.z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class n implements Handler.Callback {
    private static final b f = new a();
    private volatile com.bumptech.glide.l a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l.a<View, Fragment> f418c = new l.a<>();
    private final i d;
    private final l e;

    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.manager.n.b
        public com.bumptech.glide.l a(com.bumptech.glide.c cVar, j jVar, o oVar, Context context) {
            return new com.bumptech.glide.l(cVar, jVar, oVar, context);
        }
    }

    public interface b {
        com.bumptech.glide.l a(com.bumptech.glide.c cVar, j jVar, o oVar, Context context);
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public boolean handleMessage(Message message) {
        return false;
    }

    private static i b() {
        return (z.f && z.e) ? new h() : new f();
    }

    private static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private static void d(Collection<Fragment> collection, Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.l7() != null) {
                map.put(fragment.l7(), fragment);
                d(fragment.F6().s0(), map);
            }
        }
    }

    private Fragment e(View view, androidx.fragment.app.e eVar) {
        this.f418c.clear();
        d(eVar.a4().s0(), this.f418c);
        View viewFindViewById = eVar.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (Fragment) this.f418c.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f418c.clear();
        return fragment;
    }

    private com.bumptech.glide.l j(Context context) {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    this.a = this.f417b.a(com.bumptech.glide.c.d(context.getApplicationContext()), new com.bumptech.glide.manager.a(), new g(), context.getApplicationContext());
                }
            }
        }
        return this.a;
    }

    public com.bumptech.glide.l f(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (f2.l.t() && !(context instanceof Application)) {
            if (context instanceof androidx.fragment.app.e) {
                return i((androidx.fragment.app.e) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return f(contextWrapper.getBaseContext());
                }
            }
        }
        return j(context);
    }

    public n(b bVar) {
        bVar = bVar == null ? f : bVar;
        this.f417b = bVar;
        this.e = new l(bVar);
        this.d = b();
    }

    @TargetApi(17)
    private static void a(Activity activity) {
        if (!activity.isDestroyed()) {
        } else {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static boolean k(Context context) {
        Activity activityC = c(context);
        if (activityC != null && activityC.isFinishing()) {
            return false;
        }
        return true;
    }

    public com.bumptech.glide.l g(View view) {
        if (f2.l.s()) {
            return f(view.getContext().getApplicationContext());
        }
        f2.k.d(view);
        f2.k.e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityC = c(view.getContext());
        if (activityC == null) {
            return f(view.getContext().getApplicationContext());
        }
        if (activityC instanceof androidx.fragment.app.e) {
            androidx.fragment.app.e eVar = (androidx.fragment.app.e) activityC;
            Fragment fragmentE = e(view, eVar);
            if (fragmentE != null) {
                return h(fragmentE);
            }
            return i(eVar);
        }
        return f(view.getContext().getApplicationContext());
    }

    public com.bumptech.glide.l h(Fragment fragment) {
        f2.k.e(fragment.G6(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (f2.l.s()) {
            return f(fragment.G6().getApplicationContext());
        }
        if (fragment.z6() != null) {
            this.d.a(fragment.z6());
        }
        androidx.fragment.app.o oVarF6 = fragment.F6();
        Context contextG6 = fragment.G6();
        return this.e.b(contextG6, com.bumptech.glide.c.d(contextG6.getApplicationContext()), fragment.q0(), oVarF6, fragment.B7());
    }

    public com.bumptech.glide.l i(androidx.fragment.app.e eVar) {
        if (f2.l.s()) {
            return f(eVar.getApplicationContext());
        }
        a(eVar);
        this.d.a(eVar);
        boolean zK = k(eVar);
        return this.e.b(eVar, com.bumptech.glide.c.d(eVar.getApplicationContext()), eVar.q0(), eVar.a4(), zK);
    }
}
