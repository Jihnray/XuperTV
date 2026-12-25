package l9;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cb.l1;
import core.request.result.LoginResult;
import eb.e0;
import eb.u;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.lang.reflect.Method;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import td.t;
import v2.f;
import va.y0;
import z0.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e {
    public static final e a;
    private static String b;
    private static final String c;
    private static final String d;
    private static final String e;

    static final class a extends l implements ee.l<String, String> {
        final /* synthetic */ boolean e;

        /* JADX INFO: renamed from: l9.e$a$a, reason: collision with other inner class name */
        public static final class C0006a implements y0 {
            C0006a() {
            }

            public <T> ic.b<T> N3() {
                return null;
            }

            public void d0(boolean z, String str) {
                k.f(str, "errCode");
            }

            public void p6(String str, String str2, String str3, String str4, boolean z, LoginResult loginResult) {
                k.f(str, "accountType");
                k.f(str2, "password");
                k.f(str3, "userName");
            }

            public void u5(boolean z, String str, String str2, String str3, String str4, LoginResult loginResult) {
                k.f(str, "accountType");
                k.f(str2, "password");
                k.f(str3, "userName");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z) {
            super(1);
            this.e = z;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke(String str) throws InterruptedException {
            k.f(str, "it");
            h.q.a().h();
            if (this.e) {
                l1.j(new l1(new C0006a(), null, 2, null), null, null, 3, null);
                Thread.sleep(100L);
            }
            return str;
        }
    }

    static final class b extends l implements ee.l<String, Boolean> {
        final /* synthetic */ boolean e;
        final /* synthetic */ Context f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, Context context) {
            super(1);
            this.e = z;
            this.f = context;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Boolean invoke(String str) {
            k.f(str, "it");
            if (!TextUtils.isEmpty(u.a.s()) && Build.VERSION.SDK_INT < 26 && !this.e) {
                Object systemService = this.f.getSystemService("activity");
                k.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                ActivityManager activityManager = (ActivityManager) systemService;
                try {
                    Method declaredMethod = activityManager.getClass().getDeclaredMethod("forceStopPackage", String.class);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(activityManager, str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return Boolean.TRUE;
        }
    }

    static final class c extends l implements ee.l<Boolean, t> {
        final /* synthetic */ Context e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context) {
            super(1);
            this.e = context;
        }

        public final void b(Boolean bool) {
            try {
                eb.a.a.b();
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            } catch (Exception unused) {
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            } catch (Throwable unused2) {
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Boolean) obj);
            return t.a;
        }
    }

    static final class d extends l implements ee.l<Throwable, t> {
        public static final d e = new d();

        d() {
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

    private e() {
    }

    static {
        e eVar = new e();
        a = eVar;
        b = eVar.getClass().getSimpleName();
        c = "xposed";
        d = "/system/lib/libxposed_art.so";
        e = "/system/lib64/libxposed_art.so";
    }

    public static /* synthetic */ void f(e eVar, Context context, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        eVar.e(context, str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean h(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        return (Boolean) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ee.l lVar, Object obj) {
        k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @SuppressLint({"CheckResult"})
    public final void e(Context context, String str, boolean z, boolean z2) {
        k.f(context, "context");
        k.f(str, "pkgName");
        e0.a.l0(null);
        v2.e.a("q");
        gc.d.a("stop");
        fa.d.a.h();
        Observable observableJust = Observable.just(str);
        final a aVar = new a(z2);
        Observable map = observableJust.map(new Function() { // from class: l9.a
            public final Object apply(Object obj) {
                return e.g(aVar, obj);
            }
        });
        final b bVar = new b(z, context);
        Observable observableCompose = map.map(new Function() { // from class: l9.b
            public final Object apply(Object obj) {
                return e.h(bVar, obj);
            }
        }).compose(f.b());
        final c cVar = new c(context);
        Consumer consumer = new Consumer() { // from class: l9.c
            public final void accept(Object obj) {
                e.i(cVar, obj);
            }
        };
        final d dVar = d.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: l9.d
            public final void accept(Object obj) {
                e.j(dVar, obj);
            }
        });
    }
}
