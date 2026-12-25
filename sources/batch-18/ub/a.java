package ub;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.k;
import sb.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a {
    private Bundle a = new Bundle();

    public boolean b(Context context, c cVar) {
        k.f(context, "context");
        k.f(cVar, "navigator");
        return false;
    }

    public void c() {
    }

    public final Bundle a() {
        return this.a;
    }

    public final void d(Bundle bundle) {
        k.f(bundle, "b");
        this.a = bundle;
    }
}
