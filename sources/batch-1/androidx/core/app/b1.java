package androidx.core.app;

import android.app.Notification;
import android.os.Bundle;
import android.util.SparseArray;
import androidx.core.graphics.drawable.IconCompat;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f1153a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f1154b = new Object();

    private static Bundle[] d(k1[] k1VarArr) {
        if (k1VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[k1VarArr.length];
        for (int i = 0; i < k1VarArr.length; i++) {
            k1 k1Var = k1VarArr[i];
            bundleArr[i] = c(null);
        }
        return bundleArr;
    }

    static Bundle b(m.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatE = aVar.e();
        bundle.putInt("icon", iconCompatE != null ? iconCompatE.e() : 0);
        bundle.putCharSequence("title", aVar.i());
        bundle.putParcelable("actionIntent", aVar.a());
        Bundle bundle2 = aVar.d() != null ? new Bundle(aVar.d()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", d(aVar.f()));
        bundle.putBoolean("showsUserInterface", aVar.h());
        bundle.putInt("semanticAction", aVar.g());
        return bundle;
    }

    private static Bundle c(k1 k1Var) {
        new Bundle();
        throw null;
    }

    public static SparseArray<Bundle> a(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i = 0; i < size; i++) {
            Bundle bundle = list.get(i);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i, bundle);
            }
        }
        return sparseArray;
    }

    public static Bundle e(Notification.Builder builder, m.a aVar) {
        int iE;
        IconCompat iconCompatE = aVar.e();
        if (iconCompatE != null) {
            iE = iconCompatE.e();
        } else {
            iE = 0;
        }
        builder.addAction(iE, aVar.i(), aVar.a());
        Bundle bundle = new Bundle(aVar.d());
        if (aVar.f() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", d(aVar.f()));
        }
        if (aVar.c() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", d(aVar.c()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        return bundle;
    }
}
