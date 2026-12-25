package yb;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum c {
    EVENT_TYPE_START("start"),
    EVENT_TYPE_PAUSE("pause"),
    EVENT_TYPE_RESUME("resume"),
    EVENT_TYPE_STOP("stop");

    private String a;

    public final String e() {
        return this.a;
    }

    c(String str) {
        this.a = str;
    }
}
