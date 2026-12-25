package androidx.fragment.app;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class FragmentManager$6 implements androidx.lifecycle.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ androidx.lifecycle.d f1459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ o f1460c;

    @Override // androidx.lifecycle.g
    public void onStateChanged(androidx.lifecycle.i iVar, androidx.lifecycle.d.a aVar) {
        if (aVar == androidx.lifecycle.d.a.ON_START && ((Bundle) this.f1460c.j.get(this.f1458a)) != null) {
            throw null;
        }
        if (aVar == androidx.lifecycle.d.a.ON_DESTROY) {
            this.f1459b.c(this);
            this.f1460c.k.remove(this.f1458a);
        }
    }
}
