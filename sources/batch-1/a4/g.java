package a4;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class g<T extends IInterface> extends c<T> implements y3.a.f {
    private final d F;
    private final Set G;
    private final Account H;

    @Deprecated
    protected g(Context context, Looper looper, int i, d dVar, y3.f.a aVar, y3.f.b bVar) {
        this(context, looper, i, dVar, (z3.c) aVar, (z3.h) bVar);
    }

    @Override // a4.c
    protected final Set<Scope> C() {
        return this.G;
    }

    protected Set<Scope> j0(Set<Scope> set) {
        return set;
    }

    @Override // a4.c
    public final Account u() {
        return this.H;
    }

    @Override // a4.c
    protected final Executor w() {
        return null;
    }

    protected g(Context context, Looper looper, int i, d dVar, z3.c cVar, z3.h hVar) {
        this(context, looper, h.b(context), x3.i.m(), i, dVar, (z3.c) n.i(cVar), (z3.h) n.i(hVar));
    }

    private final Set k0(Set set) {
        Set<Scope> setJ0 = j0(set);
        Iterator<Scope> it = setJ0.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setJ0;
    }

    @Override // y3.a.f
    public Set<Scope> a() {
        if (n()) {
            return this.G;
        }
        return Collections.emptySet();
    }

    protected g(Context context, Looper looper, h hVar, x3.i iVar, int i, d dVar, z3.c cVar, z3.h hVar2) {
        super(context, looper, hVar, iVar, i, cVar == null ? null : new d0(cVar), hVar2 == null ? null : new e0(hVar2), dVar.h());
        this.F = dVar;
        this.H = dVar.a();
        this.G = k0(dVar.c());
    }
}
