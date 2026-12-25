package u0;

import android.text.TextUtils;
import com.advertlib.bean.AdInfo;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    public static final String a(AdInfo adInfo) {
        k.f(adInfo, "<this>");
        return (TextUtils.equals(adInfo.getAction_type(), "1") || TextUtils.equals(adInfo.getAction_type(), "toPurchase")) ? adInfo.getAction() : "";
    }
}
