package d9;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import bc.m0;
import com.dcs.bean.DomainInfo;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.module.event.LoginSuccessEvent;
import dc.d;
import eb.e0;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.profile.Attribute;
import io.appmetrica.analytics.profile.UserProfile;
import io.reactivex.Scheduler;
import io.reactivex.functions.Function;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import o0.s;
import ob.i;
import org.xutils.x;
import pa.e;
import re.m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b extends ua.c implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f470e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f469d = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f471f = "";
    private static String g = "";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final Context a() {
            Context context = b.f470e;
            if (context != null) {
                return context;
            }
            k.u("context");
            return null;
        }

        public final void c(Context context) {
            k.f(context, "<set-?>");
            b.f470e = context;
        }

        public final String b() {
            return b.f471f;
        }
    }

    /* JADX INFO: renamed from: d9.b$b, reason: collision with other inner class name */
    public static final class C0005b implements e {
        C0005b() {
        }

        @Override // pa.e
        public String a(String str) {
            k.f(str, "str");
            return c3.d.a(str, c3.d.a);
        }

        @Override // pa.e
        public void b(HashMap<String, Object> map) {
            k.f(map, "hashMap");
            z0.d.b(z0.d.a, "app_dns", map, SystemClock.elapsedRealtime(), 0L, false, false, 56, null);
        }
    }

    static final class c extends l implements ee.l<Callable<Scheduler>, Scheduler> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f472e = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Scheduler invoke(Callable<Scheduler> callable) {
            k.f(callable, "it");
            return Schedulers.from(new ThreadPoolExecutor(16, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ha.a()));
        }
    }

    @Override // dc.d.a
    public boolean a() {
        return true;
    }

    @Override // dc.d.a
    public int b() {
        return 2;
    }

    @Override // dc.d.a
    public int c() {
        return 1;
    }

    private final void p() {
        pa.d.e.b(this, new C0005b());
    }

    private final void r() {
        b9.a.a.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Scheduler s(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return (Scheduler) lVar.invoke(obj);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        k.f(context, "base");
        super.attachBaseContext(context);
        i.r(false);
        b9.a.a.d("appLauncher");
    }

    public final void o(String str, String str2) {
        k.f(str, "flavor");
        k.f(str2, "patchVersion");
        f471f = str;
        g = str2;
    }

    @m
    public final void registPushTagAndAlias(LoginSuccessEvent loginSuccessEvent) {
        k.f(loginSuccessEvent, "event");
        t();
        FirebaseCrashlytics.getInstance().setUserId(loginSuccessEvent.getUserId());
    }

    public final void t() {
        e0 e0Var = e0.a;
        AppMetrica.setUserProfileID(e0Var.o());
        UserProfile userProfileBuild = UserProfile.newBuilder().apply(Attribute.customString("sn").withValue(e0Var.p())).build();
        k.e(userProfileBuild, "newBuilder()\n           …en))\n            .build()");
        AppMetrica.reportUserProfile(userProfileBuild);
    }

    private final void n() {
        boolean z;
        String string;
        String string2;
        Object obj;
        Object obj2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String string3 = na.a.i().first.toString();
        String string4 = na.a.i().second.toString();
        String str = (String) l2.a.a.a(ua.c.b.a(), "key_dcs_all_url", "");
        boolean z7 = true;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            List<String> listT = me.l.T(me.l.m(me.l.m(me.l.m(me.l.m(str, string3, "", false, 4, null), string4, "", false, 4, null), "http://", "", false, 4, null), "https://", "", false, 4, null), new String[]{"|"}, false, 0, 6, null);
            if (listT != null && !listT.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                String str2 = "";
                String str3 = str2;
                for (String str4 : listT) {
                    if (str4.length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        if (str2.length() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            str2 = str4;
                        } else {
                            if (str3.length() == 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                str3 = str4;
                            }
                        }
                    }
                }
                if (str2.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    string3 = str2;
                }
                if (str3.length() <= 0) {
                    z7 = false;
                }
                if (z7) {
                    string4 = str3;
                }
            }
            l2.a.a.c(ua.c.b.a(), "key_dcs_all_url", "");
        }
        w2.a aVar = w2.a.a;
        aVar.l(ua.c.b.a(), new td.l(string3, string4), null, null);
        DomainInfo domainInfoO = aVar.o(na.a.i().first.toString(), na.a.i().second.toString(), "key_portal");
        DomainInfo domainInfo = new DomainInfo(na.a.c().first.toString(), na.a.c().second.toString(), 3);
        Pair pairB = na.a.b();
        if (pairB == null || (obj2 = pairB.first) == null || (string = obj2.toString()) == null) {
            string = y0.a.g;
        }
        k.e(string, "UMDomainManger.getBigBee…herConstant.URL_HOST_TEST");
        Pair pairB2 = na.a.b();
        if (pairB2 == null || (obj = pairB2.second) == null || (string2 = obj.toString()) == null) {
            string2 = y0.a.g;
        }
        k.e(string2, "UMDomainManger.getBigBee…herConstant.URL_HOST_TEST");
        aVar.n(domainInfoO, domainInfo, aVar.b(string, string2, "key_tdc"));
    }

    private final void q() {
        x.Ext.init(this);
        x.Ext.setDebug(false);
    }

    @Override // ua.c
    protected void j() {
        super.j();
        r();
        a aVar = f469d;
        aVar.c(this);
        q();
        p();
        m0.b bVar = m0.l;
        m0 m0VarA = bVar.a();
        String absolutePath = getDir("luna", 0).getAbsolutePath();
        k.e(absolutePath, "this.getDir(\"luna\", Cont…ODE_PRIVATE).absolutePath");
        ec.l lVar = ec.l.a;
        m0VarA.G(absolutePath, lVar.f(), lVar.g());
        d.a.c(this);
        bVar.a().Z(ec.m.a.b());
        final c cVar = c.f472e;
        RxJavaPlugins.setInitIoSchedulerHandler(new Function() { // from class: d9.a
            public final Object apply(Object obj) {
                return b.s(cVar, obj);
            }
        });
        w2.a.a.m(this);
        ca.m.a().b(aVar.a());
    }

    @Override // ua.c
    protected void k() {
        n();
        x4.d.p(this);
        s.a.g(this);
        if (!re.c.d().k(this)) {
            re.c.d().r(this);
        }
        super.k();
        gc.d.a("start");
    }

    @Override // ua.c, android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // ua.c, android.app.Application
    public void onTerminate() {
        super.onTerminate();
        if (re.c.d().k(this)) {
            re.c.d().v(this);
        }
        gc.d.a("stop");
    }
}
