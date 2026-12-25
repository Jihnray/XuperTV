package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import z4.h;
import z4.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Keep
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<z4.d<?>> getComponents() {
        return Arrays.asList(z4.d.c(y4.a.class).b(r.j(x4.d.class)).b(r.j(Context.class)).b(r.j(u5.d.class)).f(new h() { // from class: com.google.firebase.analytics.connector.internal.a
            public final Object a(z4.e eVar) {
                return y4.b.d((x4.d) eVar.a(x4.d.class), (Context) eVar.a(Context.class), (u5.d) eVar.a(u5.d.class));
            }
        }).e().d(), g6.h.b("fire-analytics", "21.1.1"));
    }
}
