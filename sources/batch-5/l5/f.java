package l5;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import e5.p0;
import e5.r;
import e5.s;
import e5.t;
import e5.w;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f implements i {
    private final Context a;
    private final j b;
    private final g c;
    private final r d;
    private final l5.a e;
    private final k f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s f235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicReference<d> f236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicReference<v4.i<d>> f237i;

    class a implements v4.h<Void, Void> {
        a() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public Task<Void> a(Void r5) throws Throwable {
            JSONObject jSONObjectA = f.this.f.a(f.this.b, true);
            if (jSONObjectA != null) {
                d dVarB = f.this.c.b(jSONObjectA);
                f.this.e.c(dVarB.c, jSONObjectA);
                f.this.q(jSONObjectA, "Loaded settings: ");
                f fVar = f.this;
                fVar.r(fVar.b.f);
                f.this.f236h.set(dVarB);
                ((v4.i) f.this.f237i.get()).e(dVarB);
            }
            return v4.k.e(null);
        }
    }

    private d m(e eVar) throws Throwable {
        Exception e;
        d dVar = null;
        try {
            if (!e.SKIP_CACHE_LOOKUP.equals(eVar)) {
                JSONObject jSONObjectB = this.e.b();
                if (jSONObjectB != null) {
                    d dVarB = this.c.b(jSONObjectB);
                    if (dVarB != null) {
                        q(jSONObjectB, "Loaded cached settings: ");
                        long jA = this.d.a();
                        if (e.IGNORE_CACHE_EXPIRATION.equals(eVar) || !dVarB.a(jA)) {
                            try {
                                b5.f.f().i("Returning cached settings.");
                                dVar = dVarB;
                            } catch (Exception e2) {
                                e = e2;
                                dVar = dVarB;
                                b5.f.f().e("Failed to get cached settings", e);
                            }
                        } else {
                            b5.f.f().i("Cached settings have expired.");
                        }
                    } else {
                        b5.f.f().e("Failed to parse cached settings data.", null);
                    }
                } else {
                    b5.f.f().b("No cached settings data found.");
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return dVar;
    }

    public static f l(Context context, String str, w wVar, i5.b bVar, String str2, String str3, j5.f fVar, s sVar) {
        String strG = wVar.g();
        p0 p0Var = new p0();
        return new f(context, new j(str, wVar.h(), wVar.i(), wVar.j(), wVar, e5.g.h(new String[]{e5.g.n(context), str, str3, str2}), str3, str2, t.a(strG).e()), p0Var, new g(p0Var), new l5.a(fVar), new c(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), bVar), sVar);
    }

    private String n() {
        return e5.g.r(this.a).getString("existing_instance_identifier", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CommitPrefEdits"})
    public boolean r(String str) {
        SharedPreferences.Editor editorEdit = e5.g.r(this.a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    @Override // l5.i
    public Task<d> a() {
        return this.f237i.get().a();
    }

    @Override // l5.i
    public d b() {
        return this.f236h.get();
    }

    public Task<Void> o(Executor executor) {
        return p(e.USE_CACHE, executor);
    }

    f(Context context, j jVar, r rVar, g gVar, l5.a aVar, k kVar, s sVar) {
        AtomicReference<d> atomicReference = new AtomicReference<>();
        this.f236h = atomicReference;
        this.f237i = new AtomicReference<>(new v4.i());
        this.a = context;
        this.b = jVar;
        this.d = rVar;
        this.c = gVar;
        this.e = aVar;
        this.f = kVar;
        this.f235g = sVar;
        atomicReference.set(b.b(rVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(JSONObject jSONObject, String str) {
        b5.f.f().b(str + jSONObject.toString());
    }

    boolean k() {
        return !n().equals(this.b.f);
    }

    public Task<Void> p(e eVar, Executor executor) throws Throwable {
        d dVarM;
        if (!k() && (dVarM = m(eVar)) != null) {
            this.f236h.set(dVarM);
            this.f237i.get().e(dVarM);
            return v4.k.e(null);
        }
        d dVarM2 = m(e.IGNORE_CACHE_EXPIRATION);
        if (dVarM2 != null) {
            this.f236h.set(dVarM2);
            this.f237i.get().e(dVarM2);
        }
        return this.f235g.j(executor).p(executor, new a());
    }
}
