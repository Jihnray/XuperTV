package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.module.utils.glide.MyOkHttpGlideModule;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {
    private final MyOkHttpGlideModule a = new MyOkHttpGlideModule();

    @Override // z1.c
    public void a(Context context, c cVar, i iVar) {
        new com.bumptech.glide.integration.okhttp3.a().a(context, cVar, iVar);
        this.a.a(context, cVar, iVar);
    }

    @Override // z1.a
    public void b(Context context, d dVar) {
        this.a.b(context, dVar);
    }

    @Override // z1.a
    public boolean c() {
        return this.a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public a e() {
        return new a();
    }

    public GeneratedAppGlideModuleImpl(Context context) {
        if (Log.isLoggable("Glide", 3)) {
            Log.d("Glide", "Discovered AppGlideModule from annotation: com.module.utils.glide.MyOkHttpGlideModule");
            Log.d("Glide", "Discovered LibraryGlideModule from annotation: com.bumptech.glide.integration.okhttp3.OkHttpLibraryGlideModule");
        }
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public Set<Class<?>> d() {
        return Collections.emptySet();
    }
}
