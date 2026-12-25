package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<z4.d<?>> getComponents() {
        return Arrays.asList(z4.d.c(FirebaseMessaging.class).b(z4.r.j(x4.d.class)).b(z4.r.h(w5.a.class)).b(z4.r.i(g6.i.class)).b(z4.r.i(v5.k.class)).b(z4.r.h(e3.g.class)).b(z4.r.j(y5.d.class)).b(z4.r.j(u5.d.class)).f(new z4.h() { // from class: com.google.firebase.messaging.x
            public final Object a(z4.e eVar) {
                return FirebaseMessagingRegistrar.lambda$getComponents$0(eVar);
            }
        }).c().d(), g6.h.b("fire-fcm", "23.0.8"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(z4.e eVar) {
        return new FirebaseMessaging((x4.d) eVar.a(x4.d.class), (w5.a) eVar.a(w5.a.class), eVar.b(g6.i.class), eVar.b(v5.k.class), (y5.d) eVar.a(y5.d.class), (e3.g) eVar.a(e3.g.class), (u5.d) eVar.a(u5.d.class));
    }
}
