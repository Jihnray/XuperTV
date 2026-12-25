package m;

import java.util.Arrays;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i {
    private static int k = 1;
    private String a;
    public float e;
    a g;
    public int b = -1;
    int c = -1;
    public int d = 0;
    float[] f = new float[7];
    b[] h = new b[8];
    int i = 0;
    public int j = 0;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public final void a(b bVar) {
        int i = 0;
        while (true) {
            int i2 = this.i;
            if (i >= i2) {
                b[] bVarArr = this.h;
                if (i2 >= bVarArr.length) {
                    this.h = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.h;
                int i3 = this.i;
                bVarArr2[i3] = bVar;
                this.i = i3 + 1;
                return;
            }
            if (this.h[i] == bVar) {
                return;
            } else {
                i++;
            }
        }
    }

    public void d() {
        this.a = null;
        this.g = a.UNKNOWN;
        this.d = 0;
        this.b = -1;
        this.c = -1;
        this.e = 0.0f;
        this.i = 0;
        this.j = 0;
    }

    static void b() {
        k++;
    }

    public final void c(b bVar) {
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.h[i2] == bVar) {
                for (int i3 = 0; i3 < (i - i2) - 1; i3++) {
                    b[] bVarArr = this.h;
                    int i4 = i2 + i3;
                    bVarArr[i4] = bVarArr[i4 + 1];
                }
                this.i--;
                return;
            }
        }
    }

    public void e(a aVar, String str) {
        this.g = aVar;
    }

    public final void f(b bVar) {
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            b bVar2 = this.h[i2];
            bVar2.d.n(bVar2, bVar, false);
        }
        this.i = 0;
    }

    public String toString() {
        return BuildConfig.FLAVOR + this.a;
    }

    public i(a aVar, String str) {
        this.g = aVar;
    }
}
