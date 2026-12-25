package com.google.firebase.analytics.connector.internal;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    final Set a;
    private final y4.a.b b;
    private final q4.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f219d;

    public d(q4.a aVar, y4.a.b bVar) {
        this.b = bVar;
        this.c = aVar;
        c cVar = new c(this);
        this.f219d = cVar;
        aVar.b(cVar);
        this.a = new HashSet();
    }
}
