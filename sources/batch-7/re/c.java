package re;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static volatile c f3s;
    private static final d t = new d();
    private static final Map<Class<?>, List<Class<?>>> u = new HashMap();
    private final Map<Class<?>, CopyOnWriteArrayList<q>> a;
    private final Map<Object, List<Class<?>>> b;
    private final Map<Class<?>, Object> c;
    private final ThreadLocal<C0007c> d;
    private final h e;
    private final l f;
    private final re.b g;
    private final re.a h;
    private final p i;
    private final ExecutorService j;
    private final boolean k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f4q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final g f5r;

    class a extends ThreadLocal<C0007c> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public C0007c initialValue() {
            return new C0007c();
        }
    }

    public c() {
        this(t);
    }

    static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    private boolean o(Object obj, C0007c c0007c, Class<?> cls) {
        CopyOnWriteArrayList<q> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (q qVar : copyOnWriteArrayList) {
            c0007c.e = obj;
            c0007c.d = qVar;
            try {
                q(qVar, obj, c0007c.c);
                boolean z = c0007c.f;
                c0007c.e = null;
                c0007c.d = null;
                c0007c.f = false;
                if (z) {
                    return true;
                }
            } catch (Throwable th) {
                c0007c.e = null;
                c0007c.d = null;
                c0007c.f = false;
                throw th;
            }
        }
        return true;
    }

    public synchronized boolean k(Object obj) {
        return this.b.containsKey(obj);
    }

    public synchronized void v(Object obj) {
        List<Class<?>> list = this.b.get(obj);
        if (list != null) {
            Iterator<Class<?>> it = list.iterator();
            while (it.hasNext()) {
                w(obj, it.next());
            }
            this.b.remove(obj);
        } else {
            this.f5r.a(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: re.c$c, reason: collision with other inner class name */
    static final class C0007c {
        final List<Object> a = new ArrayList();
        boolean b;
        boolean c;
        q d;
        Object e;
        boolean f;

        C0007c() {
        }
    }

    c(d dVar) {
        this.d = new a();
        this.f5r = dVar.d();
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new ConcurrentHashMap();
        h hVarE = dVar.e();
        this.e = hVarE;
        this.f = hVarE != null ? hVarE.a(this) : null;
        this.g = new re.b(this);
        this.h = new re.a(this);
        List<te.d> list = dVar.j;
        this.f4q = list != null ? list.size() : 0;
        this.i = new p(dVar.j, dVar.h, dVar.g);
        this.l = dVar.a;
        this.m = dVar.b;
        this.n = dVar.c;
        this.o = dVar.d;
        this.k = dVar.e;
        this.p = dVar.f;
        this.j = dVar.i;
    }

    public static d b() {
        return new d();
    }

    private void c(q qVar, Object obj) {
        if (obj != null) {
            q(qVar, obj, j());
        }
    }

    public static c d() {
        c cVar = f3s;
        if (cVar == null) {
            synchronized (c.class) {
                cVar = f3s;
                if (cVar == null) {
                    cVar = new c();
                    f3s = cVar;
                }
            }
        }
        return cVar;
    }

    private void g(q qVar, Object obj, Throwable th) {
        if (!(obj instanceof n)) {
            if (this.k) {
                throw new e("Invoking subscriber failed", th);
            }
            if (this.l) {
                this.f5r.b(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + qVar.a.getClass(), th);
            }
            if (this.n) {
                m(new n(this, th, obj, qVar.a));
                return;
            }
            return;
        }
        if (this.l) {
            g gVar = this.f5r;
            Level level = Level.SEVERE;
            gVar.b(level, "SubscriberExceptionEvent subscriber " + qVar.a.getClass() + " threw an exception", th);
            n nVar = (n) obj;
            this.f5r.b(level, "Initial event " + nVar.c + " caused exception in " + nVar.d, nVar.b);
        }
    }

    private boolean j() {
        h hVar = this.e;
        return hVar == null || hVar.b();
    }

    private static List<Class<?>> l(Class<?> cls) {
        List<Class<?>> arrayList;
        Map<Class<?>, List<Class<?>>> map = u;
        synchronized (map) {
            arrayList = map.get(cls);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                    arrayList.add(superclass);
                    a(arrayList, superclass.getInterfaces());
                }
                u.put(cls, arrayList);
            }
        }
        return arrayList;
    }

    private void q(q qVar, Object obj, boolean z) {
        int i = b.a[qVar.b.b.ordinal()];
        if (i == 1) {
            i(qVar, obj);
            return;
        }
        if (i == 2) {
            if (z) {
                i(qVar, obj);
                return;
            } else {
                this.f.a(qVar, obj);
                return;
            }
        }
        if (i == 3) {
            l lVar = this.f;
            if (lVar != null) {
                lVar.a(qVar, obj);
                return;
            } else {
                i(qVar, obj);
                return;
            }
        }
        if (i == 4) {
            if (z) {
                this.g.a(qVar, obj);
                return;
            } else {
                i(qVar, obj);
                return;
            }
        }
        if (i == 5) {
            this.h.a(qVar, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + qVar.b.b);
    }

    private void u(Object obj, o oVar) {
        Class<?> cls = oVar.c;
        q qVar = new q(obj, oVar);
        CopyOnWriteArrayList<q> copyOnWriteArrayList = this.a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(qVar)) {
            throw new e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i == size || oVar.d > copyOnWriteArrayList.get(i).b.d) {
                copyOnWriteArrayList.add(i, qVar);
                break;
            }
        }
        List<Class<?>> arrayList = this.b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (oVar.e) {
            if (!this.p) {
                c(qVar, this.c.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    c(qVar, entry.getValue());
                }
            }
        }
    }

    private void w(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<q> copyOnWriteArrayList = this.a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i = 0;
            while (i < size) {
                q qVar = copyOnWriteArrayList.get(i);
                if (qVar.a == obj) {
                    qVar.c = false;
                    copyOnWriteArrayList.remove(i);
                    i--;
                    size--;
                }
                i++;
            }
        }
    }

    ExecutorService e() {
        return this.j;
    }

    public g f() {
        return this.f5r;
    }

    void h(j jVar) {
        Object obj = jVar.a;
        q qVar = jVar.b;
        j.b(jVar);
        if (qVar.c) {
            i(qVar, obj);
        }
    }

    void i(q qVar, Object obj) {
        try {
            qVar.b.a.invoke(qVar.a, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            g(qVar, obj, e2.getCause());
        }
    }

    public void m(Object obj) {
        C0007c c0007c = this.d.get();
        List<Object> list = c0007c.a;
        list.add(obj);
        if (c0007c.b) {
            return;
        }
        c0007c.c = j();
        c0007c.b = true;
        if (c0007c.f) {
            throw new e("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                n(list.remove(0), c0007c);
            } catch (Throwable th) {
                c0007c.b = false;
                c0007c.c = false;
                throw th;
            }
        }
        c0007c.b = false;
        c0007c.c = false;
    }

    public void p(Object obj) {
        synchronized (this.c) {
            this.c.put(obj.getClass(), obj);
        }
        m(obj);
    }

    public <T> T s(Class<T> cls) {
        T tCast;
        synchronized (this.c) {
            tCast = cls.cast(this.c.remove(cls));
        }
        return tCast;
    }

    public boolean t(Object obj) {
        synchronized (this.c) {
            Class<?> cls = obj.getClass();
            if (!obj.equals(this.c.get(cls))) {
                return false;
            }
            this.c.remove(cls);
            return true;
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f4q + ", eventInheritance=" + this.p + "]";
    }

    private void n(Object obj, C0007c c0007c) {
        boolean zO;
        Class<?> cls = obj.getClass();
        if (this.p) {
            List<Class<?>> listL = l(cls);
            int size = listL.size();
            zO = false;
            for (int i = 0; i < size; i++) {
                zO |= o(obj, c0007c, listL.get(i));
            }
        } else {
            zO = o(obj, c0007c, cls);
        }
        if (!zO) {
            if (this.m) {
                this.f5r.a(Level.FINE, "No subscribers registered for event " + cls);
            }
            if (this.o && cls != i.class && cls != n.class) {
                m(new i(this, obj));
            }
        }
    }

    public void r(Object obj) {
        List<o> listA = this.i.a(obj.getClass());
        synchronized (this) {
            Iterator<o> it = listA.iterator();
            while (it.hasNext()) {
                u(obj, it.next());
            }
        }
    }
}
