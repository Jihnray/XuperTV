package we;

import xe.f;
import xe.i;
import xe.j;
import xe.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c {
    private a a;
    private boolean b;
    private boolean c;
    private boolean d;
    private byte e;
    private String f;
    private xe.b h = null;
    private xe.b[] g = new xe.b[3];

    public enum a {
        PURE_ASCII,
        ESC_ASCII,
        HIGHBYTE
    }

    public c(we.a aVar) {
        int i = 0;
        while (true) {
            xe.b[] bVarArr = this.g;
            if (i >= bVarArr.length) {
                e();
                return;
            } else {
                bVarArr[i] = null;
                i++;
            }
        }
    }

    public void a() {
        xe.b[] bVarArr;
        if (this.d) {
            if (this.f != null) {
                this.b = true;
                return;
            }
            if (this.a == a.HIGHBYTE) {
                int i = 0;
                int i2 = 0;
                float f = 0.0f;
                while (true) {
                    bVarArr = this.g;
                    if (i >= bVarArr.length) {
                        break;
                    }
                    float fD = bVarArr[i].d();
                    if (fD > f) {
                        i2 = i;
                        f = fD;
                    }
                    i++;
                }
                if (f > 0.2f) {
                    this.f = bVarArr[i2].c();
                }
            }
        }
    }

    public String b() {
        return this.f;
    }

    public void c(byte[] bArr, int i, int i2) {
        String str;
        if (this.b) {
            return;
        }
        if (i2 > 0) {
            this.d = true;
        }
        int i3 = 0;
        if (this.c) {
            this.c = false;
            if (i2 > 3) {
                int i4 = bArr[i] & 255;
                int i5 = bArr[i + 1] & 255;
                int i6 = bArr[i + 2] & 255;
                int i7 = bArr[i + 3] & 255;
                if (i4 == 0) {
                    if (i5 == 0 && i6 == 254 && i7 == 255) {
                        str = b.f22x;
                    } else if (i5 == 0 && i6 == 255 && i7 == 254) {
                        str = b.B;
                    }
                    this.f = str;
                } else if (i4 != 239) {
                    if (i4 == 254) {
                        if (i5 == 255 && i6 == 0 && i7 == 0) {
                            str = b.A;
                        } else if (i5 == 255) {
                            str = b.f20v;
                        }
                        this.f = str;
                    } else if (i4 == 255) {
                        if (i5 == 254 && i6 == 0 && i7 == 0) {
                            str = b.f23y;
                        } else if (i5 == 254) {
                            str = b.f21w;
                        }
                        this.f = str;
                    }
                } else if (i5 == 187 && i6 == 191) {
                    str = b.f19u;
                    this.f = str;
                }
                if (this.f != null) {
                    this.b = true;
                    return;
                }
            }
        }
        int i8 = i + i2;
        for (int i9 = i; i9 < i8; i9++) {
            byte b = bArr[i9];
            int i10 = b & 255;
            if ((i10 & 128) == 0 || i10 == 160) {
                if (this.a == a.PURE_ASCII && (i10 == 27 || (i10 == 123 && this.e == 126))) {
                    this.a = a.ESC_ASCII;
                }
                this.e = b;
            } else {
                a aVar = this.a;
                a aVar2 = a.HIGHBYTE;
                if (aVar != aVar2) {
                    this.a = aVar2;
                    if (this.h != null) {
                        this.h = null;
                    }
                    xe.b[] bVarArr = this.g;
                    if (bVarArr[0] == null) {
                        bVarArr[0] = new j();
                    }
                    xe.b[] bVarArr2 = this.g;
                    if (bVarArr2[1] == null) {
                        bVarArr2[1] = new k();
                    }
                    xe.b[] bVarArr3 = this.g;
                    if (bVarArr3[2] == null) {
                        bVarArr3[2] = new i();
                    }
                }
            }
        }
        a aVar3 = this.a;
        if (aVar3 == a.ESC_ASCII) {
            if (this.h == null) {
                this.h = new f();
            }
            if (this.h.f(bArr, i, i2) == xe.b.a.FOUND_IT) {
                this.b = true;
                this.f = this.h.c();
                return;
            }
            return;
        }
        if (aVar3 != a.HIGHBYTE) {
            return;
        }
        while (true) {
            xe.b[] bVarArr4 = this.g;
            if (i3 >= bVarArr4.length) {
                return;
            }
            if (bVarArr4[i3].f(bArr, i, i2) == xe.b.a.FOUND_IT) {
                this.b = true;
                this.f = this.g[i3].c();
                return;
            }
            i3++;
        }
    }

    public boolean d() {
        return this.b;
    }

    public void e() {
        int i = 0;
        this.b = false;
        this.c = true;
        this.f = null;
        this.d = false;
        this.a = a.PURE_ASCII;
        this.e = (byte) 0;
        xe.b bVar = this.h;
        if (bVar != null) {
            bVar.i();
        }
        while (true) {
            xe.b[] bVarArr = this.g;
            if (i >= bVarArr.length) {
                return;
            }
            xe.b bVar2 = bVarArr[i];
            if (bVar2 != null) {
                bVar2.i();
            }
            i++;
        }
    }
}
