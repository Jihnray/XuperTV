package i1;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e implements a {
    private static final String u = "e";
    private int[] a;
    private final int[] b;
    private final a.InterfaceC0030a c;
    private ByteBuffer d;
    private byte[] e;
    private short[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f161j;
    private int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f162l;
    private Bitmap m;
    private boolean n;
    private int o;
    private int p;
    private int q;
    private int r;
    private Boolean s;
    private Bitmap.Config t;

    public e(a.InterfaceC0030a interfaceC0030a, c cVar, ByteBuffer byteBuffer, int i8) {
        this(interfaceC0030a);
        r(cVar, byteBuffer, i8);
    }

    private int j(int i8, int i9, int i10) {
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = i8; i16 < this.p + i8; i16++) {
            byte[] bArr = this.f160i;
            if (i16 >= bArr.length || i16 >= i9) {
                break;
            }
            int i17 = this.a[bArr[i16] & 255];
            if (i17 != 0) {
                i11 += (i17 >> 24) & 255;
                i12 += (i17 >> 16) & 255;
                i13 += (i17 >> 8) & 255;
                i14 += i17 & 255;
                i15++;
            }
        }
        int i18 = i8 + i10;
        for (int i19 = i18; i19 < this.p + i18; i19++) {
            byte[] bArr2 = this.f160i;
            if (i19 >= bArr2.length || i19 >= i9) {
                break;
            }
            int i20 = this.a[bArr2[i19] & 255];
            if (i20 != 0) {
                i11 += (i20 >> 24) & 255;
                i12 += (i20 >> 16) & 255;
                i13 += (i20 >> 8) & 255;
                i14 += i20 & 255;
                i15++;
            }
        }
        if (i15 == 0) {
            return 0;
        }
        return ((i11 / i15) << 24) | ((i12 / i15) << 16) | ((i13 / i15) << 8) | (i14 / i15);
    }

    @Override // i1.a
    public synchronized Bitmap a() {
        if (this.f162l.c <= 0 || this.k < 0) {
            String str = u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.f162l.c + ", framePointer=" + this.k);
            }
            this.o = 1;
        }
        int i8 = this.o;
        if (i8 != 1 && i8 != 2) {
            this.o = 0;
            if (this.e == null) {
                this.e = this.c.e(255);
            }
            b bVar = this.f162l.e.get(this.k);
            int i9 = this.k - 1;
            b bVar2 = i9 >= 0 ? this.f162l.e.get(i9) : null;
            int[] iArr = bVar.k;
            if (iArr == null) {
                iArr = this.f162l.a;
            }
            this.a = iArr;
            if (iArr == null) {
                String str2 = u;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.k);
                }
                this.o = 1;
                return null;
            }
            if (bVar.f) {
                System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                int[] iArr2 = this.b;
                this.a = iArr2;
                iArr2[bVar.f150h] = 0;
                if (bVar.f149g == 2 && this.k == 0) {
                    this.s = Boolean.TRUE;
                }
            }
            return s(bVar, bVar2);
        }
        String str3 = u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.o);
        }
        return null;
    }

    @Override // i1.a
    public void clear() {
        this.f162l = null;
        byte[] bArr = this.f160i;
        if (bArr != null) {
            this.c.d(bArr);
        }
        int[] iArr = this.f161j;
        if (iArr != null) {
            this.c.f(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.c.c(bitmap);
        }
        this.m = null;
        this.d = null;
        this.s = null;
        byte[] bArr2 = this.e;
        if (bArr2 != null) {
            this.c.d(bArr2);
        }
    }

    @Override // i1.a
    public void f() {
        this.k = -1;
    }

    public synchronized void r(c cVar, ByteBuffer byteBuffer, int i8) {
        try {
            if (i8 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i8);
            }
            int iHighestOneBit = Integer.highestOneBit(i8);
            this.o = 0;
            this.f162l = cVar;
            this.k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.d.order(ByteOrder.LITTLE_ENDIAN);
            this.n = false;
            Iterator<b> it = cVar.e.iterator();
            while (it.hasNext()) {
                if (it.next().f149g == 3) {
                    this.n = true;
                    break;
                }
            }
            this.p = iHighestOneBit;
            int i9 = cVar.f;
            this.r = i9 / iHighestOneBit;
            int i10 = cVar.f153g;
            this.q = i10 / iHighestOneBit;
            this.f160i = this.c.e(i9 * i10);
            this.f161j = this.c.b(this.r * this.q);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void k(b bVar) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr = this.f161j;
        int i13 = bVar.d;
        int i14 = this.p;
        int i15 = i13 / i14;
        int i16 = bVar.b / i14;
        int i17 = bVar.c / i14;
        int i18 = bVar.a / i14;
        boolean z = this.k == 0;
        int i19 = this.r;
        int i20 = this.q;
        byte[] bArr = this.f160i;
        int[] iArr2 = this.a;
        Boolean bool = this.s;
        int i21 = 8;
        int i22 = 0;
        int i23 = 0;
        int i24 = 1;
        while (i23 < i15) {
            Boolean bool2 = bool;
            if (bVar.e) {
                if (i22 >= i15) {
                    int i25 = i24 + 1;
                    i8 = i15;
                    if (i25 == 2) {
                        i24 = i25;
                        i22 = 4;
                    } else if (i25 == 3) {
                        i24 = i25;
                        i22 = 2;
                        i21 = 4;
                    } else if (i25 != 4) {
                        i24 = i25;
                    } else {
                        i24 = i25;
                        i22 = 1;
                        i21 = 2;
                    }
                } else {
                    i8 = i15;
                }
                i9 = i22 + i21;
            } else {
                i8 = i15;
                i9 = i22;
                i22 = i23;
            }
            int i26 = i22 + i16;
            boolean z2 = i14 == 1;
            if (i26 < i20) {
                int i27 = i26 * i19;
                int i28 = i27 + i18;
                int i29 = i28 + i17;
                int i30 = i27 + i19;
                if (i30 < i29) {
                    i29 = i30;
                }
                i10 = i9;
                int i31 = i23 * i14 * bVar.c;
                if (z2) {
                    int i32 = i28;
                    while (i32 < i29) {
                        int i33 = i16;
                        int i34 = iArr2[bArr[i31] & 255];
                        if (i34 != 0) {
                            iArr[i32] = i34;
                        } else if (z && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i31 += i14;
                        i32++;
                        i16 = i33;
                    }
                } else {
                    i12 = i16;
                    int i35 = ((i29 - i28) * i14) + i31;
                    int i36 = i28;
                    while (true) {
                        i11 = i17;
                        if (i36 < i29) {
                            int iJ = j(i31, i35, bVar.c);
                            if (iJ != 0) {
                                iArr[i36] = iJ;
                            } else if (z && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i31 += i14;
                            i36++;
                            i17 = i11;
                        }
                    }
                }
                bool = bool2;
                i23++;
                i16 = i12;
                i15 = i8;
                i17 = i11;
                i22 = i10;
            } else {
                i10 = i9;
            }
            i12 = i16;
            i11 = i17;
            bool = bool2;
            i23++;
            i16 = i12;
            i15 = i8;
            i17 = i11;
            i22 = i10;
        }
        Boolean bool3 = bool;
        if (this.s == null) {
            this.s = Boolean.valueOf(bool3 == null ? false : bool3.booleanValue());
        }
    }

    private void l(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.f161j;
        int i8 = bVar2.d;
        int i9 = bVar2.b;
        int i10 = bVar2.c;
        int i11 = bVar2.a;
        boolean z = this.k == 0;
        int i12 = this.r;
        byte[] bArr = this.f160i;
        int[] iArr2 = this.a;
        int i13 = 0;
        byte b = -1;
        while (i13 < i8) {
            int i14 = (i13 + i9) * i12;
            int i15 = i14 + i11;
            int i16 = i15 + i10;
            int i17 = i14 + i12;
            if (i17 < i16) {
                i16 = i17;
            }
            int i18 = bVar2.c * i13;
            int i19 = i15;
            while (i19 < i16) {
                byte b2 = bArr[i18];
                int i20 = i8;
                int i21 = b2 & 255;
                if (i21 != b) {
                    int i22 = iArr2[i21];
                    if (i22 != 0) {
                        iArr[i19] = i22;
                    } else {
                        b = b2;
                    }
                }
                i18++;
                i19++;
                i8 = i20;
            }
            i13++;
            bVar2 = bVar;
        }
        Boolean bool = this.s;
        this.s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.s == null && z && b != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    private void m(b bVar) {
        int i8;
        int i9;
        short s;
        this = this;
        if (bVar != null) {
            this.d.position(bVar.f152j);
        }
        if (bVar == null) {
            c cVar = this.f162l;
            i8 = cVar.f;
            i9 = cVar.f153g;
        } else {
            i8 = bVar.c;
            i9 = bVar.d;
        }
        int i10 = i8 * i9;
        byte[] bArr = this.f160i;
        if (bArr == null || bArr.length < i10) {
            this.f160i = this.c.e(i10);
        }
        byte[] bArr2 = this.f160i;
        if (this.f == null) {
            this.f = new short[4096];
        }
        short[] sArr = this.f;
        if (this.f158g == null) {
            this.f158g = new byte[4096];
        }
        byte[] bArr3 = this.f158g;
        if (this.f159h == null) {
            this.f159h = new byte[4097];
        }
        byte[] bArr4 = this.f159h;
        int iQ = q();
        int i11 = 1 << iQ;
        int i12 = i11 + 1;
        int i13 = i11 + 2;
        int i14 = iQ + 1;
        int i15 = (1 << i14) - 1;
        int i16 = 0;
        for (int i17 = 0; i17 < i11; i17++) {
            sArr[i17] = 0;
            bArr3[i17] = (byte) i17;
        }
        byte[] bArr5 = this.e;
        int i18 = i14;
        int i19 = i13;
        int i20 = i15;
        int iP = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = -1;
        int i26 = 0;
        int i27 = 0;
        while (i16 < i10) {
            if (iP == 0) {
                iP = p();
                if (iP <= 0) {
                    this.o = 3;
                    break;
                }
                i21 = 0;
            }
            i23 += (bArr5[i21] & 255) << i22;
            i21++;
            iP--;
            int i28 = i22 + 8;
            i19 = i19;
            i18 = i18;
            i25 = i25;
            int i29 = i14;
            i26 = i26;
            while (true) {
                if (i28 < i18) {
                    i22 = i28;
                    break;
                }
                int i30 = i13;
                int i31 = i23 & i20;
                i23 >>= i18;
                i28 -= i18;
                if (i31 == i11) {
                    i20 = i15;
                    i18 = i29;
                    i19 = i30;
                    i25 = -1;
                } else {
                    if (i31 == i12) {
                        i22 = i28;
                        i13 = i30;
                        break;
                    }
                    if (i25 == -1) {
                        bArr2[i24] = bArr3[i31];
                        i24++;
                        i16++;
                        i25 = i31;
                        i26 = i25;
                        i28 = i28;
                    } else {
                        if (i31 >= i19) {
                            bArr4[i27] = (byte) i26;
                            i27++;
                            s = i25;
                        } else {
                            s = i31;
                        }
                        while (s >= i11) {
                            bArr4[i27] = bArr3[s];
                            i27++;
                            s = sArr[s];
                        }
                        i26 = bArr3[s] & 255;
                        byte b = (byte) i26;
                        bArr2[i24] = b;
                        while (true) {
                            i24++;
                            i16++;
                            if (i27 <= 0) {
                                break;
                            }
                            i27--;
                            bArr2[i24] = bArr4[i27];
                        }
                        byte[] bArr6 = bArr4;
                        if (i19 < 4096) {
                            sArr[i19] = (short) i25;
                            bArr3[i19] = b;
                            i19++;
                            if ((i19 & i20) == 0 && i19 < 4096) {
                                i18++;
                                i20 += i19;
                            }
                        }
                        i25 = i31;
                        i28 = i28;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i24, i10, (byte) 0);
    }

    private Bitmap o() {
        Boolean bool = this.s;
        Bitmap bitmapA = this.c.a(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        bitmapA.setHasAlpha(true);
        return bitmapA;
    }

    private int q() {
        return this.d.get() & 255;
    }

    private Bitmap s(b bVar, b bVar2) {
        int i8;
        int i9;
        Bitmap bitmap;
        int[] iArr = this.f161j;
        int i10 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.m;
            if (bitmap2 != null) {
                this.c.c(bitmap2);
            }
            this.m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.f149g == 3 && this.m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i9 = bVar2.f149g) > 0) {
            if (i9 == 2) {
                if (!bVar.f) {
                    c cVar = this.f162l;
                    int i11 = cVar.f157l;
                    if (bVar.k == null || cVar.f156j != bVar.f150h) {
                        i10 = i11;
                    }
                }
                int i12 = bVar2.d;
                int i13 = this.p;
                int i14 = i12 / i13;
                int i15 = bVar2.b / i13;
                int i16 = bVar2.c / i13;
                int i17 = bVar2.a / i13;
                int i18 = this.r;
                int i19 = (i15 * i18) + i17;
                int i20 = (i14 * i18) + i19;
                while (i19 < i20) {
                    int i21 = i19 + i16;
                    for (int i22 = i19; i22 < i21; i22++) {
                        iArr[i22] = i10;
                    }
                    i19 += this.r;
                }
            } else if (i9 == 3 && (bitmap = this.m) != null) {
                int i23 = this.r;
                bitmap.getPixels(iArr, 0, i23, 0, 0, i23, this.q);
            }
        }
        m(bVar);
        if (bVar.e || this.p != 1) {
            k(bVar);
        } else {
            l(bVar);
        }
        if (this.n && ((i8 = bVar.f149g) == 0 || i8 == 1)) {
            if (this.m == null) {
                this.m = o();
            }
            Bitmap bitmap3 = this.m;
            int i24 = this.r;
            bitmap3.setPixels(iArr, 0, i24, 0, 0, i24, this.q);
        }
        Bitmap bitmapO = o();
        int i25 = this.r;
        bitmapO.setPixels(iArr, 0, i25, 0, 0, i25, this.q);
        return bitmapO;
    }

    @Override // i1.a
    public void b() {
        this.k = (this.k + 1) % this.f162l.c;
    }

    @Override // i1.a
    public int c() {
        return this.f162l.c;
    }

    @Override // i1.a
    public int d() {
        int i8;
        if (this.f162l.c <= 0 || (i8 = this.k) < 0) {
            return 0;
        }
        return n(i8);
    }

    @Override // i1.a
    public void e(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    @Override // i1.a
    public int g() {
        return this.k;
    }

    @Override // i1.a
    public ByteBuffer getData() {
        return this.d;
    }

    @Override // i1.a
    public int h() {
        return this.d.limit() + this.f160i.length + (this.f161j.length * 4);
    }

    @Override // i1.a
    public int i() {
        int i8 = this.f162l.m;
        if (i8 == -1) {
            return 1;
        }
        if (i8 == 0) {
            return 0;
        }
        return i8 + 1;
    }

    public int n(int i8) {
        if (i8 >= 0) {
            c cVar = this.f162l;
            if (i8 < cVar.c) {
                return cVar.e.get(i8).f151i;
            }
        }
        return -1;
    }

    public e(a.InterfaceC0030a interfaceC0030a) {
        this.b = new int[256];
        this.t = Bitmap.Config.ARGB_8888;
        this.c = interfaceC0030a;
        this.f162l = new c();
    }

    private int p() {
        int iQ = q();
        if (iQ <= 0) {
            return iQ;
        }
        ByteBuffer byteBuffer = this.d;
        byteBuffer.get(this.e, 0, Math.min(iQ, byteBuffer.remaining()));
        return iQ;
    }
}
