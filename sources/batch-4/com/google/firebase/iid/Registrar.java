package com.google.firebase.iid;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Keep
public final class Registrar implements ComponentRegistrar {

    /* JADX INFO: Access modifiers changed from: private */
    static class a implements w5.a {
        final FirebaseInstanceId a;

        public a(FirebaseInstanceId firebaseInstanceId) {
            this.a = firebaseInstanceId;
        }

        @Override // w5.a
        public String a() {
            return this.a.n();
        }

        @Override // w5.a
        public Task<String> b() {
            String strN = this.a.n();
            return strN != null ? v4.k.e(strN) : this.a.j().g(q.a);
        }

        @Override // w5.a
        public void c(w5.a.InterfaceC0019a interfaceC0019a) {
            this.a.a(interfaceC0019a);
        }
    }

    static final /* synthetic */ FirebaseInstanceId lambda$getComponents$0$Registrar(z4.e eVar) {
        return new FirebaseInstanceId((x4.d) eVar.a(x4.d.class), eVar.b(g6.i.class), eVar.b(v5.k.class), (y5.d) eVar.a(y5.d.class));
    }

    static final /* synthetic */ w5.a lambda$getComponents$1$Registrar(z4.e eVar) {
        return new a((FirebaseInstanceId) eVar.a(FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<z4.d<?>> getComponents() {
        return Arrays.asList(z4.d.c(FirebaseInstanceId.class).b(z4.r.j(x4.d.class)).b(z4.r.i(g6.i.class)).b(z4.r.i(v5.k.class)).b(z4.r.j(y5.d.class)).f(o.a).c().d(), z4.d.c(w5.a.class).b(z4.r.j(FirebaseInstanceId.class)).f(p.a).d(), g6.h.b("fire-iid", "21.1.0"));
    }
}
