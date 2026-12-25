package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ym extends N2 {
    public Ym(int i, String str) {
        this(i, str, PublicLogger.getAnonymousInstance());
    }

    public Ym(int i, String str, PublicLogger publicLogger) {
        super(i, str, publicLogger);
    }

    public final String a(String str) {
        if (str != null) {
            int length = str.length();
            int i = ((N2) this).a;
            if (length > i) {
                String strSubstring = str.substring(0, i);
                ((N2) this).c.warning("\"%s\" %s size exceeded limit of %d characters", ((N2) this).b, str, Integer.valueOf(((N2) this).a));
                return strSubstring;
            }
        }
        return str;
    }

    public final int b() {
        return ((N2) this).a;
    }

    public final String a() {
        return ((N2) this).b;
    }
}
