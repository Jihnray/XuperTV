package wc;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class t0 implements ObservableOnSubscribe {
    public final /* synthetic */ n1 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ List c;

    public /* synthetic */ t0(n1 n1Var, String str, List list) {
        this.a = n1Var;
        this.b = str;
        this.c = list;
    }

    public final void subscribe(ObservableEmitter observableEmitter) {
        n1.ea(this.a, this.b, this.c, observableEmitter);
    }
}
