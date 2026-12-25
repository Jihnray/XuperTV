package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class x1 extends o2 {
    final /* synthetic */ String e;
    final /* synthetic */ String f;
    final /* synthetic */ Context g;
    final /* synthetic */ Bundle h;
    final /* synthetic */ z2 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    x1(z2 z2Var, String str, String str2, Context context, Bundle bundle) {
        super(z2Var, true);
        this.i = z2Var;
        this.e = str;
        this.f = str2;
        this.g = context;
        this.h = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.o2
    public final void a() {
        String str;
        String str2;
        String str3;
        try {
            z2 z2Var = this.i;
            if (z2.n(this.e, this.f)) {
                str3 = this.f;
                str2 = this.e;
                str = this.i.a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            a4.n.i(this.g);
            z2 z2Var2 = this.i;
            z2Var2.i = z2Var2.s(this.g, true);
            if (this.i.i == null) {
                Log.w(this.i.a, "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(this.g, ModuleDescriptor.MODULE_ID);
            int iB = DynamiteModule.b(this.g, ModuleDescriptor.MODULE_ID);
            ((h1) a4.n.i(this.i.i)).initialize(h4.b.g0(this.g), new q1(73000L, Math.max(iA, iB), iB < iA, str, str2, str3, this.h, r4.m.a(this.g)), this.a);
        } catch (Exception e) {
            this.i.k(e, true, false);
        }
    }
}
