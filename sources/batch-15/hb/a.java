package hb;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a {
    private static byte[] a = new byte[103];

    static {
        for (int i = 0; i <= 102; i++) {
            a[i] = -1;
        }
        for (int i2 = 48; i2 <= 57; i2++) {
            a[i2] = (byte) (i2 - 48);
        }
        for (int i3 = 65; i3 <= 70; i3++) {
            a[i3] = (byte) ((i3 - 65) + 10);
        }
        for (int i4 = 97; i4 <= 102; i4++) {
            a[i4] = (byte) ((i4 - 97) + 10);
        }
    }

    private static int a(char c) {
        if (c > 'f') {
            throw new IllegalArgumentException("Invalid hex character: " + c);
        }
        byte b = a[c];
        if (b >= 0) {
            return b;
        }
        throw new IllegalArgumentException("Invalid hex character: " + c);
    }

    public static String c(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            sb.append(Integer.toHexString(str.charAt(i)));
        }
        return sb.toString();
    }

    public static String b(String str) {
        int length = str.length();
        if ((length & 1) == 0) {
            byte[] bArr = new byte[length / 2];
            int i = 0;
            int i2 = 0;
            while (i < length) {
                bArr[i2] = (byte) ((a(str.charAt(i)) << 4) | a(str.charAt(i + 1)));
                i += 2;
                i2++;
            }
            return new String(bArr, "UTF-8");
        }
        throw new IllegalArgumentException("fromHexString requires an even number of hex characters");
    }
}
