package yb;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum e {
    NET_TYPE_WIRED("wired"),
    NET_TYPE_WLAN("wlan"),
    NET_TYPE_CELLULAR("cellular"),
    DEVICE_TYPE_DISK("disk"),
    DEVICE_TYPE_MOUSE("mouse"),
    DEVICE_TYPE_KEYBOARD("keyboard"),
    DEVICE_TYPE_RING("ring"),
    DEVICE_TYPE_BATTERY("battery"),
    KEY_TYPE_HOME("home"),
    KEY_TYPE_TASK("task"),
    NONE("");

    private String a;

    public final String e() {
        return this.a;
    }

    e(String str) {
        this.a = str;
    }
}
