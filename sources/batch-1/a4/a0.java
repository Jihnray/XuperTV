package a4;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a0 extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f74a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f75b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f76c;

    a0(Intent intent, Activity activity, int i) {
        this.f74a = intent;
        this.f75b = activity;
        this.f76c = i;
    }

    @Override // a4.c0
    public final void a() {
        Intent intent = this.f74a;
        if (intent != null) {
            this.f75b.startActivityForResult(intent, this.f76c);
        }
    }
}
