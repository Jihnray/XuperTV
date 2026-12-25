package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Yg extends Sg {
    public final N8 b;

    public Yg(Y4 y4) {
        this(y4, y4.j());
    }

    public Yg(Y4 y4, N8 n8) {
        super(y4);
        this.b = n8;
    }

    public final boolean a(Q5 q5) {
        ea eaVar;
        ea eaVar2;
        if (!TextUtils.isEmpty(q5.getName())) {
            N8 n8 = this.b;
            String name = q5.getName();
            if (n8.c == null) {
                n8.a();
            }
            int iHashCode = name.hashCode();
            if (n8.c.b.contains(Integer.valueOf(iHashCode))) {
                eaVar2 = ea.NON_FIRST_OCCURENCE;
            } else {
                P8 p8 = n8.c;
                if (p8.a) {
                    eaVar = ea.FIRST_OCCURRENCE;
                } else {
                    eaVar = ea.UNKNOWN;
                }
                if (p8.d < 1000) {
                    p8.b.add(Integer.valueOf(iHashCode));
                    p8.d++;
                } else {
                    p8.a = false;
                }
                S8 s8 = n8.b;
                P8 p9 = n8.c;
                IBinaryDataHelper iBinaryDataHelper = s8.c;
                R8 r8 = s8.b;
                s8.a.getClass();
                iBinaryDataHelper.insert("event_hashes", r8.toByteArray(Q8.a(p9)));
                eaVar2 = eaVar;
            }
            q5.k = eaVar2;
        }
        return false;
    }
}
