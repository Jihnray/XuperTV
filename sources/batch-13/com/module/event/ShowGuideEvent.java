package com.module.event;

import ia.l;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ShowGuideEvent {
    private l.c type;

    public ShowGuideEvent(l.c cVar) {
        k.f(cVar, "type");
        this.type = cVar;
    }

    public final l.c getType() {
        return this.type;
    }

    public final void setType(l.c cVar) {
        k.f(cVar, "<set-?>");
        this.type = cVar;
    }
}
