package com.google.firebase.crashlytics;

import a5.f;
import b5.a;
import com.google.firebase.components.ComponentRegistrar;
import g6.h;
import java.util.Arrays;
import java.util.List;
import z4.d;
import z4.e;
import z4.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<d<?>> getComponents() {
        return Arrays.asList(d.c(FirebaseCrashlytics.class).b(r.j(x4.d.class)).b(r.j(y5.d.class)).b(r.a(a.class)).b(r.a(y4.a.class)).f(new f(this)).e().d(), h.b("fire-cls", "18.2.13"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FirebaseCrashlytics b(e eVar) {
        return FirebaseCrashlytics.a((x4.d) eVar.a(x4.d.class), (y5.d) eVar.a(y5.d.class), eVar.e(a.class), eVar.e(y4.a.class));
    }
}
