package wc;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class h1 implements ObservableOnSubscribe {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ kotlin.jvm.internal.w b;
    public final /* synthetic */ kotlin.jvm.internal.w c;
    public final /* synthetic */ n1 d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ kotlin.jvm.internal.w f;
    public final /* synthetic */ kotlin.jvm.internal.w g;
    public final /* synthetic */ List h;

    public /* synthetic */ h1(HashMap map, kotlin.jvm.internal.w wVar, kotlin.jvm.internal.w wVar2, n1 n1Var, ArrayList arrayList, kotlin.jvm.internal.w wVar3, kotlin.jvm.internal.w wVar4, List list) {
        this.a = map;
        this.b = wVar;
        this.c = wVar2;
        this.d = n1Var;
        this.e = arrayList;
        this.f = wVar3;
        this.g = wVar4;
        this.h = list;
    }

    public final void subscribe(ObservableEmitter observableEmitter) {
        n1.K9(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, observableEmitter);
    }
}
