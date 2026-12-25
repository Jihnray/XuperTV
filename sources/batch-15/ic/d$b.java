package ic;

import io.reactivex.functions.BiFunction;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class d$b<R> implements BiFunction<R, R, Boolean> {
    d$b() {
    }

    @Override // io.reactivex.functions.BiFunction
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public Boolean apply(R r, R r2) {
        return Boolean.valueOf(r2.equals(r));
    }
}
