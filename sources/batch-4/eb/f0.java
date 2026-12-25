package eb;

import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f0 {
    private static String a = "";
    private static String b = "";
    private static volatile String c;

    public static String d() {
        return av.n.t();
    }

    public static String e() {
        return av.n.H();
    }

    public static void resetStaticCacheForRotation() {
        a = "";
        b = "";
        c = null;
    }

    public static String a() {
        if (Build.VERSION.SDK_INT < 24 && !TextUtils.isEmpty(m2.n.a.a())) {
            return "";
        }
        if (!b.isEmpty()) {
            return b;
        }
        Process processExec = null;
        try {
            try {
                try {
                    processExec = Runtime.getRuntime().exec("cat /sys/class/sunxi_info/sys_info");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                    b = "";
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.contains("sunxi_serial")) {
                            String strTrim = line.substring(line.indexOf("sunxi_serial") + 12).replaceAll(":", "").replaceAll(" ", "").trim();
                            b = strTrim;
                            b = kd.c.d(strTrim, av.n.z());
                            break;
                        }
                    }
                    processExec.destroy();
                } catch (IOException e8) {
                    e8.printStackTrace();
                    if (processExec != null) {
                        processExec.destroy();
                    }
                    return b;
                }
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            return b;
        } catch (Throwable th) {
            if (processExec != null) {
                try {
                    processExec.destroy();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static String b() {
        if (Build.VERSION.SDK_INT < 24 && !TextUtils.isEmpty(m2.n.a.a())) {
            return "";
        }
        if (!b.isEmpty()) {
            return b;
        }
        Process processExec = null;
        try {
            try {
                try {
                    processExec = Runtime.getRuntime().exec("cat /proc/cpu_chipid");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                    b = "";
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.contains("Serial")) {
                            String strTrim = line.substring(line.indexOf("Serial") + 6).replaceAll(":", "").replaceAll(" ", "").trim();
                            b = strTrim;
                            b = kd.c.d(strTrim, av.n.z());
                            break;
                        }
                    }
                    processExec.destroy();
                } catch (IOException e8) {
                    e8.printStackTrace();
                    if (processExec != null) {
                        processExec.destroy();
                    }
                    return b;
                }
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            return b;
        } catch (Throwable th) {
            if (processExec != null) {
                try {
                    processExec.destroy();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static String c() {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String string = Settings.System.getString(ua.c.c.getContentResolver(), "android_id");
        if (TextUtils.isEmpty(string)) {
            a = kd.c.d("4b4d354a69546a7636736d2f73776a2b705834316d3874536576774470327448", av.n.z());
        } else {
            a = string;
        }
        return a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0090 */
    /* JADX WARN: Code duplicated, block: B:34:0x009e */
    private static String e_orig_unused() {
        if (Build.VERSION.SDK_INT < 24 && !TextUtils.isEmpty(m2.n.a.a())) {
            return "";
        }
        if (!b.isEmpty()) {
            return b;
        }
        Process processExec = null;
        try {
            try {
                try {
                    processExec = Runtime.getRuntime().exec("cat proc/cpuinfo");
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                    b = "";
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.contains("Serial")) {
                            String strTrim = line.substring(line.indexOf("Serial") + 6).replaceAll(":", "").replaceAll(" ", "").trim();
                            b = strTrim;
                            b = kd.c.d(strTrim, av.n.z());
                            break;
                        }
                    }
                    processExec.destroy();
                } catch (IOException e8) {
                    e8.printStackTrace();
                    if (processExec != null) {
                        processExec.destroy();
                    }
                    if (b.isEmpty()) {
                        b = a();
                    }
                    if (b.isEmpty()) {
                        b = b();
                    }
                    return b;
                }
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            if (b.isEmpty()) {
                b = a();
            }
            if (b.isEmpty()) {
                b = b();
            }
            return b;
        } catch (Throwable th) {
            if (processExec != null) {
                try {
                    processExec.destroy();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static void f() {
        d();
    }
}
