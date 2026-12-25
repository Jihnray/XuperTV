package com.google.firebase.messaging;

import android.R;
import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.f2;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    private static final AtomicInteger a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    public static class a {
        public final androidx.core.app.m.e a;
        public final String b;
        public final int c;

        a(androidx.core.app.m.e eVar, String str, int i) {
            this.a = eVar;
            this.b = str;
            this.c = i;
        }
    }

    public static a e(Context context, Context context2, f0 f0Var, String str, Bundle bundle, String str2, Resources resources, PackageManager packageManager) {
        androidx.core.app.m.e eVar = new androidx.core.app.m.e(context2, str);
        String strN = f0Var.n(resources, str2, "gcm.n.title");
        if (!TextUtils.isEmpty(strN)) {
            eVar.k(strN);
        }
        String strN2 = f0Var.n(resources, str2, "gcm.n.body");
        if (!TextUtils.isEmpty(strN2)) {
            eVar.j(strN2);
            eVar.w(new androidx.core.app.m.c().h(strN2));
        }
        eVar.u(n(packageManager, resources, str2, f0Var.p("gcm.n.icon"), bundle));
        Uri uriO = o(str2, f0Var, resources);
        if (uriO != null) {
            eVar.v(uriO);
        }
        eVar.i(a(context, f0Var, str2, packageManager));
        PendingIntent pendingIntentB = b(context, context2, f0Var);
        if (pendingIntentB != null) {
            eVar.m(pendingIntentB);
        }
        Integer numI = i(context2, f0Var.p("gcm.n.color"), bundle);
        if (numI != null) {
            eVar.h(numI.intValue());
        }
        eVar.f(!f0Var.a("gcm.n.sticky"));
        eVar.q(f0Var.a("gcm.n.local_only"));
        String strP = f0Var.p("gcm.n.ticker");
        if (strP != null) {
            eVar.x(strP);
        }
        Integer numM = f0Var.m();
        if (numM != null) {
            eVar.s(numM.intValue());
        }
        Integer numR = f0Var.r();
        if (numR != null) {
            eVar.z(numR.intValue());
        }
        Integer numL = f0Var.l();
        if (numL != null) {
            eVar.r(numL.intValue());
        }
        Long lJ = f0Var.j("gcm.n.event_time");
        if (lJ != null) {
            eVar.t(true);
            eVar.A(lJ.longValue());
        }
        long[] jArrQ = f0Var.q();
        if (jArrQ != null) {
            eVar.y(jArrQ);
        }
        int[] iArrE = f0Var.e();
        if (iArrE != null) {
            eVar.p(iArrE[0], iArrE[1], iArrE[2]);
        }
        eVar.l(j(f0Var));
        return new a(eVar, p(f0Var), 0);
    }

    private static Intent g(String str, f0 f0Var, PackageManager packageManager) {
        String strP = f0Var.p("gcm.n.click_action");
        if (!TextUtils.isEmpty(strP)) {
            Intent intent = new Intent(strP);
            intent.setPackage(str);
            intent.setFlags(268435456);
            return intent;
        }
        Uri uriF = f0Var.f();
        if (uriF != null) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setPackage(str);
            intent2.setData(uriF);
            return intent2;
        }
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            Log.w("FirebaseMessaging", "No activity found to launch app");
        }
        return launchIntentForPackage;
    }

    private static int h() {
        return a.incrementAndGet();
    }

    private static Integer i(Context context, String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT < 21) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.valueOf(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
                Log.w("FirebaseMessaging", "Color is invalid: " + str + ". Notification will use default color.");
            }
        }
        int i = bundle.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i != 0) {
            try {
                return Integer.valueOf(androidx.core.content.a.d(context, i));
            } catch (Resources.NotFoundException unused2) {
                Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    private static int j(f0 f0Var) {
        boolean zA = f0Var.a("gcm.n.default_sound");
        ?? r0 = zA;
        if (f0Var.a("gcm.n.default_vibrate_timings")) {
            r0 = (zA ? 1 : 0) | 2;
        }
        return f0Var.a("gcm.n.default_light_settings") ? r0 | 4 : r0;
    }

    private static Bundle k(PackageManager packageManager, String str) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                return bundle;
            }
        } catch (PackageManager.NameNotFoundException e8) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e8);
        }
        return Bundle.EMPTY;
    }

    @TargetApi(26)
    public static String l(Context context, String str, Bundle bundle) {
        String string;
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion < 26) {
                return null;
            }
            NotificationManager notificationManager = (NotificationManager) androidx.appcompat.widget.h0.a(context, NotificationManager.class);
            if (!TextUtils.isEmpty(str)) {
                if (x3.e.a(notificationManager, str) != null) {
                    return str;
                }
                Log.w("FirebaseMessaging", "Notification Channel requested (" + str + ") has not been created by the app. Manifest configuration, or default, value will be used.");
            }
            String string2 = bundle.getString("com.google.firebase.messaging.default_notification_channel_id");
            if (TextUtils.isEmpty(string2)) {
                Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
            } else {
                if (x3.e.a(notificationManager, string2) != null) {
                    return string2;
                }
                Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
            }
            if (x3.e.a(notificationManager, "fcm_fallback_notification_channel") == null) {
                int identifier = context.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", context.getPackageName());
                if (identifier == 0) {
                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                    string = "Misc";
                } else {
                    string = context.getString(identifier);
                }
                x3.f.a(notificationManager, new NotificationChannel("fcm_fallback_notification_channel", string, 3));
            }
            return "fcm_fallback_notification_channel";
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static int m(int i) {
        return Build.VERSION.SDK_INT >= 23 ? i | 67108864 : i;
    }

    private static String p(f0 f0Var) {
        String strP = f0Var.p("gcm.n.tag");
        if (!TextUtils.isEmpty(strP)) {
            return strP;
        }
        return "FCM-Notification:" + SystemClock.uptimeMillis();
    }

    @TargetApi(26)
    private static boolean q(Resources resources, int i) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!c.a(f2.a(resources, i, null))) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i + ", treating it as an invalid icon");
            return false;
        }
    }

    static boolean r(f0 f0Var) {
        return f0Var.a("google.c.a.e");
    }

    private static PendingIntent a(Context context, f0 f0Var, String str, PackageManager packageManager) {
        Intent intentG = g(str, f0Var, packageManager);
        if (intentG == null) {
            return null;
        }
        intentG.addFlags(67108864);
        intentG.putExtras(f0Var.y());
        if (r(f0Var)) {
            intentG.putExtra("gcm.n.analytics_data", f0Var.x());
        }
        return PendingIntent.getActivity(context, h(), intentG, m(1073741824));
    }

    private static PendingIntent b(Context context, Context context2, f0 f0Var) {
        if (!r(f0Var)) {
            return null;
        }
        return c(context, context2, new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(f0Var.x()));
    }

    private static PendingIntent c(Context context, Context context2, Intent intent) {
        return PendingIntent.getBroadcast(context, h(), new Intent("com.google.firebase.MESSAGING_EVENT").setComponent(new ComponentName(context2, "com.google.firebase.iid.FirebaseInstanceIdReceiver")).putExtra("wrapped_intent", intent), m(1073741824));
    }

    public static a d(Context context, Context context2, f0 f0Var, String str, Bundle bundle) {
        return e(context, context2, f0Var, str, bundle, context2.getPackageName(), context2.getResources(), context2.getPackageManager());
    }

    static a f(Context context, f0 f0Var) {
        Bundle bundleK = k(context.getPackageManager(), context.getPackageName());
        return d(context, context, f0Var, l(context, f0Var.k(), bundleK), bundleK);
    }

    private static int n(PackageManager packageManager, Resources resources, String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str2)) {
            int identifier = resources.getIdentifier(str2, "drawable", str);
            if (identifier != 0 && q(resources, identifier)) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str2, "mipmap", str);
            if (identifier2 != 0 && q(resources, identifier2)) {
                return identifier2;
            }
            Log.w("FirebaseMessaging", "Icon resource " + str2 + " not found. Notification will use default icon.");
        }
        int i = bundle.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i == 0 || !q(resources, i)) {
            try {
                i = packageManager.getApplicationInfo(str, 0).icon;
            } catch (PackageManager.NameNotFoundException e8) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: " + e8);
            }
        }
        if (i == 0 || !q(resources, i)) {
            return R.drawable.sym_def_app_icon;
        }
        return i;
    }

    private static Uri o(String str, f0 f0Var, Resources resources) {
        String strO = f0Var.o();
        if (TextUtils.isEmpty(strO)) {
            return null;
        }
        if (!"default".equals(strO) && resources.getIdentifier(strO, "raw", str) != 0) {
            return Uri.parse("android.resource://" + str + "/raw/" + strO);
        }
        return RingtoneManager.getDefaultUri(2);
    }
}
