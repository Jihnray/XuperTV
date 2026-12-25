package e9;

import android.view.View;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class e extends b {
    private final BehaviorSubject<jc.b> D0;
    public Map<Integer, View> E0 = new LinkedHashMap();

    @Override // e9.b
    public void C9() {
        this.E0.clear();
    }

    public e() {
        BehaviorSubject<jc.b> behaviorSubjectCreate = BehaviorSubject.create();
        k.e(behaviorSubjectCreate, "create<FragmentEvent>()");
        this.D0 = behaviorSubjectCreate;
    }

    public final <T> ic.b<T> D9(jc.b bVar) {
        k.f(bVar, "event");
        ic.b<T> bVarC = ic.d.c(this.D0, bVar);
        k.e(bVarC, "bindUntilEvent(lifecycleSubject,event)");
        return bVarC;
    }

    public final <T> ic.b<T> N3() {
        return D9(jc.b.i);
    }

    public void O7() {
        super.O7();
        this.D0.onNext(jc.b.i);
    }

    @Override // e9.b
    public void Q7() {
        super.Q7();
        this.D0.onNext(jc.b.h);
        C9();
    }

    public void R7() {
        super.R7();
        this.D0.onNext(jc.b.j);
    }

    public void Z7() {
        super.Z7();
        this.D0.onNext(jc.b.f);
    }

    public void h8() {
        super.h8();
        this.D0.onNext(jc.b.g);
    }
}
