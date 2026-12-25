package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0285a extends kotlin.jvm.internal.l implements ee.a {
    public final /* synthetic */ C0288d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0285a(C0288d c0288d) {
        super(0);
        this.a = c0288d;
    }

    public static final void a(C0288d c0288d) {
        ((C0307x) c0288d.b).a("AndroidApiScreenshotCaptor");
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Activity.ScreenCaptureCallback invoke() {
        return new sd.a(this.a);
    }
}
