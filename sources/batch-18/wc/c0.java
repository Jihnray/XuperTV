package wc;

import core.request.result.StartPlayVODResultData;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c0 implements Callable {
    public final /* synthetic */ n1 a;
    public final /* synthetic */ StartPlayVODResultData b;
    public final /* synthetic */ kotlin.jvm.internal.w c;
    public final /* synthetic */ kotlin.jvm.internal.w d;

    public /* synthetic */ c0(n1 n1Var, StartPlayVODResultData startPlayVODResultData, kotlin.jvm.internal.w wVar, kotlin.jvm.internal.w wVar2) {
        this.a = n1Var;
        this.b = startPlayVODResultData;
        this.c = wVar;
        this.d = wVar2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return n1.F9(this.a, this.b, this.c, this.d);
    }
}
