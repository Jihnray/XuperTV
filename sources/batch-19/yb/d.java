package yb;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum d {
    SYS_EVENT_TYPE_NET("net"),
    SYS_EVENT_TYPE_DEVICE("device"),
    SYS_EVENT_TYPE_KEY("key"),
    SYS_EVENT_TYPE_APP("app"),
    SYS_EVENT_TYPE_SCREEN("screen"),
    SYS_EVENT_TYPE_FOREGROUND("foreground"),
    SYS_EVENT_TYPE_DOZE("doze");

    private String a;

    public final String e() {
        return this.a;
    }

    d(String str) {
        this.a = str;
    }
}
