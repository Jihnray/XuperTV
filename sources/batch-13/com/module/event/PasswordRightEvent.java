package com.module.event;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PasswordRightEvent {
    private EnterTYPE type;

    public enum EnterTYPE {
        PLAY,
        TURN_OF_MAIN_SWITCH,
        MODIFY_ENCRYPTION_TIME,
        UNLOCK_ENCRYPTION_TIME,
        LOCK,
        RESTRICTED,
        SET_LOCK
    }

    public PasswordRightEvent(EnterTYPE enterTYPE) {
        k.f(enterTYPE, "type");
        this.type = enterTYPE;
    }

    public final EnterTYPE getType() {
        return this.type;
    }

    public final void setType(EnterTYPE enterTYPE) {
        k.f(enterTYPE, "<set-?>");
        this.type = enterTYPE;
    }
}
