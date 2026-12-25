package n;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j extends f {
    protected f[] v0 = new f[4];
    protected int w0 = 0;

    public void J0() {
        this.w0 = 0;
    }

    public void I0(f fVar) {
        int i = this.w0 + 1;
        f[] fVarArr = this.v0;
        if (i > fVarArr.length) {
            this.v0 = (f[]) Arrays.copyOf(fVarArr, fVarArr.length * 2);
        }
        f[] fVarArr2 = this.v0;
        int i2 = this.w0;
        fVarArr2[i2] = fVar;
        this.w0 = i2 + 1;
    }
}
