package kc;

import android.os.Bundle;
import androidx.appcompat.app.c;
import ic.d;
import io.reactivex.subjects.BehaviorSubject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a extends c {
    private final BehaviorSubject<jc.a> s = BehaviorSubject.create();

    public final <T> ic.b<T> G4(jc.a aVar) {
        return d.c(this.s, aVar);
    }

    public final <T> ic.b<T> N3() {
        return jc.c.a(this.s);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.s.onNext(jc.a.f);
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.s.onNext(jc.a.d);
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onStop() {
        this.s.onNext(jc.a.e);
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.s.onNext(jc.a.a);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.s.onNext(jc.a.c);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.s.onNext(jc.a.b);
    }
}
