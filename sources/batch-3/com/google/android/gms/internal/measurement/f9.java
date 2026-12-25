package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.c9;
import com.google.android.gms.internal.measurement.f9;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class f9<MessageType extends f9<MessageType, BuilderType>, BuilderType extends c9<MessageType, BuilderType>> extends n7<MessageType, BuilderType> {
    private static final Map zza = new ConcurrentHashMap();
    protected pb zzc = pb.c();
    protected int zzd = -1;

    @Override // com.google.android.gms.internal.measurement.ma
    public final /* synthetic */ la b() {
        return (f9) w(6, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.la
    public final /* synthetic */ ka c() {
        return (c9) w(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.la
    public final /* synthetic */ ka d() {
        c9 c9Var = (c9) w(5, null, null);
        c9Var.l(this);
        return c9Var;
    }

    @Override // com.google.android.gms.internal.measurement.n7
    final int g() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.n7
    final void i(int i) {
        this.zzd = i;
    }

    protected final c9 t() {
        return (c9) w(5, null, null);
    }

    public final c9 u() {
        c9 c9Var = (c9) w(5, null, null);
        c9Var.l(this);
        return c9Var;
    }

    protected abstract Object w(int i, Object obj, Object obj2);

    protected static Object q(la laVar, String str, Object[] objArr) {
        return new va(laVar, str, objArr);
    }

    protected static void s(Class cls, f9 f9Var) {
        zza.put(cls, f9Var);
    }

    static f9 v(Class cls) {
        Map map = zza;
        f9 f9Var = (f9) map.get(cls);
        if (f9Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                f9Var = (f9) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (f9Var == null) {
            f9Var = (f9) ((f9) yb.j(cls)).w(6, null, null);
            if (f9Var == null) {
                throw new IllegalStateException();
            }
            map.put(cls, f9Var);
        }
        return f9Var;
    }

    @Override // com.google.android.gms.internal.measurement.la
    public final int e() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int iE = ta.a().b(getClass()).e(this);
        this.zzd = iE;
        return iE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return ta.a().b(getClass()).i(this, (f9) obj);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int iC = ta.a().b(getClass()).c(this);
        this.zzb = iC;
        return iC;
    }

    protected static j9 k() {
        return g9.h();
    }

    protected static k9 l() {
        return aa.f();
    }

    protected static k9 m(k9 k9Var) {
        int i;
        int size = k9Var.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size + size;
        }
        return k9Var.j(i);
    }

    protected static l9 n() {
        return ua.f();
    }

    protected static l9 o(l9 l9Var) {
        int i;
        int size = l9Var.size();
        if (size == 0) {
            i = 10;
        } else {
            i = size + size;
        }
        return l9Var.j(i);
    }

    static Object p(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    @Override // com.google.android.gms.internal.measurement.la
    public final void f(m8 m8Var) {
        ta.a().b(getClass()).d(this, n8.K(m8Var));
    }

    public final String toString() {
        return na.a(this, super.toString());
    }
}
