package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class c implements ke.b, Serializable {
    public static final Object NO_RECEIVER = a.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient ke.b reflected;
    private final String signature;

    private static class a implements Serializable {
        private static final a a = new a();

        private a() {
        }
    }

    public c() {
        this(NO_RECEIVER);
    }

    protected abstract ke.b computeReflected();

    protected c(Object obj) {
        this(obj, null, null, null, false);
    }

    public ke.b compute() {
        ke.b bVar = this.reflected;
        if (bVar != null) {
            return bVar;
        }
        ke.b bVarComputeReflected = computeReflected();
        this.reflected = bVarComputeReflected;
        return bVarComputeReflected;
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public ke.d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? x.c(cls) : x.b(cls);
    }

    public String getSignature() {
        return this.signature;
    }

    protected c(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // ke.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // ke.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    @Override // ke.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    @Override // ke.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    protected ke.b getReflected() {
        ke.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute;
        }
        throw new de.b();
    }

    @Override // ke.b
    public ke.i getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    @Override // ke.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // ke.b
    public ke.j getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // ke.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // ke.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // ke.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // ke.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
