package a4;

import android.content.Intent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b0 extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f81a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ z3.e f82b;

    b0(Intent intent, z3.e eVar, int i) {
        this.f81a = intent;
        this.f82b = eVar;
    }

    @Override // a4.c0
    public final void a() {
        Intent intent = this.f81a;
        if (intent != null) {
            this.f82b.startActivityForResult(intent, 2);
        }
    }
}
