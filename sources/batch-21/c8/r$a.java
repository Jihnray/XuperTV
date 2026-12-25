package c8;

import com.module.event.AuthAndSlbRefreshSource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public /* synthetic */ class r$a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[AuthAndSlbRefreshSource.values().length];
        try {
            iArr[AuthAndSlbRefreshSource.ORDER_SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AuthAndSlbRefreshSource.MANUAL_REFRESH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AuthAndSlbRefreshSource.PURCHASE_RETURN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
