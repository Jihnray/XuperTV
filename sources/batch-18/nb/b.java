package nb;

import android.annotation.TargetApi;
import android.os.Build;
import android.text.TextUtils;
import androidx.fragment.app.o;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Function;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b {
    static final String b = "b";
    static final Object c = new Object();
    d<e> a;

    class a implements d<e> {
        private e a;
        final /* synthetic */ o b;

        @Override // nb.b.d
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public synchronized e get() {
            if (this.a == null) {
                this.a = b.this.g(this.b);
            }
            return this.a;
        }

        a(o oVar) {
            this.b = oVar;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: nb.b$b, reason: collision with other inner class name */
    class C0011b<T> implements ObservableTransformer<T, Boolean> {
        final /* synthetic */ String[] a;

        /* JADX INFO: renamed from: nb.b$b$a */
        class a implements Function<List<nb.a>, ObservableSource<Boolean>> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public ObservableSource<Boolean> apply(List<nb.a> list) {
                if (list.isEmpty()) {
                    return Observable.empty();
                }
                Iterator<nb.a> it = list.iterator();
                while (it.hasNext()) {
                    if (!it.next().b) {
                        return Observable.just(Boolean.FALSE);
                    }
                }
                return Observable.just(Boolean.TRUE);
            }
        }

        C0011b(String[] strArr) {
            this.a = strArr;
        }

        public ObservableSource<Boolean> apply(Observable<T> observable) {
            return b.this.m(observable, this.a).buffer(this.a.length).flatMap(new a());
        }
    }

    class c implements Function<Object, Observable<nb.a>> {
        final /* synthetic */ String[] a;

        c(String[] strArr) {
            this.a = strArr;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Observable<nb.a> apply(Object obj) {
            return b.this.o(this.a);
        }
    }

    @FunctionalInterface
    public interface d<V> {
        V get();
    }

    private Observable<?> l(String... strArr) {
        for (String str : strArr) {
            if (!this.a.get().j9(str)) {
                return Observable.empty();
            }
        }
        return Observable.just(c);
    }

    private e e(o oVar) {
        return (e) oVar.h0(b);
    }

    private d<e> f(o oVar) {
        return new a(oVar);
    }

    private Observable<?> k(Observable<?> observable, Observable<?> observable2) {
        return observable == null ? Observable.just(c) : Observable.merge(observable, observable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Observable<nb.a> m(Observable<?> observable, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("RxPermissions.request/requestEach requires at least one input permission");
        }
        return k(observable, l(strArr)).flatMap(new c(strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    public Observable<nb.a> o(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        ArrayList arrayList2 = new ArrayList();
        for (String str : strArr) {
            this.a.get().n9("Requesting permission " + str);
            if (h(str)) {
                arrayList.add(Observable.just(new nb.a(str, true, false)));
            } else if (j(str)) {
                arrayList.add(Observable.just(new nb.a(str, false, false)));
            } else {
                PublishSubject<nb.a> publishSubjectK9 = this.a.get().k9(str);
                if (publishSubjectK9 == null) {
                    arrayList2.add(str);
                    publishSubjectK9 = PublishSubject.create();
                    this.a.get().q9(str, publishSubjectK9);
                }
                arrayList.add(publishSubjectK9);
            }
        }
        if (!arrayList2.isEmpty()) {
            p((String[]) arrayList2.toArray(new String[arrayList2.size()]));
        }
        return Observable.concat(Observable.fromIterable(arrayList));
    }

    public <T> ObservableTransformer<T, Boolean> d(String... strArr) {
        return new C0011b(strArr);
    }

    boolean i() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public Observable<Boolean> n(String... strArr) {
        return Observable.just(c).compose(d(strArr));
    }

    @TargetApi(23)
    void p(String[] strArr) {
        this.a.get().n9("requestPermissionsFromFragment " + TextUtils.join(", ", strArr));
        this.a.get().p9(strArr);
    }

    public b(androidx.fragment.app.e eVar) {
        this.a = f(eVar.a4());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e g(o oVar) {
        boolean z;
        e eVarE = e(oVar);
        if (eVarE == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            e eVar = new e();
            oVar.m().d(eVar, b).j();
            return eVar;
        }
        return eVarE;
    }

    public boolean h(String str) {
        if (i() && !this.a.get().l9(str)) {
            return false;
        }
        return true;
    }

    public boolean j(String str) {
        if (i() && this.a.get().m9(str)) {
            return true;
        }
        return false;
    }
}
