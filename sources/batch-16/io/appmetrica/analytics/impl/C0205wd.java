package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0205wd {
    public final Context a;
    public final La b;
    public final C0248y9 c;
    public final Be d;
    public final qo e;
    public volatile IdentifiersResult f;

    public C0205wd(Context context, La la) {
        this(context, la, AbstractC0229xd.a(context), new Be(context), new qo());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 */
    /* JADX WARN: Code duplicated, block: B:22:0x0070 */
    public final IdentifiersResult a() {
        String strA;
        IdentifiersResult identifiersResult;
        IdentifiersResult identifiersResult2 = this.f;
        if (identifiersResult2 != null && identifiersResult2.status == IdentifierStatus.OK) {
            qo qoVar = this.e;
            String str = identifiersResult2.id;
            qoVar.getClass();
            if (qo.a(str)) {
                return identifiersResult2;
            }
        }
        try {
            C0248y9 c0248y9 = this.c;
            c0248y9.a.lock();
            c0248y9.b.a();
            identifiersResult2 = this.f;
            if (identifiersResult2 == null || identifiersResult2.status != IdentifierStatus.OK) {
                strA = Ka.a(FileUtils.getFileFromSdkStorage(this.d.a, "uuid.dat"));
                this.e.getClass();
                if (!qo.a(strA)) {
                    strA = this.d.a(this.b.a(this.a));
                }
                this.e.getClass();
                if (qo.a(strA)) {
                    identifiersResult = new IdentifiersResult(strA, IdentifierStatus.OK, null);
                    try {
                        this.f = identifiersResult;
                    } catch (Throwable unused) {
                    }
                    identifiersResult2 = identifiersResult;
                }
            } else {
                qo qoVar2 = this.e;
                String str2 = identifiersResult2.id;
                qoVar2.getClass();
                if (!qo.a(str2)) {
                    strA = Ka.a(FileUtils.getFileFromSdkStorage(this.d.a, "uuid.dat"));
                    this.e.getClass();
                    if (!qo.a(strA)) {
                        strA = this.d.a(this.b.a(this.a));
                    }
                    this.e.getClass();
                    if (qo.a(strA)) {
                        identifiersResult = new IdentifiersResult(strA, IdentifierStatus.OK, null);
                        try {
                            this.f = identifiersResult;
                        } catch (Throwable unused2) {
                        }
                        identifiersResult2 = identifiersResult;
                    }
                }
            }
        } catch (Throwable unused3) {
        }
        C0248y9 c0248y10 = this.c;
        c0248y10.b.b();
        c0248y10.a.unlock();
        return identifiersResult2 != null ? identifiersResult2 : new IdentifiersResult(null, IdentifierStatus.UNKNOWN, "Uuid must be obtained via async API AppMetrica#requestStartupParams(Context, StartupParamsCallback, List<String>)");
    }

    public C0205wd(Context context, La la, C0248y9 c0248y9, Be be, qo qoVar) {
        this.a = context;
        this.b = la;
        this.c = c0248y9;
        this.d = be;
        this.e = qoVar;
        try {
            c0248y9.a();
            be.a();
            c0248y9.b();
        } catch (Throwable unused) {
            this.c.b();
        }
    }
}
