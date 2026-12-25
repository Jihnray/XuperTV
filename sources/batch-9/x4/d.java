package x4;

import a4.n;
import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import e4.l;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import t.m;
import z3.c0;
import z4.o;
import z4.x;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class d {
    private static final Object k = new Object();
    private static final Executor l = new ExecutorC0016d();
    static final Map<String, d> m = new l.a();
    private final Context a;
    private final String b;
    private final k c;
    private final o d;
    private final x<d6.a> g;
    private final x5.b<v5.g> h;
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final AtomicBoolean f = new AtomicBoolean();
    private final List<b> i = new CopyOnWriteArrayList();
    private final List<Object> j = new CopyOnWriteArrayList();

    public interface b {
        void a(boolean z);
    }

    /* JADX INFO: renamed from: x4.d$d, reason: collision with other inner class name */
    private static class ExecutorC0016d implements Executor {
        private static final Handler a = new Handler(Looper.getMainLooper());

        private ExecutorC0016d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.post(runnable);
        }
    }

    @TargetApi(24)
    private static class e extends BroadcastReceiver {
        private static AtomicReference<e> b = new AtomicReference<>();
        private final Context a;

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (b.get() == null) {
                e eVar = new e(context);
                if (c0.a(b, null, eVar)) {
                    context.registerReceiver(eVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.a.unregisterReceiver(this);
        }

        public e(Context context) {
            this.a = context;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (d.k) {
                Iterator<d> it = d.m.values().iterator();
                while (it.hasNext()) {
                    it.next().o();
                }
            }
            c();
        }
    }

    @TargetApi(14)
    private static class c implements com.google.android.gms.common.api.internal.a.a {
        private static AtomicReference<c> a = new AtomicReference<>();

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (e4.k.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (a.get() == null) {
                    c cVar = new c();
                    if (c0.a(a, null, cVar)) {
                        com.google.android.gms.common.api.internal.a.c(application);
                        com.google.android.gms.common.api.internal.a.b().a(cVar);
                    }
                }
            }
        }

        public void a(boolean z) {
            synchronized (d.k) {
                for (d dVar : new ArrayList(d.m.values())) {
                    if (dVar.e.get()) {
                        dVar.x(z);
                    }
                }
            }
        }
    }

    private void h() {
        n.m(!this.f.get(), "FirebaseApp was deleted");
    }

    public static d k() {
        d dVar;
        synchronized (k) {
            dVar = m.get("[DEFAULT]");
            if (dVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + l.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!m.a(this.a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + l());
            e.b(this.a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + l());
        this.d.l(t());
        this.h.get().n();
    }

    public static d p(Context context) {
        synchronized (k) {
            if (m.containsKey("[DEFAULT]")) {
                return k();
            }
            k kVarA = k.a(context);
            if (kVarA == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return q(context, kVarA);
        }
    }

    public static d q(Context context, k kVar) {
        return r(context, kVar, "[DEFAULT]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ d6.a u(Context context) {
        return new d6.a(context, n(), (u5.c) this.d.a(u5.c.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(boolean z) {
        if (z) {
            return;
        }
        this.h.get().n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<b> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().a(z);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.b.equals(((d) obj).l());
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String n() {
        return e4.c.a(l().getBytes(Charset.defaultCharset())) + "+" + e4.c.a(m().c().getBytes(Charset.defaultCharset()));
    }

    public boolean t() {
        return "[DEFAULT]".equals(l());
    }

    protected d(final Context context, String str, k kVar) {
        this.a = (Context) n.i(context);
        this.b = n.e(str);
        this.c = (k) n.i(kVar);
        h6.c.b("Firebase");
        h6.c.b("ComponentDiscovery");
        List<x5.b<ComponentRegistrar>> listB = z4.g.c(context, ComponentDiscoveryService.class).b();
        h6.c.a();
        h6.c.b("Runtime");
        o oVarE = o.i(l).d(listB).c(new FirebaseCommonRegistrar()).b(z4.d.q(context, Context.class, new Class[0])).b(z4.d.q(this, d.class, new Class[0])).b(z4.d.q(kVar, k.class, new Class[0])).g(new h6.b()).e();
        this.d = oVarE;
        h6.c.a();
        this.g = new x<>(new x5.b() { // from class: x4.b
            @Override // x5.b
            public final Object get() {
                return this.a.u(context);
            }
        });
        this.h = oVarE.b(v5.g.class);
        g(new b() { // from class: x4.c
            @Override // x4.d.b
            public final void a(boolean z) {
                this.a.v(z);
            }
        });
        h6.c.a();
    }

    public static d r(Context context, k kVar, String str) {
        boolean z;
        d dVar;
        c.c(context);
        String strW = w(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            Map<String, d> map = m;
            if (!map.containsKey(strW)) {
                z = true;
            } else {
                z = false;
            }
            n.m(z, "FirebaseApp name " + strW + " already exists!");
            n.j(context, "Application context cannot be null.");
            dVar = new d(context, strW, kVar);
            map.put(strW, dVar);
        }
        dVar.o();
        return dVar;
    }

    private static String w(String str) {
        return str.trim();
    }

    public void g(b bVar) {
        h();
        if (this.e.get() && com.google.android.gms.common.api.internal.a.b().d()) {
            bVar.a(true);
        }
        this.i.add(bVar);
    }

    public <T> T i(Class<T> cls) {
        h();
        return (T) this.d.a(cls);
    }

    public Context j() {
        h();
        return this.a;
    }

    public String l() {
        h();
        return this.b;
    }

    public k m() {
        h();
        return this.c;
    }

    public boolean s() {
        h();
        return this.g.get().b();
    }

    public String toString() {
        return a4.m.c(this).a("name", this.b).a("options", this.c).toString();
    }
}
