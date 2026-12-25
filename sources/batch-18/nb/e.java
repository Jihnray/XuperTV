package nb;

import android.annotation.TargetApi;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.Fragment;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class e extends Fragment {
    private Map<String, PublishSubject<a>> o0 = new HashMap();
    private boolean p0;

    void o9(String[] strArr, int[] iArr, boolean[] zArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            n9("onRequestPermissionsResult  " + strArr[i]);
            PublishSubject<a> publishSubject = this.o0.get(strArr[i]);
            if (publishSubject == null) {
                Log.e(b.b, "RxPermissions.onRequestPermissionsResult invoked but didn't find the corresponding permission request.");
                return;
            }
            this.o0.remove(strArr[i]);
            publishSubject.onNext(new a(strArr[i], iArr[i] == 0, zArr[i]));
            publishSubject.onComplete();
        }
    }

    public boolean j9(String str) {
        return this.o0.containsKey(str);
    }

    public PublishSubject<a> k9(String str) {
        return this.o0.get(str);
    }

    void n9(String str) {
        if (this.p0) {
            Log.d(b.b, str);
        }
    }

    @TargetApi(23)
    void p9(String[] strArr) {
        I8(strArr, 42);
    }

    public void q9(String str, PublishSubject<a> publishSubject) {
        this.o0.put(str, publishSubject);
    }

    public void J7(Bundle bundle) {
        super.J7(bundle);
        c9(true);
    }

    @TargetApi(23)
    public void d8(int i, String[] strArr, int[] iArr) {
        super.d8(i, strArr, iArr);
        if (i != 42) {
            return;
        }
        boolean[] zArr = new boolean[strArr.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            zArr[i2] = f9(strArr[i2]);
        }
        o9(strArr, iArr, zArr);
    }

    @TargetApi(23)
    boolean l9(String str) {
        androidx.fragment.app.e eVarZ6 = z6();
        if (eVarZ6 != null) {
            if (eVarZ6.checkSelfPermission(str) == 0) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException("This fragment must be attached to an activity.");
    }

    @TargetApi(23)
    boolean m9(String str) {
        androidx.fragment.app.e eVarZ6 = z6();
        if (eVarZ6 != null) {
            return eVarZ6.getPackageManager().isPermissionRevokedByPolicy(str, z6().getPackageName());
        }
        throw new IllegalStateException("This fragment must be attached to an activity.");
    }
}
