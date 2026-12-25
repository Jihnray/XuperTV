package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class e8 implements Iterable, Serializable {
    public static final e8 b = new b8(m9.d);
    private static final Comparator c;
    private static final d8 d;
    private int a = 0;

    e8() {
    }

    public abstract byte e(int i);

    public abstract boolean equals(Object obj);

    abstract byte f(int i);

    public abstract int h();

    protected abstract int i(int i, int i2, int i3);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new u7(this);
    }

    public abstract e8 k(int i, int i2);

    protected abstract String l(Charset charset);

    abstract void m(t7 t7Var);

    public abstract boolean o();

    protected final int r() {
        return this.a;
    }

    static {
        int i = p7.a;
        d = new d8(null);
        c = new v7();
    }

    static int p(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i + " < 0");
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i + ", " + i2);
        }
        throw new IndexOutOfBoundsException("End index: " + i2 + " >= " + i3);
    }

    public static e8 s(byte[] bArr, int i, int i2) {
        p(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new b8(bArr2);
    }

    public static e8 t(String str) {
        return new b8(str.getBytes(m9.b));
    }

    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            int iH = h();
            i = i(iH, 0, iH);
            if (i == 0) {
                i = 1;
            }
            this.a = i;
        }
        return i;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(h());
        objArr[2] = h() <= 50 ? mb.a(this) : mb.a(k(0, 47)).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public final String u(Charset charset) {
        if (h() == 0) {
            return BuildConfig.FLAVOR;
        }
        return l(charset);
    }
}
