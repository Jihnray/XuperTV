package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import v5.j;
import z4.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<z4.d<?>> getComponents() {
        return Arrays.asList(z4.d.c(y5.d.class).b(r.j(x4.d.class)).b(r.i(j.class)).f(new y5.e()).d(), v5.i.a(), g6.h.b("fire-installations", "17.0.2"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y5.d lambda$getComponents$0(z4.e eVar) {
        return new c((x4.d) eVar.a(x4.d.class), eVar.b(j.class));
    }
}
