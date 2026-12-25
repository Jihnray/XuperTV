package l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j<E> implements Cloneable {
    private static final Object e = new Object();
    private boolean a;
    private int[] b;
    private Object[] c;
    private int d;

    public j() {
        this(10);
    }

    public E e(int i8) {
        return f(i8, null);
    }

    public j(int i8) {
        this.a = false;
        if (i8 == 0) {
            this.b = e.a;
            this.c = e.c;
        } else {
            int iE = e.e(i8);
            this.b = new int[iE];
            this.c = new Object[iE];
        }
    }

    private void d() {
        int i8 = this.d;
        int[] iArr = this.b;
        Object[] objArr = this.c;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[i10];
            if (obj != e) {
                if (i10 != i9) {
                    iArr[i9] = iArr[i10];
                    objArr[i9] = obj;
                    objArr[i10] = null;
                }
                i9++;
            }
        }
        this.a = false;
        this.d = i9;
    }

    public void a(int i8, E e2) {
        int i9 = this.d;
        if (i9 != 0 && i8 <= this.b[i9 - 1]) {
            h(i8, e2);
            return;
        }
        if (this.a && i9 >= this.b.length) {
            d();
        }
        int i10 = this.d;
        if (i10 >= this.b.length) {
            int iE = e.e(i10 + 1);
            int[] iArr = new int[iE];
            Object[] objArr = new Object[iE];
            int[] iArr2 = this.b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.b = iArr;
            this.c = objArr;
        }
        this.b[i10] = i8;
        this.c[i10] = e2;
        this.d = i10 + 1;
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

    public E f(int i8, E e2) {
        E e3;
        int iA = e.a(this.b, this.d, i8);
        return (iA < 0 || (e3 = (E) this.c[iA]) == e) ? e2 : e3;
    }

    public int g(int i8) {
        if (this.a) {
            d();
        }
        return this.b[i8];
    }

    public void h(int i8, E e2) {
        int iA = e.a(this.b, this.d, i8);
        if (iA >= 0) {
            this.c[iA] = e2;
            return;
        }
        int iA2 = iA ^ (-1);
        int i9 = this.d;
        if (iA2 < i9) {
            Object[] objArr = this.c;
            if (objArr[iA2] == e) {
                this.b[iA2] = i8;
                objArr[iA2] = e2;
                return;
            }
        }
        if (this.a && i9 >= this.b.length) {
            d();
            iA2 = e.a(this.b, this.d, i8) ^ (-1);
        }
        int i10 = this.d;
        if (i10 >= this.b.length) {
            int iE = e.e(i10 + 1);
            int[] iArr = new int[iE];
            Object[] objArr2 = new Object[iE];
            int[] iArr2 = this.b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.b = iArr;
            this.c = objArr2;
        }
        int i11 = this.d;
        if (i11 - iA2 != 0) {
            int[] iArr3 = this.b;
            int i12 = iA2 + 1;
            System.arraycopy(iArr3, iA2, iArr3, i12, i11 - iA2);
            Object[] objArr4 = this.c;
            System.arraycopy(objArr4, iA2, objArr4, i12, this.d - iA2);
        }
        this.b[iA2] = i8;
        this.c[iA2] = e2;
        this.d++;
    }

    public int i() {
        if (this.a) {
            d();
        }
        return this.d;
    }

    public E j(int i8) {
        if (this.a) {
            d();
        }
        return (E) this.c[i8];
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public j<E> clone() {
        try {
            j<E> jVar = (j) super.clone();
            jVar.b = (int[]) this.b.clone();
            jVar.c = (Object[]) this.c.clone();
            return jVar;
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    public String toString() {
        if (i() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.d * 28);
        sb.append('{');
        for (int i8 = 0; i8 < this.d; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            sb.append(g(i8));
            sb.append('=');
            E eJ = j(i8);
            if (eJ != this) {
                sb.append(eJ);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
