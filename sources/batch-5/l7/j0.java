package l7;

import com.live.bean.EpgDate;
import core.request.result.EpgProgram;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class j0 implements ObservableOnSubscribe {
    public final /* synthetic */ EpgDate a;
    public final /* synthetic */ EpgProgram b;

    public /* synthetic */ j0(EpgDate epgDate, EpgProgram epgProgram) {
        this.a = epgDate;
        this.b = epgProgram;
    }

    public final void subscribe(ObservableEmitter observableEmitter) {
        y0.H3(this.a, this.b, observableEmitter);
    }
}
