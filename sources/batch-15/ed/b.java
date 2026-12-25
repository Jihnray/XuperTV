package ed;

import android.os.Build;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends ed.c {
    private final td.f b = td.g.a(c.e);
    private final td.f c = td.g.a(a.e);
    private final td.f d = td.g.a(k.e);
    private final td.f e = td.g.a(C0003b.e);
    private final td.f f = td.g.a(f.e);
    private final td.f g = td.g.a(g.e);
    private final td.f h = td.g.a(h.e);
    private final td.f i = td.g.a(e.e);
    private final td.f j = td.g.a(d.e);
    private final td.f k = td.g.a(i.e);
    private final td.f l = td.g.a(j.e);

    static final class a extends l implements ee.a<String> {
        public static final a e = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return jd.a.a.c();
        }
    }

    /* JADX INFO: renamed from: ed.b$b, reason: collision with other inner class name */
    static final class C0003b extends l implements ee.a<String> {
        public static final C0003b e = new C0003b();

        C0003b() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return jd.a.a.a();
        }
    }

    static final class c extends l implements ee.a<String> {
        public static final c e = new c();

        c() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return jd.a.a.b();
        }
    }

    static final class d extends l implements ee.a<String> {
        public static final d e = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return jd.a.a.d();
        }
    }

    static final class e extends l implements ee.a<String> {
        public static final e e = new e();

        e() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return Build.CPU_ABI;
        }
    }

    static final class f extends l implements ee.a<String> {
        public static final f e = new f();

        f() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return Build.HARDWARE;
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

    static final class k extends l implements ee.a<String> {
        public static final k e = new k();

        k() {
            super(0);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke() {
            return jd.a.a.j();
        }
    }

    @Override // ed.c
    public boolean c() {
        return true;
    }

    private final String d() {
        return (String) this.c.getValue();
    }

    private final String e() {
        return (String) this.e.getValue();
    }

    private final String f() {
        return (String) this.b.getValue();
    }

    private final String g() {
        return (String) this.j.getValue();
    }

    private final String h() {
        return (String) this.i.getValue();
    }

    private final String i() {
        return (String) this.f.getValue();
    }

    private final String j() {
        return (String) this.g.getValue();
    }

    private final String k() {
        return (String) this.h.getValue();
    }

    private final String l() {
        return (String) this.k.getValue();
    }

    private final int m() {
        return ((Number) this.l.getValue()).intValue();
    }

    private final String n() {
        return (String) this.d.getValue();
    }

    @Override // ed.c
    public Iterable<Map.Entry<String, JsonElement>> a() {
        JsonObject jsonObject = new JsonObject();
        jd.a aVar = jd.a.a;
        jsonObject.addProperty("loginType", aVar.f());
        jsonObject.addProperty("appLanguage", f());
        jsonObject.addProperty("apkVersion", d());
        jsonObject.addProperty("sysVersion", n());
        jsonObject.addProperty("appId", e());
        jsonObject.addProperty("hardwareInfo", i());
        jsonObject.addProperty("model", j());
        jsonObject.addProperty("product", k());
        jsonObject.addProperty("cpu", h());
        jsonObject.addProperty("B29", g());
        jsonObject.addProperty("reserve1", l());
        jsonObject.addProperty("portalCode", aVar.g());
        jsonObject.addProperty("deviceToken", aVar.e());
        jsonObject.addProperty("sn", aVar.i());
        jsonObject.addProperty("sdkVer", Integer.valueOf(m()));
        Set setEntrySet = jsonObject.entrySet();
        kotlin.jvm.internal.k.e(setEntrySet, "newParams.entrySet()");
        return setEntrySet;
    }
}
