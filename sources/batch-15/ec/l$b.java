package ec;

import com.titan.ranger.Status;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l$b implements zb.c {
    l$b() {
    }

    public void a(int i, String str, Status status, long j) {
        kotlin.jvm.internal.k.f(str, "event");
        kotlin.jvm.internal.k.f(status, "status");
        Iterator it = l.c().iterator();
        while (it.hasNext()) {
            ((zb.c) it.next()).a(i, str, status, j);
        }
    }

    public void b(int i, String str, Object obj, String str2) {
        kotlin.jvm.internal.k.f(str, "event");
        kotlin.jvm.internal.k.f(obj, "data");
        kotlin.jvm.internal.k.f(str2, "app_ctx");
        b bVarE = l.a.e();
        if (bVarE != null) {
            bVarE.b(str, obj, str2);
        }
        Iterator it = l.c().iterator();
        while (it.hasNext()) {
            ((zb.c) it.next()).b(i, str, obj, str2);
        }
    }

    public void k(String str, String str2, long j) {
        kotlin.jvm.internal.k.f(str, "adName");
        kotlin.jvm.internal.k.f(str2, "path");
        Iterator it = l.c().iterator();
        while (it.hasNext()) {
            ((zb.c) it.next()).k(str, str2, j);
        }
    }
}
