package yd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements wd.d<Object> {
    public static final b a = new b();

    private b() {
    }

    public String toString() {
        return "This continuation is already complete";
    }

    public void f(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public wd.g getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }
}
