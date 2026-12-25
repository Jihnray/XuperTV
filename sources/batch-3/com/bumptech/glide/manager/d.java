package com.bumptech.glide.manager;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class d implements b {
    private final Context a;
    final b.a b;

    public void onDestroy() {
    }

    private void a() {
        q.a(this.a).d(this.b);
    }

    private void b() {
        q.a(this.a).e(this.b);
    }

    d(Context context, b.a aVar) {
        this.a = context.getApplicationContext();
        this.b = aVar;
    }

    public void onStart() {
        a();
    }

    public void onStop() {
        b();
    }
}
