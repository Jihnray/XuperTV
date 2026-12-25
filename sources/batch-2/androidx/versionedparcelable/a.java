package androidx.versionedparcelable;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a {
    protected final l.a<String, Method> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final l.a<String, Method> f190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final l.a<String, Class> f191c;

    protected abstract void A(byte[] bArr);

    protected abstract void C(CharSequence charSequence);

    protected abstract void E(int i);

    protected abstract void G(Parcelable parcelable);

    protected abstract void I(String str);

    protected abstract void a();

    protected abstract a b();

    public boolean f() {
        return false;
    }

    protected abstract boolean g();

    protected abstract byte[] i();

    protected abstract CharSequence k();

    protected abstract boolean m(int i);

    protected abstract int o();

    protected abstract <T extends Parcelable> T q();

    protected abstract String s();

    protected abstract void w(int i);

    public void x(boolean z, boolean z2) {
    }

    protected abstract void y(boolean z);

    private Class c(Class<? extends l0.b> cls) throws ClassNotFoundException {
        Class cls2 = (Class) this.f191c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f191c.put(cls.getName(), cls3);
        return cls3;
    }

    private Method d(String str) throws NoSuchMethodException {
        Method method = (Method) this.a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, a.class.getClassLoader()).getDeclaredMethod("read", a.class);
        this.a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Method e(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        Method method = (Method) this.f190b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsC = c(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsC.getDeclaredMethod("write", cls, a.class);
        this.f190b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    protected void L(l0.b bVar) {
        if (bVar == null) {
            I(null);
            return;
        }
        N(bVar);
        a aVarB = b();
        K(bVar, aVarB);
        aVarB.a();
    }

    public a(l.a<String, Method> aVar, l.a<String, Method> aVar2, l.a<String, Class> aVar3) {
        this.a = aVar;
        this.f190b = aVar2;
        this.f191c = aVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void N(l0.b bVar) {
        try {
            I(c(bVar.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(bVar.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    public void B(byte[] bArr, int i) {
        w(i);
        A(bArr);
    }

    public void D(CharSequence charSequence, int i) {
        w(i);
        C(charSequence);
    }

    public void F(int i, int i2) {
        w(i2);
        E(i);
    }

    public void H(Parcelable parcelable, int i) {
        w(i);
        G(parcelable);
    }

    public void J(String str, int i) {
        w(i);
        I(str);
    }

    protected <T extends l0.b> void K(T t, a aVar) {
        try {
            e(t.getClass()).invoke(null, t, aVar);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public void M(l0.b bVar, int i) {
        w(i);
        L(bVar);
    }

    public boolean h(boolean z, int i) {
        if (!m(i)) {
            return z;
        }
        return g();
    }

    public byte[] j(byte[] bArr, int i) {
        if (!m(i)) {
            return bArr;
        }
        return i();
    }

    public CharSequence l(CharSequence charSequence, int i) {
        if (!m(i)) {
            return charSequence;
        }
        return k();
    }

    protected <T extends l0.b> T n(String str, a aVar) {
        try {
            return (T) d(str).invoke(null, aVar);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public int p(int i, int i2) {
        if (!m(i2)) {
            return i;
        }
        return o();
    }

    public <T extends Parcelable> T r(T t, int i) {
        if (!m(i)) {
            return t;
        }
        return (T) q();
    }

    public String t(String str, int i) {
        if (!m(i)) {
            return str;
        }
        return s();
    }

    protected <T extends l0.b> T u() {
        String strS = s();
        if (strS == null) {
            return null;
        }
        return (T) n(strS, b());
    }

    public <T extends l0.b> T v(T t, int i) {
        if (!m(i)) {
            return t;
        }
        return (T) u();
    }

    public void z(boolean z, int i) {
        w(i);
        y(z);
    }
}
