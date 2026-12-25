package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.resources.R$drawable;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d2 {
    private static d2 i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakHashMap<Context, l.j<ColorStateList>> f822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l.i<String, e> f823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l.j<String> f824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakHashMap<Context, l.f<WeakReference<Drawable.ConstantState>>> f825d = new WeakHashMap<>(0);
    private TypedValue e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f821h = PorterDuff.Mode.SRC_IN;
    private static final c j = new c(6);

    private static class c extends l.g<Integer, PorterDuffColorFilter> {
        private static int m(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }

        public c(int i) {
            super(i);
        }

        PorterDuffColorFilter n(int i, PorterDuff.Mode mode) {
            return d(Integer.valueOf(m(i, mode)));
        }

        PorterDuffColorFilter o(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return f(Integer.valueOf(m(i, mode)), porterDuffColorFilter);
        }
    }

    private interface e {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface f {
        boolean a(Context context, int i, Drawable drawable);

        PorterDuff.Mode b(int i);

        Drawable c(d2 d2Var, Context context, int i);

        ColorStateList d(Context context, int i);

        boolean e(Context context, int i, Drawable drawable);
    }

    private synchronized boolean b(Context context, long j2, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        l.f<WeakReference<Drawable.ConstantState>> fVar = this.f825d.get(context);
        if (fVar == null) {
            fVar = new l.f<>();
            this.f825d.put(context, fVar);
        }
        fVar.k(j2, new WeakReference(constantState));
        return true;
    }

    private synchronized Drawable i(Context context, long j2) {
        l.f<WeakReference<Drawable.ConstantState>> fVar = this.f825d.get(context);
        if (fVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) fVar.f(j2);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            fVar.l(j2);
        }
        return null;
    }

    public synchronized Drawable j(Context context, int i2) {
        return k(context, i2, false);
    }

    synchronized Drawable k(Context context, int i2, boolean z2) {
        Drawable drawableR;
        d(context);
        drawableR = r(context, i2);
        if (drawableR == null) {
            drawableR = f(context, i2);
        }
        if (drawableR == null) {
            drawableR = androidx.core.content.a.f(context, i2);
        }
        if (drawableR != null) {
            drawableR = v(context, i2, z2, drawableR);
        }
        if (drawableR != null) {
            n1.b(drawableR);
        }
        return drawableR;
    }

    synchronized ColorStateList m(Context context, int i2) {
        ColorStateList colorStateListN;
        colorStateListN = n(context, i2);
        if (colorStateListN == null) {
            f fVar = this.f827g;
            colorStateListN = fVar == null ? null : fVar.d(context, i2);
            if (colorStateListN != null) {
                c(context, i2, colorStateListN);
            }
        }
        return colorStateListN;
    }

    public synchronized void s(Context context) {
        l.f<WeakReference<Drawable.ConstantState>> fVar = this.f825d.get(context);
        if (fVar != null) {
            fVar.b();
        }
    }

    synchronized Drawable t(Context context, y2 y2Var, int i2) {
        Drawable drawableR = r(context, i2);
        if (drawableR == null) {
            drawableR = y2Var.c(i2);
        }
        if (drawableR == null) {
            return null;
        }
        return v(context, i2, false, drawableR);
    }

    public synchronized void u(f fVar) {
        this.f827g = fVar;
    }

    static class a implements e {
        a() {
        }

        @Override // androidx.appcompat.widget.d2.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return f.c.m(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }

    private static class b implements e {
        b() {
        }

        @Override // androidx.appcompat.widget.d2.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.g.a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    static class d implements e {
        d() {
        }

        @Override // androidx.appcompat.widget.d2.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    if (Build.VERSION.SDK_INT >= 21) {
                        drawable.inflate(context.getResources(), xmlPullParser, attributeSet, theme);
                    } else {
                        drawable.inflate(context.getResources(), xmlPullParser, attributeSet);
                    }
                    return drawable;
                } catch (Exception e) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e);
                }
            }
            return null;
        }
    }

    private static class g implements e {
        g() {
        }

        @Override // androidx.appcompat.widget.d2.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.o.c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    private void a(String str, e eVar) {
        if (this.f823b == null) {
            this.f823b = new l.i<>();
        }
        this.f823b.put(str, eVar);
    }

    private void c(Context context, int i2, ColorStateList colorStateList) {
        if (this.f822a == null) {
            this.f822a = new WeakHashMap<>();
        }
        l.j<ColorStateList> jVar = this.f822a.get(context);
        if (jVar == null) {
            jVar = new l.j<>();
            this.f822a.put(context, jVar);
        }
        jVar.a(i2, colorStateList);
    }

    private void d(Context context) {
        if (this.f826f) {
            return;
        }
        this.f826f = true;
        Drawable drawableJ = j(context, R$drawable.abc_vector_test);
        if (drawableJ == null || !q(drawableJ)) {
            this.f826f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long e(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable f(Context context, int i2) {
        if (this.e == null) {
            this.e = new TypedValue();
        }
        TypedValue typedValue = this.e;
        context.getResources().getValue(i2, typedValue, true);
        long jE = e(typedValue);
        Drawable drawableI = i(context, jE);
        if (drawableI != null) {
            return drawableI;
        }
        f fVar = this.f827g;
        Drawable drawableC = fVar == null ? null : fVar.c(this, context, i2);
        if (drawableC != null) {
            drawableC.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, jE, drawableC);
        }
        return drawableC;
    }

    private static PorterDuffColorFilter g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return l(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized d2 h() {
        if (i == null) {
            d2 d2Var = new d2();
            i = d2Var;
            p(d2Var);
        }
        return i;
    }

    public static synchronized PorterDuffColorFilter l(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterN;
        c cVar = j;
        porterDuffColorFilterN = cVar.n(i2, mode);
        if (porterDuffColorFilterN == null) {
            porterDuffColorFilterN = new PorterDuffColorFilter(i2, mode);
            cVar.o(i2, mode, porterDuffColorFilterN);
        }
        return porterDuffColorFilterN;
    }

    private ColorStateList n(Context context, int i2) {
        l.j<ColorStateList> jVar;
        WeakHashMap<Context, l.j<ColorStateList>> weakHashMap = this.f822a;
        if (weakHashMap == null || (jVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) jVar.e(i2);
    }

    private static void p(d2 d2Var) {
        if (Build.VERSION.SDK_INT < 24) {
            d2Var.a("vector", new g());
            d2Var.a("animated-vector", new b());
            d2Var.a("animated-selector", new a());
            d2Var.a("drawable", new d());
        }
    }

    private static boolean q(Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.o) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable r(Context context, int i2) {
        int next;
        l.i<String, e> iVar = this.f823b;
        if (iVar == null || iVar.isEmpty()) {
            return null;
        }
        l.j<String> jVar = this.f824c;
        if (jVar != null) {
            String str = (String) jVar.e(i2);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f823b.get(str) == null)) {
                return null;
            }
        } else {
            this.f824c = new l.j<>();
        }
        if (this.e == null) {
            this.e = new TypedValue();
        }
        TypedValue typedValue = this.e;
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        long jE = e(typedValue);
        Drawable drawableI = i(context, jE);
        if (drawableI != null) {
            return drawableI;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i2);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f824c.a(i2, name);
                e eVar = (e) this.f823b.get(name);
                if (eVar != null) {
                    drawableI = eVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableI != null) {
                    drawableI.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, jE, drawableI);
                }
            } catch (Exception e2) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e2);
            }
        }
        if (drawableI == null) {
            this.f824c.a(i2, "appcompat_skip_skip");
        }
        return drawableI;
    }

    PorterDuff.Mode o(int i2) {
        f fVar = this.f827g;
        if (fVar == null) {
            return null;
        }
        return fVar.b(i2);
    }

    boolean x(Context context, int i2, Drawable drawable) {
        f fVar = this.f827g;
        return fVar != null && fVar.a(context, i2, drawable);
    }

    private Drawable v(Context context, int i2, boolean z2, Drawable drawable) {
        ColorStateList colorStateListM = m(context, i2);
        if (colorStateListM != null) {
            if (n1.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable drawableP = q.k.p(drawable);
            q.k.n(drawableP, colorStateListM);
            PorterDuff.Mode modeO = o(i2);
            if (modeO != null) {
                q.k.o(drawableP, modeO);
                return drawableP;
            }
            return drawableP;
        }
        f fVar = this.f827g;
        if ((fVar == null || !fVar.e(context, i2, drawable)) && !x(context, i2, drawable) && z2) {
            return null;
        }
        return drawable;
    }

    static void w(Drawable drawable, q2 q2Var, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        if (n1.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z2 = q2Var.f950d;
        if (!z2 && !q2Var.f949c) {
            drawable.clearColorFilter();
        } else {
            if (z2) {
                colorStateList = q2Var.f947a;
            } else {
                colorStateList = null;
            }
            if (q2Var.f949c) {
                mode = q2Var.f948b;
            } else {
                mode = f821h;
            }
            drawable.setColorFilter(g(colorStateList, mode, iArr));
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }
}
