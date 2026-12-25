package l;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b<E> implements Collection<E>, Set<E> {
    private static final int[] e = new int[0];
    private static final Object[] f = new Object[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Object[] f229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Object[] f231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int f232j;
    private int[] a;
    Object[] b;
    int c;
    private h<E, E> d;

    class a extends h<E, E> {
        a() {
        }

        @Override // l.h
        protected void a() {
            b.this.clear();
        }

        @Override // l.h
        protected Object b(int i8, int i9) {
            return b.this.b[i8];
        }

        @Override // l.h
        protected Map<E, E> c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // l.h
        protected int d() {
            return b.this.c;
        }

        @Override // l.h
        protected int e(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // l.h
        protected int f(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // l.h
        protected void g(E e, E e2) {
            b.this.add(e);
        }

        @Override // l.h
        protected void h(int i8) {
            b.this.m(i8);
        }

        @Override // l.h
        protected E i(int i8, E e) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public b() {
        this(0);
    }

    private static void h(int[] iArr, Object[] objArr, int i8) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (f232j < 10) {
                    objArr[0] = f231i;
                    objArr[1] = iArr;
                    for (int i9 = i8 - 1; i9 >= 2; i9--) {
                        objArr[i9] = null;
                    }
                    f231i = objArr;
                    f232j++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (b.class) {
                if (f230h < 10) {
                    objArr[0] = f229g;
                    objArr[1] = iArr;
                    for (int i10 = i8 - 1; i10 >= 2; i10--) {
                        objArr[i10] = null;
                    }
                    f229g = objArr;
                    f230h++;
                }
            }
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e2) {
        int i8;
        int iK;
        if (e2 == null) {
            iK = l();
            i8 = 0;
        } else {
            int iHashCode = e2.hashCode();
            i8 = iHashCode;
            iK = k(e2, iHashCode);
        }
        if (iK >= 0) {
            return false;
        }
        int i9 = iK ^ (-1);
        int i10 = this.c;
        int[] iArr = this.a;
        if (i10 >= iArr.length) {
            int i11 = 8;
            if (i10 >= 8) {
                i11 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i11 = 4;
            }
            Object[] objArr = this.b;
            e(i11);
            int[] iArr2 = this.a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.b, 0, objArr.length);
            }
            h(iArr, objArr, this.c);
        }
        int i12 = this.c;
        if (i9 < i12) {
            int[] iArr3 = this.a;
            int i13 = i9 + 1;
            System.arraycopy(iArr3, i9, iArr3, i13, i12 - i9);
            Object[] objArr2 = this.b;
            System.arraycopy(objArr2, i9, objArr2, i13, this.c - i9);
        }
        this.a[i9] = i8;
        this.b[i9] = e2;
        this.c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i8 = 0; i8 < this.c; i8++) {
                try {
                    if (!set.contains(o(i8))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i8 = this.c;
        Object[] objArr = new Object[i8];
        System.arraycopy(this.b, 0, objArr, 0, i8);
        return objArr;
    }

    public b(int i8) {
        if (i8 == 0) {
            this.a = e;
            this.b = f;
        } else {
            e(i8);
        }
        this.c = 0;
    }

    private void e(int i8) {
        if (i8 == 8) {
            synchronized (b.class) {
                Object[] objArr = f231i;
                if (objArr != null) {
                    this.b = objArr;
                    f231i = (Object[]) objArr[0];
                    this.a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f232j--;
                    return;
                }
            }
        } else if (i8 == 4) {
            synchronized (b.class) {
                Object[] objArr2 = f229g;
                if (objArr2 != null) {
                    this.b = objArr2;
                    f229g = (Object[]) objArr2[0];
                    this.a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f230h--;
                    return;
                }
            }
        }
        this.a = new int[i8];
        this.b = new Object[i8];
    }

    private h<E, E> i() {
        if (this.d == null) {
            this.d = new a();
        }
        return this.d;
    }

    private int k(Object obj, int i8) {
        int i9 = this.c;
        if (i9 == 0) {
            return -1;
        }
        int iA = e.a(this.a, i9, i8);
        if (iA < 0 || obj.equals(this.b[iA])) {
            return iA;
        }
        int i10 = iA + 1;
        while (i10 < i9 && this.a[i10] == i8) {
            if (obj.equals(this.b[i10])) {
                return i10;
            }
            i10++;
        }
        for (int i11 = iA - 1; i11 >= 0 && this.a[i11] == i8; i11--) {
            if (obj.equals(this.b[i11])) {
                return i11;
            }
        }
        return i10 ^ (-1);
    }

    private int l() {
        int i8 = this.c;
        if (i8 == 0) {
            return -1;
        }
        int iA = e.a(this.a, i8, 0);
        if (iA < 0 || this.b[iA] == null) {
            return iA;
        }
        int i9 = iA + 1;
        while (i9 < i8 && this.a[i9] == 0) {
            if (this.b[i9] == null) {
                return i9;
            }
            i9++;
        }
        for (int i10 = iA - 1; i10 >= 0 && this.a[i10] == 0; i10--) {
            if (this.b[i10] == null) {
                return i10;
            }
        }
        return i9 ^ (-1);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        f(this.c + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i8 = this.c;
        if (i8 != 0) {
            h(this.a, this.b, i8);
            this.a = e;
            this.b = f;
            this.c = 0;
        }
    }

    public void f(int i8) {
        int[] iArr = this.a;
        if (iArr.length < i8) {
            Object[] objArr = this.b;
            e(i8);
            int i9 = this.c;
            if (i9 > 0) {
                System.arraycopy(iArr, 0, this.a, 0, i9);
                System.arraycopy(objArr, 0, this.b, 0, this.c);
            }
            h(iArr, objArr, this.c);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.a;
        int i8 = this.c;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            i9 += iArr[i10];
        }
        return i9;
    }

    public int indexOf(Object obj) {
        return obj == null ? l() : k(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.c <= 0;
    }

    public E m(int i8) {
        Object[] objArr = this.b;
        E e2 = (E) objArr[i8];
        int i9 = this.c;
        if (i9 <= 1) {
            h(this.a, objArr, i9);
            this.a = e;
            this.b = f;
            this.c = 0;
        } else {
            int[] iArr = this.a;
            if (iArr.length <= 8 || i9 >= iArr.length / 3) {
                int i10 = i9 - 1;
                this.c = i10;
                if (i8 < i10) {
                    int i11 = i8 + 1;
                    System.arraycopy(iArr, i11, iArr, i8, i10 - i8);
                    Object[] objArr2 = this.b;
                    System.arraycopy(objArr2, i11, objArr2, i8, this.c - i8);
                }
                this.b[this.c] = null;
            } else {
                e(i9 > 8 ? i9 + (i9 >> 1) : 8);
                this.c--;
                if (i8 > 0) {
                    System.arraycopy(iArr, 0, this.a, 0, i8);
                    System.arraycopy(objArr, 0, this.b, 0, i8);
                }
                int i12 = this.c;
                if (i8 < i12) {
                    int i13 = i8 + 1;
                    System.arraycopy(iArr, i13, this.a, i8, i12 - i8);
                    System.arraycopy(objArr, i13, this.b, i8, this.c - i8);
                }
            }
        }
        return e2;
    }

    public E o(int i8) {
        return (E) this.b[i8];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i8 = this.c - 1; i8 >= 0; i8--) {
            if (!collection.contains(this.b[i8])) {
                m(i8);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.c;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return i().m().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            m(iIndexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.c));
        }
        System.arraycopy(this.b, 0, tArr, 0, this.c);
        int length = tArr.length;
        int i8 = this.c;
        if (length > i8) {
            tArr[i8] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.c * 14);
        sb.append('{');
        for (int i8 = 0; i8 < this.c; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            E eO = o(i8);
            if (eO != this) {
                sb.append(eO);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
