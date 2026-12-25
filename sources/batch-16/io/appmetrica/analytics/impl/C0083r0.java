package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0083r0 {
    public final Zn a;
    public volatile Boolean b;
    public Ca c;
    public Da d;

    public C0083r0() {
        this(new Zn());
    }

    public final synchronized Ca a(Context context, S3 s3) {
        if (this.c == null) {
            if (a(context)) {
                this.c = new C0170v0();
            } else {
                this.c = new C0062q0(context, s3);
            }
        }
        return this.c;
    }

    public C0083r0(Zn zn) {
        this.a = zn;
    }

    public final boolean a(Context context) {
        Boolean bool = this.b;
        if (bool == null) {
            synchronized (this) {
                bool = this.b;
                if (bool == null) {
                    this.a.getClass();
                    Boolean boolValueOf = Boolean.valueOf(!Zn.a(context));
                    this.b = boolValueOf;
                    if (boolValueOf.booleanValue()) {
                        ImportantLogger.INSTANCE.info("AppMetrica", "User is locked. So use stubs. Events will not be sent.", new Object[0]);
                    }
                    bool = boolValueOf;
                }
            }
        }
        return bool.booleanValue();
    }
}
