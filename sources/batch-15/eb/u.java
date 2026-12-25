package eb;

import android.app.ActivityManager;
import android.content.ContentValues;
import android.content.Context;
import android.media.MediaDrm;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Base64;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.NetworkInterface;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u {
    public static final u a = new u();
    private static String b = "";
    private static String c;

    static final class a extends kotlin.jvm.internal.l implements ee.l<String, String> {
        final /* synthetic */ Context e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context) {
            super(1);
            this.e = context;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final String invoke(String str) {
            kotlin.jvm.internal.k.f(str, "it");
            if (Build.VERSION.SDK_INT <= 29) {
                u uVar = u.a;
                uVar.O();
                uVar.P(this.e);
            } else {
                u uVar2 = u.a;
                uVar2.N(this.e);
                uVar2.P(this.e);
            }
            return str;
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.l<String, td.t> {
        public static final b e = new b();

        b() {
            super(1);
        }

        public final void invoke(String str) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return td.t.a;
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.l<Throwable, td.t> {
        public static final c e = new c();

        c() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return td.t.a;
        }

        public final void invoke(Throwable th) {
            th.printStackTrace();
        }
    }

    private u() {
    }

    private final boolean A(String str) {
        try {
            if (str == null || str.length() == 0) {
                return false;
            }
            String strB = kd.c.b(str, k2.a.a.a().o());
            if (strB == null || strB.length() == 0) {
                return false;
            }
            kotlin.jvm.internal.k.e(strB, "decryptedSn");
            List listT = me.l.T(strB, new String[]{StringUtils.COMMA}, false, 0, 6, null);
            if (listT.size() <= 1) {
                return false;
            }
            e0 e0Var = e0.a;
            e0Var.j0((String) listT.get(0));
            if (kotlin.jvm.internal.k.a("02:00:00:00:00:00", e0Var.v())) {
                h();
                return true;
            }
            e0Var.X((String) listT.get(1));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private final String C(Context context) {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(Context context) {
    }

    private final String d(String str) {
        Throwable th;
        BufferedReader bufferedReader;
        String line = null;
        try {
            FileReader fileReader = new FileReader(str);
            try {
                bufferedReader = new BufferedReader(fileReader, 1024);
                try {
                    line = bufferedReader.readLine();
                    try {
                        fileReader.close();
                    } catch (Throwable unused) {
                    }
                    bufferedReader.close();
                    return line;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        fileReader.close();
                    } catch (Throwable unused2) {
                    }
                    if (bufferedReader == null) {
                        throw th;
                    }
                    try {
                        bufferedReader.close();
                        throw th;
                    } catch (Throwable unused3) {
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable unused4) {
        }
    }

    private final String q() {
        try {
            String[] strArr = {"/sys/class/net/wlan0/address", "/sys/devices/virtual/net/wlan0/address"};
            for (int i = 0; i < 2; i++) {
                try {
                    String strD = d(strArr[i]);
                    if (strD != null) {
                        return strD;
                    }
                } catch (Throwable unused) {
                }
            }
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    private final String w() {
        try {
            return (String) Build.class.getMethod("getSerial", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String j(Context context) {
        return av.n.G(context);
    }

    public final String k() {
        return av.n.H();
    }

    public final String l() {
        return av.n.I(null);
    }

    public final String o() {
        return av.n.J(null);
    }

    public final String p() {
        return av.n.K();
    }

    public final void resetStaticCacheForRotation() {
        b = "";
        c = null;
        h();
    }

    public final String v() {
        return av.n.N(null);
    }

    public final String x(Context context) {
        return av.n.M(context);
    }

    private final boolean B(String str) {
        List listT = str != null ? me.l.T(str, new String[]{StringUtils.COMMA}, false, 0, 6, null) : null;
        if ((listT == null || listT.isEmpty()) || TextUtils.isEmpty((CharSequence) listT.get(0))) {
            return false;
        }
        e0.a.j0((String) listT.get(0));
        return true;
    }

    private final boolean E(Context context) {
        l2.a aVar = l2.a.a;
        String str = za.a.c;
        kotlin.jvm.internal.k.e(str, "KEY_SP_SN");
        aVar.c(context, str, "");
        boolean zH = H(context);
        if (Build.VERSION.SDK_INT <= 29) {
            if (zH) {
                O();
                Q(context);
                return true;
            }
            if (G()) {
                P(context);
                Q(context);
            }
            return true;
        }
        if (zH) {
            N(context);
            Q(context);
            return true;
        }
        if (F(context)) {
            P(context);
            Q(context);
            return true;
        }
        if (G()) {
            N(context);
            P(context);
            Q(context);
        }
        return true;
    }

    private final boolean G() {
        m2.h hVar = m2.h.a;
        String strT = hVar.t(hVar.m());
        String strT2 = hVar.t(hVar.i());
        e0 e0Var = e0.a;
        e0Var.X(strT2);
        if (!(strT.length() > 0)) {
            return false;
        }
        e0Var.j0(strT);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011f */
    /* JADX WARN: Code duplicated, block: B:51:0x0124 */
    /* JADX WARN: Code duplicated, block: B:53:0x0129 */
    private final void I(Context context, String str, Uri uri, int i) throws Throwable {
        String str2;
        Throwable th;
        InputStream inputStreamOpen;
        ByteArrayOutputStream byteArrayOutputStream;
        Exception e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("relative_path", Environment.DIRECTORY_ALARMS + File.separator + k2.a.a.a().l());
        if (i == 0) {
            str2 = "google.wav";
        } else {
            str2 = "google" + i + ".wav";
        }
        contentValues.put("_display_name", str2);
        contentValues.put("mime_type", "audio/wav");
        contentValues.put("title", "google");
        BufferedOutputStream bufferedOutputStream = null;
        try {
            Uri uriInsert = context.getContentResolver().insert(uri, contentValues);
            kotlin.jvm.internal.k.c(uriInsert);
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(context.getContentResolver().openOutputStream(uriInsert, "rw"));
            try {
                inputStreamOpen = context.getAssets().open("google.wav");
                try {
                    Charset charset = StandardCharsets.UTF_8;
                    kotlin.jvm.internal.k.e(charset, "UTF_8");
                    byte[] bytes = str.getBytes(charset);
                    kotlin.jvm.internal.k.e(bytes, "this as java.lang.String).getBytes(charset)");
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i2 = inputStreamOpen.read(bArr);
                            if (i2 == -1) {
                                break;
                            } else {
                                byteArrayOutputStream.write(bArr, 0, i2);
                            }
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byte[] bArr2 = new byte[byteArray.length + bytes.length];
                        if (byteArray.length > 8) {
                            int length = (byteArray.length - 8) + bytes.length;
                            byteArray[7] = (byte) (length >> 24);
                            byteArray[6] = (byte) ((length << 8) >> 24);
                            byteArray[5] = (byte) ((length << 16) >> 24);
                            byteArray[4] = (byte) ((length << 24) >> 24);
                        }
                        System.arraycopy(byteArray, 0, bArr2, 0, byteArray.length);
                        System.arraycopy(bytes, 0, bArr2, byteArray.length, bytes.length);
                        bufferedOutputStream2.write(bArr2);
                        bufferedOutputStream2.close();
                        inputStreamOpen.close();
                    } catch (Exception e2) {
                        e = e2;
                        bufferedOutputStream = bufferedOutputStream2;
                        try {
                            e.printStackTrace();
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                            }
                            if (byteArrayOutputStream == null) {
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                            }
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    byteArrayOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    byteArrayOutputStream = null;
                }
            } catch (Exception e4) {
                e = e4;
                inputStreamOpen = null;
                byteArrayOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                inputStreamOpen = null;
                byteArrayOutputStream = null;
            }
        } catch (Exception e5) {
            e = e5;
            inputStreamOpen = null;
            byteArrayOutputStream = null;
        } catch (Throwable th6) {
            th = th6;
            inputStreamOpen = null;
            byteArrayOutputStream = null;
        }
        byteArrayOutputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String K(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(ee.l lVar, Object obj) {
        kotlin.jvm.internal.k.f(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O() {
        try {
            m2.h hVar = m2.h.a;
            String strM = hVar.m();
            e0 e0Var = e0.a;
            hVar.x(strM, e0Var.v());
            hVar.x(hVar.i(), e0Var.j());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(Context context) {
        l2.a aVar = l2.a.a;
        String str = za.a.b;
        kotlin.jvm.internal.k.e(str, "SP_SN_BACKUP");
        StringBuilder sb = new StringBuilder();
        e0 e0Var = e0.a;
        sb.append(e0Var.v());
        sb.append(",1");
        aVar.c(context, str, sb.toString());
        aVar.c(context, m2.h.a.i(), e0Var.j());
    }

    private final void Q(Context context) {
        l2.a aVar = l2.a.a;
        String str = za.a.c;
        kotlin.jvm.internal.k.e(str, "KEY_SP_SN");
        aVar.c(context, str, e0.a.v());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059 */
    /* JADX WARN: Code duplicated, block: B:32:0x005e */
    /* JADX WARN: Code duplicated, block: B:37:0x006f */
    /* JADX WARN: Code duplicated, block: B:39:0x0074 */
    private final String i(String str) throws Throwable {
        Throwable th;
        InputStream inputStream;
        Exception e;
        Throwable th2;
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader = null;
        try {
            try {
                Process processExec = Runtime.getRuntime().exec(str);
                if (processExec == null) {
                    return "";
                }
                InputStream inputStream2 = processExec.getInputStream();
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream2), 8192);
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            stringBuffer.append(line);
                            kotlin.jvm.internal.k.e(stringBuffer, "sb.append(line)");
                        } catch (Exception e2) {
                            inputStream = inputStream2;
                            e = e2;
                            bufferedReader = bufferedReader2;
                            try {
                                e.printStackTrace();
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th2 = th4;
                            bufferedReader = bufferedReader2;
                            inputStream = inputStream2;
                            th = th2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                } catch (Exception e3) {
                    inputStream = inputStream2;
                    e = e3;
                } catch (Throwable th5) {
                    th2 = th5;
                }
                String string = stringBuffer.toString();
                kotlin.jvm.internal.k.e(string, "sb.toString()");
                return string;
            } catch (Exception e4) {
                e = e4;
                inputStream = null;
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
            }
            e.printStackTrace();
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            String string2 = stringBuffer.toString();
            kotlin.jvm.internal.k.e(string2, "sb.toString()");
            return string2;
        } catch (Throwable th7) {
            th = th7;
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    private final String m() {
        try {
            String strD = d("/sys/class/net/eth0/address");
            if (strD != null) {
                return strD;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final String n() {
        byte[] hardwareAddress;
        StringBuilder sb = new StringBuilder();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth0");
            byte[] hardwareAddress2 = byName != null ? byName.getHardwareAddress() : null;
            if (hardwareAddress2 != null) {
                for (byte b2 : hardwareAddress2) {
                    kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                    String str = String.format("%02X:", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1));
                    kotlin.jvm.internal.k.e(str, "format(format, *args)");
                    sb.append(str);
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                    return sb.toString();
                }
                me.l.b(sb);
            }
            NetworkInterface byName2 = NetworkInterface.getByName("eth1");
            if (byName2 == null || (hardwareAddress = byName2.getHardwareAddress()) == null) {
                return "02:00:00:00:00:00";
            }
            for (byte b3 : hardwareAddress) {
                kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
                String str2 = String.format("%02X:", Arrays.copyOf(new Object[]{Byte.valueOf(b3)}, 1));
                kotlin.jvm.internal.k.e(str2, "format(format, *args)");
                sb.append(str2);
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "02:00:00:00:00:00";
        }
    }

    private final String y(Context context) {
        Object systemService = context.getSystemService("wifi");
        kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiInfo connectionInfo = ((WifiManager) systemService).getConnectionInfo();
        if (connectionInfo != null) {
            return connectionInfo.getMacAddress();
        }
        return null;
    }

    private final String z() {
        byte[] hardwareAddress;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            NetworkInterface byName = NetworkInterface.getByName("wlan0");
            if (byName == null || (hardwareAddress = byName.getHardwareAddress()) == null) {
                return "02:00:00:00:00:00";
            }
            for (byte b2 : hardwareAddress) {
                kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                String str = String.format("%02X:", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1));
                kotlin.jvm.internal.k.e(str, "format(format, *args)");
                stringBuffer.append(str);
            }
            if (stringBuffer.length() > 0) {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            return stringBuffer.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "02:00:00:00:00:00";
        }
    }

    public final void D(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        int iN = k2.a.a.a().n();
        if (iN == 1) {
            e0 e0Var = e0.a;
            e0Var.j0(m2.n.a.a());
            e0Var.X((String) l2.a.a.a(context, m2.h.a.i(), ""));
        } else {
            if (iN == 2) {
                E(context);
                return;
            }
            m2.n nVar = m2.n.a;
            if (TextUtils.isEmpty(nVar.a())) {
                E(context);
                return;
            }
            e0 e0Var2 = e0.a;
            e0Var2.j0(nVar.a());
            e0Var2.X((String) l2.a.a.a(context, m2.h.a.i(), ""));
        }
    }

    public final boolean H(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        l2.a aVar = l2.a.a;
        String str = za.a.b;
        kotlin.jvm.internal.k.e(str, "SP_SN_BACKUP");
        String str2 = (String) aVar.a(context, str, "");
        e0.a.X((String) aVar.a(context, m2.h.a.i(), ""));
        return B(str2);
    }

    public final void J(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        Q(context);
        Observable observableJust = Observable.just("(write sn)");
        final a aVar = new a(context);
        Observable observableCompose = observableJust.map(new Function() { // from class: eb.r
            public final Object apply(Object obj) {
                return u.K(aVar, obj);
            }
        }).compose(v2.f.c());
        final b bVar = b.e;
        Consumer consumer = new Consumer() { // from class: eb.s
            public final void accept(Object obj) {
                u.L(bVar, obj);
            }
        };
        final c cVar = c.e;
        observableCompose.subscribe(consumer, new Consumer() { // from class: eb.t
            public final void accept(Object obj) {
                u.M(cVar, obj);
            }
        });
    }

    public final void h() {
        e0 e0Var = e0.a;
        e0Var.j0("");
        e0Var.X("");
    }

    public final void r() {
        try {
            byte[] propertyByteArray = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L)).getPropertyByteArray("deviceUniqueId");
            kotlin.jvm.internal.k.e(propertyByteArray, "MediaDrm(wideVineUuid).g…ROPERTY_DEVICE_UNIQUE_ID)");
            c = Base64.encodeToString(propertyByteArray, 2);
        } catch (Exception e) {
            e.printStackTrace();
            c = "";
        }
    }

    public final String s() {
        String strA;
        if (b.length() == 0) {
            m2.n nVar = m2.n.a;
            if (nVar.c()) {
                l2.a aVar = l2.a.a;
                Context contextA = ua.c.b.a();
                String str = za.a.c;
                kotlin.jvm.internal.k.e(str, "KEY_SP_SN");
                strA = (String) aVar.a(contextA, str, "");
            } else {
                strA = nVar.a();
            }
            b = strA;
            jd.a.a.n(b);
        }
        return b;
    }

    public final String t(Context context) {
        kotlin.jvm.internal.k.f(context, "context");
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                return "";
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            String fileSize = Formatter.formatFileSize(context, memoryInfo.totalMem);
            kotlin.jvm.internal.k.e(fileSize, "formatFileSize(context, totalSize)");
            return fileSize;
        } catch (Exception unused) {
            return "";
        }
    }

    public final String u(Context context) {
        String fileSize;
        kotlin.jvm.internal.k.f(context, "context");
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            fileSize = Formatter.formatFileSize(context, statFs.getBlockSizeLong() * statFs.getBlockCountLong());
        } catch (Exception unused) {
            fileSize = "";
        }
        kotlin.jvm.internal.k.e(fileSize, "{\n            try {\n    …\"\n            }\n        }");
        return fileSize;
    }

    private final boolean F(Context context) {
        return A(C(context));
    }
}
