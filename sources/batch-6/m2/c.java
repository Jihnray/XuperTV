package m2;

import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c {
    private static String a = "";
    private static String b = "";
    private static StringBuilder c = new StringBuilder();

    public static boolean n() {
        return false;
    }

    public static void a() {
        boolean z = !TextUtils.isEmpty(n.a.a());
        if (Build.VERSION.SDK_INT == 19 && z) {
            Process processExec = null;
            try {
                try {
                    try {
                        processExec = Runtime.getRuntime().exec("setprop sys.subtitleService.disable false");
                        processExec.waitFor();
                        processExec.destroy();
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (processExec == null) {
                        } else {
                            processExec.destroy();
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                if (processExec != null) {
                    try {
                        processExec.destroy();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        }
    }

    public static String d() {
        return b;
    }

    public static String e() {
        return k2.a.a.a().h();
    }

    public static String f() {
        try {
            Process processExec = Runtime.getRuntime().exec("cat /proc/version");
            if (processExec == null) {
                return "unknown";
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 8192);
            String str = BuildConfig.FLAVOR;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                str = str + line;
            }
            if (str == BuildConfig.FLAVOR) {
                return BuildConfig.FLAVOR;
            }
            String strSubstring = str.substring(str.indexOf("version ") + 8);
            return strSubstring.substring(0, strSubstring.indexOf(" "));
        } catch (Exception e) {
            e.printStackTrace();
            return BuildConfig.FLAVOR;
        }
    }

    public static String g(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        String string = BuildConfig.FLAVOR;
        try {
            if (context.getPackageName() != null && (applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null) {
                string = bundle.getString("PORTAL_KEY");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return oa.b.a(string, av.n.s());
    }

    public static String i(String str) {
        return j.a(str + av.n.F());
    }

    public static String j(Context context) {
        String processName = Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : null;
        if (processName == null) {
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
                declaredMethod.setAccessible(true);
                processName = (String) declaredMethod.invoke(null, new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (processName != null) {
            return processName;
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return processName;
    }

    public static String k() {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        try {
            if (!Locale.getDefault().getLanguage().equals("ar")) {
                long j = Build.TIME;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
                String str = simpleDateFormat.format(new Date(j));
                a = str;
                if (TextUtils.isEmpty(str)) {
                    a = Build.DISPLAY;
                }
                a += "_";
            }
            String str2 = a + Build.VERSION.SDK_INT + "_" + Build.VERSION.RELEASE + "_" + f();
            a = str2;
            return str2;
        } catch (Exception e) {
            e.printStackTrace();
            if (TextUtils.isEmpty(a)) {
                a = "unknown";
            }
            return a;
        }
    }

    public static int l(Context context) {
        return k2.a.a.b().e();
    }

    public static String m(Context context) {
        return k2.a.a.b().a();
    }

    public static int p(Context context, String str) {
        try {
            Bundle bundle = context.getPackageManager().getActivityInfo(new ComponentName(context, context.getClass()), 128).metaData;
            if (bundle != null) {
                return bundle.getInt(str);
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int b(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static String c(String str) {
        return (i(str) + a.a(str)).trim();
    }

    public static String h(Context context) {
        return context.getApplicationContext().getPackageName();
    }

    public static boolean o(Context context) {
        if (context.getPackageName().equals(j(context))) {
            return true;
        }
        return false;
    }

    public static void q(String str) {
        if (!TextUtils.isEmpty(str)) {
            b = str;
        }
    }
}
