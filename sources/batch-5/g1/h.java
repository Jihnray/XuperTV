package g1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h {
    public static final h a = new h();
    private static final String b = "BBVariable";
    private static long c;

    private h() {
    }

    public final long a() {
        if (c == 0) {
            c = i.a.a();
            long jLongValue = ((Number) e.b.a().b("server_time", 0L)).longValue();
            if (c < jLongValue) {
                c = jLongValue;
            }
        }
        return c;
    }

    public final void b(long j2) {
        c = j2;
    }
}
