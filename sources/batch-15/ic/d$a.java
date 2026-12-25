package ic;

import io.reactivex.functions.Predicate;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class d$a<R> implements Predicate<R> {
    final /* synthetic */ Object a;

    d$a(Object obj) {
        this.a = obj;
    }

    public boolean test(R r) {
        return r.equals(this.a);
    }
}
