package io.appmetrica.analytics.impl;

import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class Kb {
    public static final ArrayList a(Configuration configuration) {
        ArrayList arrayList = new ArrayList();
        LocaleList localeListA = androidx.appcompat.app.h.a(configuration);
        if (localeListA == null) {
            return arrayList;
        }
        int iA = lp.a(localeListA);
        for (int i = 0; i < iA; i++) {
            Locale localeA = t.g.a(localeListA, i);
            if (localeA != null) {
                arrayList.add(He.a(localeA));
            }
        }
        return arrayList;
    }
}
