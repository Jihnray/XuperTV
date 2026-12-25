package kc;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import ic.d;
import io.reactivex.subjects.BehaviorSubject;
import jc.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class b extends Fragment {
    private final BehaviorSubject<jc.b> o0 = BehaviorSubject.create();

    public final <T> ic.b<T> N3() {
        return c.b(this.o0);
    }

    public void O7() {
        this.o0.onNext(jc.b.i);
        super.O7();
    }

    public void Q7() {
        this.o0.onNext(jc.b.h);
        super.Q7();
    }

    public void R7() {
        this.o0.onNext(jc.b.j);
        super.R7();
    }

    public void Z7() {
        this.o0.onNext(jc.b.f);
        super.Z7();
    }

    public void h8() {
        this.o0.onNext(jc.b.g);
        super.h8();
    }

    public final <T> ic.b<T> j9(jc.b bVar) {
        return d.c(this.o0, bVar);
    }

    public void F7(Activity activity) {
        super.F7(activity);
        this.o0.onNext(jc.b.a);
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        this.o0.onNext(jc.b.b);
    }

    public void e8() {
        super.e8();
        this.o0.onNext(jc.b.e);
    }

    public void g8() {
        super.g8();
        this.o0.onNext(jc.b.d);
    }

    public void i8(View view, Bundle bundle) {
        super.i8(view, bundle);
        this.o0.onNext(jc.b.c);
    }
}
