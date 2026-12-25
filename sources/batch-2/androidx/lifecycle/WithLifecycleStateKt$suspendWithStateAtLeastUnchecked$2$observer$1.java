package androidx.lifecycle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements g {
    final /* synthetic */ d.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f16b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ne.j<Object> f17c;
    final /* synthetic */ ee.a<Object> d;

    public void onStateChanged(i iVar, d.a aVar) {
        Object objA;
        kotlin.jvm.internal.k.f(iVar, "source");
        kotlin.jvm.internal.k.f(aVar, "event");
        if (aVar != d.a.Companion.c(this.a)) {
            if (aVar == d.a.ON_DESTROY) {
                this.f16b.c(this);
                ne.j<Object> jVar = this.f17c;
                td.m.a aVar2 = td.m.a;
                jVar.f(td.m.a(td.n.a(new f())));
                return;
            }
            return;
        }
        this.f16b.c(this);
        ne.j<Object> jVar2 = this.f17c;
        ee.a<Object> aVar3 = this.d;
        try {
            td.m.a aVar4 = td.m.a;
            objA = td.m.a(aVar3.invoke());
        } catch (Throwable th) {
            td.m.a aVar5 = td.m.a;
            objA = td.m.a(td.n.a(th));
        }
        jVar2.f(objA);
    }
}
