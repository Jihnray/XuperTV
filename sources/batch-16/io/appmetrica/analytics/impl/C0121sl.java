package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.sl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0121sl {
    public final Dc a;
    public final Cc b;

    public C0121sl(PublicLogger publicLogger, String str) {
        this(new Dc(str, publicLogger), new Cc(str, publicLogger));
    }

    public final synchronized boolean a(Gc gc, String str, String str2) {
        int size = gc.size();
        int i = this.a.c.a;
        if (size < i || (i == gc.size() && gc.containsKey(str))) {
            this.b.getClass();
            int length = gc.a;
            if (str2 != null) {
                length += str2.length();
            }
            if (gc.containsKey(str)) {
                String str3 = (String) gc.get(str);
                if (str3 != null) {
                    length -= str3.length();
                }
            } else {
                length += str.length();
            }
            if (length <= 4500) {
                gc.a(str, str2);
                return true;
            }
            Cc cc = this.b;
            cc.b.warning("The %s has reached the total size limit that equals %d symbols. Item with key %s will be ignored", cc.a, 4500, str);
        } else {
            Dc dc = this.a;
            dc.d.warning("The %s has reached the limit of %d items. Item with key %s will be ignored", dc.e, Integer.valueOf(dc.c.a), str);
        }
        return false;
    }

    public C0121sl(Dc dc, Cc cc) {
        this.a = dc;
        this.b = cc;
    }

    public final boolean b(Gc gc, String str, String str2) {
        if (gc == null) {
            return false;
        }
        String strA = this.a.a.a(str);
        String strA2 = this.a.b.a(str2);
        if (!gc.containsKey(strA)) {
            if (strA2 != null) {
                return a(gc, strA, strA2);
            }
            return false;
        }
        String str3 = (String) gc.get(strA);
        if (strA2 == null || !strA2.equals(str3)) {
            return a(gc, strA, strA2);
        }
        return false;
    }
}
