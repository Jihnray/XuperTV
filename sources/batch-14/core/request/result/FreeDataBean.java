package core.request.result;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FreeDataBean {
    private Integer authDays;

    public static /* synthetic */ FreeDataBean copy$default(FreeDataBean freeDataBean, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = freeDataBean.authDays;
        }
        return freeDataBean.copy(num);
    }

    public final Integer component1() {
        return this.authDays;
    }

    public final FreeDataBean copy(Integer num) {
        return new FreeDataBean(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FreeDataBean) && k.a(this.authDays, ((FreeDataBean) obj).authDays);
    }

    public int hashCode() {
        Integer num = this.authDays;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        return "FreeDataBean(authDays=" + this.authDays + ')';
    }

    public final Integer getAuthDays() {
        return this.authDays;
    }

    public final void setAuthDays(Integer num) {
        this.authDays = num;
    }

    public FreeDataBean(Integer num) {
        this.authDays = num;
    }
}
