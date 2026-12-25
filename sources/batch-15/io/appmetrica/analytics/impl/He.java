package io.appmetrica.analytics.impl;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.system.NetworkType;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class He {
    public static final De a;
    public static final Ee b;
    public static final Fe c;

    public static String a(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        StringBuilder sb = new StringBuilder(language);
        String strA = ep.a(locale);
        if (!TextUtils.isEmpty(strA)) {
            sb.append('-');
            sb.append(strA);
        }
        if (!TextUtils.isEmpty(country)) {
            sb.append('_');
            sb.append(country);
        }
        return sb.toString();
    }

    static {
        NetworkType networkType = NetworkType.UNDEFINED;
        a = new De(networkType);
        b = new Ee(networkType);
        c = new Fe(2);
    }

    public static NetworkType a(ConnectivityManager connectivityManager) {
        NetworkInfo networkInfoA;
        NetworkType networkType = NetworkType.UNDEFINED;
        Network networkA = com.bumptech.glide.manager.s.a(connectivityManager);
        if (!AndroidUtils.isApiAchieved(29) ? !(networkA != null && ((networkInfoA = dp.a(connectivityManager, networkA)) == null || networkInfoA.isConnected())) : networkA == null) {
            return NetworkType.OFFLINE;
        }
        NetworkCapabilities networkCapabilitiesA = c3.i.a(connectivityManager, networkA);
        if (networkCapabilitiesA == null) {
            return networkType;
        }
        for (Integer num : b.a.keySet()) {
            if (c3.j.a(networkCapabilitiesA, num.intValue())) {
                return (NetworkType) b.a(num);
            }
        }
        return networkType;
    }
}
