package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.bc;
import com.google.android.gms.internal.measurement.te;
import com.google.android.gms.internal.measurement.ve;
import com.google.android.gms.internal.measurement.zd;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k4 extends w8 implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f81d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Map f82e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Map f83f;
    final Map g;
    private final Map h;
    private final Map i;
    final l.g j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final te f84k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f85l;
    private final Map m;
    private final Map n;

    @Override // com.google.android.gms.measurement.internal.w8
    protected final boolean l() {
        return false;
    }

    private final com.google.android.gms.internal.measurement.a4 m(String str, byte[] bArr) {
        if (bArr == null) {
            return com.google.android.gms.internal.measurement.a4.F();
        }
        try {
            com.google.android.gms.internal.measurement.a4 a4Var = (com.google.android.gms.internal.measurement.a4) ((com.google.android.gms.internal.measurement.z3) j9.C(com.google.android.gms.internal.measurement.a4.C(), bArr)).n();
            ((j5) this).a.b().v().c("Parsed config. version, gmp_app_id", a4Var.R() ? Long.valueOf(a4Var.A()) : null, a4Var.Q() ? a4Var.G() : null);
            return a4Var;
        } catch (com.google.android.gms.internal.measurement.o9 e8) {
            ((j5) this).a.b().w().c("Unable to merge remote config. appId", m3.z(str), e8);
            return com.google.android.gms.internal.measurement.a4.F();
        } catch (RuntimeException e9) {
            ((j5) this).a.b().w().c("Unable to merge remote config. appId", m3.z(str), e9);
            return com.google.android.gms.internal.measurement.a4.F();
        }
    }

    private final void n(String str, com.google.android.gms.internal.measurement.z3 z3Var) {
        HashSet hashSet = new HashSet();
        l.a aVar = new l.a();
        l.a aVar2 = new l.a();
        l.a aVar3 = new l.a();
        if (z3Var != null) {
            zd.c();
            if (((j5) this).a.z().B(null, c3.f41n0)) {
                Iterator it = z3Var.z().iterator();
                while (it.hasNext()) {
                    hashSet.add(((com.google.android.gms.internal.measurement.w3) it.next()).z());
                }
            }
            for (int i = 0; i < z3Var.q(); i++) {
                com.google.android.gms.internal.measurement.x3 x3Var = (com.google.android.gms.internal.measurement.x3) z3Var.s(i).u();
                if (x3Var.t().isEmpty()) {
                    ((j5) this).a.b().w().a("EventConfig contained null event name");
                } else {
                    String strT = x3Var.t();
                    String strB = r4.q.b(x3Var.t());
                    if (!TextUtils.isEmpty(strB)) {
                        x3Var.s(strB);
                        z3Var.u(i, x3Var);
                    }
                    if (x3Var.y() && x3Var.u()) {
                        aVar.put(strT, Boolean.TRUE);
                    }
                    if (x3Var.z() && x3Var.v()) {
                        aVar2.put(x3Var.t(), Boolean.TRUE);
                    }
                    if (x3Var.A()) {
                        if (x3Var.q() < 2 || x3Var.q() > 65535) {
                            ((j5) this).a.b().w().c("Invalid sampling rate. Event name, sample rate", x3Var.t(), Integer.valueOf(x3Var.q()));
                        } else {
                            aVar3.put(x3Var.t(), Integer.valueOf(x3Var.q()));
                        }
                    }
                }
            }
        }
        this.f82e.put(str, hashSet);
        this.f83f.put(str, aVar);
        this.g.put(str, aVar2);
        this.i.put(str, aVar3);
    }

    private static final Map q(com.google.android.gms.internal.measurement.a4 a4Var) {
        l.a aVar = new l.a();
        if (a4Var != null) {
            for (com.google.android.gms.internal.measurement.e4 e4Var : a4Var.L()) {
                aVar.put(e4Var.z(), e4Var.A());
            }
        }
        return aVar;
    }

    final boolean D(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_internal"));
    }

    final boolean G(String str) {
        return "1".equals(e(str, "measurement.upload.blacklist_public"));
    }

    k4(g9 g9Var) {
        super(g9Var);
        this.f81d = new l.a();
        this.f82e = new l.a();
        this.f83f = new l.a();
        this.g = new l.a();
        this.h = new l.a();
        this.f85l = new l.a();
        this.m = new l.a();
        this.n = new l.a();
        this.i = new l.a();
        this.j = new h4(this, 20);
        this.f84k = new i4(this);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:33:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:38:0x0134 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0131: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:299), block:B:36:0x0131 */
    private final void o(String str) throws Throwable {
        Throwable th;
        SQLiteException e8;
        Cursor cursorQuery;
        Cursor cursor;
        i iVar;
        String string;
        i();
        h();
        a4.n.e(str);
        if (this.h.get(str) == null) {
            l lVarW = this.b.W();
            a4.n.e(str);
            lVarW.h();
            lVarW.i();
            Cursor cursor2 = null;
            try {
                try {
                    cursorQuery = lVarW.P().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string2 = cursorQuery.getString(1);
                            if (((j5) lVarW).a.z().B(null, c3.y0)) {
                                string = cursorQuery.getString(2);
                            } else {
                                string = null;
                            }
                            if (cursorQuery.moveToNext()) {
                                ((j5) lVarW).a.b().r().b("Got multiple records for app config, expected one. appId", m3.z(str));
                            }
                            if (blob != null) {
                                iVar = new i(blob, string2, string);
                                cursorQuery.close();
                            } else {
                                cursorQuery.close();
                                iVar = null;
                            }
                        } else {
                            cursorQuery.close();
                            iVar = null;
                        }
                    } catch (SQLiteException e9) {
                        e8 = e9;
                        ((j5) lVarW).a.b().r().c("Error querying remote config. appId", m3.z(str), e8);
                        if (cursorQuery != null) {
                        }
                        iVar = null;
                        if (iVar == null) {
                            this.f81d.put(str, null);
                            this.f83f.put(str, null);
                            this.f82e.put(str, null);
                            this.g.put(str, null);
                            this.h.put(str, null);
                            this.f85l.put(str, null);
                            this.m.put(str, null);
                            this.n.put(str, null);
                            this.i.put(str, null);
                            return;
                        }
                        com.google.android.gms.internal.measurement.z3 z3Var = (com.google.android.gms.internal.measurement.z3) m(str, iVar.a).u();
                        n(str, z3Var);
                        this.f81d.put(str, q((com.google.android.gms.internal.measurement.a4) z3Var.n()));
                        this.h.put(str, (com.google.android.gms.internal.measurement.a4) z3Var.n());
                        p(str, (com.google.android.gms.internal.measurement.a4) z3Var.n());
                        this.f85l.put(str, z3Var.v());
                        this.m.put(str, iVar.b);
                        this.n.put(str, iVar.c);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e10) {
                e8 = e10;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
            if (iVar == null) {
                this.f81d.put(str, null);
                this.f83f.put(str, null);
                this.f82e.put(str, null);
                this.g.put(str, null);
                this.h.put(str, null);
                this.f85l.put(str, null);
                this.m.put(str, null);
                this.n.put(str, null);
                this.i.put(str, null);
                return;
            }
            com.google.android.gms.internal.measurement.z3 z3Var2 = (com.google.android.gms.internal.measurement.z3) m(str, iVar.a).u();
            n(str, z3Var2);
            this.f81d.put(str, q((com.google.android.gms.internal.measurement.a4) z3Var2.n()));
            this.h.put(str, (com.google.android.gms.internal.measurement.a4) z3Var2.n());
            p(str, (com.google.android.gms.internal.measurement.a4) z3Var2.n());
            this.f85l.put(str, z3Var2.v());
            this.m.put(str, iVar.b);
            this.n.put(str, iVar.c);
        }
    }

    private final void p(final String str, com.google.android.gms.internal.measurement.a4 a4Var) {
        if (a4Var.y() != 0) {
            ((j5) this).a.b().v().b("EES programs found", Integer.valueOf(a4Var.y()));
            com.google.android.gms.internal.measurement.p5 p5Var = (com.google.android.gms.internal.measurement.p5) a4Var.K().get(0);
            try {
                com.google.android.gms.internal.measurement.e1 e1Var = new com.google.android.gms.internal.measurement.e1();
                e1Var.d("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.f4
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return new bc("internal.remoteConfig", new j4(this.a, str));
                    }
                });
                e1Var.d("internal.appMetadata", new r4.l(this, str));
                e1Var.d("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.g4
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return new ve(this.a.f84k);
                    }
                });
                e1Var.c(p5Var);
                this.j.f(str, e1Var);
                ((j5) this).a.b().v().c("EES program loaded for appId, activities", str, Integer.valueOf(p5Var.y().y()));
                Iterator it = p5Var.y().B().iterator();
                while (it.hasNext()) {
                    ((j5) this).a.b().v().b("EES program activity", ((com.google.android.gms.internal.measurement.n5) it.next()).z());
                }
                return;
            } catch (com.google.android.gms.internal.measurement.a2 unused) {
                ((j5) this).a.b().r().b("Failed to load EES program. appId", str);
                return;
            }
        }
        this.j.g(str);
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.internal.measurement.e1 s(k4 k4Var, String str) throws Throwable {
        k4Var.i();
        a4.n.e(str);
        if (!k4Var.C(str)) {
            return null;
        }
        if (k4Var.h.containsKey(str) && k4Var.h.get(str) != null) {
            k4Var.p(str, (com.google.android.gms.internal.measurement.a4) k4Var.h.get(str));
        } else {
            k4Var.o(str);
        }
        return (com.google.android.gms.internal.measurement.e1) k4Var.j.k().get(str);
    }

    final void A(String str) {
        h();
        this.h.remove(str);
    }

    final boolean B(String str) throws Throwable {
        h();
        com.google.android.gms.internal.measurement.a4 a4VarT = t(str);
        if (a4VarT == null) {
            return false;
        }
        return a4VarT.O();
    }

    public final boolean C(String str) {
        com.google.android.gms.internal.measurement.a4 a4Var;
        if (TextUtils.isEmpty(str) || (a4Var = (com.google.android.gms.internal.measurement.a4) this.h.get(str)) == null || a4Var.y() == 0) {
            return false;
        }
        return true;
    }

    final boolean E(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean F(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if (D(str) && o9.W(str2)) {
            return true;
        }
        if (G(str) && o9.X(str2)) {
            return true;
        }
        Map map = (Map) this.f83f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    protected final boolean H(String str, byte[] bArr, String str2, String str3) {
        i();
        h();
        a4.n.e(str);
        com.google.android.gms.internal.measurement.z3 z3Var = (com.google.android.gms.internal.measurement.z3) m(str, bArr).u();
        if (z3Var == null) {
            return false;
        }
        n(str, z3Var);
        p(str, (com.google.android.gms.internal.measurement.a4) z3Var.n());
        this.h.put(str, (com.google.android.gms.internal.measurement.a4) z3Var.n());
        this.f85l.put(str, z3Var.v());
        this.m.put(str, str2);
        this.n.put(str, str3);
        this.f81d.put(str, q((com.google.android.gms.internal.measurement.a4) z3Var.n()));
        this.b.W().n(str, new ArrayList(z3Var.y()));
        try {
            z3Var.t();
            bArr = ((com.google.android.gms.internal.measurement.a4) z3Var.n()).j();
        } catch (RuntimeException e8) {
            ((j5) this).a.b().w().c("Unable to serialize reduced-size config. Storing full config instead. appId", m3.z(str), e8);
        }
        l lVarW = this.b.W();
        a4.n.e(str);
        lVarW.h();
        lVarW.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        if (((j5) lVarW).a.z().B(null, c3.y0)) {
            contentValues.put("e_tag", str3);
        }
        try {
            if (lVarW.P().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                ((j5) lVarW).a.b().r().b("Failed to update remote config (got 0). appId", m3.z(str));
            }
        } catch (SQLiteException e9) {
            ((j5) lVarW).a.b().r().c("Error storing remote config. appId", m3.z(str), e9);
        }
        this.h.put(str, (com.google.android.gms.internal.measurement.a4) z3Var.n());
        return true;
    }

    final boolean I(String str) throws Throwable {
        h();
        o(str);
        if (this.f82e.get(str) != null && ((Set) this.f82e.get(str)).contains("app_instance_id")) {
            return true;
        }
        return false;
    }

    final boolean J(String str) throws Throwable {
        h();
        o(str);
        if (this.f82e.get(str) == null) {
            return false;
        }
        if (!((Set) this.f82e.get(str)).contains("device_model") && !((Set) this.f82e.get(str)).contains("device_info")) {
            return false;
        }
        return true;
    }

    final boolean K(String str) throws Throwable {
        h();
        o(str);
        if (this.f82e.get(str) != null && ((Set) this.f82e.get(str)).contains("enhanced_user_id")) {
            return true;
        }
        return false;
    }

    final boolean L(String str) throws Throwable {
        h();
        o(str);
        if (this.f82e.get(str) != null && ((Set) this.f82e.get(str)).contains("google_signals")) {
            return true;
        }
        return false;
    }

    final boolean M(String str) throws Throwable {
        h();
        o(str);
        if (this.f82e.get(str) == null) {
            return false;
        }
        if (!((Set) this.f82e.get(str)).contains("os_version") && !((Set) this.f82e.get(str)).contains("device_info")) {
            return false;
        }
        return true;
    }

    final boolean N(String str) throws Throwable {
        h();
        o(str);
        if (this.f82e.get(str) != null && ((Set) this.f82e.get(str)).contains("user_id")) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.g
    public final String e(String str, String str2) throws Throwable {
        h();
        o(str);
        Map map = (Map) this.f81d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    final int r(String str, String str2) throws Throwable {
        Integer num;
        h();
        o(str);
        Map map = (Map) this.i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    protected final com.google.android.gms.internal.measurement.a4 t(String str) throws Throwable {
        i();
        h();
        a4.n.e(str);
        o(str);
        return (com.google.android.gms.internal.measurement.a4) this.h.get(str);
    }

    protected final String u(String str) {
        h();
        return (String) this.n.get(str);
    }

    protected final String v(String str) {
        h();
        return (String) this.m.get(str);
    }

    final String w(String str) throws Throwable {
        h();
        o(str);
        return (String) this.f85l.get(str);
    }

    final Set y(String str) throws Throwable {
        h();
        o(str);
        return (Set) this.f82e.get(str);
    }

    protected final void z(String str) {
        h();
        this.m.put(str, null);
    }
}
