package kotlin.jvm.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i extends c implements h, ke.e {
    private final int arity;
    private final int flags;

    public i(int i8) {
        this(i8, c.NO_RECEIVER, null, null, null, 0);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            return getName().equals(iVar.getName()) && getSignature().equals(iVar.getSignature()) && this.flags == iVar.flags && this.arity == iVar.arity && k.a(getBoundReceiver(), iVar.getBoundReceiver()) && k.a(getOwner(), iVar.getOwner());
        }
        if (obj instanceof ke.e) {
            return obj.equals(compute());
        }
        return false;
    }

    public i(int i8, Object obj) {
        this(i8, obj, null, null, null, 0);
    }

    public int getArity() {
        return this.arity;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.c
    public ke.e getReflected() {
        return (ke.e) super.getReflected();
    }

    public i(int i8, Object obj, Class cls, String str, String str2, int i9) {
        super(obj, cls, str, str2, (i9 & 1) == 1);
        this.arity = i8;
        this.flags = i9 >> 1;
    }

    @Override // kotlin.jvm.internal.c
    protected ke.b computeReflected() {
        return x.a(this);
    }

    public int hashCode() {
        int iHashCode;
        if (getOwner() == null) {
            iHashCode = 0;
        } else {
            iHashCode = getOwner().hashCode() * 31;
        }
        return ((iHashCode + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // ke.e
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // ke.e
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // ke.e
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // ke.e
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.c, ke.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        ke.b bVarCompute = compute();
        if (bVarCompute != this) {
            return bVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
