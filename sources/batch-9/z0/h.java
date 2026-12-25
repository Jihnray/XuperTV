package z0;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bigbee.db.EventDbModel;
import com.dcs.bean.DomainInfo;
import com.raizlabs.android.dbflow.config.FlowLog;
import com.raizlabs.android.dbflow.config.FlowManager;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.l;
import okhttp3.Dns;
import okhttp3.Interceptor;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h {
    public static final b q = new b(null);
    private static final td.f<h> r = td.g.b(td.j.a, a.e);
    private String a;
    private Context b;
    private x0.b c;
    private b1.e d;
    private f1.a e;
    private boolean f;
    private boolean g;
    private Activity h;
    private long i;
    private long j;
    private boolean k;
    private Dns l;
    private Interceptor m;
    private boolean n;
    private final d o;
    private c p;

    static final class a extends l implements ee.a<h> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final h invoke() {
            return new h(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c extends BroadcastReceiver {
        private String a;

        static final class a extends l implements ee.l<String, t> {
            final /* synthetic */ h e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h hVar) {
                super(1);
                this.e = hVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return t.a;
            }

            public final void invoke(String str) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if ((jElapsedRealtime - this.e.j) / ((long) 1000) >= g1.a.a.d()) {
                    this.e.j = jElapsedRealtime;
                    z0.c cVar = z0.c.a;
                    cVar.g();
                    z0.c.j(cVar, 0L, 1, null);
                }
            }
        }

        static final class b extends l implements ee.l<Throwable, t> {
            public static final b e = new b();

            b() {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return t.a;
            }

            public final void invoke(Throwable th) {
                th.printStackTrace();
            }
        }

        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(ee.l lVar, Object obj) {
            kotlin.jvm.internal.k.f(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(ee.l lVar, Object obj) {
            kotlin.jvm.internal.k.f(lVar, "$tmp0");
            lVar.invoke(obj);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(intent, "intent");
            String action = intent.getAction();
            this.a = action;
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode == -2128145023) {
                    if (action.equals("android.intent.action.SCREEN_OFF")) {
                        h.this.j = SystemClock.elapsedRealtime();
                        return;
                    }
                    return;
                }
                if (iHashCode == -1454123155) {
                    action.equals("android.intent.action.SCREEN_ON");
                    return;
                }
                if (iHashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                    Observable observableCompose = Observable.just("ioSchedulers").compose(v2.f.c());
                    final a aVar = new a(h.this);
                    Consumer consumer = new Consumer() { // from class: z0.i
                        public final void accept(Object obj) {
                            h.c.c(aVar, obj);
                        }
                    };
                    final b bVar = b.e;
                    observableCompose.subscribe(consumer, new Consumer() { // from class: z0.j
                        public final void accept(Object obj) {
                            h.c.d(bVar, obj);
                        }
                    });
                }
            }
        }
    }

    public static final class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            f1.a aVar;
            kotlin.jvm.internal.k.f(context, "context");
            kotlin.jvm.internal.k.f(intent, "intent");
            intent.getAction();
            if (kotlin.jvm.internal.k.a(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
                Parcelable parcelableExtra = intent.getParcelableExtra("networkInfo");
                kotlin.jvm.internal.k.d(parcelableExtra, "null cannot be cast to non-null type android.net.NetworkInfo");
                NetworkInfo networkInfo = (NetworkInfo) parcelableExtra;
                if (NetworkInfo.State.CONNECTED == networkInfo.getState() && networkInfo.isAvailable() && (aVar = h.this.e) != null) {
                    aVar.b();
                }
            }
        }
    }

    static final class e extends l implements ee.l<String, t> {
        final /* synthetic */ Activity f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Activity activity) {
            super(1);
            this.f = activity;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return t.a;
        }

        public final void invoke(String str) {
            h.this.u(this.f);
        }
    }

    static final class f extends l implements ee.l<Throwable, t> {
        public static final f e = new f();

        f() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    public static final class g implements g1.j.c {
        g() {
        }

        public void a() {
            h.x(h.this, true, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: z0.h$h, reason: collision with other inner class name */
    public static final class C0018h implements g1.d.c {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        C0018h(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        public void a() {
            h.x(h.this, false, false, 2, null);
            h.this.s();
            k.a.e(this.b, this.c);
            z0.c.j(z0.c.a, 0L, 1, null);
        }
    }

    public /* synthetic */ h(kotlin.jvm.internal.g gVar) {
        this();
    }

    public final void n() {
        this.h = null;
    }

    public final void y(boolean z, DomainInfo domainInfo, String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, boolean z7) {
        kotlin.jvm.internal.k.f(domainInfo, "domainInfo");
        kotlin.jvm.internal.k.f(str, "appId");
        kotlin.jvm.internal.k.f(str2, "sysVer");
        kotlin.jvm.internal.k.f(str3, "macAddr");
        kotlin.jvm.internal.k.f(str4, "reserve1");
        kotlin.jvm.internal.k.f(str5, "sn");
        kotlin.jvm.internal.k.f(str6, "userId");
        kotlin.jvm.internal.k.f(str7, "userName");
        A(domainInfo);
        if (z) {
            g1.b.a = 6;
        }
        k kVar = k.a;
        String strValueOf = String.valueOf(i);
        String str8 = Build.MODEL;
        kotlin.jvm.internal.k.e(str8, "MODEL");
        kVar.c(str, strValueOf, str2, str8, str3, str4, str5, str6, str7);
        g1.f fVar = g1.f.a;
        Context context = this.b;
        kotlin.jvm.internal.k.c(context);
        if (fVar.b(context)) {
            if (z7) {
                new w0.a().a(this.l, this.m);
            }
            f1.a aVar = this.e;
            if (aVar != null) {
                aVar.b();
            }
        } else {
            r();
        }
        B();
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final h a() {
            return (h) h.r.getValue();
        }
    }

    private h() {
        this.a = h.class.getSimpleName();
        this.k = true;
        Dns dns = Dns.SYSTEM;
        kotlin.jvm.internal.k.e(dns, "SYSTEM");
        this.l = dns;
        this.n = true;
        this.o = new d();
    }

    private final void B() {
        if (!this.n || this.k) {
            return;
        }
        this.p = new c();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        Context context = this.b;
        if (context != null) {
            context.registerReceiver(this.p, intentFilter);
        }
        this.g = true;
    }

    private final void C() {
        Context context;
        if (this.n && this.g && !this.k && (context = this.b) != null) {
            context.unregisterReceiver(this.p);
        }
        this.g = false;
    }

    public static /* synthetic */ void E(h hVar, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        hVar.D(str, str2);
    }

    private final void F() {
        Context context;
        if (this.n && this.f && (context = this.b) != null) {
            context.unregisterReceiver(this.o);
        }
        this.f = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void r() {
        if (this.n) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.DATE_CHANGED");
            Context context = this.b;
            if (context != null) {
                context.registerReceiver(this.o, intentFilter);
            }
            this.f = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(Activity activity) {
        if (kotlin.jvm.internal.k.a(activity, this.h)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.j = jElapsedRealtime;
            if ((jElapsedRealtime - this.i) / ((long) 1000) >= g1.a.a.d()) {
                z0.c cVar = z0.c.a;
                cVar.g();
                z0.c.j(cVar, 0L, 1, null);
                this.i = 0L;
            }
        }
    }

    public static /* synthetic */ void x(h hVar, boolean z, boolean z7, int i, Object obj) {
        if ((i & 2) != 0) {
            z7 = true;
        }
        hVar.w(z, z7);
    }

    public final void A(DomainInfo domainInfo) {
        kotlin.jvm.internal.k.f(domainInfo, "domainInfo");
        y0.a.d = domainInfo;
        y0.a.e = domainInfo.getFirst();
        y0.a.f = domainInfo.getSecond();
    }

    public final void D(String str, String str2) {
        kotlin.jvm.internal.k.f(str, "uName");
        g1.d.c.a().f(new C0018h(str, str2));
    }

    public final void G(EventDbModel eventDbModel) {
        kotlin.jvm.internal.k.f(eventDbModel, "dbModel");
        b1.e eVar = this.d;
        if (eVar != null) {
            eVar.c(eventDbModel);
        }
    }

    public final void h() {
        g1.j.c.a().c();
        g1.d.c.a().e();
        x(this, false, false, 2, null);
        F();
        C();
    }

    public final void i(String str) {
        g1.a aVar = g1.a.a;
        aVar.k(false);
        aVar.m(SystemClock.elapsedRealtime());
        if (!TextUtils.isEmpty(str) && TextUtils.isDigitsOnly(str)) {
            g1.h.a.b(str != null ? Long.parseLong(str) : 0L);
        }
        if (this.n) {
            z0.c.a.k(g1.h.a.a() - (aVar.g() - aVar.f()));
        }
    }

    public final Context j() {
        return this.b;
    }

    public final void k(Context context, boolean z, f1.a aVar, b1.e eVar, Dns dns, Interceptor interceptor) {
        kotlin.jvm.internal.k.f(context, "ctx");
        kotlin.jvm.internal.k.f(dns, "dns");
        this.k = z;
        m(context, eVar, dns, interceptor);
        if (aVar == null) {
            b1.e eVar2 = this.d;
            kotlin.jvm.internal.k.c(eVar2);
            aVar = new f1.d(eVar2, 0L, 2, null);
        }
        this.e = aVar;
    }

    public final void m(Context context, b1.e eVar, Dns dns, Interceptor interceptor) {
        kotlin.jvm.internal.k.f(context, "ctx");
        kotlin.jvm.internal.k.f(dns, "dns");
        this.b = context;
        g1.a aVar = g1.a.a;
        aVar.l(SystemClock.elapsedRealtime());
        aVar.m(aVar.f());
        this.j = aVar.f();
        FlowManager.init(context);
        FlowLog.setMinimumLoggingLevel(FlowLog.Level.E);
        this.l = dns;
        this.m = interceptor;
        x0.a aVar2 = new x0.a();
        this.c = aVar2;
        if (eVar == null) {
            kotlin.jvm.internal.k.c(aVar2);
            eVar = new b1.c(aVar2);
        }
        this.d = eVar;
    }

    public final void o(Activity activity) {
        kotlin.jvm.internal.k.f(activity, "aty");
        if (this.i != 0) {
            if (kotlin.jvm.internal.k.a(Thread.currentThread().getName(), "main")) {
                Observable observableCompose = Observable.just("ioSchedulers").compose(v2.f.c());
                final e eVar = new e(activity);
                Consumer consumer = new Consumer() { // from class: z0.f
                    public final void accept(Object obj) {
                        h.p(eVar, obj);
                    }
                };
                final f fVar = f.e;
                observableCompose.subscribe(consumer, new Consumer() { // from class: z0.g
                    public final void accept(Object obj) {
                        h.q(fVar, obj);
                    }
                });
            } else {
                u(activity);
            }
        }
        g1.j.b bVar = g1.j.c;
        bVar.a().c();
        g1.j jVarA = bVar.a();
        g1.a aVar = g1.a.a;
        jVarA.d(aVar.e(), aVar.e(), new g());
    }

    public final void s() {
        f1.a aVar = this.e;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void t() {
        g1.e.b.a().c("server_time", 0L);
    }

    public final void v(EventDbModel eventDbModel) {
        kotlin.jvm.internal.k.f(eventDbModel, "dbModel");
        b1.e eVar = this.d;
        if (eVar != null) {
            eVar.b(eventDbModel);
        }
    }

    public final void w(boolean z, boolean z7) {
        if (this.n && z7) {
            z0.c.o(z0.c.a, z, false, 2, null);
        }
    }
}
