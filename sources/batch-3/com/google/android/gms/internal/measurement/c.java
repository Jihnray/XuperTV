package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c {
    private b a;
    private b b;
    private final List c;

    public c() {
        this.a = new b(BuildConfig.FLAVOR, 0L, null);
        this.b = new b(BuildConfig.FLAVOR, 0L, null);
        this.c = new ArrayList();
    }

    public final b a() {
        return this.a;
    }

    public final b b() {
        return this.b;
    }

    public final List c() {
        return this.c;
    }

    public final void f(b bVar) {
        this.b = bVar;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        c cVar = new c(this.a.clone());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            cVar.c.add(((b) it.next()).clone());
        }
        return cVar;
    }

    public final void d(b bVar) {
        this.a = bVar;
        this.b = bVar.clone();
        this.c.clear();
    }

    public final void e(String str, long j, Map map) {
        this.c.add(new b(str, j, map));
    }

    public c(b bVar) {
        this.a = bVar;
        this.b = bVar.clone();
        this.c = new ArrayList();
    }
}
