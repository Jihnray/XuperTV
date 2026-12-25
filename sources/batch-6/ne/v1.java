package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v1<T> extends kotlinx.coroutines.internal.v<T> {
    private ThreadLocal<td.l<wd.g, Object>> d;

    public final boolean A0() {
        if (this.d.get() == null) {
            return false;
        }
        this.d.set(null);
        return true;
    }

    public final void B0(wd.g gVar, Object obj) {
        this.d.set(td.q.a(gVar, obj));
    }

    protected void w0(Object obj) {
        td.l<wd.g, Object> lVar = this.d.get();
        if (lVar != null) {
            kotlinx.coroutines.internal.a0.a((wd.g) lVar.a(), lVar.b());
            this.d.set(null);
        }
        Object objA = v.a(obj, ((kotlinx.coroutines.internal.v) this).c);
        wd.d dVar = ((kotlinx.coroutines.internal.v) this).c;
        wd.g context = dVar.getContext();
        Object objC = kotlinx.coroutines.internal.a0.c(context, null);
        v1<?> v1VarF = objC != kotlinx.coroutines.internal.a0.a ? x.f(dVar, context, objC) : null;
        try {
            ((kotlinx.coroutines.internal.v) this).c.f(objA);
            td.t tVar = td.t.a;
        } finally {
            if (v1VarF == null || v1VarF.A0()) {
                kotlinx.coroutines.internal.a0.a(context, objC);
            }
        }
    }
}
