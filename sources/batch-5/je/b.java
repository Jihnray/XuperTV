package je;

import java.util.NoSuchElementException;
import ud.y;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends y {
    private final int a;
    private final int b;
    private boolean c;
    private int d;

    public int a() {
        int i8 = this.d;
        if (i8 != this.b) {
            this.d = this.a + i8;
        } else {
            if (!this.c) {
                throw new NoSuchElementException();
            }
            this.c = false;
        }
        return i8;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c;
    }

    public b(int i8, int i9, int i10) {
        this.a = i10;
        this.b = i9;
        boolean z = true;
        if (i10 <= 0 ? i8 < i9 : i8 > i9) {
            z = false;
        }
        this.c = z;
        this.d = z ? i8 : i9;
    }
}
