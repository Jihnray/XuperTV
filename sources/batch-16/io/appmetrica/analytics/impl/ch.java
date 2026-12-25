package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ch extends Sg {
    public final C0230xe b;
    public final ProtobufStateStorage c;
    public final C0265z2 d;
    public final d2 e;
    public final C0105s2 f;

    public ch(Y4 y4, C0230xe c0230xe) {
        this(y4, c0230xe, ((Sm) Qm.a(U1.class)).create(y4.getContext()), new C0265z2(y4.getContext()), new d2(), new C0105s2(y4.getContext()));
    }

    public final boolean a(Q5 q5) {
        Y4 y4 = ((Sg) this).a;
        y4.b.toString();
        if (!y4.t.c() || !y4.x()) {
            return false;
        }
        U1 u1 = (U1) this.c.read();
        List list = u1.a;
        C0243y2 c0243y2 = u1.b;
        C0265z2 c0265z2 = this.d;
        c0265z2.getClass();
        U1 u2 = null;
        C0243y2 c0243y2A = AndroidUtils.isApiAchieved(28) ? C0172v2.a(c0265z2.a, c0265z2.b) : null;
        List list2 = u1.c;
        List list3 = (List) SystemServiceUtils.accessSystemServiceSafelyOrDefault(this.f.a, "getting available providers", "location manager", Collections.emptyList(), new C0085r2());
        C0230xe c0230xe = this.b;
        Context context = ((Sg) this).a.a;
        c0230xe.getClass();
        ArrayList arrayListA = new Qi(context, new SafePackageManager()).a();
        if (CollectionUtils.areCollectionsEqual(arrayListA, list)) {
            arrayListA = null;
        }
        if (arrayListA != null || !mo.a(c0243y2, c0243y2A) || !CollectionUtils.areCollectionsEqual(list2, list3)) {
            if (arrayListA != null) {
                list = arrayListA;
            }
            u2 = new U1(list, c0243y2A, list3);
        }
        if (u2 != null) {
            l9 l9Var = y4.n;
            Q5 q5A = Q5.a(q5, u2.a, u2.b, this.e, u2.c);
            l9Var.a(q5A, Sk.a(l9Var.c.b(q5A), q5A.i));
            long jCurrentTimeSeconds = l9Var.i.currentTimeSeconds();
            l9Var.k = jCurrentTimeSeconds;
            l9Var.a.a(jCurrentTimeSeconds).b();
            this.c.save(u2);
            return false;
        }
        if (!y4.A()) {
            return false;
        }
        l9 l9Var2 = y4.n;
        Q5 q5A2 = Q5.a(q5, u1.a, u1.b, this.e, u1.c);
        l9Var2.a(q5A2, Sk.a(l9Var2.c.b(q5A2), q5A2.i));
        long jCurrentTimeSeconds2 = l9Var2.i.currentTimeSeconds();
        l9Var2.k = jCurrentTimeSeconds2;
        l9Var2.a.a(jCurrentTimeSeconds2).b();
        return false;
    }

    public ch(Y4 y4, C0230xe c0230xe, ProtobufStateStorage protobufStateStorage, C0265z2 c0265z2, d2 d2Var, C0105s2 c0105s2) {
        super(y4);
        this.b = c0230xe;
        this.c = protobufStateStorage;
        this.d = c0265z2;
        this.e = d2Var;
        this.f = c0105s2;
    }
}
