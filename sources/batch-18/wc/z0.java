package wc;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class z0 implements ObservableOnSubscribe {
    public final /* synthetic */ n1 a;

    public /* synthetic */ z0(n1 n1Var) {
        this.a = n1Var;
    }

    public final void subscribe(ObservableEmitter observableEmitter) {
        n1.Z9(this.a, observableEmitter);
    }
}
