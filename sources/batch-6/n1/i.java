package n1;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i implements n1.b {
    private final g<a, Object> a = new g<>();
    private final b b = new b();
    private final Map<Class<?>, NavigableMap<Integer, Integer>> c = new HashMap();
    private final Map<Class<?>, n1.a<?>> d = new HashMap();
    private final int e;
    private int f;

    private static final class a implements m {
        private final b a;
        int b;
        private Class<?> c;

        @Override // n1.m
        public void a() {
            this.a.c(this);
        }

        void b(int i, Class<?> cls) {
            this.b = i;
            this.c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.b == aVar.b && this.c == aVar.c;
        }

        public int hashCode() {
            int i = this.b * 31;
            Class<?> cls = this.c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.b + "array=" + this.c + '}';
        }

        a(b bVar) {
            this.a = bVar;
        }
    }

    private static final class b extends c<a> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // n1.c
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public a a() {
            return new a(this);
        }

        b() {
        }

        a e(int i, Class<?> cls) {
            a aVarB = b();
            aVarB.b(i, cls);
            return aVarB;
        }
    }

    @Override // n1.b
    public synchronized void a(int i) {
        try {
            if (i >= 40) {
                b();
            } else if (i >= 20 || i == 15) {
                h(this.e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // n1.b
    public synchronized void b() {
        h(0);
    }

    @Override // n1.b
    public synchronized <T> T c(int i, Class<T> cls) {
        return (T) l(this.b.e(i, cls), cls);
    }

    @Override // n1.b
    public synchronized <T> void d(T t) {
        Class<?> cls = t.getClass();
        n1.a<T> aVarJ = j(cls);
        int iC = aVarJ.c(t);
        int iA = aVarJ.a() * iC;
        if (o(iA)) {
            a aVarE = this.b.e(iC, cls);
            this.a.d(aVarE, t);
            NavigableMap<Integer, Integer> navigableMapM = m(cls);
            Integer num = navigableMapM.get(Integer.valueOf(aVarE.b));
            Integer numValueOf = Integer.valueOf(aVarE.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM.put(numValueOf, Integer.valueOf(iIntValue));
            this.f += iA;
            g();
        }
    }

    @Override // n1.b
    public synchronized <T> T e(int i, Class<T> cls) {
        Integer numCeilingKey;
        numCeilingKey = m(cls).ceilingKey(Integer.valueOf(i));
        return (T) l(p(i, numCeilingKey) ? this.b.e(numCeilingKey.intValue(), cls) : this.b.e(i, cls), cls);
    }

    private void g() {
        h(this.e);
    }

    private void h(int i) {
        while (this.f > i) {
            Object objF = this.a.f();
            f2.k.d(objF);
            n1.a aVarI = i(objF);
            this.f -= aVarI.c(objF) * aVarI.a();
            f(aVarI.c(objF), objF.getClass());
            if (Log.isLoggable(aVarI.b(), 2)) {
                Log.v(aVarI.b(), "evicted: " + aVarI.c(objF));
            }
        }
    }

    private <T> n1.a<T> j(Class<T> cls) {
        n1.a<T> fVar = (n1.a) this.d.get(cls);
        if (fVar == null) {
            if (cls.equals(int[].class)) {
                fVar = new h();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                fVar = new f();
            }
            this.d.put(cls, fVar);
        }
        return fVar;
    }

    private <T> T k(a aVar) {
        return (T) this.a.a(aVar);
    }

    private NavigableMap<Integer, Integer> m(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }

    private boolean n() {
        int i = this.f;
        return i == 0 || this.e / i >= 2;
    }

    private boolean o(int i) {
        return i <= this.e / 2;
    }

    private boolean p(int i, Integer num) {
        return num != null && (n() || num.intValue() <= i * 8);
    }

    public i(int i) {
        this.e = i;
    }

    private void f(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM = m(cls);
        Integer num = navigableMapM.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapM.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    private <T> n1.a<T> i(T t) {
        return j(t.getClass());
    }

    private <T> T l(a aVar, Class<T> cls) {
        n1.a<T> aVarJ = j(cls);
        T t = (T) k(aVar);
        if (t != null) {
            this.f -= aVarJ.c(t) * aVarJ.a();
            f(aVarJ.c(t), cls);
        }
        if (t == null) {
            if (Log.isLoggable(aVarJ.b(), 2)) {
                Log.v(aVarJ.b(), "Allocated " + aVar.b + " bytes");
            }
            return aVarJ.newArray(aVar.b);
        }
        return t;
    }
}
