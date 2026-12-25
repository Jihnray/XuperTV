package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import io.appmetrica.analytics.profile.UserProfile;
import io.appmetrica.analytics.profile.UserProfileUpdate;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class J2 implements Ea {
    public static final HashSet n = new HashSet(Arrays.asList(1, 13));
    public static final H2 o = new H2();
    protected final Context a;
    protected final Gh b;
    protected final PublicLogger c;
    protected final Sn d;
    protected final Fg e;
    protected final w6 f;
    public final d0 g;
    protected final xi h;
    public pb i;
    public final Df j;
    public final N9 k;
    public final Ke l;
    public final gn m;

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            this.c.warning("Invalid Error Environment (key,value) pair: (%s,%s).", new Object[]{str, str2});
            return;
        }
        this.c.info("Put error environment pair <%s, %s>", new Object[]{str, str2});
        Gh gh = this.b;
        synchronized (gh) {
            E8 e10 = gh.c;
            e10.b.b(e10.a, str, str2);
        }
    }

    public final void b(Map<String, String> map) {
        if (mo.a(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            a(entry.getKey(), entry.getValue());
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final IPluginReporter getPluginExtension() {
        return this;
    }

    public String j() {
        return "[BaseReporter]";
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAdRevenue(AdRevenue adRevenue) {
        reportAdRevenue(adRevenue, false);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, Throwable th) {
        Eg eg = new Eg(str, a(th));
        xi xiVar = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.e.fromModel(eg));
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3(byteArray, str, 5892, publicLogger);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
        this.c.info("Error received: %s", new Object[]{WrapUtils.wrapToTag(str)});
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str) {
        this.c.info("Event received: " + WrapUtils.wrapToTag(str), new Object[0]);
        xi xiVar = this.h;
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3("", str, 1, 0, publicLogger);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUnhandledException(Throwable th) {
        Rn rnA = Un.a(th, new V(null, null, this.j.a()), null, (String) this.k.b.a(), (Boolean) this.k.c.a());
        xi xiVar = this.h;
        xiVar.a(xiVar.a(rnA, this.b));
        this.c.info("Unhandled exception received: " + rnA, new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void resumeSession() {
        e(null);
        this.c.info("Resume session", new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void clearAppEnvironment() {
        String str;
        this.c.info("Clear app environment", new Object[0]);
        xi xiVar = this.h;
        Gh gh = this.b;
        xiVar.getClass();
        Q5 q5N = N3.n();
        Cf cf = new Cf(gh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(gh.b);
        E8 e10 = gh.c;
        synchronized (gh) {
            str = gh.f;
        }
        xiVar.a(new wh(q5N, false, 1, null, new Gh(cf, counterConfiguration, e10, str)));
    }

    public final void d(String str) {
        if (this.b.f()) {
            return;
        }
        this.h.d.c();
        pb pbVar = this.i;
        pbVar.a.removeCallbacks(pbVar.c, pbVar.b.b.b.getApiKey());
        this.b.e = true;
        xi xiVar = this.h;
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3("", str, 3, 0, publicLogger);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
    }

    public final void e(String str) {
        this.h.d.b();
        pb pbVar = this.i;
        pb.a(pbVar.a, pbVar.b, pbVar.c);
        xi xiVar = this.h;
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3("", str, 6400, 0, publicLogger);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
        this.b.e = false;
    }

    public void k() {
        String str;
        rf rfVar;
        xi xiVar = this.h;
        Gh gh = this.b;
        xiVar.getClass();
        vf vfVar = gh.d;
        synchronized (gh) {
            str = gh.f;
        }
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(gh.b.getApiKey());
        Set set = x9.a;
        JSONObject jSONObject = new JSONObject();
        if (vfVar != null && (rfVar = vfVar.a) != null) {
            try {
                jSONObject.put("preloadInfo", rfVar.c());
            } catch (Throwable unused) {
            }
        }
        String string = jSONObject.toString();
        cb cbVar = cb.c;
        N3 n3 = new N3(string, "", 6144, 0, orCreatePublicLogger);
        n3.c(str);
        xiVar.a(xi.a(n3, gh), gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void pauseSession() {
        this.c.info("Pause session", new Object[0]);
        d(null);
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportAdRevenue(AdRevenue adRevenue, boolean z) {
        String str;
        xi xiVar = this.h;
        E e = new E(adRevenue, z, this.m, this.c);
        Gh gh = this.b;
        xiVar.getClass();
        N3 n3A = N3.a(LoggerStorage.getOrCreatePublicLogger(gh.b.getApiKey()), e);
        Cf cf = new Cf(gh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(gh.b);
        E8 e10 = gh.c;
        synchronized (gh) {
            str = gh.f;
        }
        xiVar.a(new wh(n3A, false, 1, null, new Gh(cf, counterConfiguration, e10, str)));
        this.c.info("AdRevenue Received: AdRevenue{adRevenue=" + adRevenue.adRevenue + ", currency='" + WrapUtils.wrapToTag(adRevenue.currency.getCurrencyCode()) + "', adType=" + WrapUtils.wrapToTag(adRevenue.adType) + ", adNetwork='" + WrapUtils.wrapToTag(adRevenue.adNetwork) + "', adUnitId='" + WrapUtils.wrapToTag(adRevenue.adUnitId) + "', adUnitName='" + WrapUtils.wrapToTag(adRevenue.adUnitName) + "', adPlacementId='" + WrapUtils.wrapToTag(adRevenue.adPlacementId) + "', adPlacementName='" + WrapUtils.wrapToTag(adRevenue.adPlacementName) + "', precision='" + WrapUtils.wrapToTag(adRevenue.precision) + "', payload=" + hb.b(adRevenue.payload) + ", autoCollected=" + z + "}", new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAnr(Map<Thread, StackTraceElement[]> map) {
        StackTraceElement[] stackTraceElementArrB;
        e0 e0Var = new e0(new f0(this, map));
        ma maVar = new ma();
        s6 s6Var = c4.l().a;
        Thread threadA = e0Var.a();
        Map mapC = null;
        try {
            stackTraceElementArrB = e0Var.b();
            if (stackTraceElementArrB == null) {
                try {
                    stackTraceElementArrB = threadA.getStackTrace();
                } catch (SecurityException unused) {
                }
            }
        } catch (SecurityException unused2) {
            stackTraceElementArrB = null;
        }
        xn xnVar = (xn) maVar.apply(threadA, stackTraceElementArrB);
        ArrayList arrayList = new ArrayList();
        TreeMap treeMap = new TreeMap(new Cn());
        try {
            mapC = e0Var.c();
        } catch (SecurityException unused3) {
        }
        if (mapC != null) {
            treeMap.putAll(mapC);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            Thread thread = (Thread) entry.getKey();
            if (thread != threadA && thread != null) {
                arrayList.add((xn) maVar.apply(thread, (StackTraceElement[]) entry.getValue()));
            }
        }
        a(new V(xnVar, arrayList, s6Var.a()));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportECommerce(ECommerceEvent eCommerceEvent) {
        String str;
        this.c.info("E-commerce event received: " + eCommerceEvent.getPublicDescription(), new Object[0]);
        xi xiVar = this.h;
        Gh gh = this.b;
        xiVar.getClass();
        for (Ei ei : eCommerceEvent.toProto()) {
            N3 n3 = new N3(LoggerStorage.getOrCreatePublicLogger(gh.b.getApiKey()));
            cb cbVar = cb.c;
            n3.d = 41000;
            n3.b = n3.e(Base64Utils.compressBase64(MessageNano.toByteArray((MessageNano) ei.a)));
            n3.g = ei.b.getBytesTruncated();
            Cf cf = new Cf(gh.a);
            CounterConfiguration counterConfiguration = new CounterConfiguration(gh.b);
            E8 e10 = gh.c;
            synchronized (gh) {
                str = gh.f;
            }
            xiVar.a(new wh(n3, false, 1, null, new Gh(cf, counterConfiguration, e10, str)));
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportRevenue(Revenue revenue) {
        String str;
        Oi oi = I2.a;
        oi.getClass();
        ro roVarA = oi.a(revenue);
        if (!roVarA.a) {
            this.c.warning("Passed revenue is not valid. Reason: " + roVarA.b, new Object[0]);
            return;
        }
        xi xiVar = this.h;
        Pi pi = new Pi(revenue, this.c);
        Gh gh = this.b;
        xiVar.getClass();
        N3 n3A = N3.a(LoggerStorage.getOrCreatePublicLogger(gh.b.getApiKey()), pi);
        Cf cf = new Cf(gh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(gh.b);
        E8 e10 = gh.c;
        synchronized (gh) {
            str = gh.f;
        }
        xiVar.a(new wh(n3A, false, 1, null, new Gh(cf, counterConfiguration, e10, str)));
        this.c.info("Revenue received for productID: " + WrapUtils.wrapToTag(revenue.productID) + " of quantity: " + WrapUtils.wrapToTag(revenue.quantity) + " with price (in micros): " + revenue.priceMicros + " " + revenue.currency, new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUserProfile(UserProfile userProfile) {
        String str;
        eo eoVar = new eo(eo.c);
        Iterator it = userProfile.getUserProfileUpdates().iterator();
        while (it.hasNext()) {
            InterfaceC0025fo userProfileUpdatePatcher = ((UserProfileUpdate) it.next()).getUserProfileUpdatePatcher();
            userProfileUpdatePatcher.a(this.c);
            userProfileUpdatePatcher.a(eoVar);
        }
        jo joVar = new jo();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < eoVar.a.size(); i++) {
            SparseArray sparseArray = eoVar.a;
            Iterator it2 = ((HashMap) sparseArray.get(sparseArray.keyAt(i))).values().iterator();
            while (it2.hasNext()) {
                arrayList.add((go) it2.next());
            }
        }
        joVar.a = (go[]) arrayList.toArray(new go[arrayList.size()]);
        ro roVarA = o.a(joVar);
        if (!roVarA.a) {
            this.c.warning("UserInfo wasn't sent because " + roVarA.b, new Object[0]);
            return;
        }
        xi xiVar = this.h;
        Gh gh = this.b;
        xiVar.getClass();
        Q5 q5A = N3.a(joVar);
        Cf cf = new Cf(gh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(gh.b);
        E8 e10 = gh.c;
        synchronized (gh) {
            str = gh.f;
        }
        xiVar.a(new wh(q5A, false, 1, null, new Gh(cf, counterConfiguration, e10, str)));
        this.c.info("User profile received", new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter, io.appmetrica.analytics.IModuleReporter
    public final void sendEventsBuffer() {
        this.c.info("Send event buffer", new Object[0]);
        xi xiVar = this.h;
        cb cbVar = cb.c;
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        N3 n3 = new N3("", "", 256, 0, publicLogger);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setDataSendingEnabled(boolean z) {
        this.b.b.setDataSendingEnabled(z);
        this.c.info("Updated data sending enabled: %s", new Object[]{Boolean.valueOf(z)});
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void setSessionExtra(String str, byte[] bArr) {
        xi xiVar = this.h;
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3("", null, 8193, 0, publicLogger);
        if (bArr == null) {
            bArr = new byte[0];
        }
        n3.p = Collections.singletonMap(str, bArr);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setUserProfileID(String str) {
        String str2;
        xi xiVar = this.h;
        Gh gh = this.b;
        xiVar.getClass();
        N3 n3 = new N3(LoggerStorage.getOrCreatePublicLogger(gh.b.getApiKey()));
        cb cbVar = cb.c;
        n3.d = 40962;
        n3.c(str);
        n3.b = n3.e(str);
        Cf cf = new Cf(gh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(gh.b);
        E8 e10 = gh.c;
        synchronized (gh) {
            str2 = gh.f;
        }
        xiVar.a(new wh(n3, false, 1, null, new Gh(cf, counterConfiguration, e10, str2)));
        this.c.info("Set user profile ID: " + WrapUtils.wrapToTag(str), new Object[0]);
    }

    public J2(Context context, xi xiVar, Gh gh, N9 n9, s6 s6Var, Sn sn, Fg fg, w6 w6Var, d0 d0Var, Ke ke) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.h = xiVar;
        this.b = gh;
        this.k = n9;
        this.d = sn;
        this.e = fg;
        this.f = w6Var;
        this.g = d0Var;
        this.l = ke;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(gh.b().getApiKey());
        this.c = orCreatePublicLogger;
        if (Z2.a(gh.b().isLogEnabled())) {
            orCreatePublicLogger.setEnabled(true);
        }
        this.j = s6Var;
        this.m = new gn(applicationContext);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void putAppEnvironmentValue(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            this.c.warning("Invalid App Environment (key,value) pair: (%s,%s).", new Object[]{str, str2});
            return;
        }
        this.c.info("Put app environment: <%s, %s>", new Object[]{str, str2});
        xi xiVar = this.h;
        Gh gh = this.b;
        xiVar.getClass();
        Q5 q5B = N3.b(str, str2);
        Cf cf = new Cf(gh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(gh.b);
        E8 e10 = gh.c;
        synchronized (gh) {
            str3 = gh.f;
        }
        xiVar.a(new wh(q5B, false, 1, null, new Gh(cf, counterConfiguration, e10, str3)));
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final void b(String str, String str2) {
        this.c.info("Event received: " + WrapUtils.wrapToTag(str) + ". With value: " + WrapUtils.wrapToTag(str2), new Object[0]);
        xi xiVar = this.h;
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3(str2, str, 1, 0, publicLogger);
        n3.l = n9.c;
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
    }

    public final void a(Map<String, String> map) {
        if (mo.a(map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            putAppEnvironmentValue(entry.getKey(), entry.getValue());
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str, String str2) {
        this.c.info("Event received: " + WrapUtils.wrapToTag(str) + ". With value: " + WrapUtils.wrapToTag(str2), new Object[0]);
        xi xiVar = this.h;
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3(str2, str, 1, 0, publicLogger);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, String str2) {
        reportError(str, str2, (Throwable) null);
    }

    public final Rn a(Throwable th) {
        Throwable th2;
        StackTraceElement[] stackTrace;
        if (th == null) {
            stackTrace = null;
            th2 = null;
        } else if (th instanceof O1) {
            stackTrace = th.getStackTrace();
            th2 = null;
        } else {
            th2 = th;
            stackTrace = null;
        }
        return Un.a(th2, new V(null, null, this.j.a()), stackTrace != null ? Arrays.asList(stackTrace) : null, (String) this.k.b.a(), (Boolean) this.k.c.a());
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, String str2, Throwable th) {
        v6 v6Var = new v6(new Eg(str2, a(th)), str);
        xi xiVar = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.f.a(v6Var));
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3(byteArray, str2, 5896, publicLogger);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
        this.c.info("Error received: id: %s, message: %s", new Object[]{WrapUtils.wrapToTag(str), WrapUtils.wrapToTag(str2)});
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportUnhandledException(PluginErrorDetails pluginErrorDetails) {
        Rn rnA = this.l.a(pluginErrorDetails);
        xi xiVar = this.h;
        Hn hn = rnA.a;
        String str = hn != null ? (String) WrapUtils.getOrDefault(hn.a, "") : "";
        byte[] byteArray = MessageNano.toByteArray(this.d.a(rnA));
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3(byteArray, str, 5891, publicLogger);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
        this.c.info("Crash from plugin received: %s", new Object[]{WrapUtils.wrapToTag(pluginErrorDetails.getMessage())});
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final void b(String str) {
        xi xiVar = this.h;
        Q5 q5A = Q5.a(str);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(q5A, gh), gh, 1, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str, Map<String, Object> map) {
        xi xiVar = this.h;
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        xiVar.a(new N3("", str, 1, 0, publicLogger), this.b, 1, map);
        PublicLogger publicLogger2 = this.c;
        StringBuilder sb = new StringBuilder("Event received: ");
        sb.append(WrapUtils.wrapToTag(str));
        sb.append(". With value: ");
        sb.append(WrapUtils.wrapToTag(map == null ? null : map.toString()));
        publicLogger2.info(sb.toString(), new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.Ea
    public final boolean b() {
        return this.b.f();
    }

    @Override // io.appmetrica.analytics.impl.Sa, io.appmetrica.analytics.impl.Va
    public final void a(Rn rn) {
        xi xiVar = this.h;
        wh whVarA = xiVar.a(rn, this.b);
        Gh gh = whVarA.e;
        Ql ql = xiVar.e;
        if (ql != null) {
            gh.b.setUuid(((Pl) ql).g());
        } else {
            gh.getClass();
        }
        xiVar.c.b(whVarA);
        this.c.info("Unhandled exception received: " + rn, new Object[0]);
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(PluginErrorDetails pluginErrorDetails, String str) {
        Rn rnA;
        Ke ke = this.l;
        if (pluginErrorDetails != null) {
            rnA = ke.a(pluginErrorDetails);
        } else {
            ke.getClass();
            rnA = null;
        }
        Eg eg = new Eg(str, rnA);
        xi xiVar = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.e.fromModel(eg));
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3(byteArray, str, 5896, publicLogger);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
        this.c.info("Error from plugin received: %s", new Object[]{WrapUtils.wrapToTag(str)});
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportEvent(ModuleEvent moduleEvent) {
        n9 n9Var;
        if (n.contains(Integer.valueOf(moduleEvent.getType()))) {
            return;
        }
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        String value = moduleEvent.getValue();
        String name = moduleEvent.getName();
        cb cbVar = cb.c;
        N3 n3 = new N3(value, name, 8192, moduleEvent.getType(), publicLogger);
        int i = F8.a[moduleEvent.getCategory().ordinal()];
        if (i == 1) {
            n9Var = n9.b;
        } else {
            if (i != 2) {
                throw new td.k();
            }
            n9Var = n9.d;
        }
        n3.l = n9Var;
        n3.c = hb.b(moduleEvent.getEnvironment());
        if (moduleEvent.getExtras() != null) {
            n3.p = moduleEvent.getExtras();
        }
        this.h.a(n3, this.b, moduleEvent.getServiceDataReporterType(), moduleEvent.getAttributes());
    }

    @Override // io.appmetrica.analytics.impl.Sa, io.appmetrica.analytics.impl.InterfaceC0027g0
    public final void a(V v) {
        c0 c0Var = new c0(v, (String) this.k.b.a(), (Boolean) this.k.c.a());
        xi xiVar = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.g.a(c0Var));
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3(byteArray, "", 5968, publicLogger);
        Gh gh = this.b;
        xiVar.getClass();
        String str = null;
        xiVar.a(xi.a(n3, gh), gh, 1, null);
        PublicLogger publicLogger2 = this.c;
        StringBuilder sb = new StringBuilder("ANR was reported ");
        xn xnVar = v.a;
        if (xnVar != null) {
            str = "Thread[name=" + xnVar.a + ",tid={" + xnVar.c + ", priority=" + xnVar.b + ", group=" + xnVar.d + "}] at " + ud.j.G(xnVar.f, "\n", null, null, 0, null, null, 62, null);
        }
        sb.append(str);
        publicLogger2.info(sb.toString(), new Object[0]);
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        Rn rnA;
        Ke ke = this.l;
        if (pluginErrorDetails != null) {
            rnA = ke.a(pluginErrorDetails);
        } else {
            ke.getClass();
            rnA = null;
        }
        v6 v6Var = new v6(new Eg(str2, rnA), str);
        xi xiVar = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.f.a(v6Var));
        PublicLogger publicLogger = this.c;
        Set set = x9.a;
        cb cbVar = cb.c;
        N3 n3 = new N3(byteArray, str2, 5896, publicLogger);
        Gh gh = this.b;
        xiVar.getClass();
        xiVar.a(xi.a(n3, gh), gh, 1, null);
        this.c.info("Error with identifier: %s from plugin received: %s", new Object[]{str, WrapUtils.wrapToTag(str2)});
    }
}
