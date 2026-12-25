package pa;

import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class d$b extends l implements ee.a<Boolean> {
    public static final d$b e = new d$b();

    d$b() {
        super(0);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public final Boolean invoke() {
        return Boolean.valueOf(k.a(ta.d.a("debug.dns.enable", "1"), "1"));
    }
}
