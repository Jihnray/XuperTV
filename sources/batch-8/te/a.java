package te;

import org.greenrobot.eventbus.ThreadMode;
import re.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a implements c {
    private final Class a;
    private final Class<? extends c> b;
    private final boolean c;

    @Override // te.c
    public c b() {
        Class<? extends c> cls = this.b;
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // te.c
    public Class c() {
        return this.a;
    }

    protected o d(String str, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        try {
            return new o(this.a.getDeclaredMethod(str, cls), cls, threadMode, i, z);
        } catch (NoSuchMethodException e) {
            throw new re.e("Could not find subscriber method in " + this.a + ". Maybe a missing ProGuard rule?", e);
        }
    }

    protected a(Class cls, Class<? extends c> cls2, boolean z) {
        this.a = cls;
        this.b = cls2;
        this.c = z;
    }
}
