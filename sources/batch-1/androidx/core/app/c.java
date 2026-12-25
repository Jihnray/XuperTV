package androidx.core.app;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c extends androidx.core.content.a {

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f1155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f1156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f1157c;

        a(String[] strArr, Activity activity, int i) {
            this.f1155a = strArr;
            this.f1156b = activity;
            this.f1157c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f1155a.length];
            PackageManager packageManager = this.f1156b.getPackageManager();
            String packageName = this.f1156b.getPackageName();
            int length = this.f1155a.length;
            for (int i = 0; i < length; i++) {
                iArr[i] = packageManager.checkPermission(this.f1155a[i], packageName);
            }
            ((InterfaceC0016c) this.f1156b).onRequestPermissionsResult(this.f1157c, this.f1155a, iArr);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f1158a;

        b(Activity activity) {
            this.f1158a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1158a.isFinishing() || e.i(this.f1158a)) {
                return;
            }
            this.f1158a.recreate();
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.c$c, reason: collision with other inner class name */
    public interface InterfaceC0016c {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    public interface d {
        void i0(int i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void n(Activity activity, String[] strArr, int i) {
        for (String str : strArr) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof d) {
                ((d) activity).i0(i);
            }
            activity.requestPermissions(strArr, i);
        } else if (activity instanceof InterfaceC0016c) {
            new Handler(Looper.getMainLooper()).post(new a(strArr, activity, i));
        }
    }

    public static void m(Activity activity) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            activity.recreate();
        } else if (i <= 23) {
            new Handler(activity.getMainLooper()).post(new b(activity));
        } else {
            if (e.i(activity)) {
                return;
            }
            activity.recreate();
        }
    }

    public static boolean o(Activity activity, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    public static void l(Activity activity) {
        activity.finishAffinity();
    }

    public static void p(Activity activity, Intent intent, int i, Bundle bundle) {
        activity.startActivityForResult(intent, i, bundle);
    }

    public static void q(Activity activity, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }
}
