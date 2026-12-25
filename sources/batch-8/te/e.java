package te;

import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e {
    final String a;
    final ThreadMode b;
    final Class<?> c;
    final int d;
    final boolean e;

    public e(String str, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        this.a = str;
        this.b = threadMode;
        this.c = cls;
        this.d = i;
        this.e = z;
    }

    public e(String str, Class<?> cls) {
        this(str, cls, ThreadMode.POSTING, 0, false);
    }

    public e(String str, Class<?> cls, ThreadMode threadMode) {
        this(str, cls, threadMode, 0, false);
    }
}
