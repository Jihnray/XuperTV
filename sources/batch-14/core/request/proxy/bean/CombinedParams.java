package core.request.proxy.bean;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CombinedParams<T> {
    private final CommonParams commonParams;
    private final T specificParams;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CombinedParams copy$default(CombinedParams combinedParams, CommonParams commonParams, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            commonParams = combinedParams.commonParams;
        }
        if ((i & 2) != 0) {
            obj = combinedParams.specificParams;
        }
        return combinedParams.copy(commonParams, obj);
    }

    public final CommonParams component1() {
        return this.commonParams;
    }

    public final T component2() {
        return this.specificParams;
    }

    public final CombinedParams<T> copy(CommonParams commonParams, T t) {
        k.f(commonParams, "commonParams");
        return new CombinedParams<>(commonParams, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombinedParams)) {
            return false;
        }
        CombinedParams combinedParams = (CombinedParams) obj;
        return k.a(this.commonParams, combinedParams.commonParams) && k.a(this.specificParams, combinedParams.specificParams);
    }

    public int hashCode() {
        int iHashCode = this.commonParams.hashCode() * 31;
        T t = this.specificParams;
        return iHashCode + (t == null ? 0 : t.hashCode());
    }

    public String toString() {
        return "CombinedParams(commonParams=" + this.commonParams + ", specificParams=" + this.specificParams + ')';
    }

    public CombinedParams(CommonParams commonParams, T t) {
        k.f(commonParams, "commonParams");
        this.commonParams = commonParams;
        this.specificParams = t;
    }

    public final CommonParams getCommonParams() {
        return this.commonParams;
    }

    public final T getSpecificParams() {
        return this.specificParams;
    }
}
