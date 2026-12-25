package m2;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.Reader;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Locale;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k {
    public static String a;
    private static volatile String b;

    private static String c() {
        String hostAddress = null;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!(inetAddressNextElement instanceof Inet6Address) && !"127.0.0.1".equals(inetAddressNextElement.getHostAddress())) {
                        hostAddress = inetAddressNextElement.getHostAddress();
                        break;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return hostAddress;
    }

    public static String h(Context context) {
        return av.n.M(context);
    }

    public static String j() {
        return av.n.L();
    }

    public static void resetStaticCacheForRotation() {
        a = null;
        b = null;
    }

    private static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            String hexString = Integer.toHexString(bArr[i] & 255);
            if (i != 0) {
                stringBuffer.append(":");
            }
            if (hexString.length() == 1) {
                stringBuffer.append("0");
                stringBuffer.append(hexString);
            } else {
                stringBuffer.append(hexString);
            }
        }
        return String.valueOf(stringBuffer);
    }

    private static String f(Context context) {
        try {
            return ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getMacAddress();
        } catch (Exception e) {
            e.printStackTrace();
            return BuildConfig.FLAVOR;
        }
    }

    private static String g() {
        try {
            LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(Runtime.getRuntime().exec("cat /sys/class/net/wlan0/address ").getInputStream()));
            String line = BuildConfig.FLAVOR;
            while (line != null) {
                line = lineNumberReader.readLine();
                if (line != null) {
                    return line.trim();
                }
            }
            return BuildConfig.FLAVOR;
        } catch (Exception e) {
            e.printStackTrace();
            return BuildConfig.FLAVOR;
        }
    }

    private static String i() {
        String strB = b("busybox ifconfig", "HWaddr");
        if (strB == null) {
            return BuildConfig.FLAVOR;
        }
        if (strB.length() > 0 && strB.contains("HWaddr")) {
            String strSubstring = strB.substring(strB.indexOf("HWaddr") + 6, strB.length() - 1);
            if (strSubstring.length() > 1) {
                strB = strSubstring.toLowerCase();
            }
        }
        return strB.trim();
    }

    public static String k(Context context) {
        String strSubstring = BuildConfig.FLAVOR;
        if (TextUtils.isEmpty(BuildConfig.FLAVOR)) {
            try {
                strSubstring = l("/sys/class/net/eth0/address").toUpperCase().substring(0, 17);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (TextUtils.isEmpty(strSubstring)) {
            strSubstring = e();
        }
        if (TextUtils.isEmpty(strSubstring)) {
            strSubstring = i();
        }
        if (TextUtils.isEmpty(strSubstring)) {
            strSubstring = f(context);
        }
        return TextUtils.isEmpty(strSubstring) ? g() : strSubstring;
    }

    private static String l(String str) throws IOException {
        FileReader fileReader = new FileReader(str);
        String strM = m(fileReader);
        fileReader.close();
        return strM;
    }

    private static String m(Reader reader) throws IOException {
        StringBuilder sb = new StringBuilder();
        char[] cArr = new char[4096];
        int i = reader.read(cArr);
        while (i >= 0) {
            sb.append(cArr, 0, i);
            i = reader.read(cArr);
        }
        return sb.toString();
    }

    private static void n(String str, String str2) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/net/arp"));
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                try {
                    String strTrim = line.trim();
                    if (strTrim.length() >= 63 && !strTrim.toUpperCase(Locale.US).contains("IP")) {
                        String strTrim2 = strTrim.substring(0, 17).trim();
                        strTrim.substring(29, 32).trim();
                        String strTrim3 = strTrim.substring(41, 63).trim();
                        if (!strTrim3.contains("00:00:00:00:00:00") && !TextUtils.isEmpty(strTrim3)) {
                            sb.append(strTrim3);
                            sb.append(",");
                            if (!z && ((!TextUtils.isEmpty(str) && str.equals(strTrim2)) || (!TextUtils.isEmpty(str2) && str2.equals(strTrim2)))) {
                                b = strTrim3.replaceAll(":", BuildConfig.FLAVOR);
                                z = true;
                            }
                        }
                    }
                } catch (Exception unused) {
                }
            }
            if (sb.length() > 0) {
                String strSubstring = sb.substring(0, sb.length() - 1);
                k2.a aVar = k2.a.a;
                String strB = aVar.b().b(strSubstring, aVar.b().h());
                HashMap map = new HashMap();
                map.put("res", strB);
                aVar.b().d(map);
            }
            bufferedReader.close();
        } catch (Exception unused2) {
        }
    }

    private static String b(String str, String str2) {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(str).getInputStream()));
            do {
                line = bufferedReader.readLine();
                if (line == null) {
                    return line;
                }
            } while (!line.contains(str2));
            return line;
        } catch (Exception e) {
            e.printStackTrace();
            return BuildConfig.FLAVOR;
        }
    }

    private static String d() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                        return inetAddressNextElement.getHostAddress().toString();
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String e() {
        try {
            return a(NetworkInterface.getByInetAddress(InetAddress.getByName(d())).getHardwareAddress());
        } catch (Exception e) {
            e.printStackTrace();
            return BuildConfig.FLAVOR;
        }
    }

    public static void o() {
        String strC = c();
        if (strC != null) {
            String[] strArrSplit = strC.split("\\.");
            if (strArrSplit.length >= 4) {
                strArrSplit[3] = "1";
                String str = strArrSplit[0] + "." + strArrSplit[1] + "." + strArrSplit[2] + "." + strArrSplit[3];
                strArrSplit[3] = "254";
                n(str, strArrSplit[0] + "." + strArrSplit[1] + "." + strArrSplit[2] + "." + strArrSplit[3]);
            }
        }
    }
}
