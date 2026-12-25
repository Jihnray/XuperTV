package com.module.event;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class OrderPaymentSuccessfulDialogEvent {
    private final String text;
    private final String title;

    public OrderPaymentSuccessfulDialogEvent(String str, String str2) {
        k.f(str, "title");
        k.f(str2, "text");
        this.title = str;
        this.text = str2;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }
}
