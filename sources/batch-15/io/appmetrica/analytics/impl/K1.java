package io.appmetrica.analytics.impl;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class K1 {
    public final qa a = new qa();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();

    public final void a() {
    }

    public final void b() {
    }

    public final void c(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.a.a(action, Integer.valueOf(a(intent)));
            }
            for (Map.Entry entry : this.b.entrySet()) {
                J1 j1 = (J1) entry.getKey();
                if (((I1) entry.getValue()).a(intent)) {
                    j1.a(intent);
                }
            }
        }
    }

    public final void a(Intent intent, int i) {
    }

    public final void b(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                this.a.a(action, Integer.valueOf(a(intent)));
            }
            for (Map.Entry entry : this.b.entrySet()) {
                J1 j1 = (J1) entry.getKey();
                if (((I1) entry.getValue()).a(intent)) {
                    j1.a(intent);
                }
            }
        }
    }

    public final void d(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action)) {
                qa qaVar = this.a;
                Integer numValueOf = Integer.valueOf(a(intent));
                Collection collection = (Collection) qaVar.a.get(action);
                if (collection != null && collection.remove(numValueOf)) {
                    if (collection.isEmpty() && qaVar.b) {
                        qaVar.a.remove(action);
                    }
                    new ArrayList(collection);
                }
            }
            for (Map.Entry entry : this.c.entrySet()) {
                J1 j1 = (J1) entry.getKey();
                if (((I1) entry.getValue()).a(intent)) {
                    j1.a(intent);
                }
            }
        }
    }

    public final void a(Intent intent, int i, int i2) {
    }

    public final void a(Configuration configuration) {
    }

    public final void a(J1 j1) {
        this.c.put(j1, new kp(this));
    }

    public static final boolean a(K1 k1, Intent intent) {
        Collection collection;
        k1.getClass();
        return kotlin.jvm.internal.k.a("io.appmetrica.analytics.IAppMetricaService", intent.getAction()) && ((collection = (Collection) k1.a.a.get("io.appmetrica.analytics.IAppMetricaService")) == null || collection.size() == 0);
    }

    public final void c(J1 j1) {
        this.b.put(j1, new jp(this));
    }

    public static final boolean c(K1 k1, Intent intent) {
        k1.getClass();
        return kotlin.jvm.internal.k.a("io.appmetrica.analytics.IAppMetricaService", intent.getAction());
    }

    public final void b(J1 j1) {
        this.b.put(j1, new ip(this));
    }

    public static final boolean b(K1 k1, Intent intent) {
        Collection collection;
        k1.getClass();
        return kotlin.jvm.internal.k.a("io.appmetrica.analytics.IAppMetricaService", intent.getAction()) && (collection = (Collection) k1.a.a.get("io.appmetrica.analytics.IAppMetricaService")) != null && collection.size() == 1;
    }

    public static int a(Intent intent) {
        Uri data = intent.getData();
        if (data != null && kotlin.jvm.internal.k.a(data.getPath(), "/client")) {
            try {
                String queryParameter = data.getQueryParameter("pid");
                kotlin.jvm.internal.k.c(queryParameter);
                return Integer.parseInt(queryParameter);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }
}
