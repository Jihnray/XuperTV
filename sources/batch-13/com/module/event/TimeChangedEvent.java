package com.module.event;

import ca.n1;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class TimeChangedEvent {
    private final n1.a timeInfo;

    public TimeChangedEvent(n1.a aVar) {
        k.f(aVar, "timeInfo");
        this.timeInfo = aVar;
    }

    public final n1.a getTimeInfo() {
        return this.timeInfo;
    }
}
