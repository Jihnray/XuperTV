package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.ce;
import com.google.android.gms.internal.measurement.hd;
import com.google.android.gms.internal.measurement.xc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p6 extends x3 {
    protected o6 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r4.t f136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f138f;
    private final AtomicReference g;
    private final Object h;
    private r4.b i;
    private int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicLong f139k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f140l;
    private int m;
    final v9 n;
    protected boolean o;
    private final n9 p;

    static /* bridge */ /* synthetic */ void b0(p6 p6Var, r4.b bVar, r4.b bVar2) {
        boolean z;
        r4.a[] aVarArr = {r4.a.c, r4.a.b};
        int i = 0;
        while (true) {
            if (i >= 2) {
                z = false;
                break;
            }
            r4.a aVar = aVarArr[i];
            if (!bVar2.i(aVar) && bVar.i(aVar)) {
                z = true;
                break;
            }
            i++;
        }
        boolean zL = bVar.l(bVar2, new r4.a[]{r4.a.c, r4.a.b});
        if (z || zL) {
            ((j5) p6Var).a.B().v();
        }
    }

    protected final boolean n() {
        return false;
    }

    public final void r(String str, String str2, Bundle bundle) {
        s(str, str2, bundle, true, true, ((j5) this).a.c().currentTimeMillis());
    }

    public final void s(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        String str3 = str == null ? "app" : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (str2 == "screen_view" || (str2 != null && str2.equals("screen_view"))) {
            ((j5) this).a.K().E(bundle2, j);
        } else {
            A(str3, str2, j, bundle2, z2, !z2 || this.f136d == null || o9.W(str2), z, null);
        }
    }

    protected final void w(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        boolean z4;
        Bundle[] bundleArr;
        a4.n.e(str);
        a4.n.i(bundle);
        h();
        i();
        if (!((j5) this).a.o()) {
            ((j5) this).a.b().q().a("Event not sent since app measurement is disabled");
            return;
        }
        List listU = ((j5) this).a.B().u();
        if (listU != null && !listU.contains(str2)) {
            ((j5) this).a.b().q().c("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        if (!this.f138f) {
            this.f138f = true;
            try {
                try {
                    (!((j5) this).a.s() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, ((j5) this).a.f().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, ((j5) this).a.f());
                } catch (Exception e8) {
                    ((j5) this).a.b().w().b("Failed to invoke Tag Manager's initialize() method", e8);
                }
            } catch (ClassNotFoundException unused) {
                ((j5) this).a.b().u().a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            ((j5) this).a.d();
            M("auto", "_lgclid", bundle.getString("gclid"), ((j5) this).a.c().currentTimeMillis());
        }
        ((j5) this).a.d();
        if (z && o9.a0(str2)) {
            ((j5) this).a.N().z(bundle, ((j5) this).a.F().w.a());
        }
        if (!z3) {
            ((j5) this).a.d();
            if (!"_iap".equals(str2)) {
                o9 o9VarN = ((j5) this).a.N();
                int i = 2;
                if (o9VarN.R("event", str2)) {
                    if (o9VarN.N("event", r4.q.a, r4.q.b, str2)) {
                        ((j5) o9VarN).a.z();
                        if (o9VarN.M("event", 40, str2)) {
                            i = 0;
                        }
                    } else {
                        i = 13;
                    }
                }
                if (i != 0) {
                    ((j5) this).a.b().s().b("Invalid public event name. Event will not be logged (FE)", ((j5) this).a.D().d(str2));
                    o9 o9VarN2 = ((j5) this).a.N();
                    ((j5) this).a.z();
                    ((j5) this).a.N().B(this.p, null, i, "_ev", o9VarN2.r(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        ((j5) this).a.d();
        u6 u6VarS = ((j5) this).a.K().s(false);
        if (u6VarS != null && !bundle.containsKey("_sc")) {
            u6VarS.f181d = true;
        }
        o9.y(u6VarS, bundle, z && !z3);
        boolean zEquals = "am".equals(str);
        boolean zW = o9.W(str2);
        if (!z || this.f136d == null || zW) {
            z4 = zEquals;
        } else {
            if (!zEquals) {
                ((j5) this).a.b().q().c("Passing event to registered event handler (FE)", ((j5) this).a.D().d(str2), ((j5) this).a.D().b(bundle));
                a4.n.i(this.f136d);
                this.f136d.a(str, str2, bundle, j);
                return;
            }
            z4 = true;
        }
        if (((j5) this).a.r()) {
            int iK0 = ((j5) this).a.N().k0(str2);
            if (iK0 != 0) {
                ((j5) this).a.b().s().b("Invalid event name. Event will not be logged (FE)", ((j5) this).a.D().d(str2));
                o9 o9VarN3 = ((j5) this).a.N();
                ((j5) this).a.z();
                ((j5) this).a.N().B(this.p, str3, iK0, "_ev", o9VarN3.r(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleV0 = ((j5) this).a.N().v0(str3, str2, bundle, e4.e.c("_o", "_sn", "_sc", "_si"), z3);
            a4.n.i(bundleV0);
            ((j5) this).a.d();
            if (((j5) this).a.K().s(false) != null && "_ae".equals(str2)) {
                p8 p8Var = ((j5) this).a.M().f166e;
                long jElapsedRealtime = ((j5) p8Var.f141d).a.c().elapsedRealtime();
                long j2 = jElapsedRealtime - p8Var.b;
                p8Var.b = jElapsedRealtime;
                if (j2 > 0) {
                    ((j5) this).a.N().w(bundleV0, j2);
                }
            }
            xc.c();
            if (((j5) this).a.z().B(null, c3.f36e0)) {
                if (!"auto".equals(str) && "_ssr".equals(str2)) {
                    o9 o9VarN4 = ((j5) this).a.N();
                    String string = bundleV0.getString("_ffr");
                    if (e4.m.a(string)) {
                        string = null;
                    } else if (string != null) {
                        string = string.trim();
                    }
                    if (r4.e0.a(string, ((j5) o9VarN4).a.F().t.a())) {
                        ((j5) o9VarN4).a.b().q().a("Not logging duplicate session_start_with_rollout event");
                        return;
                    }
                    ((j5) o9VarN4).a.F().t.b(string);
                } else if ("_ae".equals(str2)) {
                    String strA = ((j5) ((j5) this).a.N()).a.F().t.a();
                    if (!TextUtils.isEmpty(strA)) {
                        bundleV0.putString("_ffr", strA);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleV0);
            if (((j5) this).a.F().o.a() > 0 && ((j5) this).a.F().v(j) && ((j5) this).a.F().q.b()) {
                ((j5) this).a.b().v().a("Current session is expired, remove the session number, ID, and engagement time");
                M("auto", "_sid", null, ((j5) this).a.c().currentTimeMillis());
                M("auto", "_sno", null, ((j5) this).a.c().currentTimeMillis());
                M("auto", "_se", null, ((j5) this).a.c().currentTimeMillis());
            }
            if (bundleV0.getLong("extend_session", 0L) == 1) {
                ((j5) this).a.b().v().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                ((j5) this).a.M().f165d.b(j, true);
            }
            ArrayList arrayList2 = new ArrayList(bundleV0.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str4 = (String) arrayList2.get(i2);
                if (str4 != null) {
                    ((j5) this).a.N();
                    Object obj = bundleV0.get(str4);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[]{(Bundle) obj};
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleV0.putParcelableArray(str4, bundleArr);
                    }
                }
            }
            int i3 = 0;
            while (i3 < arrayList.size()) {
                Bundle bundleU0 = (Bundle) arrayList.get(i3);
                String str5 = i3 != 0 ? "_ep" : str2;
                bundleU0.putString("_o", str);
                if (z2) {
                    bundleU0 = ((j5) this).a.N().u0(bundleU0);
                }
                Bundle bundle2 = bundleU0;
                ((j5) this).a.L().o(new v(str5, new t(bundle2), str, j), str3);
                if (!z4) {
                    Iterator it = this.f137e.iterator();
                    while (it.hasNext()) {
                        ((r4.u) it.next()).a(str, str2, new Bundle(bundle2), j);
                    }
                }
                i3++;
            }
            ((j5) this).a.d();
            if (((j5) this).a.K().s(false) == null || !"_ae".equals(str2)) {
                return;
            }
            ((j5) this).a.M().f166e.d(true, true, ((j5) this).a.c().elapsedRealtime());
        }
    }

    protected final void A(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelable);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        ((j5) this).a.a().z(new v5(this, str, str2, j, bundle2, z, z2, z3, str3));
    }

    final void B(String str, String str2, long j, Object obj) {
        ((j5) this).a.a().z(new w5(this, str, str2, obj, j));
    }

    final void C(String str) {
        this.g.set(str);
    }

    public final void D(Bundle bundle) {
        E(bundle, ((j5) this).a.c().currentTimeMillis());
    }

    public final void G(r4.b bVar, int i, long j) {
        r4.b bVar2;
        boolean z;
        boolean zK;
        boolean z2;
        r4.b bVarD = bVar;
        i();
        if (i != -10 && bVar.e() == null && bVar.f() == null) {
            ((j5) this).a.b().x().a("Discarding empty consent settings");
            return;
        }
        synchronized (this.h) {
            bVar2 = this.i;
            z = false;
            if (r4.b.j(i, this.j)) {
                zK = bVarD.k(this.i);
                r4.a aVar = r4.a.c;
                if (bVarD.i(aVar) && !this.i.i(aVar)) {
                    z = true;
                }
                bVarD = bVarD.d(this.i);
                this.i = bVarD;
                this.j = i;
                z2 = z;
                z = true;
            } else {
                zK = false;
                z2 = false;
            }
        }
        if (!z) {
            ((j5) this).a.b().u().b("Ignoring lower-priority consent settings, proposed settings", bVarD);
            return;
        }
        long andIncrement = this.f139k.getAndIncrement();
        if (zK) {
            this.g.set(null);
            ((j5) this).a.a().A(new j6(this, bVarD, j, i, andIncrement, z2, bVar2));
            return;
        }
        k6 k6Var = new k6(this, bVarD, i, andIncrement, z2, bVar2);
        if (i == 30 || i == -10) {
            ((j5) this).a.a().A(k6Var);
        } else {
            ((j5) this).a.a().z(k6Var);
        }
    }

    public final void K(String str, String str2, Object obj, boolean z) {
        L("auto", "_ldl", obj, true, ((j5) this).a.c().currentTimeMillis());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f */
    public final void L(String str, String str2, Object obj, boolean z, long j) {
        int iN0;
        String str3 = str == null ? "app" : str;
        if (z) {
            iN0 = ((j5) this).a.N().n0(str2);
        } else {
            o9 o9VarN = ((j5) this).a.N();
            if (!o9VarN.R("user property", str2)) {
                iN0 = 6;
            } else if (o9VarN.N("user property", r4.s.a, null, str2)) {
                ((j5) o9VarN).a.z();
                if (o9VarN.M("user property", 24, str2)) {
                    iN0 = 0;
                } else {
                    iN0 = 6;
                }
            } else {
                iN0 = 15;
            }
        }
        if (iN0 != 0) {
            o9 o9VarN2 = ((j5) this).a.N();
            ((j5) this).a.z();
            ((j5) this).a.N().B(this.p, null, iN0, "_ev", o9VarN2.r(str2, 24, true), str2 != null ? str2.length() : 0);
        } else {
            if (obj == null) {
                B(str3, str2, j, null);
                return;
            }
            int iJ0 = ((j5) this).a.N().j0(str2, obj);
            if (iJ0 != 0) {
                o9 o9VarN3 = ((j5) this).a.N();
                ((j5) this).a.z();
                ((j5) this).a.N().B(this.p, null, iJ0, "_ev", o9VarN3.r(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0);
            } else {
                Object objP = ((j5) this).a.N().p(str2, obj);
                if (objP != null) {
                    B(str3, str2, j, objP);
                }
            }
        }
    }

    public final Boolean R() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) ((j5) this).a.a().r(atomicReference, 15000L, "boolean test flag value", new b6(this, atomicReference));
    }

    public final Double S() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) ((j5) this).a.a().r(atomicReference, 15000L, "double test flag value", new h6(this, atomicReference));
    }

    public final Integer T() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) ((j5) this).a.a().r(atomicReference, 15000L, "int test flag value", new g6(this, atomicReference));
    }

    public final Long U() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) ((j5) this).a.a().r(atomicReference, 15000L, "long test flag value", new f6(this, atomicReference));
    }

    public final String V() {
        return (String) this.g.get();
    }

    public final String W() {
        u6 u6VarR = ((j5) this).a.K().r();
        if (u6VarR != null) {
            return u6VarR.b;
        }
        return null;
    }

    public final String X() {
        u6 u6VarR = ((j5) this).a.K().r();
        if (u6VarR != null) {
            return u6VarR.a;
        }
        return null;
    }

    public final String Y() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) ((j5) this).a.a().r(atomicReference, 15000L, "String test flag value", new e6(this, atomicReference));
    }

    public final ArrayList Z(String str, String str2) {
        if (((j5) this).a.a().C()) {
            ((j5) this).a.b().r().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        ((j5) this).a.d();
        if (c.a()) {
            ((j5) this).a.b().r().a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        ((j5) this).a.a().r(atomicReference, 5000L, "get conditional user properties", new a6(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return o9.v(list);
        }
        ((j5) this).a.b().r().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final Map a0(String str, String str2, boolean z) {
        if (((j5) this).a.a().C()) {
            ((j5) this).a.b().r().a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        ((j5) this).a.d();
        if (c.a()) {
            ((j5) this).a.b().r().a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        ((j5) this).a.a().r(atomicReference, 5000L, "get user properties", new c6(this, atomicReference, null, str, str2, z));
        List<k9> list = (List) atomicReference.get();
        if (list == null) {
            ((j5) this).a.b().r().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.emptyMap();
        }
        l.a aVar = new l.a(list.size());
        for (k9 k9Var : list) {
            Object objF = k9Var.f();
            if (objF != null) {
                aVar.put(k9Var.b, objF);
            }
        }
        return aVar;
    }

    public final void o(String str, String str2, Bundle bundle) {
        long jCurrentTimeMillis = ((j5) this).a.c().currentTimeMillis();
        a4.n.e(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        ((j5) this).a.a().z(new z5(this, bundle2));
    }

    public final void p() {
        if (!(((j5) this).a.f().getApplicationContext() instanceof Application) || this.c == null) {
            return;
        }
        ((Application) ((j5) this).a.f().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.c);
    }

    final /* synthetic */ void q(Bundle bundle) {
        if (bundle == null) {
            ((j5) this).a.F().w.b(new Bundle());
            return;
        }
        Bundle bundleA = ((j5) this).a.F().w.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (((j5) this).a.N().U(obj)) {
                    ((j5) this).a.N().B(this.p, null, 27, null, null, 0);
                }
                ((j5) this).a.b().x().c("Invalid default event parameter type. Name, value", str, obj);
            } else if (o9.W(str)) {
                ((j5) this).a.b().x().b("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleA.remove(str);
            } else {
                o9 o9VarN = ((j5) this).a.N();
                ((j5) this).a.z();
                if (o9VarN.P("param", str, 100, obj)) {
                    ((j5) this).a.N().C(bundleA, str, obj);
                }
            }
        }
        ((j5) this).a.N();
        int iM = ((j5) this).a.z().m();
        if (bundleA.size() > iM) {
            int i = 0;
            for (String str2 : new TreeSet(bundleA.keySet())) {
                i++;
                if (i > iM) {
                    bundleA.remove(str2);
                }
            }
            ((j5) this).a.N().B(this.p, null, 26, null, null, 0);
            ((j5) this).a.b().x().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        ((j5) this).a.F().w.b(bundleA);
        ((j5) this).a.L().v(bundleA);
    }

    public final void y(long j) {
        this.g.set(null);
        ((j5) this).a.a().z(new x5(this, j));
    }

    protected p6(q4 q4Var) {
        super(q4Var);
        this.f137e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.o = true;
        this.p = new d6(this);
        this.g = new AtomicReference();
        this.i = new r4.b(null, null);
        this.j = 100;
        this.f140l = -1L;
        this.m = 100;
        this.f139k = new AtomicLong(0L);
        this.n = new v9(q4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(Boolean bool, boolean z) {
        h();
        i();
        ((j5) this).a.b().q().b("Setting app measurement enabled (FE)", bool);
        ((j5) this).a.F().s(bool);
        if (z) {
            a4 a4VarF = ((j5) this).a.F();
            q4 q4Var = ((j5) a4VarF).a;
            a4VarF.h();
            SharedPreferences.Editor editorEdit = a4VarF.o().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (!((j5) this).a.p() && (bool == null || bool.booleanValue())) {
            return;
        }
        P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P() {
        long j;
        h();
        String strA = ((j5) this).a.F().m.a();
        if (strA != null) {
            if ("unset".equals(strA)) {
                M("app", "_npa", null, ((j5) this).a.c().currentTimeMillis());
            } else {
                if (true != "true".equals(strA)) {
                    j = 0;
                } else {
                    j = 1;
                }
                M("app", "_npa", Long.valueOf(j), ((j5) this).a.c().currentTimeMillis());
            }
        }
        if (((j5) this).a.o() && this.o) {
            ((j5) this).a.b().q().a("Recording app launch after enabling measurement for the first time (FE)");
            f0();
            hd.c();
            if (((j5) this).a.z().B(null, c3.f38f0)) {
                ((j5) this).a.M().f165d.a();
            }
            ((j5) this).a.a().z(new t5(this));
            return;
        }
        ((j5) this).a.b().q().a("Updating Scion state (FE)");
        ((j5) this).a.L().w();
    }

    static /* synthetic */ void c0(p6 p6Var, r4.b bVar, int i, long j, boolean z, boolean z2) {
        p6Var.h();
        p6Var.i();
        if (j <= p6Var.f140l && r4.b.j(p6Var.m, i)) {
            ((j5) p6Var).a.b().u().b("Dropped out-of-date consent setting, proposed settings", bVar);
            return;
        }
        a4 a4VarF = ((j5) p6Var).a.F();
        q4 q4Var = ((j5) a4VarF).a;
        a4VarF.h();
        if (a4VarF.w(i)) {
            SharedPreferences.Editor editorEdit = a4VarF.o().edit();
            editorEdit.putString("consent_settings", bVar.h());
            editorEdit.putInt("consent_source", i);
            editorEdit.apply();
            p6Var.f140l = j;
            p6Var.m = i;
            ((j5) p6Var).a.L().t(z);
            if (z2) {
                ((j5) p6Var).a.L().S(new AtomicReference());
                return;
            }
            return;
        }
        ((j5) p6Var).a.b().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i));
    }

    public final void E(Bundle bundle, long j) {
        a4.n.i(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            ((j5) this).a.b().w().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        a4.n.i(bundle2);
        r4.p.a(bundle2, "app_id", String.class, null);
        r4.p.a(bundle2, "origin", String.class, null);
        r4.p.a(bundle2, "name", String.class, null);
        r4.p.a(bundle2, "value", Object.class, null);
        r4.p.a(bundle2, "trigger_event_name", String.class, null);
        r4.p.a(bundle2, "trigger_timeout", Long.class, 0L);
        r4.p.a(bundle2, "timed_out_event_name", String.class, null);
        r4.p.a(bundle2, "timed_out_event_params", Bundle.class, null);
        r4.p.a(bundle2, "triggered_event_name", String.class, null);
        r4.p.a(bundle2, "triggered_event_params", Bundle.class, null);
        r4.p.a(bundle2, "time_to_live", Long.class, 0L);
        r4.p.a(bundle2, "expired_event_name", String.class, null);
        r4.p.a(bundle2, "expired_event_params", Bundle.class, null);
        a4.n.e(bundle2.getString("name"));
        a4.n.e(bundle2.getString("origin"));
        a4.n.i(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (((j5) this).a.N().n0(string) == 0) {
            if (((j5) this).a.N().j0(string, obj) == 0) {
                Object objP = ((j5) this).a.N().p(string, obj);
                if (objP == null) {
                    ((j5) this).a.b().r().c("Unable to normalize conditional user property value", ((j5) this).a.D().f(string), obj);
                    return;
                }
                r4.p.b(bundle2, objP);
                long j2 = bundle2.getLong("trigger_timeout");
                if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
                    ((j5) this).a.z();
                    if (j2 > 15552000000L || j2 < 1) {
                        ((j5) this).a.b().r().c("Invalid conditional user property timeout", ((j5) this).a.D().f(string), Long.valueOf(j2));
                        return;
                    }
                }
                long j3 = bundle2.getLong("time_to_live");
                ((j5) this).a.z();
                if (j3 <= 15552000000L && j3 >= 1) {
                    ((j5) this).a.a().z(new y5(this, bundle2));
                    return;
                } else {
                    ((j5) this).a.b().r().c("Invalid conditional user property time to live", ((j5) this).a.D().f(string), Long.valueOf(j3));
                    return;
                }
            }
            ((j5) this).a.b().r().c("Invalid conditional user property value", ((j5) this).a.D().f(string), obj);
            return;
        }
        ((j5) this).a.b().r().b("Invalid conditional user property name", ((j5) this).a.D().f(string));
    }

    public final void F(Bundle bundle, int i, long j) {
        i();
        String strG = r4.b.g(bundle);
        if (strG != null) {
            ((j5) this).a.b().x().b("Ignoring invalid consent setting", strG);
            ((j5) this).a.b().x().a("Valid consent values are 'granted', 'denied'");
        }
        G(r4.b.a(bundle), i, j);
    }

    public final void H(r4.t tVar) {
        r4.t tVar2;
        boolean z;
        h();
        i();
        if (tVar != null && tVar != (tVar2 = this.f136d)) {
            if (tVar2 == null) {
                z = true;
            } else {
                z = false;
            }
            a4.n.m(z, "EventInterceptor already set.");
        }
        this.f136d = tVar;
    }

    public final void I(Boolean bool) {
        i();
        ((j5) this).a.a().z(new i6(this, bool));
    }

    final void J(r4.b bVar) {
        boolean z;
        Boolean boolValueOf;
        h();
        if ((bVar.i(r4.a.c) && bVar.i(r4.a.b)) || ((j5) this).a.L().A()) {
            z = true;
        } else {
            z = false;
        }
        if (z != ((j5) this).a.p()) {
            ((j5) this).a.l(z);
            a4 a4VarF = ((j5) this).a.F();
            q4 q4Var = ((j5) a4VarF).a;
            a4VarF.h();
            if (a4VarF.o().contains("measurement_enabled_from_api")) {
                boolValueOf = Boolean.valueOf(a4VarF.o().getBoolean("measurement_enabled_from_api", true));
            } else {
                boolValueOf = null;
            }
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                O(Boolean.valueOf(z), false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0057 */
    /* JADX WARN: Code duplicated, block: B:17:0x0059 */
    /* JADX WARN: Code duplicated, block: B:19:0x006a */
    final void M(String str, String str2, Object obj, long j) {
        String str3;
        Object obj2;
        long j2;
        a4.n.e(str);
        a4.n.e(str2);
        h();
        i();
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (!TextUtils.isEmpty(str4)) {
                    String str5 = "false";
                    if (true != "false".equals(str4.toLowerCase(Locale.ENGLISH))) {
                        j2 = 0;
                    } else {
                        j2 = 1;
                    }
                    Long lValueOf = Long.valueOf(j2);
                    z3 z3Var = ((j5) this).a.F().m;
                    if (lValueOf.longValue() == 1) {
                        str5 = "true";
                    }
                    z3Var.b(str5);
                    obj2 = lValueOf;
                } else if (obj == null) {
                    ((j5) this).a.F().m.b("unset");
                    obj2 = obj;
                } else {
                    str3 = str2;
                    obj2 = obj;
                }
            } else if (obj == null) {
                ((j5) this).a.F().m.b("unset");
                obj2 = obj;
            } else {
                str3 = str2;
                obj2 = obj;
            }
            str3 = "_npa";
        } else {
            str3 = str2;
            obj2 = obj;
        }
        if (!((j5) this).a.o()) {
            ((j5) this).a.b().v().a("User property not set since app measurement is disabled");
        } else {
            if (!((j5) this).a.r()) {
                return;
            }
            ((j5) this).a.L().y(new k9(str3, j, obj2, str));
        }
    }

    public final void N(r4.u uVar) {
        i();
        a4.n.i(uVar);
        if (!this.f137e.remove(uVar)) {
            ((j5) this).a.b().w().a("OnEventListener had not been registered");
        }
    }

    public final int Q(String str) {
        a4.n.e(str);
        ((j5) this).a.z();
        return 25;
    }

    public final void f0() {
        h();
        i();
        if (((j5) this).a.r()) {
            if (((j5) this).a.z().B(null, c3.Z)) {
                h hVarZ = ((j5) this).a.z();
                ((j5) hVarZ).a.d();
                Boolean boolT = hVarZ.t("google_analytics_deferred_deep_link_enabled");
                if (boolT != null && boolT.booleanValue()) {
                    ((j5) this).a.b().q().a("Deferred Deep Link feature enabled.");
                    ((j5) this).a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.s5
                        @Override // java.lang.Runnable
                        public final void run() {
                            p6 p6Var = this.a;
                            p6Var.h();
                            if (((j5) p6Var).a.F().r.b()) {
                                ((j5) p6Var).a.b().q().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jA = ((j5) p6Var).a.F().s.a();
                            ((j5) p6Var).a.F().s.b(1 + jA);
                            ((j5) p6Var).a.z();
                            if (jA < 5) {
                                ((j5) p6Var).a.j();
                            } else {
                                ((j5) p6Var).a.b().w().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                ((j5) p6Var).a.F().r.a(true);
                            }
                        }
                    });
                }
            }
            ((j5) this).a.L().O();
            this.o = false;
            a4 a4VarF = ((j5) this).a.F();
            a4VarF.h();
            String string = a4VarF.o().getString("previous_os_version", null);
            ((j5) a4VarF).a.A().k();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = a4VarF.o().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (!TextUtils.isEmpty(string)) {
                ((j5) this).a.A().k();
                if (!string.equals(str)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("_po", string);
                    u("auto", "_ou", bundle);
                }
            }
        }
    }

    public final void t(String str, String str2, Bundle bundle, String str3) {
        q4.t();
        A("auto", str2, ((j5) this).a.c().currentTimeMillis(), bundle, false, true, true, str3);
    }

    final void u(String str, String str2, Bundle bundle) {
        h();
        v(str, str2, ((j5) this).a.c().currentTimeMillis(), bundle);
    }

    final void v(String str, String str2, long j, Bundle bundle) {
        boolean z;
        h();
        if (this.f136d != null && !o9.W(str2)) {
            z = false;
        } else {
            z = true;
        }
        w(str, str2, j, bundle, true, z, true, null);
    }

    public final void x(r4.u uVar) {
        i();
        a4.n.i(uVar);
        if (!this.f137e.add(uVar)) {
            ((j5) this).a.b().w().a("OnEventListener already registered");
        }
    }

    final void z(long j, boolean z) {
        h();
        i();
        ((j5) this).a.b().q().a("Resetting analytics data (FE)");
        r8 r8VarM = ((j5) this).a.M();
        r8VarM.h();
        r8VarM.f166e.a();
        ce.c();
        if (((j5) this).a.z().B(null, c3.u0)) {
            ((j5) this).a.B().v();
        }
        boolean zO = ((j5) this).a.o();
        a4 a4VarF = ((j5) this).a.F();
        a4VarF.e.b(j);
        if (!TextUtils.isEmpty(((j5) a4VarF).a.F().t.a())) {
            a4VarF.t.b(null);
        }
        hd.c();
        h hVarZ = ((j5) a4VarF).a.z();
        b3 b3Var = c3.f38f0;
        if (hVarZ.B(null, b3Var)) {
            a4VarF.o.b(0L);
        }
        if (!((j5) a4VarF).a.z().E()) {
            a4VarF.t(!zO);
        }
        a4VarF.u.b(null);
        a4VarF.v.b(0L);
        a4VarF.w.b(null);
        if (z) {
            ((j5) this).a.L().q();
        }
        hd.c();
        if (((j5) this).a.z().B(null, b3Var)) {
            ((j5) this).a.M().f165d.a();
        }
        this.o = !zO;
    }
}
