package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.internal.CounterConfiguration;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class Gh extends I3 {
    protected E8 c;
    protected vf d;
    public boolean e;
    public String f;

    public Gh(Cf cf, CounterConfiguration counterConfiguration, E8 e10) {
        this(cf, counterConfiguration, e10, null);
    }

    public final synchronized String d() {
        E8 e10;
        e10 = this.c;
        return e10.a.isEmpty() ? null : new JSONObject(e10.a).toString();
    }

    public final synchronized String e() {
        return this.f;
    }

    public Gh(Cf cf, CounterConfiguration counterConfiguration, E8 e10, String str) {
        super(cf, counterConfiguration);
        this.e = true;
        this.f = str;
        this.c = e10;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        this.b.toBundle(bundle);
        Cf cf = this.a;
        synchronized (cf) {
            bundle.putParcelable("PROCESS_CFG_OBJ", cf);
        }
        return bundle;
    }

    public boolean f() {
        return this.e;
    }
}
