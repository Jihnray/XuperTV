package f;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import q.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class d extends Drawable implements Drawable.Callback {
    private AbstractC0012d a;
    private Rect b;
    private Drawable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f551d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f553f;
    private boolean h;
    private Runnable i;
    private long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f554k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f555l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f552e = 255;
    private int g = -1;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.a(true);
            d.this.invalidateSelf();
        }
    }

    static class c implements Drawable.Callback {
        private Drawable.Callback a;

        c() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.a;
            this.a = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            Drawable.Callback callback = this.a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* JADX INFO: renamed from: f.d$d, reason: collision with other inner class name */
    static abstract class AbstractC0012d extends Drawable.ConstantState {
        int A;
        int B;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;
        final d a;
        Resources b;
        int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f556d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f557e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        SparseArray<Drawable.ConstantState> f558f;
        Drawable[] g;
        int h;
        boolean i;
        boolean j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Rect f559k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f560l;
        boolean m;
        int n;
        int o;
        int p;
        int q;
        boolean r;
        int s;
        boolean t;
        boolean u;
        boolean v;
        boolean w;
        boolean x;
        boolean y;
        int z;

        protected void d() {
            this.m = true;
            e();
            int i = this.h;
            Drawable[] drawableArr = this.g;
            this.o = -1;
            this.n = -1;
            this.q = 0;
            this.p = 0;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.n) {
                    this.n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.o) {
                    this.o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.p) {
                    this.p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.q) {
                    this.q = minimumHeight;
                }
            }
        }

        void p() {
            this.r = false;
            this.t = false;
        }

        abstract void r();

        private void e() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f558f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    this.g[this.f558f.keyAt(i)] = s(this.f558f.valueAt(i).newDrawable(this.b));
                }
                this.f558f = null;
            }
        }

        private Drawable s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                k.l(drawable, this.z);
            }
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.a);
            return drawableMutate;
        }

        public final int a(Drawable drawable) {
            int i = this.h;
            if (i >= this.g.length) {
                o(i, i + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.a);
            this.g[i] = drawable;
            this.h++;
            this.f557e = drawable.getChangingConfigurations() | this.f557e;
            p();
            this.f559k = null;
            this.j = false;
            this.m = false;
            this.v = false;
            return i;
        }

        final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i = this.h;
                Drawable[] drawableArr = this.g;
                for (int i2 = 0; i2 < i; i2++) {
                    Drawable drawable = drawableArr[i2];
                    if (drawable != null && k.b(drawable)) {
                        k.a(drawableArr[i2], theme);
                        this.f557e |= drawableArr[i2].getChangingConfigurations();
                    }
                }
                y(b.c(theme));
            }
        }

        public boolean c() {
            if (this.v) {
                return this.w;
            }
            e();
            this.v = true;
            int i = this.h;
            Drawable[] drawableArr = this.g;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getConstantState() == null) {
                    this.w = false;
                    return false;
                }
            }
            this.w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i = this.h;
            Drawable[] drawableArr = this.g;
            for (int i2 = 0; i2 < i; i2++) {
                Drawable drawable = drawableArr[i2];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f558f.get(i2);
                    if (constantState != null && b.a(constantState)) {
                        return true;
                    }
                } else if (k.b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        final int f() {
            return this.g.length;
        }

        public final Drawable g(int i) {
            int iIndexOfKey;
            Drawable drawable = this.g[i];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f558f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i)) < 0) {
                return null;
            }
            Drawable drawableS = s(this.f558f.valueAt(iIndexOfKey).newDrawable(this.b));
            this.g[i] = drawableS;
            this.f558f.removeAt(iIndexOfKey);
            if (this.f558f.size() == 0) {
                this.f558f = null;
            }
            return drawableS;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f556d | this.f557e;
        }

        public final int h() {
            return this.h;
        }

        public final int i() {
            if (!this.m) {
                d();
            }
            return this.o;
        }

        public final int j() {
            if (!this.m) {
                d();
            }
            return this.q;
        }

        public final int k() {
            if (!this.m) {
                d();
            }
            return this.p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.i) {
                return null;
            }
            Rect rect2 = this.f559k;
            if (rect2 != null || this.j) {
                return rect2;
            }
            e();
            Rect rect3 = new Rect();
            int i = this.h;
            Drawable[] drawableArr = this.g;
            for (int i2 = 0; i2 < i; i2++) {
                if (drawableArr[i2].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i3 = rect3.left;
                    if (i3 > rect.left) {
                        rect.left = i3;
                    }
                    int i4 = rect3.top;
                    if (i4 > rect.top) {
                        rect.top = i4;
                    }
                    int i5 = rect3.right;
                    if (i5 > rect.right) {
                        rect.right = i5;
                    }
                    int i6 = rect3.bottom;
                    if (i6 > rect.bottom) {
                        rect.bottom = i6;
                    }
                }
            }
            this.j = true;
            this.f559k = rect;
            return rect;
        }

        public final int m() {
            if (!this.m) {
                d();
            }
            return this.n;
        }

        public final int n() {
            if (this.r) {
                return this.s;
            }
            e();
            int i = this.h;
            Drawable[] drawableArr = this.g;
            int opacity = i > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i2 = 1; i2 < i; i2++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i2].getOpacity());
            }
            this.s = opacity;
            this.r = true;
            return opacity;
        }

        public void o(int i, int i2) {
            Drawable[] drawableArr = new Drawable[i2];
            Drawable[] drawableArr2 = this.g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i);
            }
            this.g = drawableArr;
        }

        public final boolean q() {
            return this.f560l;
        }

        public final void t(boolean z) {
            this.f560l = z;
        }

        public final void u(int i) {
            this.A = i;
        }

        public final void v(int i) {
            this.B = i;
        }

        final boolean w(int i, int i2) {
            int i3 = this.h;
            Drawable[] drawableArr = this.g;
            boolean z = false;
            for (int i4 = 0; i4 < i3; i4++) {
                Drawable drawable = drawableArr[i4];
                if (drawable != null) {
                    boolean zL = Build.VERSION.SDK_INT >= 23 ? k.l(drawable, i) : false;
                    if (i4 == i2) {
                        z = zL;
                    }
                }
            }
            this.z = i;
            return z;
        }

        public final void x(boolean z) {
            this.i = z;
        }

        final void y(Resources resources) {
            if (resources != null) {
                this.b = resources;
                int iF = d.f(resources, this.c);
                int i = this.c;
                this.c = iF;
                if (i != iF) {
                    this.m = false;
                    this.j = false;
                }
            }
        }

        AbstractC0012d(AbstractC0012d abstractC0012d, d dVar, Resources resources) {
            Resources resources2;
            int i;
            this.i = false;
            this.f560l = false;
            this.x = true;
            this.A = 0;
            this.B = 0;
            this.a = dVar;
            if (resources != null) {
                resources2 = resources;
            } else if (abstractC0012d != null) {
                resources2 = abstractC0012d.b;
            } else {
                resources2 = null;
            }
            this.b = resources2;
            if (abstractC0012d != null) {
                i = abstractC0012d.c;
            } else {
                i = 0;
            }
            int iF = d.f(resources, i);
            this.c = iF;
            if (abstractC0012d != null) {
                this.f556d = abstractC0012d.f556d;
                this.f557e = abstractC0012d.f557e;
                this.v = true;
                this.w = true;
                this.i = abstractC0012d.i;
                this.f560l = abstractC0012d.f560l;
                this.x = abstractC0012d.x;
                this.y = abstractC0012d.y;
                this.z = abstractC0012d.z;
                this.A = abstractC0012d.A;
                this.B = abstractC0012d.B;
                this.C = abstractC0012d.C;
                this.D = abstractC0012d.D;
                this.E = abstractC0012d.E;
                this.F = abstractC0012d.F;
                this.G = abstractC0012d.G;
                this.H = abstractC0012d.H;
                this.I = abstractC0012d.I;
                if (abstractC0012d.c == iF) {
                    if (abstractC0012d.j) {
                        this.f559k = abstractC0012d.f559k != null ? new Rect(abstractC0012d.f559k) : null;
                        this.j = true;
                    }
                    if (abstractC0012d.m) {
                        this.n = abstractC0012d.n;
                        this.o = abstractC0012d.o;
                        this.p = abstractC0012d.p;
                        this.q = abstractC0012d.q;
                        this.m = true;
                    }
                }
                if (abstractC0012d.r) {
                    this.s = abstractC0012d.s;
                    this.r = true;
                }
                if (abstractC0012d.t) {
                    this.u = abstractC0012d.u;
                    this.t = true;
                }
                Drawable[] drawableArr = abstractC0012d.g;
                this.g = new Drawable[drawableArr.length];
                this.h = abstractC0012d.h;
                SparseArray<Drawable.ConstantState> sparseArray = abstractC0012d.f558f;
                if (sparseArray != null) {
                    this.f558f = sparseArray.clone();
                } else {
                    this.f558f = new SparseArray<>(this.h);
                }
                int i2 = this.h;
                for (int i3 = 0; i3 < i2; i3++) {
                    Drawable drawable = drawableArr[i3];
                    if (drawable != null) {
                        Drawable.ConstantState constantState = drawable.getConstantState();
                        if (constantState != null) {
                            this.f558f.put(i3, constantState);
                        } else {
                            this.g[i3] = drawableArr[i3];
                        }
                    }
                }
                return;
            }
            this.g = new Drawable[10];
            this.h = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003f */
    /* JADX WARN: Code duplicated, block: B:16:0x0045 */
    /* JADX WARN: Code duplicated, block: B:18:0x0049 */
    /* JADX WARN: Code duplicated, block: B:19:0x0052 */
    /* JADX WARN: Code duplicated, block: B:20:0x0065 */
    /* JADX WARN: Code duplicated, block: B:23:0x006a */
    /* JADX WARN: Code duplicated, block: B:26:? */
    void a(boolean z) {
        boolean z2;
        Drawable drawable;
        long j;
        boolean z3 = true;
        this.f553f = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            long j2 = this.j;
            if (j2 != 0) {
                if (j2 <= jUptimeMillis) {
                    drawable2.setAlpha(this.f552e);
                    this.j = 0L;
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j2 - jUptimeMillis) * 255)) / this.a.A)) * this.f552e) / 255);
                    z2 = true;
                }
            }
            drawable = this.f551d;
            if (drawable != null) {
                j = this.f554k;
                if (j == 0) {
                    if (j <= jUptimeMillis) {
                        drawable.setVisible(false, false);
                        this.f551d = null;
                        this.f554k = 0L;
                    } else {
                        drawable.setAlpha(((((int) ((j - jUptimeMillis) * 255)) / this.a.B) * this.f552e) / 255);
                    }
                }
                if (z || !z3) {
                }
                scheduleSelf(this.i, jUptimeMillis + 16);
                return;
            }
            this.f554k = 0L;
            z3 = z2;
            if (z) {
            }
        }
        this.j = 0L;
        z2 = false;
        drawable = this.f551d;
        if (drawable != null) {
            j = this.f554k;
            if (j == 0) {
                if (j <= jUptimeMillis) {
                    drawable.setVisible(false, false);
                    this.f551d = null;
                    this.f554k = 0L;
                } else {
                    drawable.setAlpha(((((int) ((j - jUptimeMillis) * 255)) / this.a.B) * this.f552e) / 255);
                }
            }
            if (z) {
            }
        }
        this.f554k = 0L;
        z3 = z2;
        if (z) {
        }
    }

    AbstractC0012d b() {
        throw null;
    }

    private static class b {
        public static boolean a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    private void d(Drawable drawable) {
        if (this.f555l == null) {
            this.f555l = new c();
        }
        drawable.setCallback(this.f555l.b(drawable.getCallback()));
        try {
            if (this.a.A <= 0 && this.f553f) {
                drawable.setAlpha(this.f552e);
            }
            AbstractC0012d abstractC0012d = this.a;
            if (abstractC0012d.E) {
                drawable.setColorFilter(abstractC0012d.D);
            } else {
                if (abstractC0012d.H) {
                    k.n(drawable, abstractC0012d.F);
                }
                AbstractC0012d abstractC0012d2 = this.a;
                if (abstractC0012d2.I) {
                    k.o(drawable, abstractC0012d2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.a.x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            int i = Build.VERSION.SDK_INT;
            if (i >= 23) {
                k.l(drawable, k.e(this));
            }
            k.i(drawable, this.a.C);
            Rect rect = this.b;
            if (i >= 21 && rect != null) {
                k.k(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f555l.a());
        }
    }

    static int f(Resources resources, int i) {
        if (resources != null) {
            i = resources.getDisplayMetrics().densityDpi;
        }
        if (i == 0) {
            return 160;
        }
        return i;
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.a.b(theme);
    }

    int c() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f551d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055 */
    boolean g(int i) {
        if (i == this.g) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.a.B > 0) {
            Drawable drawable = this.f551d;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.c;
            if (drawable2 != null) {
                this.f551d = drawable2;
                this.f554k = ((long) this.a.B) + jUptimeMillis;
            } else {
                this.f551d = null;
                this.f554k = 0L;
            }
        } else {
            Drawable drawable3 = this.c;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i >= 0) {
            AbstractC0012d abstractC0012d = this.a;
            if (i < abstractC0012d.h) {
                Drawable drawableG = abstractC0012d.g(i);
                this.c = drawableG;
                this.g = i;
                if (drawableG != null) {
                    int i2 = this.a.A;
                    if (i2 > 0) {
                        this.j = jUptimeMillis + ((long) i2);
                    }
                    d(drawableG);
                }
            } else {
                this.c = null;
                this.g = -1;
            }
        } else {
            this.c = null;
            this.g = -1;
        }
        if (this.j != 0 || this.f554k != 0) {
            Runnable runnable = this.i;
            if (runnable == null) {
                this.i = new a();
            } else {
                unscheduleSelf(runnable);
            }
            a(true);
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f552e;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.a.c()) {
            return null;
        }
        this.a.f556d = getChangingConfigurations();
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.a.q()) {
            return this.a.i();
        }
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.a.q()) {
            return this.a.m();
        }
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.a.q()) {
            return this.a.j();
        }
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.a.q()) {
            return this.a.k();
        }
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.a.n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.c;
        if (drawable != null) {
            b.b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect rectL = this.a.l();
        if (rectL != null) {
            rect.set(rectL);
            padding = (rectL.right | ((rectL.left | rectL.top) | rectL.bottom)) != 0;
        } else {
            Drawable drawable = this.c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (e()) {
            int i = rect.left;
            rect.left = rect.right;
            rect.right = i;
        }
        return padding;
    }

    void h(AbstractC0012d abstractC0012d) {
        this.a = abstractC0012d;
        int i = this.g;
        if (i >= 0) {
            Drawable drawableG = abstractC0012d.g(i);
            this.c = drawableG;
            if (drawableG != null) {
                d(drawableG);
            }
        }
        this.f551d = null;
    }

    final void i(Resources resources) {
        this.a.y(resources);
    }

    public void invalidateDrawable(Drawable drawable) {
        AbstractC0012d abstractC0012d = this.a;
        if (abstractC0012d != null) {
            abstractC0012d.p();
        }
        if (drawable != this.c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.a.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z;
        Drawable drawable = this.f551d;
        boolean z2 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f551d = null;
            z = true;
        } else {
            z = false;
        }
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f553f) {
                this.c.setAlpha(this.f552e);
            }
        }
        if (this.f554k != 0) {
            this.f554k = 0L;
            z = true;
        }
        if (this.j != 0) {
            this.j = 0L;
        } else {
            z2 = z;
        }
        if (z2) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.h && super.mutate() == this) {
            AbstractC0012d abstractC0012dB = b();
            abstractC0012dB.r();
            h(abstractC0012dB);
            this.h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f551d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        return this.a.w(i, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f551d;
        if (drawable != null) {
            return drawable.setLevel(i);
        }
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            return drawable2.setLevel(i);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f551d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable != this.c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f553f && this.f552e == i) {
            return;
        }
        this.f553f = true;
        this.f552e = i;
        Drawable drawable = this.c;
        if (drawable != null) {
            if (this.j == 0) {
                drawable.setAlpha(i);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        AbstractC0012d abstractC0012d = this.a;
        if (abstractC0012d.C != z) {
            abstractC0012d.C = z;
            Drawable drawable = this.c;
            if (drawable != null) {
                k.i(drawable, z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC0012d abstractC0012d = this.a;
        abstractC0012d.E = true;
        if (abstractC0012d.D != colorFilter) {
            abstractC0012d.D = colorFilter;
            Drawable drawable = this.c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        AbstractC0012d abstractC0012d = this.a;
        if (abstractC0012d.x != z) {
            abstractC0012d.x = z;
            Drawable drawable = this.c;
            if (drawable != null) {
                drawable.setDither(z);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f4, float f5) {
        Drawable drawable = this.c;
        if (drawable != null) {
            k.j(drawable, f4, f5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        Rect rect = this.b;
        if (rect == null) {
            this.b = new Rect(i, i2, i3, i4);
        } else {
            rect.set(i, i2, i3, i4);
        }
        Drawable drawable = this.c;
        if (drawable != null) {
            k.k(drawable, i, i2, i3, i4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        AbstractC0012d abstractC0012d = this.a;
        abstractC0012d.H = true;
        if (abstractC0012d.F != colorStateList) {
            abstractC0012d.F = colorStateList;
            k.n(this.c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        AbstractC0012d abstractC0012d = this.a;
        abstractC0012d.I = true;
        if (abstractC0012d.G != mode) {
            abstractC0012d.G = mode;
            k.o(this.c, mode);
        }
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    d() {
    }

    private boolean e() {
        if (isAutoMirrored() && k.e(this) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f551d;
        if (drawable != null) {
            drawable.setVisible(z, z2);
        }
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            drawable2.setVisible(z, z2);
        }
        return visible;
    }
}
