package ca;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g1 {
    public static final g1 a = new g1();

    private g1() {
    }

    public final String b(int i) {
        if (i == 1) {
            return "480p";
        }
        if (i == 2) {
            return "720p";
        }
        if (i != 3) {
            return i != 4 ? "" : "4K";
        }
        return "1080p";
    }

    public final int c(int i) {
        if (i == 1) {
            return 3;
        }
        if (i != 2) {
            return i != 3 ? 0 : 5;
        }
        return 4;
    }

    public final int a(String str) {
        if (me.l.h("4K", str, true)) {
            return 4;
        }
        if (me.l.h("1080P", str, true)) {
            return 3;
        }
        if (me.l.h("720P", str, true)) {
            return 2;
        }
        if (me.l.h("480P", str, true)) {
            return 1;
        }
        return (me.l.h("av1", str, true) && k2.a.a.a().I()) ? 10 : 0;
    }
}
