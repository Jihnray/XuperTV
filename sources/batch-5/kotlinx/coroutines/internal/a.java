package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a<T> {
    private Object[] a = new Object[16];
    private int b;
    private int c;

    private final void b() {
        Object[] objArr = this.a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        ud.d.c(objArr, objArr2, 0, this.b, 0, 10, null);
        Object[] objArr3 = this.a;
        int length2 = objArr3.length;
        int i8 = this.b;
        ud.d.c(objArr3, objArr2, length2 - i8, 0, i8, 4, null);
        this.a = objArr2;
        this.b = 0;
        this.c = length;
    }

    public final void a(T t) {
        Object[] objArr = this.a;
        int i8 = this.c;
        objArr[i8] = t;
        int length = (objArr.length - 1) & (i8 + 1);
        this.c = length;
        if (length == this.b) {
            b();
        }
    }

    public final boolean c() {
        return this.b == this.c;
    }

    public final T d() {
        int i8 = this.b;
        if (i8 == this.c) {
            return null;
        }
        Object[] objArr = this.a;
        T t = (T) objArr[i8];
        objArr[i8] = null;
        this.b = (i8 + 1) & (objArr.length - 1);
        if (t != null) {
            return t;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
    }
}
