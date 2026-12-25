package androidx.exifinterface.media;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    private static SimpleDateFormat T;
    private static SimpleDateFormat U;
    private static final d[] Y;
    private static final d[] Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final d[] f1384a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final d[] f1385b0;
    private static final d[] c0;
    private static final d d0;
    private static final d[] e0;
    private static final d[] f0;
    private static final d[] g0;
    private static final d[] h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    static final d[][] f1386i0;
    private static final d[] j0;
    private static final HashMap<Integer, d>[] k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final HashMap<String, d>[] f1387l0;
    private static final HashSet<String> m0;
    private static final HashMap<Integer, Integer> n0;
    static final Charset o0;
    static final byte[] p0;
    private static final byte[] q0;
    private static final Pattern r0;
    private static final Pattern s0;
    private static final Pattern t0;
    private static final Pattern u0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileDescriptor f1391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f1392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1393d;
    private boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, c>[] f1394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Set<Integer> f1395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteOrder f1396h;
    private boolean i;
    private boolean j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1397l;
    private int m;
    private byte[] n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1398o;
    private int p;
    private int q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1399r;
    private int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f1400t;
    private static final boolean u = Log.isLoggable("ExifInterface", 3);
    private static final List<Integer> v = Arrays.asList(1, 6, 3, 8);
    private static final List<Integer> w = Arrays.asList(2, 7, 4, 5);
    public static final int[] x = {8, 8, 8};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f1388y = {4};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f1389z = {8};
    static final byte[] A = {-1, -40, -1};
    private static final byte[] B = {102, 116, 121, 112};
    private static final byte[] C = {109, 105, 102, 49};
    private static final byte[] D = {104, 101, 105, 99};
    private static final byte[] E = {79, 76, 89, 77, 80, 0};
    private static final byte[] F = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] G = {-119, 80, 78, 71, 13, 10, 26, 10};
    private static final byte[] H = {101, 88, 73, 102};
    private static final byte[] I = {73, 72, 68, 82};
    private static final byte[] J = {73, 69, 78, 68};
    private static final byte[] K = {82, 73, 70, 70};
    private static final byte[] L = {87, 69, 66, 80};
    private static final byte[] M = {69, 88, 73, 70};
    private static final byte[] N = {-99, 1, 42};
    private static final byte[] O = "VP8X".getBytes(Charset.defaultCharset());
    private static final byte[] P = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] Q = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] R = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] S = "ANMF".getBytes(Charset.defaultCharset());
    static final String[] V = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    static final int[] W = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] X = {65, 83, 67, 73, 73, 0, 0, 0};

    class a extends MediaDataSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f1401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f1402b;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        a(f fVar) {
            this.f1402b = fVar;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j, byte[] bArr, int i, int i2) {
            if (i2 == 0) {
                return 0;
            }
            if (j < 0) {
                return -1;
            }
            try {
                long j2 = this.f1401a;
                if (j2 != j) {
                    if (j2 >= 0 && j >= j2 + ((long) this.f1402b.available())) {
                        return -1;
                    }
                    this.f1402b.g(j);
                    this.f1401a = j;
                }
                if (i2 > this.f1402b.available()) {
                    i2 = this.f1402b.available();
                }
                int i3 = this.f1402b.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.f1401a += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.f1401a = -1L;
            return -1;
        }
    }

    /* JADX INFO: renamed from: androidx.exifinterface.media.b$b, reason: collision with other inner class name */
    private static class C0023b extends InputStream implements DataInput {
        private static final ByteOrder e = ByteOrder.LITTLE_ENDIAN;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ByteOrder f1404f = ByteOrder.BIG_ENDIAN;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final DataInputStream f1405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteOrder f1406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f1408d;

        C0023b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        }

        public void d(int i) throws IOException {
            int i2 = 0;
            while (i2 < i) {
                int i3 = i - i2;
                int iSkip = (int) this.f1405a.skip(i3);
                if (iSkip <= 0) {
                    if (this.f1408d == null) {
                        this.f1408d = new byte[8192];
                    }
                    iSkip = this.f1405a.read(this.f1408d, 0, Math.min(8192, i3));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i + " bytes.");
                    }
                }
                i2 += iSkip;
            }
            this.f1407c += i2;
        }

        @Override // java.io.InputStream
        public int read() {
            this.f1407c++;
            return this.f1405a.read();
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            this.f1407c += i2;
            this.f1405a.readFully(bArr, i, i2);
        }

        C0023b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        public int a() {
            return this.f1407c;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f1405a.available();
        }

        public void c(ByteOrder byteOrder) {
            this.f1406b = byteOrder;
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f1407c++;
            return this.f1405a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.f1407c++;
            int i = this.f1405a.read();
            if (i >= 0) {
                return (byte) i;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f1407c += 2;
            return this.f1405a.readChar();
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.f1407c += 4;
            int i = this.f1405a.read();
            int i2 = this.f1405a.read();
            int i3 = this.f1405a.read();
            int i4 = this.f1405a.read();
            if ((i | i2 | i3 | i4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1406b;
            if (byteOrder == e) {
                return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
            }
            if (byteOrder == f1404f) {
                return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
            }
            throw new IOException("Invalid byte order: " + this.f1406b);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.f1407c += 8;
            int i = this.f1405a.read();
            int i2 = this.f1405a.read();
            int i3 = this.f1405a.read();
            int i4 = this.f1405a.read();
            int i5 = this.f1405a.read();
            int i6 = this.f1405a.read();
            int i7 = this.f1405a.read();
            int i8 = this.f1405a.read();
            if ((i | i2 | i3 | i4 | i5 | i6 | i7 | i8) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1406b;
            if (byteOrder == e) {
                return (((long) i8) << 56) + (((long) i7) << 48) + (((long) i6) << 40) + (((long) i5) << 32) + (((long) i4) << 24) + (((long) i3) << 16) + (((long) i2) << 8) + ((long) i);
            }
            if (byteOrder == f1404f) {
                return (((long) i) << 56) + (((long) i2) << 48) + (((long) i3) << 40) + (((long) i4) << 32) + (((long) i5) << 24) + (((long) i6) << 16) + (((long) i7) << 8) + ((long) i8);
            }
            throw new IOException("Invalid byte order: " + this.f1406b);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.f1407c += 2;
            int i = this.f1405a.read();
            int i2 = this.f1405a.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1406b;
            if (byteOrder == e) {
                return (short) ((i2 << 8) + i);
            }
            if (byteOrder == f1404f) {
                return (short) ((i << 8) + i2);
            }
            throw new IOException("Invalid byte order: " + this.f1406b);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f1407c += 2;
            return this.f1405a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f1407c++;
            return this.f1405a.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.f1407c += 2;
            int i = this.f1405a.read();
            int i2 = this.f1405a.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f1406b;
            if (byteOrder == e) {
                return (i2 << 8) + i;
            }
            if (byteOrder == f1404f) {
                return (i << 8) + i2;
            }
            throw new IOException("Invalid byte order: " + this.f1406b);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        C0023b(InputStream inputStream, ByteOrder byteOrder) {
            this.f1406b = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f1405a = dataInputStream;
            dataInputStream.mark(0);
            this.f1407c = 0;
            this.f1406b = byteOrder;
        }

        public long b() {
            return ((long) readInt()) & 4294967295L;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.f1405a.read(bArr, i, i2);
            this.f1407c += i3;
            return i3;
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.f1407c += bArr.length;
            this.f1405a.readFully(bArr);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f1411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f1412d;

        c(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }

        public static c b(long j, ByteOrder byteOrder) {
            return c(new long[]{j}, byteOrder);
        }

        public static c d(e eVar, ByteOrder byteOrder) {
            return e(new e[]{eVar}, byteOrder);
        }

        c(int i, int i2, long j, byte[] bArr) {
            this.f1409a = i;
            this.f1410b = i2;
            this.f1411c = j;
            this.f1412d = bArr;
        }

        public static c a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(b.o0);
            return new c(2, bytes.length, bytes);
        }

        public static c c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b.W[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j : jArr) {
                byteBufferWrap.putInt((int) j);
            }
            return new c(4, jArr.length, byteBufferWrap.array());
        }

        public static c e(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b.W[5] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f1417a);
                byteBufferWrap.putInt((int) eVar.f1418b);
            }
            return new c(5, eVarArr.length, byteBufferWrap.array());
        }

        public static c g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b.W[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putShort((short) i);
            }
            return new c(3, iArr.length, byteBufferWrap.array());
        }

        /* JADX WARN: Code duplicated, block: B:183:0x019e */
        /* JADX WARN: Not initialized variable reg: 3, insn: 0x019b: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:409), block:B:151:0x019b */
        Object k(ByteOrder byteOrder) throws Throwable {
            Throwable th;
            IOException e;
            C0023b c0023b;
            InputStream inputStream;
            byte b2;
            byte b3;
            byte[] bArr;
            InputStream inputStream2 = null;
            try {
                try {
                    c0023b = new C0023b(this.f1412d);
                    try {
                        c0023b.c(byteOrder);
                        int length = 0;
                        boolean z2 = true;
                        switch (this.f1409a) {
                            case 1:
                            case 6:
                                byte[] bArr2 = this.f1412d;
                                if (bArr2.length != 1 || (b2 = bArr2[0]) < 0 || b2 > 1) {
                                    String str = new String(bArr2, b.o0);
                                    try {
                                        c0023b.close();
                                        break;
                                    } catch (IOException e2) {
                                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b2 + 48)});
                                try {
                                    c0023b.close();
                                    break;
                                } catch (IOException e3) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (this.f1410b >= b.X.length) {
                                    int i = 0;
                                    while (true) {
                                        bArr = b.X;
                                        if (i < bArr.length) {
                                            if (this.f1412d[i] != bArr[i]) {
                                                z2 = false;
                                            } else {
                                                i++;
                                            }
                                        }
                                    }
                                    if (z2) {
                                        length = bArr.length;
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                while (length < this.f1410b && (b3 = this.f1412d[length]) != 0) {
                                    if (b3 >= 32) {
                                        sb.append((char) b3);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                String string = sb.toString();
                                try {
                                    c0023b.close();
                                    break;
                                } catch (IOException e4) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                }
                                return string;
                            case 3:
                                int[] iArr = new int[this.f1410b];
                                while (length < this.f1410b) {
                                    iArr[length] = c0023b.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    c0023b.close();
                                    break;
                                } catch (IOException e5) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                                }
                                return iArr;
                            case 4:
                                long[] jArr = new long[this.f1410b];
                                while (length < this.f1410b) {
                                    jArr[length] = c0023b.b();
                                    length++;
                                }
                                try {
                                    c0023b.close();
                                    break;
                                } catch (IOException e6) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                }
                                return jArr;
                            case 5:
                                e[] eVarArr = new e[this.f1410b];
                                while (length < this.f1410b) {
                                    eVarArr[length] = new e(c0023b.b(), c0023b.b());
                                    length++;
                                }
                                try {
                                    c0023b.close();
                                    break;
                                } catch (IOException e7) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                }
                                return eVarArr;
                            case 8:
                                int[] iArr2 = new int[this.f1410b];
                                while (length < this.f1410b) {
                                    iArr2[length] = c0023b.readShort();
                                    length++;
                                }
                                try {
                                    c0023b.close();
                                    break;
                                } catch (IOException e8) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                                }
                                return iArr2;
                            case 9:
                                int[] iArr3 = new int[this.f1410b];
                                while (length < this.f1410b) {
                                    iArr3[length] = c0023b.readInt();
                                    length++;
                                }
                                try {
                                    c0023b.close();
                                    break;
                                } catch (IOException e9) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                }
                                return iArr3;
                            case 10:
                                e[] eVarArr2 = new e[this.f1410b];
                                while (length < this.f1410b) {
                                    eVarArr2[length] = new e(c0023b.readInt(), c0023b.readInt());
                                    length++;
                                }
                                try {
                                    c0023b.close();
                                    break;
                                } catch (IOException e10) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                }
                                return eVarArr2;
                            case 11:
                                double[] dArr = new double[this.f1410b];
                                while (length < this.f1410b) {
                                    dArr[length] = c0023b.readFloat();
                                    length++;
                                }
                                try {
                                    c0023b.close();
                                    break;
                                } catch (IOException e11) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                }
                                return dArr;
                            case 12:
                                double[] dArr2 = new double[this.f1410b];
                                while (length < this.f1410b) {
                                    dArr2[length] = c0023b.readDouble();
                                    length++;
                                }
                                try {
                                    c0023b.close();
                                    break;
                                } catch (IOException e12) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                }
                                return dArr2;
                            default:
                                try {
                                    c0023b.close();
                                    break;
                                } catch (IOException e13) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                }
                                return null;
                        }
                    } catch (IOException e14) {
                        e = e14;
                        Log.w("ExifInterface", "IOException occurred during reading a value", e);
                        if (c0023b != null) {
                            try {
                                c0023b.close();
                            } catch (IOException e15) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e16) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                        }
                    }
                    throw th;
                }
            } catch (IOException e17) {
                e = e17;
                c0023b = null;
            } catch (Throwable th3) {
                th = th3;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e18) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e18);
                    }
                }
                throw th;
            }
        }

        public String toString() {
            return "(" + b.V[this.f1409a] + ", data length:" + this.f1412d.length + ")";
        }

        public static c f(int i, ByteOrder byteOrder) {
            return g(new int[]{i}, byteOrder);
        }

        public double h(ByteOrder byteOrder) throws Throwable {
            Object objK = k(byteOrder);
            if (objK != null) {
                if (objK instanceof String) {
                    return Double.parseDouble((String) objK);
                }
                if (objK instanceof long[]) {
                    long[] jArr = (long[]) objK;
                    if (jArr.length == 1) {
                        return jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (objK instanceof int[]) {
                    int[] iArr = (int[]) objK;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (objK instanceof double[]) {
                    double[] dArr = (double[]) objK;
                    if (dArr.length == 1) {
                        return dArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (objK instanceof e[]) {
                    e[] eVarArr = (e[]) objK;
                    if (eVarArr.length == 1) {
                        return eVarArr[0].a();
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                throw new NumberFormatException("Couldn't find a double value");
            }
            throw new NumberFormatException("NULL can't be converted to a double value");
        }

        public int i(ByteOrder byteOrder) throws Throwable {
            Object objK = k(byteOrder);
            if (objK != null) {
                if (objK instanceof String) {
                    return Integer.parseInt((String) objK);
                }
                if (objK instanceof long[]) {
                    long[] jArr = (long[]) objK;
                    if (jArr.length == 1) {
                        return (int) jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                if (objK instanceof int[]) {
                    int[] iArr = (int[]) objK;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                }
                throw new NumberFormatException("Couldn't find a integer value");
            }
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }

        public String j(ByteOrder byteOrder) throws Throwable {
            Object objK = k(byteOrder);
            if (objK == null) {
                return null;
            }
            if (objK instanceof String) {
                return (String) objK;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (objK instanceof long[]) {
                long[] jArr = (long[]) objK;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objK instanceof int[]) {
                int[] iArr = (int[]) objK;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objK instanceof double[]) {
                double[] dArr = (double[]) objK;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objK instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objK;
            while (i < eVarArr.length) {
                sb.append(eVarArr[i].f1417a);
                sb.append('/');
                sb.append(eVarArr[i].f1418b);
                i++;
                if (i != eVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f1414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1415c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f1416d;

        d(String str, int i, int i2) {
            this.f1414b = str;
            this.f1413a = i;
            this.f1415c = i2;
            this.f1416d = -1;
        }

        boolean a(int i) {
            int i2;
            int i3 = this.f1415c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.f1416d) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((i3 == 9 || i2 == 9) && i == 8) {
                return true;
            }
            return (i3 == 12 || i2 == 12) && i == 11;
        }

        d(String str, int i, int i2, int i3) {
            this.f1414b = str;
            this.f1413a = i;
            this.f1415c = i2;
            this.f1416d = i3;
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f1417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f1418b;

        public double a() {
            double d2 = this.f1417a;
            double d3 = this.f1418b;
            Double.isNaN(d2);
            Double.isNaN(d3);
            return d2 / d3;
        }

        public String toString() {
            return this.f1417a + "/" + this.f1418b;
        }

        e(long j, long j2) {
            if (j2 == 0) {
                this.f1417a = 0L;
                this.f1418b = 1L;
            } else {
                this.f1417a = j;
                this.f1418b = j2;
            }
        }
    }

    private static class f extends C0023b {
        f(byte[] bArr) {
            super(bArr);
            this.f1405a.mark(Integer.MAX_VALUE);
        }

        public void g(long j) throws IOException {
            int i = this.f1407c;
            if (i > j) {
                this.f1407c = 0;
                this.f1405a.reset();
            } else {
                j -= (long) i;
            }
            d((int) j);
        }

        f(InputStream inputStream) {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.f1405a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    public b(InputStream inputStream) {
        this(inputStream, 0);
    }

    private boolean A(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = K;
            if (i >= bArr2.length) {
                int i2 = 0;
                while (true) {
                    byte[] bArr3 = L;
                    if (i2 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[K.length + i2 + 4] != bArr3[i2]) {
                        return false;
                    }
                    i2++;
                }
            } else {
                if (bArr[i] != bArr2[i]) {
                    return false;
                }
                i++;
            }
        }
    }

    private void D() {
        for (int i = 0; i < this.f1394f.length; i++) {
            Log.d("ExifInterface", "The size of tag group[" + i + "]: " + this.f1394f[i].size());
            for (Map.Entry<String, c> entry : this.f1394f[i].entrySet()) {
                c value = entry.getValue();
                Log.d("ExifInterface", "tagName: " + entry.getKey() + ", tagType: " + value.toString() + ", tagValue: '" + value.j(this.f1396h) + "'");
            }
        }
    }

    private static boolean K(int i) {
        return (i == 4 || i == 9 || i == 13 || i == 14) ? false : true;
    }

    private void N() throws Throwable {
        L(0, 5);
        L(0, 4);
        L(5, 4);
        c cVar = this.f1394f[1].get("PixelXDimension");
        c cVar2 = this.f1394f[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.f1394f[0].put("ImageWidth", cVar);
            this.f1394f[0].put("ImageLength", cVar2);
        }
        if (this.f1394f[4].isEmpty() && z(this.f1394f[5])) {
            HashMap<String, c>[] mapArr = this.f1394f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (!z(this.f1394f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        H(0, "ThumbnailOrientation", "Orientation");
        H(0, "ThumbnailImageLength", "ImageLength");
        H(0, "ThumbnailImageWidth", "ImageWidth");
        H(5, "ThumbnailOrientation", "Orientation");
        H(5, "ThumbnailImageLength", "ImageLength");
        H(5, "ThumbnailImageWidth", "ImageWidth");
        H(4, "Orientation", "ThumbnailOrientation");
        H(4, "ImageLength", "ThumbnailImageLength");
        H(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private boolean r(byte[] bArr) throws Throwable {
        Throwable th;
        Exception e2;
        long j;
        C0023b c0023b = null;
        try {
            try {
                C0023b c0023b2 = new C0023b(bArr);
                try {
                    long length = c0023b2.readInt();
                    byte[] bArr2 = new byte[4];
                    c0023b2.read(bArr2);
                    if (!Arrays.equals(bArr2, B)) {
                        c0023b2.close();
                        return false;
                    }
                    if (length == 1) {
                        length = c0023b2.readLong();
                        j = 16;
                        if (length < 16) {
                            c0023b2.close();
                            return false;
                        }
                    } else {
                        j = 8;
                    }
                    if (length > bArr.length) {
                        length = bArr.length;
                    }
                    long j2 = length - j;
                    if (j2 < 8) {
                        c0023b2.close();
                        return false;
                    }
                    byte[] bArr3 = new byte[4];
                    boolean z2 = false;
                    boolean z3 = false;
                    for (long j3 = 0; j3 < j2 / 4; j3++) {
                        if (c0023b2.read(bArr3) != 4) {
                            c0023b2.close();
                            return false;
                        }
                        if (j3 != 1) {
                            if (Arrays.equals(bArr3, C)) {
                                z2 = true;
                            } else if (Arrays.equals(bArr3, D)) {
                                z3 = true;
                            }
                            if (z2 && z3) {
                                c0023b2.close();
                                return true;
                            }
                        }
                    }
                    c0023b2.close();
                } catch (Exception e3) {
                    e2 = e3;
                    c0023b = c0023b2;
                    if (u) {
                        Log.d("ExifInterface", "Exception parsing HEIF file type box.", e2);
                    }
                    if (c0023b != null) {
                        c0023b.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c0023b = c0023b2;
                    if (c0023b != null) {
                        c0023b.close();
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e2 = e4;
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static boolean s(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = A;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    private boolean t(byte[] bArr) throws Throwable {
        Throwable th;
        C0023b c0023b = null;
        try {
            C0023b c0023b2 = new C0023b(bArr);
            try {
                ByteOrder byteOrderE = E(c0023b2);
                this.f1396h = byteOrderE;
                c0023b2.c(byteOrderE);
                short s = c0023b2.readShort();
                boolean z2 = s == 20306 || s == 21330;
                c0023b2.close();
                return z2;
            } catch (Exception unused) {
                c0023b = c0023b2;
                if (c0023b != null) {
                    c0023b.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                c0023b = c0023b2;
                if (c0023b != null) {
                    c0023b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean u(byte[] bArr) {
        int i = 0;
        while (true) {
            byte[] bArr2 = G;
            if (i >= bArr2.length) {
                return true;
            }
            if (bArr[i] != bArr2[i]) {
                return false;
            }
            i++;
        }
    }

    private boolean w(byte[] bArr) throws Throwable {
        Throwable th;
        C0023b c0023b = null;
        try {
            C0023b c0023b2 = new C0023b(bArr);
            try {
                ByteOrder byteOrderE = E(c0023b2);
                this.f1396h = byteOrderE;
                c0023b2.c(byteOrderE);
                boolean z2 = c0023b2.readShort() == 85;
                c0023b2.close();
                return z2;
            } catch (Exception unused) {
                c0023b = c0023b2;
                if (c0023b != null) {
                    c0023b.close();
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                c0023b = c0023b2;
                if (c0023b != null) {
                    c0023b.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        Y = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        Z = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        f1384a0 = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        f1385b0 = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        c0 = dVarArr5;
        d0 = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        e0 = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        f0 = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        g0 = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        h0 = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        f1386i0 = dVarArr10;
        j0 = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        k0 = new HashMap[dVarArr10.length];
        f1387l0 = new HashMap[dVarArr10.length];
        m0 = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        n0 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        o0 = charsetForName;
        p0 = "Exif\u0000\u0000".getBytes(charsetForName);
        q0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        T = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        U = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            d[][] dVarArr11 = f1386i0;
            if (i >= dVarArr11.length) {
                HashMap<Integer, Integer> map = n0;
                d[] dVarArr12 = j0;
                map.put(Integer.valueOf(dVarArr12[0].f1413a), 5);
                map.put(Integer.valueOf(dVarArr12[1].f1413a), 1);
                map.put(Integer.valueOf(dVarArr12[2].f1413a), 2);
                map.put(Integer.valueOf(dVarArr12[3].f1413a), 3);
                map.put(Integer.valueOf(dVarArr12[4].f1413a), 7);
                map.put(Integer.valueOf(dVarArr12[5].f1413a), 8);
                r0 = Pattern.compile(".*[1-9].*");
                s0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                t0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                u0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            k0[i] = new HashMap<>();
            f1387l0[i] = new HashMap<>();
            for (d dVar : dVarArr11[i]) {
                k0[i].put(Integer.valueOf(dVar.f1413a), dVar);
                f1387l0[i].put(dVar.f1414b, dVar);
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069 */
    public b(InputStream inputStream, int i) {
        d[][] dVarArr = f1386i0;
        this.f1394f = new HashMap[dVarArr.length];
        this.f1395g = new HashSet(dVarArr.length);
        this.f1396h = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        this.f1390a = null;
        if (i == 1) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, p0.length);
            if (!q(bufferedInputStream)) {
                Log.w("ExifInterface", "Given data does not follow the structure of an Exif-only data.");
                return;
            }
            this.e = true;
            this.f1392c = null;
            this.f1391b = null;
            inputStream = bufferedInputStream;
        } else if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f1392c = (AssetManager.AssetInputStream) inputStream;
            this.f1391b = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            if (x(fileInputStream.getFD())) {
                this.f1392c = null;
                this.f1391b = fileInputStream.getFD();
            } else {
                this.f1392c = null;
                this.f1391b = null;
            }
        } else {
            this.f1392c = null;
            this.f1391b = null;
        }
        B(inputStream);
    }

    private void B(InputStream inputStream) {
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i = 0; i < f1386i0.length; i++) {
            try {
                try {
                    this.f1394f[i] = new HashMap<>();
                } catch (Throwable th) {
                    a();
                    if (u) {
                        D();
                    }
                    throw th;
                }
            } catch (IOException | UnsupportedOperationException e2) {
                boolean z2 = u;
                if (z2) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e2);
                }
                a();
                if (!z2) {
                    return;
                }
            }
        }
        if (!this.e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.f1393d = g(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (K(this.f1393d)) {
            f fVar = new f(inputStream);
            if (this.e) {
                m(fVar);
            } else {
                int i2 = this.f1393d;
                if (i2 == 12) {
                    e(fVar);
                } else if (i2 == 7) {
                    h(fVar);
                } else if (i2 == 10) {
                    l(fVar);
                } else {
                    k(fVar);
                }
            }
            fVar.g(this.p);
            J(fVar);
        } else {
            C0023b c0023b = new C0023b(inputStream);
            int i3 = this.f1393d;
            if (i3 == 4) {
                f(c0023b, 0, 0);
            } else if (i3 == 13) {
                i(c0023b);
            } else if (i3 == 9) {
                j(c0023b);
            } else if (i3 == 14) {
                n(c0023b);
            }
        }
        a();
        if (!u) {
            return;
        }
        D();
    }

    private void F(byte[] bArr, int i) throws IOException {
        f fVar = new f(bArr);
        C(fVar);
        G(fVar, i);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ea */
    /* JADX WARN: Code duplicated, block: B:104:0x02f8 */
    /* JADX WARN: Code duplicated, block: B:106:0x0303 */
    /* JADX WARN: Code duplicated, block: B:115:0x0330 */
    /* JADX WARN: Code duplicated, block: B:139:0x0333 */
    /* JADX WARN: Code duplicated, block: B:46:0x013b */
    /* JADX WARN: Code duplicated, block: B:47:0x0143 */
    /* JADX WARN: Code duplicated, block: B:49:0x014a */
    /* JADX WARN: Code duplicated, block: B:51:0x0152 */
    /* JADX WARN: Code duplicated, block: B:52:0x016a */
    /* JADX WARN: Code duplicated, block: B:55:0x0171 */
    /* JADX WARN: Code duplicated, block: B:57:0x017c */
    /* JADX WARN: Code duplicated, block: B:58:0x017f */
    /* JADX WARN: Code duplicated, block: B:60:0x0182 */
    /* JADX WARN: Code duplicated, block: B:63:0x01ca */
    /* JADX WARN: Code duplicated, block: B:65:0x01d3 */
    /* JADX WARN: Code duplicated, block: B:68:0x01e9 */
    /* JADX WARN: Code duplicated, block: B:69:0x020a */
    /* JADX WARN: Code duplicated, block: B:72:0x0210 */
    /* JADX WARN: Code duplicated, block: B:74:0x0213 */
    /* JADX WARN: Code duplicated, block: B:76:0x0216 */
    /* JADX WARN: Code duplicated, block: B:77:0x0218 */
    /* JADX WARN: Code duplicated, block: B:79:0x021c */
    /* JADX WARN: Code duplicated, block: B:83:0x0228 */
    /* JADX WARN: Code duplicated, block: B:84:0x022d */
    /* JADX WARN: Code duplicated, block: B:85:0x0232 */
    /* JADX WARN: Code duplicated, block: B:88:0x0239 */
    /* JADX WARN: Code duplicated, block: B:91:0x0258 */
    /* JADX WARN: Code duplicated, block: B:93:0x0265 */
    /* JADX WARN: Code duplicated, block: B:94:0x0270 */
    /* JADX WARN: Code duplicated, block: B:95:0x0272 */
    /* JADX WARN: Code duplicated, block: B:96:0x0297 */
    /* JADX WARN: Code duplicated, block: B:97:0x0299 */
    /* JADX WARN: Code duplicated, block: B:99:0x02b5 */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0152, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01e9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x0272, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x0299, please report this as an issue */
    private void G(f fVar, int i) throws IOException {
        String str;
        short s;
        long j;
        boolean z2;
        Integer num;
        String str2;
        long j2;
        int unsignedShort;
        long jB;
        int i2;
        this.f1395g.add(Integer.valueOf(fVar.f1407c));
        short s2 = fVar.readShort();
        String str3 = "ExifInterface";
        if (u) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s2));
        }
        if (s2 <= 0) {
            return;
        }
        char c2 = 0;
        short s3 = 0;
        while (s3 < s2) {
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i3 = fVar.readInt();
            long jA = ((long) fVar.a()) + 4;
            d dVar = k0[i].get(Integer.valueOf(unsignedShort2));
            boolean z3 = u;
            if (z3) {
                Object[] objArr = new Object[5];
                objArr[c2] = Integer.valueOf(i);
                objArr[1] = Integer.valueOf(unsignedShort2);
                objArr[2] = dVar != null ? dVar.f1414b : null;
                objArr[3] = Integer.valueOf(unsignedShort3);
                objArr[4] = Integer.valueOf(i3);
                Log.d(str3, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", objArr));
            }
            if (dVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = W;
                    if (unsignedShort3 < iArr.length) {
                        if (dVar.a(unsignedShort3)) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = dVar.f1415c;
                            }
                            str = str3;
                            s = s3;
                            j = ((long) i3) * ((long) iArr[unsignedShort3]);
                            if (j < 0 || j > 2147483647L) {
                                if (z3) {
                                    Log.d(str, "Skip the tag entry since the number of components is invalid: " + i3);
                                }
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else if (z3) {
                            Log.d(str3, "Skip the tag entry since data format (" + V[unsignedShort3] + ") is unexpected for tag: " + dVar.f1414b);
                        }
                    }
                    if (z2) {
                        if (j > 4) {
                            i2 = fVar.readInt();
                            if (z3) {
                                Log.d(str, "seek to data offset: " + i2);
                            }
                            if (this.f1393d == 7) {
                                if ("MakerNote".equals(dVar.f1414b)) {
                                    this.q = i2;
                                } else if (i != 6 && "ThumbnailImage".equals(dVar.f1414b)) {
                                    this.f1399r = i2;
                                    this.s = i3;
                                    c cVarF = c.f(6, this.f1396h);
                                    c cVarB = c.b(this.f1399r, this.f1396h);
                                    c cVarB2 = c.b(this.s, this.f1396h);
                                    this.f1394f[4].put("Compression", cVarF);
                                    this.f1394f[4].put("JPEGInterchangeFormat", cVarB);
                                    this.f1394f[4].put("JPEGInterchangeFormatLength", cVarB2);
                                }
                            }
                            fVar.g(i2);
                        } else {
                            jA = jA;
                            str = str;
                            i3 = i3;
                        }
                        num = n0.get(Integer.valueOf(unsignedShort2));
                        if (z3) {
                            str2 = str;
                            Log.d(str2, "nextIfdType: " + num + " byteCount: " + j);
                        } else {
                            str2 = str;
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    jB = fVar.b();
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = fVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = fVar.readInt();
                                } else {
                                    jB = -1;
                                }
                                if (z3) {
                                    Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(jB), dVar.f1414b));
                                }
                                if (jB > 0) {
                                    if (!this.f1395g.contains(Integer.valueOf((int) jB))) {
                                        fVar.g(jB);
                                        G(fVar, num.intValue());
                                    } else if (z3) {
                                        Log.d(str2, "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jB + ")");
                                    }
                                } else if (z3) {
                                    Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jB);
                                }
                                fVar.g(jA);
                            } else {
                                unsignedShort = fVar.readUnsignedShort();
                            }
                            jB = unsignedShort;
                            if (z3) {
                                Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(jB), dVar.f1414b));
                            }
                            if (jB > 0) {
                                if (!this.f1395g.contains(Integer.valueOf((int) jB))) {
                                    fVar.g(jB);
                                    G(fVar, num.intValue());
                                } else if (z3) {
                                    Log.d(str2, "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jB + ")");
                                }
                            } else if (z3) {
                                Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jB);
                            }
                            fVar.g(jA);
                        } else {
                            j2 = jA;
                            int iA = fVar.a() + this.p;
                            byte[] bArr = new byte[(int) j];
                            fVar.readFully(bArr);
                            c cVar = new c(unsignedShort3, i3, iA, bArr);
                            this.f1394f[i].put(dVar.f1414b, cVar);
                            if ("DNGVersion".equals(dVar.f1414b)) {
                                this.f1393d = 3;
                            }
                            if (((!"Make".equals(dVar.f1414b) || "Model".equals(dVar.f1414b)) && cVar.j(this.f1396h).contains("PENTAX")) || ("Compression".equals(dVar.f1414b) && cVar.i(this.f1396h) == 65535)) {
                                this.f1393d = 8;
                            }
                            if (fVar.a() != j2) {
                                fVar.g(j2);
                            }
                        }
                    } else {
                        fVar.g(jA);
                        s2 = s2;
                        str2 = str;
                    }
                    s3 = (short) (s + 1);
                    str3 = str2;
                    s2 = s2;
                    c2 = 0;
                }
                str = str3;
                s = s3;
                if (z3) {
                    Log.d(str, "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j = 0;
                z2 = false;
                if (z2) {
                    fVar.g(jA);
                    s2 = s2;
                    str2 = str;
                } else {
                    if (j > 4) {
                        i2 = fVar.readInt();
                        if (z3) {
                            Log.d(str, "seek to data offset: " + i2);
                        }
                        if (this.f1393d == 7) {
                            if ("MakerNote".equals(dVar.f1414b)) {
                                this.q = i2;
                            } else if (i != 6) {
                            }
                        }
                        fVar.g(i2);
                    } else {
                        jA = jA;
                        str = str;
                        i3 = i3;
                    }
                    num = n0.get(Integer.valueOf(unsignedShort2));
                    if (z3) {
                        str2 = str;
                        Log.d(str2, "nextIfdType: " + num + " byteCount: " + j);
                    } else {
                        str2 = str;
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                jB = fVar.b();
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = fVar.readInt();
                            } else {
                                unsignedShort = fVar.readShort();
                            }
                            if (z3) {
                                Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(jB), dVar.f1414b));
                            }
                            if (jB > 0) {
                                if (!this.f1395g.contains(Integer.valueOf((int) jB))) {
                                    fVar.g(jB);
                                    G(fVar, num.intValue());
                                } else if (z3) {
                                    Log.d(str2, "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jB + ")");
                                }
                            } else if (z3) {
                                Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jB);
                            }
                            fVar.g(jA);
                        } else {
                            unsignedShort = fVar.readUnsignedShort();
                        }
                        jB = unsignedShort;
                        if (z3) {
                            Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(jB), dVar.f1414b));
                        }
                        if (jB > 0) {
                            if (!this.f1395g.contains(Integer.valueOf((int) jB))) {
                                fVar.g(jB);
                                G(fVar, num.intValue());
                            } else if (z3) {
                                Log.d(str2, "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jB + ")");
                            }
                        } else if (z3) {
                            Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jB);
                        }
                        fVar.g(jA);
                    } else {
                        j2 = jA;
                        int iA2 = fVar.a() + this.p;
                        byte[] bArr2 = new byte[(int) j];
                        fVar.readFully(bArr2);
                        c cVar2 = new c(unsignedShort3, i3, iA2, bArr2);
                        this.f1394f[i].put(dVar.f1414b, cVar2);
                        if ("DNGVersion".equals(dVar.f1414b)) {
                            this.f1393d = 3;
                        }
                        if (!"Make".equals(dVar.f1414b)) {
                        }
                        this.f1393d = 8;
                        if (fVar.a() != j2) {
                            fVar.g(j2);
                        }
                    }
                }
                s3 = (short) (s + 1);
                str3 = str2;
                s2 = s2;
                c2 = 0;
            } else if (z3) {
                Log.d(str3, "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            str = str3;
            s = s3;
            j = 0;
            z2 = false;
            if (z2) {
                fVar.g(jA);
                s2 = s2;
                str2 = str;
            } else {
                if (j > 4) {
                    i2 = fVar.readInt();
                    if (z3) {
                        Log.d(str, "seek to data offset: " + i2);
                    }
                    if (this.f1393d == 7) {
                        if ("MakerNote".equals(dVar.f1414b)) {
                            this.q = i2;
                        } else if (i != 6) {
                        }
                    }
                    fVar.g(i2);
                } else {
                    jA = jA;
                    str = str;
                    i3 = i3;
                }
                num = n0.get(Integer.valueOf(unsignedShort2));
                if (z3) {
                    str2 = str;
                    Log.d(str2, "nextIfdType: " + num + " byteCount: " + j);
                } else {
                    str2 = str;
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            jB = fVar.b();
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = fVar.readInt();
                        } else {
                            unsignedShort = fVar.readShort();
                        }
                        if (z3) {
                            Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(jB), dVar.f1414b));
                        }
                        if (jB > 0) {
                            if (!this.f1395g.contains(Integer.valueOf((int) jB))) {
                                fVar.g(jB);
                                G(fVar, num.intValue());
                            } else if (z3) {
                                Log.d(str2, "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jB + ")");
                            }
                        } else if (z3) {
                            Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jB);
                        }
                        fVar.g(jA);
                    } else {
                        unsignedShort = fVar.readUnsignedShort();
                    }
                    jB = unsignedShort;
                    if (z3) {
                        Log.d(str2, String.format("Offset: %d, tagName: %s", Long.valueOf(jB), dVar.f1414b));
                    }
                    if (jB > 0) {
                        if (!this.f1395g.contains(Integer.valueOf((int) jB))) {
                            fVar.g(jB);
                            G(fVar, num.intValue());
                        } else if (z3) {
                            Log.d(str2, "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + jB + ")");
                        }
                    } else if (z3) {
                        Log.d(str2, "Skip jump into the IFD since its offset is invalid: " + jB);
                    }
                    fVar.g(jA);
                } else {
                    j2 = jA;
                    int iA3 = fVar.a() + this.p;
                    byte[] bArr3 = new byte[(int) j];
                    fVar.readFully(bArr3);
                    c cVar3 = new c(unsignedShort3, i3, iA3, bArr3);
                    this.f1394f[i].put(dVar.f1414b, cVar3);
                    if ("DNGVersion".equals(dVar.f1414b)) {
                        this.f1393d = 3;
                    }
                    if (!"Make".equals(dVar.f1414b)) {
                    }
                    this.f1393d = 8;
                    if (fVar.a() != j2) {
                        fVar.g(j2);
                    }
                }
            }
            s3 = (short) (s + 1);
            str3 = str2;
            s2 = s2;
            c2 = 0;
        }
        String str4 = str3;
        int i4 = fVar.readInt();
        boolean z5 = u;
        if (z5) {
            Log.d(str4, String.format("nextIfdOffset: %d", Integer.valueOf(i4)));
        }
        long j3 = i4;
        if (j3 <= 0) {
            if (z5) {
                Log.d(str4, "Stop reading file since a wrong offset may cause an infinite loop: " + i4);
                return;
            }
            return;
        }
        if (this.f1395g.contains(Integer.valueOf(i4))) {
            if (z5) {
                Log.d(str4, "Stop reading file since re-reading an IFD may cause an infinite loop: " + i4);
                return;
            }
            return;
        }
        fVar.g(j3);
        if (this.f1394f[4].isEmpty()) {
            G(fVar, 4);
        } else if (this.f1394f[5].isEmpty()) {
            G(fVar, 5);
        }
    }

    private void H(int i, String str, String str2) {
        if (this.f1394f[i].isEmpty() || this.f1394f[i].get(str) == null) {
            return;
        }
        HashMap<String, c> map = this.f1394f[i];
        map.put(str2, map.get(str));
        this.f1394f[i].remove(str);
    }

    private void I(f fVar, int i) throws Throwable {
        c cVar = this.f1394f[i].get("ImageLength");
        c cVar2 = this.f1394f[i].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            c cVar3 = this.f1394f[i].get("JPEGInterchangeFormat");
            c cVar4 = this.f1394f[i].get("JPEGInterchangeFormatLength");
            if (cVar3 == null || cVar4 == null) {
                return;
            }
            int i2 = cVar3.i(this.f1396h);
            int i3 = cVar3.i(this.f1396h);
            fVar.g(i2);
            byte[] bArr = new byte[i3];
            fVar.read(bArr);
            f(new C0023b(bArr), i2, i);
        }
    }

    private void J(C0023b c0023b) throws Throwable {
        HashMap<String, c> map = this.f1394f[4];
        c cVar = map.get("Compression");
        if (cVar == null) {
            this.f1398o = 6;
            o(c0023b, map);
            return;
        }
        int i = cVar.i(this.f1396h);
        this.f1398o = i;
        if (i != 1) {
            if (i == 6) {
                o(c0023b, map);
                return;
            } else if (i != 7) {
                return;
            }
        }
        if (y(map)) {
            p(c0023b, map);
        }
    }

    private void L(int i, int i2) throws Throwable {
        if (this.f1394f[i].isEmpty() || this.f1394f[i2].isEmpty()) {
            if (u) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = this.f1394f[i].get("ImageLength");
        c cVar2 = this.f1394f[i].get("ImageWidth");
        c cVar3 = this.f1394f[i2].get("ImageLength");
        c cVar4 = this.f1394f[i2].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (u) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (u) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int i3 = cVar.i(this.f1396h);
        int i4 = cVar2.i(this.f1396h);
        int i5 = cVar3.i(this.f1396h);
        int i6 = cVar4.i(this.f1396h);
        if (i3 >= i5 || i4 >= i6) {
            return;
        }
        HashMap<String, c>[] mapArr = this.f1394f;
        HashMap<String, c> map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    private void M(f fVar, int i) throws Throwable {
        c cVarF;
        c cVarF2;
        c cVar = this.f1394f[i].get("DefaultCropSize");
        c cVar2 = this.f1394f[i].get("SensorTopBorder");
        c cVar3 = this.f1394f[i].get("SensorLeftBorder");
        c cVar4 = this.f1394f[i].get("SensorBottomBorder");
        c cVar5 = this.f1394f[i].get("SensorRightBorder");
        if (cVar == null) {
            if (cVar2 == null || cVar3 == null || cVar4 == null || cVar5 == null) {
                I(fVar, i);
                return;
            }
            int i2 = cVar2.i(this.f1396h);
            int i3 = cVar4.i(this.f1396h);
            int i4 = cVar5.i(this.f1396h);
            int i5 = cVar3.i(this.f1396h);
            if (i3 <= i2 || i4 <= i5) {
                return;
            }
            c cVarF3 = c.f(i3 - i2, this.f1396h);
            c cVarF4 = c.f(i4 - i5, this.f1396h);
            this.f1394f[i].put("ImageLength", cVarF3);
            this.f1394f[i].put("ImageWidth", cVarF4);
            return;
        }
        if (cVar.f1409a == 5) {
            e[] eVarArr = (e[]) cVar.k(this.f1396h);
            if (eVarArr == null || eVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                return;
            }
            cVarF = c.d(eVarArr[0], this.f1396h);
            cVarF2 = c.d(eVarArr[1], this.f1396h);
        } else {
            int[] iArr = (int[]) cVar.k(this.f1396h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            cVarF = c.f(iArr[0], this.f1396h);
            cVarF2 = c.f(iArr[1], this.f1396h);
        }
        this.f1394f[i].put("ImageWidth", cVarF);
        this.f1394f[i].put("ImageLength", cVarF2);
    }

    private void a() {
        String strB = b("DateTimeOriginal");
        if (strB != null && b("DateTime") == null) {
            this.f1394f[0].put("DateTime", c.a(strB));
        }
        if (b("ImageWidth") == null) {
            this.f1394f[0].put("ImageWidth", c.b(0L, this.f1396h));
        }
        if (b("ImageLength") == null) {
            this.f1394f[0].put("ImageLength", c.b(0L, this.f1396h));
        }
        if (b("Orientation") == null) {
            this.f1394f[0].put("Orientation", c.b(0L, this.f1396h));
        }
        if (b("LightSource") == null) {
            this.f1394f[1].put("LightSource", c.b(0L, this.f1396h));
        }
    }

    private c d(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (u) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < f1386i0.length; i++) {
            c cVar = this.f1394f[i].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    private void e(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                androidx.exifinterface.media.c.b.a(mediaMetadataRetriever, new a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f1394f[0].put("ImageWidth", c.f(Integer.parseInt(strExtractMetadata), this.f1396h));
                }
                if (strExtractMetadata2 != null) {
                    this.f1394f[0].put("ImageLength", c.f(Integer.parseInt(strExtractMetadata2), this.f1396h));
                }
                if (strExtractMetadata3 != null) {
                    int i2 = Integer.parseInt(strExtractMetadata3);
                    if (i2 == 90) {
                        i = 6;
                    } else if (i2 != 180) {
                        i = i2 != 270 ? 1 : 8;
                    } else {
                        i = 3;
                    }
                    this.f1394f[0].put("Orientation", c.f(i, this.f1396h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i3 = Integer.parseInt(strExtractMetadata4);
                    int i4 = Integer.parseInt(strExtractMetadata5);
                    if (i4 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.g(i3);
                    byte[] bArr = new byte[6];
                    if (fVar.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i5 = i3 + 6;
                    int i6 = i4 - 6;
                    if (!Arrays.equals(bArr, p0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i6];
                    if (fVar.read(bArr2) != i6) {
                        throw new IOException("Can't read exif");
                    }
                    this.p = i5;
                    F(bArr2, 0);
                }
                if (u) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:36:0x00cc */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:40:0x00e7 */
    /* JADX WARN: Code duplicated, block: B:41:0x00eb */
    /* JADX WARN: Code duplicated, block: B:63:0x0193 */
    /* JADX WARN: Code duplicated, block: B:82:0x019d */
    private void f(C0023b c0023b, int i, int i2) throws Throwable {
        String str;
        String str2;
        String str3 = "ExifInterface";
        if (u) {
            Log.d("ExifInterface", "getJpegAttributes starting with: " + c0023b);
        }
        c0023b.c(ByteOrder.BIG_ENDIAN);
        byte b2 = c0023b.readByte();
        byte b3 = -1;
        if (b2 != -1) {
            throw new IOException("Invalid marker: " + Integer.toHexString(b2 & 255));
        }
        if (c0023b.readByte() != -40) {
            throw new IOException("Invalid marker: " + Integer.toHexString(b2 & 255));
        }
        int i3 = 2;
        int i4 = 2;
        while (true) {
            byte b5 = c0023b.readByte();
            if (b5 != b3) {
                throw new IOException("Invalid marker:" + Integer.toHexString(b5 & 255));
            }
            int i5 = i4 + 1;
            byte b6 = c0023b.readByte();
            boolean z2 = u;
            if (z2) {
                Log.d(str3, "Found JPEG segment indicator: " + Integer.toHexString(b6 & 255));
            }
            int i6 = i5 + 1;
            if (b6 == -39 || b6 == -38) {
                c0023b.c(this.f1396h);
                return;
            }
            int unsignedShort = c0023b.readUnsignedShort() - i3;
            int i7 = i6 + i3;
            if (z2) {
                Log.d(str3, "JPEG segment: " + Integer.toHexString(b6 & 255) + " (length: " + (unsignedShort + 2) + ")");
            }
            if (unsignedShort < 0) {
                throw new IOException("Invalid length");
            }
            if (b6 != -31) {
                if (b6 != -2) {
                    switch (b6) {
                        default:
                            switch (b6) {
                                default:
                                    switch (b6) {
                                        default:
                                            switch (b6) {
                                            }
                                        case -55:
                                        case -54:
                                        case -53:
                                            c0023b.d(1);
                                            HashMap<String, c> map = this.f1394f[i2];
                                            if (i2 != 4) {
                                                str = "ImageLength";
                                            } else {
                                                str = "ThumbnailImageLength";
                                            }
                                            map.put(str, c.b(c0023b.readUnsignedShort(), this.f1396h));
                                            HashMap<String, c> map2 = this.f1394f[i2];
                                            if (i2 != 4) {
                                                str2 = "ImageWidth";
                                            } else {
                                                str2 = "ThumbnailImageWidth";
                                            }
                                            map2.put(str2, c.b(c0023b.readUnsignedShort(), this.f1396h));
                                            unsignedShort -= 5;
                                            break;
                                    }
                                case -59:
                                case -58:
                                case -57:
                                    c0023b.d(1);
                                    HashMap<String, c> map3 = this.f1394f[i2];
                                    if (i2 != 4) {
                                        str = "ImageLength";
                                    } else {
                                        str = "ThumbnailImageLength";
                                    }
                                    map3.put(str, c.b(c0023b.readUnsignedShort(), this.f1396h));
                                    HashMap<String, c> map4 = this.f1394f[i2];
                                    if (i2 != 4) {
                                        str2 = "ImageWidth";
                                    } else {
                                        str2 = "ThumbnailImageWidth";
                                    }
                                    map4.put(str2, c.b(c0023b.readUnsignedShort(), this.f1396h));
                                    unsignedShort -= 5;
                                    break;
                            }
                        case -64:
                        case -63:
                        case -62:
                        case -61:
                            c0023b.d(1);
                            HashMap<String, c> map5 = this.f1394f[i2];
                            if (i2 != 4) {
                                str = "ImageLength";
                            } else {
                                str = "ThumbnailImageLength";
                            }
                            map5.put(str, c.b(c0023b.readUnsignedShort(), this.f1396h));
                            HashMap<String, c> map6 = this.f1394f[i2];
                            if (i2 != 4) {
                                str2 = "ImageWidth";
                            } else {
                                str2 = "ThumbnailImageWidth";
                            }
                            map6.put(str2, c.b(c0023b.readUnsignedShort(), this.f1396h));
                            unsignedShort -= 5;
                            break;
                    }
                    str3 = str3;
                } else {
                    byte[] bArr = new byte[unsignedShort];
                    if (c0023b.read(bArr) != unsignedShort) {
                        throw new IOException("Invalid exif");
                    }
                    if (b("UserComment") == null) {
                        this.f1394f[1].put("UserComment", c.a(new String(bArr, o0)));
                    }
                    str3 = str3;
                }
                if (unsignedShort >= 0) {
                    throw new IOException("Invalid length");
                }
                c0023b.d(unsignedShort);
                i4 = i7 + unsignedShort;
                str3 = str3;
                i3 = 2;
                b3 = -1;
            } else {
                byte[] bArr2 = new byte[unsignedShort];
                c0023b.readFully(bArr2);
                int i8 = i7 + unsignedShort;
                byte[] bArr3 = p0;
                if (androidx.exifinterface.media.c.c(bArr2, bArr3)) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, bArr3.length, unsignedShort);
                    this.p = i + i7 + bArr3.length;
                    F(bArrCopyOfRange, i2);
                    J(new C0023b(bArrCopyOfRange));
                } else {
                    byte[] bArr4 = q0;
                    if (androidx.exifinterface.media.c.c(bArr2, bArr4)) {
                        int length = i7 + bArr4.length;
                        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr2, bArr4.length, unsignedShort);
                        if (b("Xmp") == null) {
                            this.f1394f[0].put("Xmp", new c(1, bArrCopyOfRange2.length, length, bArrCopyOfRange2));
                            this.f1400t = true;
                        }
                    }
                    i7 = i8;
                }
                i7 = i8;
            }
            unsignedShort = 0;
            if (unsignedShort >= 0) {
                throw new IOException("Invalid length");
            }
            c0023b.d(unsignedShort);
            i4 = i7 + unsignedShort;
            str3 = str3;
            i3 = 2;
            b3 = -1;
        }
    }

    private int g(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (s(bArr)) {
            return 4;
        }
        if (v(bArr)) {
            return 9;
        }
        if (r(bArr)) {
            return 12;
        }
        if (t(bArr)) {
            return 7;
        }
        if (w(bArr)) {
            return 10;
        }
        if (u(bArr)) {
            return 13;
        }
        return A(bArr) ? 14 : 0;
    }

    private void i(C0023b c0023b) throws Throwable {
        if (u) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + c0023b);
        }
        c0023b.c(ByteOrder.BIG_ENDIAN);
        byte[] bArr = G;
        c0023b.d(bArr.length);
        int length = bArr.length + 0;
        while (true) {
            try {
                int i = c0023b.readInt();
                int i2 = length + 4;
                byte[] bArr2 = new byte[4];
                if (c0023b.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i3 = i2 + 4;
                if (i3 == 16 && !Arrays.equals(bArr2, I)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, J)) {
                    return;
                }
                if (Arrays.equals(bArr2, H)) {
                    byte[] bArr3 = new byte[i];
                    if (c0023b.read(bArr3) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.c.a(bArr2));
                    }
                    int i4 = c0023b.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i4) {
                        this.p = i3;
                        F(bArr3, 0);
                        N();
                        J(new C0023b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i4 + ", calculated CRC value: " + crc32.getValue());
                }
                int i5 = i + 4;
                c0023b.d(i5);
                length = i3 + i5;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void j(C0023b c0023b) throws Throwable {
        boolean z2 = u;
        if (z2) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + c0023b);
        }
        c0023b.d(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c0023b.read(bArr);
        c0023b.read(bArr2);
        c0023b.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        c0023b.d(i - c0023b.a());
        c0023b.read(bArr4);
        f(new C0023b(bArr4), i, 5);
        c0023b.d(i3 - c0023b.a());
        c0023b.c(ByteOrder.BIG_ENDIAN);
        int i4 = c0023b.readInt();
        if (z2) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i4);
        }
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = c0023b.readUnsignedShort();
            int unsignedShort2 = c0023b.readUnsignedShort();
            if (unsignedShort == d0.f1413a) {
                short s = c0023b.readShort();
                short s2 = c0023b.readShort();
                c cVarF = c.f(s, this.f1396h);
                c cVarF2 = c.f(s2, this.f1396h);
                this.f1394f[0].put("ImageLength", cVarF);
                this.f1394f[0].put("ImageWidth", cVarF2);
                if (u) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s) + ", width: " + ((int) s2));
                    return;
                }
                return;
            }
            c0023b.d(unsignedShort2);
        }
    }

    private void l(f fVar) throws Throwable {
        if (u) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        k(fVar);
        c cVar = this.f1394f[0].get("JpgFromRaw");
        if (cVar != null) {
            f(new C0023b(cVar.f1412d), (int) cVar.f1411c, 5);
        }
        c cVar2 = this.f1394f[0].get("ISO");
        c cVar3 = this.f1394f[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        this.f1394f[1].put("PhotographicSensitivity", cVar2);
    }

    private void m(f fVar) throws IOException {
        byte[] bArr = p0;
        fVar.d(bArr.length);
        byte[] bArr2 = new byte[fVar.available()];
        fVar.readFully(bArr2);
        this.p = bArr.length;
        F(bArr2, 0);
    }

    private void n(C0023b c0023b) throws Throwable {
        if (u) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + c0023b);
        }
        c0023b.c(ByteOrder.LITTLE_ENDIAN);
        c0023b.d(K.length);
        int i = c0023b.readInt() + 8;
        byte[] bArr = L;
        c0023b.d(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (c0023b.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = c0023b.readInt();
                int i3 = length + 4 + 4;
                if (Arrays.equals(M, bArr2)) {
                    byte[] bArr3 = new byte[i2];
                    if (c0023b.read(bArr3) == i2) {
                        this.p = i3;
                        F(bArr3, 0);
                        J(new C0023b(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + androidx.exifinterface.media.c.a(bArr2));
                    }
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                length = i3 + i2;
                if (length == i) {
                    return;
                }
                if (length > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                c0023b.d(i2);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    private void o(C0023b c0023b, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int i = cVar.i(this.f1396h);
        int i2 = cVar2.i(this.f1396h);
        if (this.f1393d == 7) {
            i += this.q;
        }
        if (i > 0 && i2 > 0) {
            this.i = true;
            if (this.f1390a == null && this.f1392c == null && this.f1391b == null) {
                byte[] bArr = new byte[i2];
                c0023b.skip(i);
                c0023b.read(bArr);
                this.n = bArr;
            }
            this.f1397l = i;
            this.m = i2;
        }
        if (u) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + i + ", length: " + i2);
        }
    }

    private void p(C0023b c0023b, HashMap map) {
        c cVar = (c) map.get("StripOffsets");
        c cVar2 = (c) map.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] jArrB = androidx.exifinterface.media.c.b(cVar.k(this.f1396h));
        long[] jArrB2 = androidx.exifinterface.media.c.b(cVar2.k(this.f1396h));
        if (jArrB == null || jArrB.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrB2 == null || jArrB2.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrB.length != jArrB2.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j = 0;
        for (long j2 : jArrB2) {
            j += j2;
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 1;
        this.k = true;
        this.j = true;
        this.i = true;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < jArrB.length) {
            int i6 = (int) jArrB[i3];
            int i7 = (int) jArrB2[i3];
            if (i3 < jArrB.length - i2 && i6 + i7 != jArrB[i3 + 1]) {
                this.k = false;
            }
            int i8 = i6 - i4;
            if (i8 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            long j3 = i8;
            if (c0023b.skip(j3) != j3) {
                Log.d("ExifInterface", "Failed to skip " + i8 + " bytes.");
                return;
            }
            int i9 = i4 + i8;
            byte[] bArr2 = new byte[i7];
            if (c0023b.read(bArr2) != i7) {
                Log.d("ExifInterface", "Failed to read " + i7 + " bytes.");
                return;
            }
            i4 = i9 + i7;
            System.arraycopy(bArr2, 0, bArr, i5, i7);
            i5 += i7;
            i3++;
            i2 = 1;
        }
        this.n = bArr;
        if (this.k) {
            this.f1397l = (int) jArrB[0];
            this.m = i;
        }
    }

    private static boolean q(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = p0;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr3 = p0;
            if (i >= bArr3.length) {
                return true;
            }
            if (bArr2[i] != bArr3[i]) {
                return false;
            }
            i++;
        }
    }

    private boolean v(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i = 0; i < bytes.length; i++) {
            if (bArr[i] != bytes[i]) {
                return false;
            }
        }
        return true;
    }

    private static boolean x(FileDescriptor fileDescriptor) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                androidx.exifinterface.media.c.a.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
                return true;
            } catch (Exception unused) {
                if (u) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
            }
        }
        return false;
    }

    private boolean y(HashMap map) {
        c cVar;
        int i;
        c cVar2 = (c) map.get("BitsPerSample");
        if (cVar2 != null) {
            int[] iArr = (int[]) cVar2.k(this.f1396h);
            int[] iArr2 = x;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f1393d == 3 && (cVar = (c) map.get("PhotometricInterpretation")) != null && (((i = cVar.i(this.f1396h)) == 1 && Arrays.equals(iArr, f1389z)) || (i == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!u) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    private boolean z(HashMap map) {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.i(this.f1396h) <= 512 && cVar2.i(this.f1396h) <= 512;
    }

    public String b(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarD = d(str);
        if (cVarD != null) {
            if (!m0.contains(str)) {
                return cVarD.j(this.f1396h);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = cVarD.f1409a;
                if (i != 5 && i != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + cVarD.f1409a);
                    return null;
                }
                e[] eVarArr = (e[]) cVarD.k(this.f1396h);
                if (eVarArr != null && eVarArr.length == 3) {
                    e eVar = eVarArr[0];
                    e eVar2 = eVarArr[1];
                    e eVar3 = eVarArr[2];
                    return String.format("%02d:%02d:%02d", Integer.valueOf((int) (eVar.f1417a / eVar.f1418b)), Integer.valueOf((int) (eVar2.f1417a / eVar2.f1418b)), Integer.valueOf((int) (eVar3.f1417a / eVar3.f1418b)));
                }
                Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                return null;
            }
            try {
                return Double.toString(cVarD.h(this.f1396h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public int c(String str, int i) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c cVarD = d(str);
        if (cVarD == null) {
            return i;
        }
        try {
            return cVarD.i(this.f1396h);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    private void C(C0023b c0023b) throws IOException {
        ByteOrder byteOrderE = E(c0023b);
        this.f1396h = byteOrderE;
        c0023b.c(byteOrderE);
        int unsignedShort = c0023b.readUnsignedShort();
        int i = this.f1393d;
        if (i != 7 && i != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i2 = c0023b.readInt();
        if (i2 >= 8) {
            int i3 = i2 - 8;
            if (i3 > 0) {
                c0023b.d(i3);
                return;
            }
            return;
        }
        throw new IOException("Invalid first Ifd offset: " + i2);
    }

    private ByteOrder E(C0023b c0023b) throws IOException {
        short s = c0023b.readShort();
        if (s != 18761) {
            if (s == 19789) {
                if (u) {
                    Log.d("ExifInterface", "readExifSegment: Byte Align MM");
                }
                return ByteOrder.BIG_ENDIAN;
            }
            throw new IOException("Invalid byte order: " + Integer.toHexString(s));
        }
        if (u) {
            Log.d("ExifInterface", "readExifSegment: Byte Align II");
        }
        return ByteOrder.LITTLE_ENDIAN;
    }

    private void h(f fVar) throws Throwable {
        int i;
        int i2;
        k(fVar);
        c cVar = this.f1394f[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f1412d);
            fVar2.c(this.f1396h);
            byte[] bArr = E;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.g(0L);
            byte[] bArr3 = F;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.g(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.g(12L);
            }
            G(fVar2, 6);
            c cVar2 = this.f1394f[7].get("PreviewImageStart");
            c cVar3 = this.f1394f[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                this.f1394f[5].put("JPEGInterchangeFormat", cVar2);
                this.f1394f[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = this.f1394f[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.k(this.f1396h);
                if (iArr != null && iArr.length == 4) {
                    int i3 = iArr[2];
                    int i4 = iArr[0];
                    if (i3 > i4 && (i = iArr[3]) > (i2 = iArr[1])) {
                        int i5 = (i3 - i4) + 1;
                        int i6 = (i - i2) + 1;
                        if (i5 < i6) {
                            int i7 = i5 + i6;
                            i6 = i7 - i6;
                            i5 = i7 - i6;
                        }
                        c cVarF = c.f(i5, this.f1396h);
                        c cVarF2 = c.f(i6, this.f1396h);
                        this.f1394f[0].put("ImageWidth", cVarF);
                        this.f1394f[0].put("ImageLength", cVarF2);
                        return;
                    }
                    return;
                }
                Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
            }
        }
    }

    private void k(f fVar) throws Throwable {
        c cVar;
        C(fVar);
        G(fVar, 0);
        M(fVar, 0);
        M(fVar, 5);
        M(fVar, 4);
        N();
        if (this.f1393d == 8 && (cVar = this.f1394f[1].get("MakerNote")) != null) {
            f fVar2 = new f(cVar.f1412d);
            fVar2.c(this.f1396h);
            fVar2.d(6);
            G(fVar2, 9);
            c cVar2 = this.f1394f[9].get("ColorSpace");
            if (cVar2 != null) {
                this.f1394f[1].put("ColorSpace", cVar2);
            }
        }
    }
}
