package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;
import io.appmetrica.analytics.coreutils.internal.executors.BlockingExecutor;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashServiceConfig;
import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C1 implements B1, s0 {
    public boolean a;
    public final Context b;
    public final A1 c;
    public final b4 d;
    public final K1 e;
    public Tg f;
    public final fa g;
    public final h2 h;
    public final D1 i;
    public final eh j;

    public C1(Context context, A1 a1) {
        this(context, a1, new e5(context));
    }

    public final void a() {
        this.e.c(new ap(this));
    }

    public C1(Context context, A1 a1, e5 e5Var) {
        this(context, a1, new b4(context, e5Var), new K1(), fa.d, oa.k().e(), new D1());
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void a(Intent intent) {
        K1 k1 = this.e;
        if (intent == null) {
            k1.getClass();
            return;
        }
        k1.getClass();
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            k1.a.a(action, Integer.valueOf(K1.a(intent)));
        }
        for (Map.Entry entry : k1.b.entrySet()) {
            J1 j1 = (J1) entry.getKey();
            if (((I1) entry.getValue()).a(intent)) {
                j1.a(intent);
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void b(Intent intent) {
        this.e.d(intent);
        if (intent != null) {
            String action = intent.getAction();
            Uri data = intent.getData();
            String encodedAuthority = data == null ? null : data.getEncodedAuthority();
            if (!"io.appmetrica.analytics.IAppMetricaService".equals(action) || encodedAuthority == null || data == null || !Objects.equals(data.getPath(), "/client")) {
                return;
            }
            int i = Integer.parseInt(data.getQueryParameter("pid"));
            this.d.a(encodedAuthority, Integer.valueOf(i), data.getQueryParameter("psid"));
            this.h.a(i);
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void c(Intent intent) {
        K1 k1 = this.e;
        if (intent == null) {
            k1.getClass();
            return;
        }
        k1.getClass();
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            k1.a.a(action, Integer.valueOf(K1.a(intent)));
        }
        for (Map.Entry entry : k1.b.entrySet()) {
            J1 j1 = (J1) entry.getKey();
            if (((I1) entry.getValue()).a(intent)) {
                j1.a(intent);
            }
        }
    }

    public final void d(Intent intent) {
        oa.I.v().a(hb.e(intent.getStringExtra("screen_size")));
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void onConfigurationChanged(Configuration configuration) {
        oa.I.v().a(configuration);
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void onCreate() {
        if (this.a) {
            oa.I.v().a(this.b.getResources().getConfiguration());
        } else {
            this.g.b(this.b);
            oa oaVar = oa.I;
            synchronized (oaVar) {
                oaVar.B.initAsync();
                oaVar.u.a(oaVar.a);
                oaVar.u.a(new ko(oaVar.B));
                NetworkServiceLocator.init(new g5(new IExecutionPolicy[]{new qi(oaVar.h()), new q5(oaVar.a)}));
                oaVar.l().a(oaVar.q);
                oaVar.E();
            }
            Xj.a.e();
            im imVar = oa.I.u;
            imVar.b();
            gm gmVarB = imVar.b();
            yk ykVarP = oa.I.p();
            ykVarP.a(new dk(new bd(this.e)), gmVarB);
            imVar.a(ykVarP);
            ((Bl) oa.I.z()).getClass();
            a();
            oa.I.m().init();
            oa.I.c().init();
            D1 d1 = this.i;
            Context context = this.b;
            b4 b4Var = this.d;
            d1.getClass();
            this.f = new Tg(context, b4Var);
            Context context2 = this.b;
            v1.a.b(context2);
            AppMetrica.getReporter(context2, "20799a27-fa80-4b36-b2db-0f8141f24180");
            Context context3 = this.b;
            Tg tg = this.f;
            Pd pdR = oa.k().r();
            IHandlerExecutor iHandlerExecutorD = oa.k().w().d();
            h6 h6Var = new h6(context3, tg, cb.s, new X(), new BlockingExecutor(), "previous");
            h6 h6Var2 = new h6(context3, tg, cb.r, new nb(), iHandlerExecutorD, "actual");
            File crashesDirectory = FileUtils.getCrashesDirectory(context3);
            if (crashesDirectory != null) {
                f6 f6Var = new f6(crashesDirectory, h6Var2, new ba());
                iHandlerExecutorD.execute(new Vf(crashesDirectory, h6Var));
                if (!crashesDirectory.exists()) {
                    crashesDirectory.mkdir();
                } else if (!crashesDirectory.isDirectory() && crashesDirectory.delete()) {
                    crashesDirectory.mkdir();
                }
                f6Var.startWatching();
                oa.I.E.storeReference(f6Var);
            }
            pdR.getClass();
            File nativeCrashDirectory = FileUtils.getNativeCrashDirectory(context3);
            String absolutePath = nativeCrashDirectory != null ? nativeCrashDirectory.getAbsolutePath() : null;
            if (absolutePath != null) {
                pdR.a.init(context3, new NativeCrashServiceConfig(absolutePath));
                List allCrashes = pdR.a.getAllCrashes();
                if (!allCrashes.isEmpty()) {
                    Kd kdB = pdR.b.b(context3, tg);
                    Iterator it = allCrashes.iterator();
                    while (it.hasNext()) {
                        kdB.newCrash((NativeCrash) it.next());
                    }
                }
                pdR.a.setDefaultCrashHandler(pdR.b.a(context3, tg));
            }
            new J5(ud.j.b(new Zg())).run();
            this.a = true;
        }
        oa.I.l().a();
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void onDestroy() {
        Gb gbL = oa.I.l();
        synchronized (gbL) {
            Iterator it = gbL.c.iterator();
            while (it.hasNext()) {
                ((mk) it.next()).onDestroy();
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void pauseUserSession(Bundle bundle) {
        Cf cf;
        bundle.setClassLoader(Cf.class.getClassLoader());
        String str = Cf.c;
        try {
            cf = (Cf) bundle.getParcelable("PROCESS_CFG_OBJ");
        } catch (Throwable unused) {
            cf = null;
        }
        Integer asInteger = cf != null ? cf.a.getAsInteger("PROCESS_CFG_PROCESS_ID") : null;
        if (asInteger != null) {
            this.h.b(asInteger.intValue());
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void reportData(int i, Bundle bundle) {
        this.j.getClass();
        List listE = (List) oa.I.v.a.get(Integer.valueOf(i));
        if (listE == null) {
            listE = ud.j.e();
        }
        if (listE.isEmpty()) {
            return;
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            ((InterfaceC0023ek) it.next()).reportData(i, bundle);
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void resumeUserSession(Bundle bundle) {
        Cf cf;
        bundle.setClassLoader(Cf.class.getClassLoader());
        String str = Cf.c;
        try {
            cf = (Cf) bundle.getParcelable("PROCESS_CFG_OBJ");
        } catch (Throwable unused) {
            cf = null;
        }
        Integer asInteger = cf != null ? cf.a.getAsInteger("PROCESS_CFG_PROCESS_ID") : null;
        if (asInteger != null) {
            this.h.c(asInteger.intValue());
        }
    }

    public C1(Context context, A1 a1, b4 b4Var, K1 k1, fa faVar, h2 h2Var, D1 d1) {
        this.a = false;
        this.b = context;
        this.c = a1;
        this.d = b4Var;
        this.e = k1;
        this.g = faVar;
        this.h = h2Var;
        this.i = d1;
        this.j = new eh();
    }

    public final void a(Bundle bundle) {
        bundle.setClassLoader(CounterConfiguration.class.getClassLoader());
        Q5.b(bundle);
        Tg tg = this.f;
        if (tg != null) {
            tg.a(Q5.b(bundle), bundle);
        }
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void a(Intent intent, int i) {
        ((u0) this.c).a.stopSelf(i);
    }

    @Override // io.appmetrica.analytics.impl.B1
    public final void a(Intent intent, int i, int i2) {
        ((u0) this.c).a.stopSelf(i2);
    }
}
