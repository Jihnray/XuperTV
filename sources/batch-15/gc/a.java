package gc;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    private WeakReference<View> a;
    private int b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i = 0;

    /* JADX WARN: Code duplicated, block: B:49:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab */
    /* JADX WARN: Code duplicated, block: B:51:0x00af */
    public void a(int i, int i2) {
        int i3;
        float f;
        int i4;
        int i5 = this.f;
        if (i5 == 90 || i5 == 270) {
            i2 = i;
            i = i2;
        }
        int defaultSize = View.getDefaultSize(this.b, i);
        int defaultSize2 = View.getDefaultSize(this.c, i2);
        if (this.i != 3) {
            if (this.b <= 0 || this.c <= 0) {
                i = defaultSize;
                i2 = defaultSize2;
            } else {
                int mode = View.MeasureSpec.getMode(i);
                i = View.MeasureSpec.getSize(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                i2 = View.MeasureSpec.getSize(i2);
                if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
                    float f2 = i;
                    float f3 = i2;
                    float f4 = f2 / f3;
                    int i6 = this.i;
                    if (i6 == 4) {
                        int i7 = this.f;
                        f = (i7 == 90 || i7 == 270) ? 0.5625f : 1.7777778f;
                    } else if (i6 != 5) {
                        f = this.b / this.c;
                        int i10 = this.d;
                        if (i10 > 0 && (i4 = this.e) > 0) {
                            f = (f * i10) / i4;
                        }
                    } else {
                        int i11 = this.f;
                        f = (i11 == 90 || i11 == 270) ? 0.75f : 1.3333334f;
                    }
                    boolean z = f > f4;
                    if (i6 == 0) {
                        if (z) {
                            i2 = (int) (f2 / f);
                        } else {
                            i = (int) (f3 * f);
                        }
                    } else if (i6 != 1) {
                        if (i6 == 4 || i6 == 5) {
                            if (z) {
                                i2 = (int) (f2 / f);
                            } else {
                                i = (int) (f3 * f);
                            }
                        } else if (z) {
                            i = Math.min(this.b, i);
                            i2 = (int) (i / f);
                        } else {
                            int iMin = Math.min(this.c, i2);
                            i2 = iMin;
                            i = (int) (iMin * f);
                        }
                    } else if (z) {
                        i = (int) (f3 * f);
                    } else {
                        i2 = (int) (f2 / f);
                    }
                } else if (mode == 1073741824 && mode2 == 1073741824) {
                    int i12 = this.b;
                    int i13 = i12 * i2;
                    int i14 = this.c;
                    if (i13 < i * i14) {
                        i = (i12 * i2) / i14;
                    } else if (i12 * i2 > i * i14) {
                        i2 = (i14 * i) / i12;
                    }
                } else if (mode == 1073741824) {
                    int i15 = (this.c * i) / this.b;
                    if (mode2 != Integer.MIN_VALUE || i15 <= i2) {
                        i2 = i15;
                    }
                } else if (mode2 == 1073741824) {
                    int i16 = (this.b * i2) / this.c;
                    if (mode != Integer.MIN_VALUE || i16 <= i) {
                        i = i16;
                    }
                } else {
                    int i17 = this.b;
                    int i18 = this.c;
                    if (mode2 != Integer.MIN_VALUE || i18 <= i2) {
                        i3 = i17;
                        i2 = i18;
                    } else {
                        i3 = (i2 * i17) / i18;
                    }
                    if (mode != Integer.MIN_VALUE || i3 <= i) {
                        i = i3;
                    } else {
                        i2 = (i18 * i) / i17;
                    }
                }
            }
        }
        this.g = i;
        this.h = i2;
    }

    public int b() {
        return this.h;
    }

    public int c() {
        return this.g;
    }

    public void d(int i) {
        this.i = i;
    }

    public void e(int i) {
        this.f = i;
    }

    public void f(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public a(View view) {
        this.a = new WeakReference<>(view);
    }
}
