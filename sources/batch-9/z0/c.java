package z0;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bigbee.bean.request.AppBean;
import com.bigbee.db.EventDbModel;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import kotlin.jvm.internal.l;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c {
    private static AppBean c;
    public static final c a = new c();
    private static final String b = c.class.getSimpleName();
    private static String d = "";
    private static HashMap<String, Object> e = new HashMap<>();

    public static final class a implements g1.d.c {
        final /* synthetic */ String a;
        final /* synthetic */ HashMap<String, Object> b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ boolean e;
        final /* synthetic */ String f;
        final /* synthetic */ long g;
        final /* synthetic */ long h;

        a(String str, HashMap<String, Object> map, int i, String str2, boolean z, String str3, long j, long j2) {
            this.a = str;
            this.b = map;
            this.c = i;
            this.d = str2;
            this.e = z;
            this.f = str3;
            this.g = j;
            this.h = j2;
        }

        public void a() {
            String userName = !TextUtils.isEmpty(this.a) ? this.a : k.a.a().getUserName();
            HashMap<String, Object> map = new HashMap<>();
            HashMap<String, Object> map2 = this.b;
            if (map2 != null && map2.size() > 0) {
                map = this.b;
            }
            HashMap<String, Object> map3 = map;
            map3.put("httpStatus", Integer.valueOf(this.c));
            map3.put("uri", this.d);
            if (this.e) {
                map3.put("domain|DES", this.f);
            } else {
                map3.put("domain", this.f);
            }
            if (!TextUtils.isEmpty(userName) || !TextUtils.isEmpty(k.a.a().getUserName())) {
                if (userName == null && (userName = k.a.a().getUserName()) == null) {
                    userName = "";
                }
                map3.put("uname", userName);
            }
            g1.h hVar = g1.h.a;
            long jA = hVar.a();
            long j = this.g;
            g1.a aVar = g1.a.a;
            h.q.a().v(d.a.c("app_api", map3, (j - aVar.g()) + jA, (16 & 8) != 0 ? 0L : (this.h - aVar.g()) + hVar.a(), (16 & 16) != 0 ? false : false));
        }
    }

    static final class b extends l implements ee.l<String, t> {
        final /* synthetic */ long e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j) {
            super(1);
            this.e = j;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return t.a;
        }

        public final void invoke(String str) {
            g1.e.b.a().c("server_time", Long.valueOf(g1.h.a.a()));
            c.a.i(this.e);
        }
    }

    /* JADX INFO: renamed from: z0.c$c, reason: collision with other inner class name */
    static final class C0017c extends l implements ee.l<Throwable, t> {
        public static final C0017c e = new C0017c();

        C0017c() {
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

    private c() {
    }

    private final EventDbModel c(boolean z) {
        String tag;
        AppBean appBean = c;
        if (!TextUtils.isEmpty(appBean != null ? appBean.getTag() : null)) {
            HashMap<String, Object> map = e;
            AppBean appBean2 = c;
            if (appBean2 == null || (tag = appBean2.getTag()) == null) {
                tag = "";
            }
            map.put("tag", tag);
        }
        k kVar = k.a;
        if (!TextUtils.isEmpty(kVar.a().getUserName())) {
            HashMap<String, Object> map2 = e;
            String userName = kVar.a().getUserName();
            map2.put("uname", userName != null ? userName : "");
        }
        d dVar = d.a;
        HashMap<String, Object> map3 = e;
        AppBean appBean3 = c;
        long st = appBean3 != null ? appBean3.getSt() : 0L;
        AppBean appBean4 = c;
        return dVar.c("app", map3, st, appBean4 != null ? appBean4.getEt() : 0L, z);
    }

    public static /* synthetic */ void j(c cVar, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        cVar.i(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ void o(c cVar, boolean z, boolean z7, int i, Object obj) {
        if ((i & 2) != 0) {
            z7 = true;
        }
        cVar.n(z, z7);
    }

    public final void d(long j, long j2, String str, String str2, int i, String str3, HashMap<String, Object> map, boolean z, String str4, int i2) {
        kotlin.jvm.internal.k.f(str, "uri");
        kotlin.jvm.internal.k.f(str2, "domain");
        kotlin.jvm.internal.k.f(str4, "session");
        if (i < 0) {
            return;
        }
        g1.d.c.a().f(new a(str3, map, i, str, z, str2, j, j2));
    }

    public final void f(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        kotlin.jvm.internal.k.f(str, "mCode");
        kotlin.jvm.internal.k.f(str2, "title");
        kotlin.jvm.internal.k.f(str3, "host");
        kotlin.jvm.internal.k.f(str4, "bussType");
        kotlin.jvm.internal.k.f(str5, "cdnType");
        kotlin.jvm.internal.k.f(str6, "hCode");
        kotlin.jvm.internal.k.f(str7, "eCode");
        kotlin.jvm.internal.k.f(str8, "uri");
        HashMap<String, Object> map = new HashMap<>();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        map.put("mCode", str);
        map.put("cdnType", str5);
        map.put("bussType", str4);
        map.put("eCode", str7);
        map.put("title", str2);
        map.put("host", str3);
        map.put("hCode", str6);
        map.put("uri", str8);
        d.a.a("app_error_hint", map, jElapsedRealtime, jElapsedRealtime, false, true);
    }

    public final void g() {
        if (c != null) {
            h.q.a().G(c(false));
        }
        c = null;
    }

    public final void h(HashMap<String, Object> map) {
        kotlin.jvm.internal.k.f(map, "parameters");
        e = map;
    }

    public final void i(long j) {
        if (c == null) {
            if (j == 0) {
                j = g1.h.a.a() + (SystemClock.elapsedRealtime() - g1.a.a.g());
            }
            long j2 = j;
            k kVar = k.a;
            c = new AppBean(kVar.a().getAppVer(), kVar.a().getSysVer(), kVar.a().getUserId(), kVar.a().getUserName(), j2, ((long) 1000) + j2, d);
            h.q.a().G(c(true));
        }
    }

    public final void k(long j) {
        Observable observableCompose = Observable.just("ioSchedulers").compose(v2.f.c());
        final b bVar = new b(j);
        Consumer consumer = new Consumer() { // from class: z0.a
            public final void accept(Object obj) {
                c.l(bVar, obj);
            }
        };
        final C0017c c0017c = C0017c.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: z0.b
            public final void accept(Object obj) {
                c.m(c0017c, obj);
            }
        });
    }

    public final void n(boolean z, boolean z7) {
        if (c != null) {
            long jA = g1.h.a.a();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            AppBean appBean = c;
            long et = appBean != null ? appBean.getEt() : 0L;
            g1.a aVar = g1.a.a;
            if (aVar.g() < 1) {
                aVar.m(jElapsedRealtime);
            } else {
                et = jA + (jElapsedRealtime - aVar.g());
            }
            AppBean appBean2 = c;
            if (appBean2 != null) {
                if (et < (appBean2 != null ? appBean2.getSt() : 0L)) {
                    long j = 60000;
                    AppBean appBean3 = c;
                    et = j + (appBean3 != null ? appBean3.getSt() : 0L);
                }
                AppBean appBean4 = c;
                if (appBean4 != null) {
                    appBean4.setEt(et);
                }
                h.q.a().G(c(z));
                if (z) {
                    return;
                }
                c = null;
            }
        }
    }
}
