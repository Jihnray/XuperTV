package fd;

import android.os.Build;
import com.google.gson.Gson;
import core.request.proxy.bean.CombinedParams;
import core.request.proxy.bean.CommonParams;
import java.util.Locale;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c extends fd.a {
    private final td.f e = td.g.a(a.e);
    private final td.f f = td.g.a(e.e);
    private final td.f g = td.g.a(g.e);
    private final td.f h = td.g.a(h.e);
    private final td.f i = td.g.a(d.e);
    private final td.f j = td.g.a(b.e);
    private final td.f k = td.g.a(i.e);
    private final td.f l = td.g.a(j.e);
    private final td.f m = td.g.a(f.e);
    private final td.f n = td.g.a(new C0005c());

    static final class b extends l implements ee.a<String> {
        public static final b e = new b();

        b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return jd.a.a.d();
        }
    }

    /* JADX INFO: renamed from: fd.c$c, reason: collision with other inner class name */
    static final class C0005c extends l implements ee.a<CommonParams> {
        C0005c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final CommonParams invoke() {
            return c.this.o();
        }
    }

    static final class d extends l implements ee.a<String> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return Build.CPU_ABI;
        }
    }

    static final class e extends l implements ee.a<String> {
        public static final e e = new e();

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return Build.HARDWARE;
        }
    }

    static final class f extends l implements ee.a<String> {
        public static final f e = new f();

        f() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return jd.a.a.f();
        }
    }

    static final class g extends l implements ee.a<String> {
        public static final g e = new g();

        g() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return Build.MODEL;
        }
    }

    static final class h extends l implements ee.a<String> {
        public static final h e = new h();

        h() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return Build.PRODUCT;
        }
    }

    static final class i extends l implements ee.a<String> {
        public static final i e = new i();

        i() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return jd.a.a.h();
        }
    }

    static final class j extends l implements ee.a<Integer> {
        public static final j e = new j();

        j() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final Integer invoke() {
            return Integer.valueOf(Build.VERSION.SDK_INT);
        }
    }

    public final String d(Object obj) {
        String json;
        try {
            if (obj == null || k.a(obj, "")) {
                Gson gsonA = kd.d.a.a();
                json = gsonA != null ? gsonA.toJson(g()) : null;
                return json == null ? "" : json;
            }
            CombinedParams combinedParams = new CombinedParams(g(), obj);
            Gson gsonA2 = kd.d.a.a();
            json = gsonA2 != null ? gsonA2.toJson(combinedParams) : null;
            return json == null ? "" : json;
        } catch (Exception unused) {
            return "";
        }
    }

    static final class a extends l implements ee.a<String> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return Locale.getDefault().getLanguage();
        }
    }

    private final String e() {
        return (String) this.e.getValue();
    }

    private final String f() {
        return (String) this.j.getValue();
    }

    private final String h() {
        return (String) this.i.getValue();
    }

    private final String i() {
        return (String) this.f.getValue();
    }

    private final String j() {
        return (String) this.m.getValue();
    }

    private final String k() {
        return (String) this.g.getValue();
    }

    private final String l() {
        return (String) this.h.getValue();
    }

    private final String m() {
        return (String) this.k.getValue();
    }

    private final int n() {
        return ((Number) this.l.getValue()).intValue();
    }

    public final CommonParams g() {
        return (CommonParams) this.n.getValue();
    }

    public final CommonParams o() {
        String strJ = j();
        String strE = e();
        k.e(strE, "appLanguage");
        String strA = a();
        String strC = c();
        String strB = b();
        String strI = i();
        k.e(strI, "hardware");
        String strK = k();
        k.e(strK, "model");
        String strL = l();
        k.e(strL, "product");
        String strH = h();
        k.e(strH, "cpu");
        String strF = f();
        String strM = m();
        jd.a aVar = jd.a.a;
        return new CommonParams(strJ, strE, strA, strC, strB, strI, strK, strL, strH, strF, strM, aVar.g(), aVar.e(), aVar.i(), n());
    }
}
