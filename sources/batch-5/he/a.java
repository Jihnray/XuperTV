package he;

import java.util.Random;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a extends c {
    public abstract Random d();

    @Override // he.c
    public int b() {
        return d().nextInt();
    }

    @Override // he.c
    public int c(int i8) {
        return d().nextInt(i8);
    }
}
