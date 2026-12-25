package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a implements h.a {
    private w.d<b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<b> f113c;
    final InterfaceC0007a d;
    Runnable e;
    final boolean f;
    final h g;
    private int h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    interface InterfaceC0007a {
        void a(int i, int i2);

        void b(b bVar);

        void c(int i, int i2, Object obj);

        void d(b bVar);

        RecyclerView.f0 e(int i);

        void f(int i, int i2);

        void g(int i, int i2);

        void h(int i, int i2);
    }

    static final class b {
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f115c;
        int d;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i = this.a;
            if (i != bVar.a) {
                return false;
            }
            if (i == 8 && Math.abs(this.d - this.f114b) == 1 && this.d == bVar.f114b && this.f114b == bVar.d) {
                return true;
            }
            if (this.d != bVar.d || this.f114b != bVar.f114b) {
                return false;
            }
            Object obj2 = this.f115c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f115c)) {
                    return false;
                }
            } else if (bVar.f115c != null) {
                return false;
            }
            return true;
        }

        String a() {
            int i = this.a;
            if (i == 1) {
                return "add";
            }
            if (i == 2) {
                return "rm";
            }
            if (i != 4) {
                return i != 8 ? "??" : "mv";
            }
            return "up";
        }

        public int hashCode() {
            return (((this.a * 31) + this.f114b) * 31) + this.d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f114b + "c:" + this.d + ",p:" + this.f115c + "]";
        }

        b(int i, int i2, int i3, Object obj) {
            this.a = i;
            this.f114b = i2;
            this.d = i3;
            this.f115c = obj;
        }
    }

    a(InterfaceC0007a interfaceC0007a) {
        this(interfaceC0007a, false);
    }

    int m(int i) {
        return n(i, 0);
    }

    boolean r(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.f112b.add(b(4, i, i2, obj));
        this.h |= 4;
        return this.f112b.size() == 1;
    }

    boolean s(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f112b.add(b(1, i, i2, null));
        this.h |= 1;
        return this.f112b.size() == 1;
    }

    boolean t(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f112b.add(b(8, i, i2, null));
        this.h |= 8;
        return this.f112b.size() == 1;
    }

    boolean u(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f112b.add(b(2, i, i2, null));
        this.h |= 2;
        return this.f112b.size() == 1;
    }

    a(InterfaceC0007a interfaceC0007a, boolean z) {
        this.a = new w.e(30);
        this.f112b = new ArrayList<>();
        this.f113c = new ArrayList<>();
        this.h = 0;
        this.d = interfaceC0007a;
        this.f = z;
        this.g = new h(this);
    }

    private void f(b bVar) {
        boolean z;
        byte b8;
        int i = bVar.f114b;
        int i2 = bVar.d + i;
        byte b10 = -1;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.d.e(i3) != null || h(i3)) {
                if (b10 == 0) {
                    k(b(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b8 = 1;
            } else {
                if (b10 == 1) {
                    v(b(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b8 = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b10 = b8;
        }
        if (i4 != bVar.d) {
            a(bVar);
            bVar = b(2, i, i4, null);
        }
        if (b10 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private void g(b bVar) {
        int i = bVar.f114b;
        int i2 = bVar.d + i;
        int i3 = i;
        byte b8 = -1;
        int i4 = 0;
        while (i < i2) {
            if (this.d.e(i) != null || h(i)) {
                if (b8 == 0) {
                    k(b(4, i3, i4, bVar.f115c));
                    i3 = i;
                    i4 = 0;
                }
                b8 = 1;
            } else {
                if (b8 == 1) {
                    v(b(4, i3, i4, bVar.f115c));
                    i3 = i;
                    i4 = 0;
                }
                b8 = 0;
            }
            i4++;
            i++;
        }
        if (i4 != bVar.d) {
            Object obj = bVar.f115c;
            a(bVar);
            bVar = b(4, i3, i4, obj);
        }
        if (b8 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private boolean h(int i) {
        int size = this.f113c.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f113c.get(i2);
            int i3 = bVar.a;
            if (i3 == 8) {
                if (n(bVar.d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = bVar.f114b;
                int i5 = bVar.d + i4;
                while (i4 < i5) {
                    if (n(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i;
        int i2 = bVar.a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iZ = z(bVar.f114b, i2);
        int i3 = bVar.f114b;
        int i4 = bVar.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < bVar.d; i6++) {
            int iZ2 = z(bVar.f114b + (i * i6), bVar.a);
            int i7 = bVar.a;
            if (i7 == 2 ? iZ2 == iZ : i7 == 4 && iZ2 == iZ + 1) {
                i5++;
            } else {
                b bVarB = b(i7, iZ, i5, bVar.f115c);
                l(bVarB, i3);
                a(bVarB);
                if (bVar.a == 4) {
                    i3 += i5;
                }
                iZ = iZ2;
                i5 = 1;
            }
        }
        Object obj = bVar.f115c;
        a(bVar);
        if (i5 > 0) {
            b bVarB2 = b(bVar.a, iZ, i5, obj);
            l(bVarB2, i3);
            a(bVarB2);
        }
    }

    private void v(b bVar) {
        this.f113c.add(bVar);
        int i = bVar.a;
        if (i == 1) {
            this.d.g(bVar.f114b, bVar.d);
            return;
        }
        if (i == 2) {
            this.d.f(bVar.f114b, bVar.d);
            return;
        }
        if (i == 4) {
            this.d.c(bVar.f114b, bVar.d, bVar.f115c);
        } else {
            if (i == 8) {
                this.d.a(bVar.f114b, bVar.d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int z(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.f113c.size() - 1; size >= 0; size--) {
            b bVar = this.f113c.get(size);
            int i5 = bVar.a;
            if (i5 == 8) {
                int i6 = bVar.f114b;
                int i7 = bVar.d;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            bVar.f114b = i6 + 1;
                            bVar.d = i7 + 1;
                        } else if (i2 == 2) {
                            bVar.f114b = i6 - 1;
                            bVar.d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        bVar.d = i7 + 1;
                    } else if (i2 == 2) {
                        bVar.d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        bVar.f114b = i6 + 1;
                    } else if (i2 == 2) {
                        bVar.f114b = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = bVar.f114b;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= bVar.d;
                    } else if (i5 == 2) {
                        i += bVar.d;
                    }
                } else if (i2 == 1) {
                    bVar.f114b = i8 + 1;
                } else if (i2 == 2) {
                    bVar.f114b = i8 - 1;
                }
            }
        }
        for (int size2 = this.f113c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f113c.get(size2);
            if (bVar2.a == 8) {
                int i9 = bVar2.d;
                if (i9 == bVar2.f114b || i9 < 0) {
                    this.f113c.remove(size2);
                    a(bVar2);
                }
            } else if (bVar2.d <= 0) {
                this.f113c.remove(size2);
                a(bVar2);
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.h.a
    public void a(b bVar) {
        if (this.f) {
            return;
        }
        bVar.f115c = null;
        this.a.a(bVar);
    }

    @Override // androidx.recyclerview.widget.h.a
    public b b(int i, int i2, int i3, Object obj) {
        b bVar = (b) this.a.b();
        if (bVar == null) {
            return new b(i, i2, i3, obj);
        }
        bVar.a = i;
        bVar.f114b = i2;
        bVar.d = i3;
        bVar.f115c = obj;
        return bVar;
    }

    public int e(int i) {
        int size = this.f112b.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f112b.get(i2);
            int i3 = bVar.a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = bVar.f114b;
                    if (i4 <= i) {
                        int i5 = bVar.d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = bVar.f114b;
                    if (i6 == i) {
                        i = bVar.d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (bVar.d <= i) {
                            i++;
                        }
                    }
                }
            } else if (bVar.f114b <= i) {
                i += bVar.d;
            }
        }
        return i;
    }

    void i() {
        int size = this.f113c.size();
        for (int i = 0; i < size; i++) {
            this.d.d(this.f113c.get(i));
        }
        x(this.f113c);
        this.h = 0;
    }

    void l(b bVar, int i) {
        this.d.b(bVar);
        int i2 = bVar.a;
        if (i2 == 2) {
            this.d.h(i, bVar.d);
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.d.c(i, bVar.d, bVar.f115c);
        }
    }

    int n(int i, int i2) {
        int size = this.f113c.size();
        while (i2 < size) {
            b bVar = this.f113c.get(i2);
            int i3 = bVar.a;
            if (i3 == 8) {
                int i4 = bVar.f114b;
                if (i4 == i) {
                    i = bVar.d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (bVar.d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = bVar.f114b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = bVar.d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += bVar.d;
                }
            }
            i2++;
        }
        return i;
    }

    boolean o(int i) {
        return (i & this.h) != 0;
    }

    boolean p() {
        return this.f112b.size() > 0;
    }

    boolean q() {
        return (this.f113c.isEmpty() || this.f112b.isEmpty()) ? false : true;
    }

    void w() {
        this.g.b(this.f112b);
        int size = this.f112b.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f112b.get(i);
            int i2 = bVar.a;
            if (i2 == 1) {
                c(bVar);
            } else if (i2 == 2) {
                f(bVar);
            } else if (i2 == 4) {
                g(bVar);
            } else if (i2 == 8) {
                d(bVar);
            }
            Runnable runnable = this.e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f112b.clear();
    }

    void y() {
        x(this.f112b);
        x(this.f113c);
        this.h = 0;
    }

    private void c(b bVar) {
        v(bVar);
    }

    private void d(b bVar) {
        v(bVar);
    }

    void j() {
        i();
        int size = this.f112b.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f112b.get(i);
            int i2 = bVar.a;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 == 8) {
                            this.d.d(bVar);
                            this.d.a(bVar.f114b, bVar.d);
                        }
                    } else {
                        this.d.d(bVar);
                        this.d.c(bVar.f114b, bVar.d, bVar.f115c);
                    }
                } else {
                    this.d.d(bVar);
                    this.d.h(bVar.f114b, bVar.d);
                }
            } else {
                this.d.d(bVar);
                this.d.g(bVar.f114b, bVar.d);
            }
            Runnable runnable = this.e;
            if (runnable != null) {
                runnable.run();
            }
        }
        x(this.f112b);
        this.h = 0;
    }

    void x(List<b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a(list.get(i));
        }
        list.clear();
    }
}
