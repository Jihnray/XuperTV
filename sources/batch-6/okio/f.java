package okio;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class f implements Serializable, Comparable<f> {
    static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final f e = q(new byte[0]);
    final byte[] a;
    transient int b;
    transient String c;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            int iV = fVar.v();
            byte[] bArr = this.a;
            if (iV == bArr.length && fVar.s(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public f y() {
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                return this;
            }
            byte b = bArr[i];
            if (b >= 65 && b <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b2 = bArr2[i2];
                    if (b2 >= 65 && b2 <= 90) {
                        bArr2[i2] = (byte) (b2 + 32);
                    }
                }
                return new f(bArr2);
            }
            i++;
        }
    }

    @Nullable
    public static f g(String str) {
        if (str == null) {
            throw new IllegalArgumentException("base64 == null");
        }
        byte[] bArrA = b.a(str);
        if (bArrA != null) {
            return new f(bArrA);
        }
        return null;
    }

    public static f h(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: " + str);
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) ((i(str.charAt(i2)) << 4) + i(str.charAt(i2 + 1)));
        }
        return q(bArr);
    }

    private static int i(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (c < 'a' || c > 'f') {
            c2 = 'A';
            if (c < 'A' || c > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: " + c);
            }
        }
        return (c - c2) + 10;
    }

    public static f k(String str, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        if (charset != null) {
            return new f(str.getBytes(charset));
        }
        throw new IllegalArgumentException("charset == null");
    }

    public static f l(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        f fVar = new f(str.getBytes(u.a));
        fVar.c = str;
        return fVar;
    }

    public static f q(byte... bArr) {
        if (bArr != null) {
            return new f((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public String A() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.a, u.a);
        this.c = str2;
        return str2;
    }

    void B(c cVar) {
        byte[] bArr = this.a;
        cVar.K(bArr, 0, bArr.length);
    }

    public String a() {
        return b.b(this.a);
    }

    public int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.a);
        this.b = iHashCode;
        return iHashCode;
    }

    public byte m(int i) {
        return this.a[i];
    }

    public String n() {
        byte[] bArr = this.a;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = d;
            cArr[i] = cArr2[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    byte[] o() {
        return this.a;
    }

    public f p() {
        return j("MD5");
    }

    public boolean r(int i, f fVar, int i2, int i3) {
        return fVar.s(i2, this.a, i, i3);
    }

    public boolean s(int i, byte[] bArr, int i2, int i3) {
        if (i >= 0) {
            byte[] bArr2 = this.a;
            if (i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && u.a(bArr2, i, bArr, i2, i3)) {
                return true;
            }
        }
        return false;
    }

    public f t() {
        return j("SHA-1");
    }

    public String toString() {
        if (this.a.length == 0) {
            return "[size=0]";
        }
        String strA = A();
        int iE = e(strA, 64);
        if (iE == -1) {
            if (this.a.length <= 64) {
                return "[hex=" + n() + "]";
            }
            return "[size=" + this.a.length + " hex=" + x(0, 64).n() + "…]";
        }
        String strReplace = strA.substring(0, iE).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iE >= strA.length()) {
            return "[text=" + strReplace + "]";
        }
        return "[size=" + this.a.length + " text=" + strReplace + "…]";
    }

    public f u() {
        return j("SHA-256");
    }

    public int v() {
        return this.a.length;
    }

    public f x(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.a;
        if (i2 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.a.length + ")");
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i == 0 && i2 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i, bArr2, 0, i3);
        return new f(bArr2);
    }

    public byte[] z() {
        return (byte[]) this.a.clone();
    }

    f(byte[] bArr) {
        this.a = bArr;
    }

    static int e(String str, int i) {
        int length = str.length();
        int iCharCount = 0;
        int i2 = 0;
        while (iCharCount < length) {
            if (i2 == i) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i2++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }

    private f j(String str) {
        try {
            return q(MessageDigest.getInstance(str).digest(this.a));
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
    public int compareTo(f fVar) {
        int iV = v();
        int iV2 = fVar.v();
        int iMin = Math.min(iV, iV2);
        for (int i = 0; i < iMin; i++) {
            int iM = m(i) & 255;
            int iM2 = fVar.m(i) & 255;
            if (iM != iM2) {
                if (iM < iM2) {
                    return -1;
                }
                return 1;
            }
        }
        if (iV == iV2) {
            return 0;
        }
        if (iV < iV2) {
            return -1;
        }
        return 1;
    }

    public final boolean w(f fVar) {
        return r(0, fVar, 0, fVar.v());
    }
}
