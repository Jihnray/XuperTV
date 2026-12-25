package com.module.event;

import com.module.db.UmengPush;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RemoteLoginEvent {
    private UmengPush msg;

    public RemoteLoginEvent(UmengPush umengPush) {
        k.f(umengPush, "msg");
        this.msg = umengPush;
    }

    public final UmengPush getMsg() {
        return this.msg;
    }

    public final void setMsg(UmengPush umengPush) {
        k.f(umengPush, "<set-?>");
        this.msg = umengPush;
    }
}
