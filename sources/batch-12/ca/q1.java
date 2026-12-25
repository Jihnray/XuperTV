package ca;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class q1 implements w8.b {
    @Override // w8.b
    public void a(String str, long j, String str2) {
        i.a.c("0", "install", "", 0L, 0, str, Long.valueOf(j), str2);
    }

    @Override // w8.b
    public void b(String str, long j, int i, String str2, long j2, String str3) {
        i.a.c("0", "download", str, j, i, str2, Long.valueOf(j2), str3);
    }

    @Override // w8.b
    public void c(String str, String str2) {
        i.a.c(str2, "download", str, 0L, 0, null, null, null);
    }

    @Override // w8.b
    public void d(String str, String str2) {
        i.a.c(str2, "MarketServer/update", str, 0L, 0, null, null, null);
    }
}
