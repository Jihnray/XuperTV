package x3;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.errorprone.annotations.RestrictedInheritance;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms.*", allowlistAnnotations = {l4.d.class, l4.e.class}, explanation = "Sub classing of GMS Core's APIs are restricted to GMS Core client libs and testing fakes.", link = "go/gmscore-restrictedinheritance")
public class i extends j {
    private String c;
    private static final Object e = new Object();
    private static final i f = new i();
    public static final int d = j.a;

    public static i m() {
        return f;
    }

    public void o(Context context, int i) {
        t(context, i, null, d(context, i, 0, "n"));
    }

    final Dialog p(Context context, int i, a4.c0 c0Var, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(a4.z.d(context, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strC = a4.z.c(context, i);
        if (strC != null) {
            builder.setPositiveButton(strC, c0Var);
        }
        String strG = a4.z.g(context, i);
        if (strG != null) {
            builder.setTitle(strG);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i)), new IllegalArgumentException());
        return builder.create();
    }

    @TargetApi(20)
    final void t(Context context, int i, String str, PendingIntent pendingIntent) {
        int i2;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i), null), new IllegalArgumentException());
        if (i == 18) {
            u(context);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strF = a4.z.f(context, i);
        String strE = a4.z.e(context, i);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) a4.n.i(context.getSystemService("notification"));
        androidx.core.app.m.e eVarW = new androidx.core.app.m.e(context).q(true).f(true).k(strF).w(new androidx.core.app.m.c().h(strE));
        if (e4.h.c(context)) {
            a4.n.l(e4.k.e());
            eVarW.u(context.getApplicationInfo().icon).s(2);
            if (e4.h.d(context)) {
                eVarW.a(com.google.android.gms.base.R.drawable.common_full_open_on_phone, resources.getString(com.google.android.gms.base.R.string.common_open_on_phone), pendingIntent);
            } else {
                eVarW.i(pendingIntent);
            }
        } else {
            eVarW.u(R.drawable.stat_sys_warning).x(resources.getString(com.google.android.gms.base.R.string.common_google_play_services_notification_ticker)).A(System.currentTimeMillis()).i(pendingIntent).j(strE);
        }
        if (e4.k.h()) {
            a4.n.l(e4.k.h());
            synchronized (e) {
                str2 = this.c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String strB = a4.z.b(context);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", strB, 4));
                } else if (!strB.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(strB);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            eVarW.g(str2);
        }
        Notification notificationB = eVarW.b();
        if (i == 1 || i == 2 || i == 3) {
            q.b.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationB);
    }

    public Dialog k(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return p(activity, i, a4.c0.b(activity, b(activity, i, "d"), i2), onCancelListener);
    }

    public final Dialog q(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(a4.z.d(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        s(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final z3.q r(Context context, z3.p pVar) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        z3.q qVar = new z3.q(pVar);
        l4.i.l(context, qVar, intentFilter);
        qVar.a(context);
        if (i(context, "com.google.android.gms")) {
            return qVar;
        }
        pVar.a();
        qVar.b();
        return null;
    }

    final void s(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof androidx.fragment.app.e) {
                s.C9(dialog, onCancelListener).B9(((androidx.fragment.app.e) activity).a4(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        c.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    final void u(Context context) {
        new t(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean v(Activity activity, z3.e eVar, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogP = p(activity, i, a4.c0.c(eVar, b(activity, i, "d"), 2), onCancelListener);
        if (dialogP == null) {
            return false;
        }
        s(activity, dialogP, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    @Override // x3.j
    public Intent b(Context context, int i, String str) {
        return super.b(context, i, str);
    }

    @Override // x3.j
    public PendingIntent c(Context context, int i, int i2) {
        return super.c(context, i, i2);
    }

    @Override // x3.j
    public final String e(int i) {
        return super.e(i);
    }

    @Override // x3.j
    public int g(Context context) {
        return super.g(context);
    }

    @Override // x3.j
    public int h(Context context, int i) {
        return super.h(context, i);
    }

    @Override // x3.j
    public final boolean j(int i) {
        return super.j(i);
    }

    public PendingIntent l(Context context, b bVar) {
        if (bVar.k()) {
            return bVar.i();
        }
        return c(context, bVar.f(), 0);
    }

    public boolean n(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogK = k(activity, i, i2, onCancelListener);
        if (dialogK == null) {
            return false;
        }
        s(activity, dialogK, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public final boolean w(Context context, b bVar, int i) {
        PendingIntent pendingIntentL;
        if (g4.b.a(context) || (pendingIntentL = l(context, bVar)) == null) {
            return false;
        }
        t(context, bVar.f(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.a(context, pendingIntentL, i, true), l4.j.a | 134217728));
        return true;
    }
}
