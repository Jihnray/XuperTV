package pa;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i {
    public final String a;
    public final int b;
    public final int c;
    public final long d;
    public final a e;

    public enum a {
        Unknown,
        DnspodFree,
        DnspodEnterprise,
        System
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a.equals(iVar.a) && this.b == iVar.b && this.c == iVar.c && this.d == iVar.d;
    }

    public boolean b(long j) {
        return this.d + ((long) this.c) < j;
    }

    public i(String str, int i, int i2, long j, a aVar) {
        this.a = str;
        this.b = i;
        this.c = i2 < 600 ? 600 : i2;
        this.d = j;
        this.e = aVar;
    }

    public boolean a() {
        return b(System.currentTimeMillis() / 1000);
    }
}
