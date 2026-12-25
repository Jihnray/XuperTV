package c8;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.w;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class k implements ObservableOnSubscribe {
    public final /* synthetic */ w a;
    public final /* synthetic */ int b;
    public final /* synthetic */ r c;
    public final /* synthetic */ w d;

    public /* synthetic */ k(w wVar, int i, r rVar, w wVar2) {
        this.a = wVar;
        this.b = i;
        this.c = rVar;
        this.d = wVar2;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter) {
        r.F3(this.a, this.b, this.c, this.d, observableEmitter);
    }
}
