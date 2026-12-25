package okio;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class o {
    final byte[] a;
    int b;
    int c;
    boolean d;
    boolean e;
    o f;
    o g;

    o() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    final o d() {
        this.d = true;
        return new o(this.a, this.b, this.c, true, false);
    }

    public final void a() {
        o oVar = this.g;
        if (oVar == this) {
            throw new IllegalStateException();
        }
        if (oVar.e) {
            int i = this.c - this.b;
            if (i > (8192 - oVar.c) + (oVar.d ? 0 : oVar.b)) {
                return;
            }
            g(oVar, i);
            b();
            p.a(this);
        }
    }

    @Nullable
    public final o b() {
        o oVar = this.f;
        o oVar2 = oVar != this ? oVar : null;
        o oVar3 = this.g;
        oVar3.f = oVar;
        this.f.g = oVar3;
        this.f = null;
        this.g = null;
        return oVar2;
    }

    public final o c(o oVar) {
        oVar.g = this;
        oVar.f = this.f;
        this.f.g = oVar;
        this.f = oVar;
        return oVar;
    }

    public final o e(int i) {
        o oVarB;
        if (i <= 0 || i > this.c - this.b) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            oVarB = d();
        } else {
            oVarB = p.b();
            System.arraycopy(this.a, this.b, oVarB.a, 0, i);
        }
        oVarB.c = oVarB.b + i;
        this.b += i;
        this.g.c(oVarB);
        return oVarB;
    }

    final o f() {
        return new o((byte[]) this.a.clone(), this.b, this.c, false, true);
    }

    public final void g(o oVar, int i) {
        if (!oVar.e) {
            throw new IllegalArgumentException();
        }
        int i2 = oVar.c;
        if (i2 + i > 8192) {
            if (oVar.d) {
                throw new IllegalArgumentException();
            }
            int i3 = oVar.b;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = oVar.a;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            oVar.c -= oVar.b;
            oVar.b = 0;
        }
        System.arraycopy(this.a, this.b, oVar.a, oVar.c, i);
        oVar.c += i;
        this.b += i;
    }

    o(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }
}
