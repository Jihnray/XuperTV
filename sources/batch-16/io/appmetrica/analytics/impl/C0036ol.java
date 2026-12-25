package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0036ol implements sn {
    public static final long d = TimeUnit.SECONDS.toMillis(20L);
    public final Context a;
    public final PermissionExtractor b;
    public final CachedDataProvider.CachedData c;

    /* JADX WARN: Code duplicated, block: B:11:0x002c */
    /* JADX WARN: Code duplicated, block: B:13:0x0034 */
    /* JADX WARN: Code duplicated, block: B:15:0x0041 */
    /* JADX WARN: Code duplicated, block: B:18:0x0050 */
    /* JADX WARN: Code duplicated, block: B:19:0x0058 */
    /* JADX WARN: Code duplicated, block: B:9:0x0019 */
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public final synchronized List<jl> a() {
        ArrayList arrayList;
        List<jl> list;
        List<jl> list2 = (List) this.c.getData();
        if (list2 != null) {
            boolean zIsEmpty = list2.isEmpty();
            list = list2;
            if (zIsEmpty) {
                list = list2;
                if (this.c.shouldUpdateData()) {
                    arrayList = new ArrayList();
                    if (C0026oa.I.u.b().n.d) {
                        if (AndroidUtils.isApiAchieved(23)) {
                            if (this.b.hasPermission(this.a, "android.permission.READ_PHONE_STATE")) {
                                arrayList.addAll(C0058pl.a(this.a));
                            }
                            if (arrayList.size() == 0) {
                                arrayList.add(b());
                            }
                        } else {
                            arrayList.add(b());
                        }
                    }
                    this.c.setData(arrayList);
                    list = arrayList;
                }
            }
        } else {
            arrayList = new ArrayList();
            if (C0026oa.I.u.b().n.d) {
                if (AndroidUtils.isApiAchieved(23)) {
                    if (this.b.hasPermission(this.a, "android.permission.READ_PHONE_STATE")) {
                        arrayList.addAll(C0058pl.a(this.a));
                    }
                    if (arrayList.size() == 0) {
                        arrayList.add(b());
                    }
                } else {
                    arrayList.add(b());
                }
            }
            this.c.setData(arrayList);
            list = arrayList;
        }
        return list;
    }

    public final jl b() {
        return new jl((Integer) SystemServiceUtils.accessSystemServiceByNameSafely(this.a, "phone", "getting SimMcc", "TelephonyManager", new kl()), (Integer) SystemServiceUtils.accessSystemServiceByNameSafely(this.a, "phone", "getting SimMnc", "TelephonyManager", new ll()), ((Boolean) SystemServiceUtils.accessSystemServiceByNameSafelyOrDefault(this.a, "phone", "getting NetworkRoaming", "TelephonyManager", Boolean.FALSE, new C0012nl(this))).booleanValue(), (String) SystemServiceUtils.accessSystemServiceByNameSafely(this.a, "phone", "getting SimOperatorName", "TelephonyManager", new ml()));
    }

    public C0036ol(Context context) {
        long j = d;
        this.c = new CachedDataProvider.CachedData(j, j, "sim-info");
        this.a = context;
        this.b = C0026oa.k().j();
    }
}
