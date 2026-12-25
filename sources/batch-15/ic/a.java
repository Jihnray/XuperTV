package ic;

import io.reactivex.Completable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class a {
    static final Function<Throwable, Boolean> a = new C0012a();
    static final Predicate<Boolean> b = new b();
    static final Function<Object, Completable> c = new c();

    /* JADX INFO: renamed from: ic.a$a, reason: collision with other inner class name */
    static class C0012a implements Function<Throwable, Boolean> {
        C0012a() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Boolean apply(Throwable th) {
            if (th instanceof ic.c) {
                return Boolean.TRUE;
            }
            Exceptions.propagate(th);
            return Boolean.FALSE;
        }
    }

    static class c implements Function<Object, Completable> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Completable apply(Object obj) {
            return Completable.error(new CancellationException());
        }
    }

    static class b implements Predicate<Boolean> {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public boolean test(Boolean bool) {
            return bool.booleanValue();
        }
    }
}
