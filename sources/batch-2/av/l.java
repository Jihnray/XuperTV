package av;

import android.app.Activity;
import android.app.Application;
import android.app.UiModeManager;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import java.lang.reflect.Field;
import me.jessyan.autosize.AutoAdaptStrategy;
import me.jessyan.autosize.AutoSize;
import me.jessyan.autosize.AutoSizeConfig;

/* JADX INFO: compiled from: r8-map-id-76c066f466f80a91fc50aa6040cd7a059c8b7b7d0853a33e3034b10dd66376bf */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l implements AutoAdaptStrategy {
    public static Application a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f242b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f243c = -1;
    public static float d = -1.0f;

    /* JADX WARN: Code duplicated, block: B:11:0x0039 */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:64:0x00da */
    public static void a(Activity activity) {
        Configuration configuration;
        int requestedOrientation;
        boolean z;
        float fMax;
        int i;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
            defaultDisplay.getRealMetrics(displayMetrics2);
        } else {
            DisplayMetrics displayMetrics3 = Resources.getSystem().getDisplayMetrics();
            displayMetrics.setTo(displayMetrics3);
            displayMetrics2.setTo(displayMetrics3);
        }
        if (displayMetrics.widthPixels < displayMetrics.heightPixels && !(((configuration = activity.getResources().getConfiguration()) != null && configuration.orientation == 2) || (requestedOrientation = activity.getRequestedOrientation()) == 0 || requestedOrientation == 6 || requestedOrientation == 8 || requestedOrientation == 11)) {
            z = false;
            try {
                ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0);
                if (activityInfo != null) {
                    int i2 = activityInfo.screenOrientation;
                    if (i2 == 0 || i2 == 6 || i2 == 8 || i2 == 11) {
                        z = true;
                    }
                }
            } catch (Throwable unused) {
            }
        } else {
            z = true;
        }
        int i3 = displayMetrics.widthPixels;
        int iMin = displayMetrics.heightPixels;
        int iMax = z ? Math.max(i3, iMin) : i3;
        if (z) {
            iMin = Math.min(i3, iMin);
        }
        if (iMax <= 0 || iMin <= 0) {
            iMax = Math.max(displayMetrics2.widthPixels, displayMetrics2.heightPixels);
            iMin = Math.min(displayMetrics2.widthPixels, displayMetrics2.heightPixels);
        }
        boolean zC = c(activity);
        int i4 = Resources.getSystem().getDisplayMetrics().densityDpi;
        if (i4 <= 0) {
            int i5 = displayMetrics2.densityDpi;
            i4 = i5 > 0 ? i5 : 160;
        }
        float f = 1280.0f;
        if (zC) {
            fMax = 1.0f;
        } else {
            if (Build.VERSION.SDK_INT >= 24) {
                try {
                    i = DisplayMetrics.class.getField("DENSITY_DEVICE_STABLE").getInt(null);
                    if (i <= 0) {
                        i = i4 > 0 ? i4 : 160;
                    }
                } catch (Throwable unused2) {
                }
            } else {
                i = i4 > 0 ? i4 : 160;
            }
            float fMax2 = Math.max(0.85f, Math.min(1.35f, i4 / i));
            fMax = Math.max(0.85f, Math.min(1.45f, d(activity)));
            f = 1280.0f / fMax2;
        }
        if (f243c != i4 || Math.abs(d - fMax) > 0.005f) {
            f243c = i4;
            d = fMax;
            try {
                Field declaredField = AutoSize.class.getDeclaredField("mCache");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(null);
                if (obj instanceof SparseArray) {
                    ((SparseArray) obj).clear();
                }
            } catch (Throwable unused3) {
            }
        }
        AutoSizeConfig autoSizeConfig = AutoSizeConfig.getInstance();
        if (iMax > 0 && iMin > 0) {
            autoSizeConfig.setScreenWidth(iMax);
            autoSizeConfig.setScreenHeight(iMin);
        }
        autoSizeConfig.setDesignWidthInDp(Math.max(320, Math.round(f))).setDesignHeightInDp(720).setBaseOnWidth(true).setExcludeFontScale(zC).setPrivateFontScale(fMax);
        AutoSize.autoConvertDensity(activity, f, true);
    }

    public static void b(Application application) {
        if (application == null) {
            return;
        }
        a = application;
        AutoSize.checkAndInit(application);
        AutoSizeConfig autoSizeConfig = AutoSizeConfig.getInstance();
        autoSizeConfig.setDesignWidthInDp(1280).setDesignHeightInDp(720).setBaseOnWidth(true).setExcludeFontScale(false).setAutoAdaptStrategy(new l());
        if (c(application)) {
            autoSizeConfig.setExcludeFontScale(true).setPrivateFontScale(1.0f);
        } else {
            autoSizeConfig.setExcludeFontScale(false).setPrivateFontScale(d(application));
        }
        f242b = true;
    }

    public static boolean c(ContextWrapper contextWrapper) {
        try {
            UiModeManager uiModeManager = (UiModeManager) contextWrapper.getSystemService("uimode");
            if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
                return true;
            }
        } catch (Throwable unused) {
        }
        try {
            PackageManager packageManager = contextWrapper.getPackageManager();
            return (packageManager == null || packageManager.hasSystemFeature("android.hardware.touchscreen")) ? false : true;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public static float d(ContextWrapper contextWrapper) {
        float f = 1.0f;
        try {
            Configuration configuration = Resources.getSystem().getConfiguration();
            if (configuration != null) {
                float f2 = configuration.fontScale;
                if (f2 > 0.0f) {
                    f = f2;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            float f3 = Settings.System.getFloat(contextWrapper.getContentResolver(), "font_scale", f);
            return f3 > 0.0f ? f3 : f;
        } catch (Throwable unused2) {
            return f;
        }
    }

    @Override // me.jessyan.autosize.AutoAdaptStrategy
    public final void applyAdapt(Object obj, Activity activity) {
        if (activity == null) {
            return;
        }
        if (!f242b && a == null) {
            a = activity.getApplication();
        }
        try {
            a(activity);
        } catch (Throwable th) {
            th.getMessage();
            AutoSize.autoConvertDensity(activity, 1280.0f, true);
        }
    }
}
