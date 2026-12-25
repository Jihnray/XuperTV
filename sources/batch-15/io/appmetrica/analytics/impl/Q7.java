package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class Q7 {
    public final Context a;
    public final ProtobufStateStorage b;
    public final S7 c;
    public final co d;
    public final Jm e;
    public final Vi f;
    public final Ti g;
    public final A6 h;
    public R7 i;

    public final synchronized R7 a() {
        return this.i;
    }

    public final synchronized boolean b(U7 u7) {
        boolean z;
        if (u7.a() == T7.b) {
            return false;
        }
        if (kotlin.jvm.internal.k.a(u7, this.i.b())) {
            return false;
        }
        List listA = (List) this.d.invoke(this.i.a(), u7);
        boolean z2 = listA != null;
        if (listA == null) {
            listA = this.i.a();
        }
        if (this.c.a(u7, this.i.b())) {
            z = true;
        } else {
            u7 = (U7) this.i.b();
            z = false;
        }
        if (z || z2) {
            R7 r7 = this.i;
            R7 r8 = (R7) this.e.invoke(u7, listA);
            this.i = r8;
            this.b.save(r8);
            gj.a("Update distribution data: %s -> %s", new Object[]{r7, this.i});
        }
        return z;
    }

    public final synchronized U7 c() {
        if (!this.g.a()) {
            U7 u7 = (U7) this.f.invoke();
            this.g.b();
            if (u7 != null) {
                b(u7);
            }
        }
        return (U7) this.i.b();
    }

    public final U7 a(U7 u7) {
        U7 u7C;
        this.h.a(this.a);
        synchronized (this) {
            b(u7);
            u7C = c();
        }
        return u7C;
    }

    public Q7(Context context, ProtobufStateStorage protobufStateStorage, S7 s7, co coVar, Jm jm, Vi vi, Ti ti, A6 a6, R7 r7) {
        this.a = context;
        this.b = protobufStateStorage;
        this.c = s7;
        this.d = coVar;
        this.e = jm;
        this.f = vi;
        this.g = ti;
        this.h = a6;
        this.i = r7;
    }

    public final U7 b() {
        this.h.a(this.a);
        return c();
    }
}
