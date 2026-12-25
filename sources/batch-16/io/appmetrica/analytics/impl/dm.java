package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class dm {
    public static final Set a = ud.f0.d(new String[]{"appmetrica_clids", "appmetrica_device_id_hash", "appmetrica_device_id", "appmetrica_get_ad_url", "appmetrica_report_ad_url", "appmetrica_uuid"});
    public static final SystemTimeProvider b = new SystemTimeProvider();
    public static final D3 c = new D3();

    public static final boolean a(String str) {
        return !(str == null || str.length() == 0);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a2 */
    /* JADX WARN: Code duplicated, block: B:50:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4 */
    /* JADX WARN: Code duplicated, block: B:66:0x0017 */
    /* JADX WARN: Code duplicated, block: B:67:0x0017 */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final boolean a(gm gmVar, Collection collection, Map map, ee.a aVar) {
        boolean zA;
        if (collection == null || collection.isEmpty() || collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            switch (str.hashCode()) {
                case -1367801046:
                    if (!str.equals("appmetrica_uuid")) {
                        if (!gmVar.w) {
                            if (b.currentTimeSeconds() <= gmVar.o + ((long) gmVar.z.a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    zA = a(gmVar.d);
                    if (!zA) {
                        return false;
                    }
                    break;
                    break;
                case 155670667:
                    if (!str.equals("appmetrica_get_ad_url")) {
                        if (!gmVar.w) {
                            if (b.currentTimeSeconds() <= gmVar.o + ((long) gmVar.z.a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    zA = a(gmVar.i);
                    if (!zA) {
                        return false;
                    }
                    break;
                    break;
                case 299713912:
                    if (!str.equals("appmetrica_device_id_hash")) {
                        if (!gmVar.w) {
                            if (b.currentTimeSeconds() <= gmVar.o + ((long) gmVar.z.a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    zA = a(gmVar.b);
                    if (!zA) {
                        return false;
                    }
                    break;
                    break;
                case 530949152:
                    if (!str.equals("appmetrica_clids")) {
                        if (!gmVar.w) {
                            if (b.currentTimeSeconds() <= gmVar.o + ((long) gmVar.z.a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    D3 d3 = c;
                    A3 a3 = (A3) aVar.invoke();
                    d3.getClass();
                    zA = D3.a(map, gmVar, a3);
                    if (!zA) {
                        return false;
                    }
                    break;
                    break;
                case 703740463:
                    if (!str.equals("appmetrica_report_ad_url")) {
                        if (!gmVar.w) {
                            if (b.currentTimeSeconds() <= gmVar.o + ((long) gmVar.z.a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    zA = a(gmVar.j);
                    if (!zA) {
                        return false;
                    }
                    break;
                    break;
                case 1117383061:
                    if (!str.equals("appmetrica_device_id")) {
                        if (!gmVar.w) {
                            if (b.currentTimeSeconds() <= gmVar.o + ((long) gmVar.z.a)) {
                                break;
                            }
                        }
                        return false;
                    }
                    zA = a(gmVar.a);
                    if (!zA) {
                        return false;
                    }
                    break;
                    break;
                default:
                    if (!gmVar.w) {
                        if (b.currentTimeSeconds() <= gmVar.o + ((long) gmVar.z.a)) {
                            break;
                        }
                    }
                    return false;
            }
        }
        return true;
    }
}
