package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Rn {
    public final Hn a;
    public final V b;
    public final List c;
    public final String d;
    public final String e;
    public final Map f;
    public final String g;
    public final Boolean h;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Hn hn = this.a;
        if (hn != null) {
            for (El el : hn.c) {
                sb.append("at " + el.a + "." + el.e + "(" + el.b + ":" + el.c + ":" + el.d + ")\n");
            }
        }
        return "UnhandledException{exception=" + this.a + "\n" + sb.toString() + '}';
    }

    public Rn(Hn hn, V v, ArrayList arrayList, String str, String str2, Map map, String str3, Boolean bool) {
        this.a = hn;
        this.b = v;
        this.c = arrayList;
        this.d = str;
        this.e = str2;
        this.f = map;
        this.g = str3;
        this.h = bool;
    }
}
