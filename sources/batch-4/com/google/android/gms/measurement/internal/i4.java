package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.te;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class i4 implements te {
    final /* synthetic */ k4 a;

    i4(k4 k4Var) {
        this.a = k4Var;
    }

    public final void a(int i, String str, List list, boolean z, boolean z2) {
        k3 k3VarQ;
        int i2 = i - 1;
        if (i2 == 0) {
            k3VarQ = ((j5) this.a).a.b().q();
        } else if (i2 != 1) {
            if (i2 == 3) {
                k3VarQ = ((j5) this.a).a.b().v();
            } else if (i2 != 4) {
                k3VarQ = ((j5) this.a).a.b().u();
            } else if (z) {
                k3VarQ = ((j5) this.a).a.b().y();
            } else {
                k3VarQ = !z2 ? ((j5) this.a).a.b().x() : ((j5) this.a).a.b().w();
            }
        } else if (z) {
            k3VarQ = ((j5) this.a).a.b().t();
        } else {
            k3VarQ = !z2 ? ((j5) this.a).a.b().s() : ((j5) this.a).a.b().r();
        }
        int size = list.size();
        if (size == 1) {
            k3VarQ.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            k3VarQ.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            k3VarQ.a(str);
        } else {
            k3VarQ.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
