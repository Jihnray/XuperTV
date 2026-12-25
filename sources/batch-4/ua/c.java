package ua;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import av.n;
import eb.f0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import m2.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class c extends Application {
    public static final a b = new a(null);

    @SuppressLint({"StaticFieldLeak"})
    public static Context c;
    private final String a = getClass().getSimpleName();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final Context a() {
            Context context = c.c;
            if (context != null) {
                return context;
            }
            k.u("context");
            return null;
        }

        public final void b(Context context) {
            k.f(context, "<set-?>");
            c.c = context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g() {
    }

    private final void i() {
    }

    public void f() {
    }

    protected void j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(c cVar) {
        k.f(cVar, "this$0");
        cVar.k();
    }

    protected void k() {
        f0.f();
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        i();
        if (!m2.c.o(this)) {
            v2.g.c("Sub App Init Um", new ua.a(), false);
            return;
        }
        a aVar = b;
        Context applicationContext = getApplicationContext();
        k.e(applicationContext, "applicationContext");
        aVar.b(applicationContext);
        n.l(applicationContext);
        f();
        if (k2.a.a.a().n() != 1) {
            h.a.s();
        }
        j();
        na.c.a(this);
        v2.g.c("App Init", new b(this), false);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
    }
}
