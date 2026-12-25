package l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f<E> implements Cloneable {
    private static final Object e = new Object();
    private boolean a;
    private long[] b;
    private Object[] c;
    private int d;

    public f() {
        this(10);
    }

    public E f(long j2) {
        return g(j2, null);
    }

    public f(int i8) {
        this.a = false;
        if (i8 == 0) {
            this.b = e.b;
            this.c = e.c;
        } else {
            int iF = e.f(i8);
            this.b = new long[iF];
            this.c = new Object[iF];
        }
    }

    private void e() {
        int i8 = this.d;
        long[] jArr = this.b;
        Object[] objArr = this.c;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[i10];
            if (obj != e) {
                if (i10 != i9) {
                    jArr[i9] = jArr[i10];
                    objArr[i9] = obj;
                    objArr[i10] = null;
                }
                i9++;
            }
        }
        this.a = false;
        this.d = i9;
    }

    public void a(long j2, E e2) {
        int i8 = this.d;
        if (i8 != 0 && j2 <= this.b[i8 - 1]) {
            k(j2, e2);
            return;
        }
        if (this.a && i8 >= this.b.length) {
            e();
        }
        int i9 = this.d;
        if (i9 >= this.b.length) {
            int iF = e.f(i9 + 1);
            long[] jArr = new long[iF];
            Object[] objArr = new Object[iF];
            long[] jArr2 = this.b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.b = jArr;
            this.c = objArr;
        }
        this.b[i9] = j2;
        this.c[i9] = e2;
        this.d = i9 + 1;
    }

    public void b() {
        int i8 = this.d;
        Object[] objArr = this.c;
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = null;
        }
        this.d = 0;
        this.a = false;
    }

    public E g(long j2, E e2) {
        E e3;
        int iB = e.b(this.b, this.d, j2);
        return (iB < 0 || (e3 = (E) this.c[iB]) == e) ? e2 : e3;
    }

    public int h(long j2) {
        if (this.a) {
            e();
        }
        return e.b(this.b, this.d, j2);
    }

    public long j(int i8) {
        if (this.a) {
            e();
        }
        return this.b[i8];
    }

    public void k(long j2, E e2) {
        int iB = e.b(this.b, this.d, j2);
        if (iB >= 0) {
            this.c[iB] = e2;
            return;
        }
        int iB2 = iB ^ (-1);
        int i8 = this.d;
        if (iB2 < i8) {
            Object[] objArr = this.c;
            if (objArr[iB2] == e) {
                this.b[iB2] = j2;
                objArr[iB2] = e2;
                return;
            }
        }
        if (this.a && i8 >= this.b.length) {
            e();
            iB2 = e.b(this.b, this.d, j2) ^ (-1);
        }
        int i9 = this.d;
        if (i9 >= this.b.length) {
            int iF = e.f(i9 + 1);
            long[] jArr = new long[iF];
            Object[] objArr2 = new Object[iF];
            long[] jArr2 = this.b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.b = jArr;
            this.c = objArr2;
        }
        int i10 = this.d;
        if (i10 - iB2 != 0) {
            long[] jArr3 = this.b;
            int i11 = iB2 + 1;
            System.arraycopy(jArr3, iB2, jArr3, i11, i10 - iB2);
            Object[] objArr4 = this.c;
            System.arraycopy(objArr4, iB2, objArr4, i11, this.d - iB2);
        }
        this.b[iB2] = j2;
        this.c[iB2] = e2;
        this.d++;
    }

    public void l(long j2) {
        int iB = e.b(this.b, this.d, j2);
        if (iB >= 0) {
            Object[] objArr = this.c;
            Object obj = objArr[iB];
            Object obj2 = e;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.a = true;
            }
        }
    }

    public void m(int i8) {
        Object[] objArr = this.c;
        Object obj = objArr[i8];
        Object obj2 = e;
        if (obj != obj2) {
            objArr[i8] = obj2;
            this.a = true;
        }
    }

    public int n() {
        if (this.a) {
            e();
        }
        return this.d;
    }

    public E o(int i8) {
        if (this.a) {
            e();
        }
        return (E) this.c[i8];
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public f<E> clone() {
        try {
            f<E> fVar = (f) super.clone();
            fVar.b = (long[]) this.b.clone();
            fVar.c = (Object[]) this.c.clone();
            return fVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public boolean d(long j2) {
        if (h(j2) >= 0) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (n() == 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        if (n() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        for (int i8 = 0; i8 < this.d; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            sb.append(j(i8));
            sb.append('=');
            E eO = o(i8);
            if (eO != this) {
                sb.append(eO);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
