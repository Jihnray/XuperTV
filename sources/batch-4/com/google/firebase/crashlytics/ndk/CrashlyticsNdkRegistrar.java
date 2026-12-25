package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import z4.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CrashlyticsNdkRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<z4.d<?>> getComponents() {
        return Arrays.asList(z4.d.c(b5.a.class).b(r.j(Context.class)).f(new n5.a(this)).e().d(), g6.h.b("fire-cls-ndk", "18.2.13"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b5.a b(z4.e eVar) {
        Context context = (Context) eVar.a(Context.class);
        return c.f(context, !b5.e.g(context));
    }
}
