package o;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f1783a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final WeakHashMap<c, SparseArray<b>> f1784b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f1785c = new Object();

    public static abstract class d {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Typeface f1790a;

            a(Typeface typeface) {
                this.f1790a = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.e(this.f1790a);
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f1792a;

            b(int i) {
                this.f1792a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.d(this.f1792a);
            }
        }

        public abstract void d(int i);

        public abstract void e(Typeface typeface);

        public static Handler c(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void a(int i, Handler handler) {
            c(handler).post(new b(i));
        }

        public final void b(Typeface typeface, Handler handler) {
            c(handler).post(new a(typeface));
        }
    }

    public static final class e {

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final Object f1794a = new Object();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static Method f1795b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static boolean f1796c;

            static void a(Resources.Theme theme) {
                synchronized (f1794a) {
                    if (!f1796c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            f1795b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);
                        }
                        f1796c = true;
                    }
                    Method method = f1795b;
                    if (method != null) {
                        try {
                            method.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException e2) {
                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e2);
                            f1795b = null;
                        }
                    }
                }
            }
        }

        static class b {
            static void a(Resources.Theme theme) {
                j.a(theme);
            }
        }

        public static void a(Resources.Theme theme) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                b.a(theme);
            } else if (i >= 23) {
                a.a(theme);
            }
        }
    }

    static class a {
        static ColorStateList a(Resources resources, int i, Resources.Theme theme) {
            return resources.getColorStateList(i, theme);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ColorStateList f1786a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Configuration f1787b;

        b(ColorStateList colorStateList, Configuration configuration) {
            this.f1786a = colorStateList;
            this.f1787b = configuration;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Resources f1788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Resources.Theme f1789b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return this.f1788a.equals(cVar.f1788a) && w.c.a(this.f1789b, cVar.f1789b);
        }

        public int hashCode() {
            return w.c.b(new Object[]{this.f1788a, this.f1789b});
        }

        c(Resources resources, Resources.Theme theme) {
            this.f1788a = resources;
            this.f1789b = theme;
        }
    }

    private static void a(c cVar, int i, ColorStateList colorStateList) {
        synchronized (f1785c) {
            WeakHashMap<c, SparseArray<b>> weakHashMap = f1784b;
            SparseArray<b> sparseArray = weakHashMap.get(cVar);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(cVar, sparseArray);
            }
            sparseArray.append(i, new b(colorStateList, cVar.f1788a.getConfiguration()));
        }
    }

    private static ColorStateList b(c cVar, int i) {
        b bVar;
        synchronized (f1785c) {
            SparseArray<b> sparseArray = f1784b.get(cVar);
            if (sparseArray != null && sparseArray.size() > 0 && (bVar = sparseArray.get(i)) != null) {
                if (bVar.f1787b.equals(cVar.f1788a.getConfiguration())) {
                    return bVar.f1786a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    public static ColorStateList c(Resources resources, int i, Resources.Theme theme) {
        c cVar = new c(resources, theme);
        ColorStateList colorStateListB = b(cVar, i);
        if (colorStateListB != null) {
            return colorStateListB;
        }
        ColorStateList colorStateListG = g(resources, i, theme);
        if (colorStateListG == null) {
            return Build.VERSION.SDK_INT >= 23 ? a.a(resources, i, theme) : resources.getColorStateList(i);
        }
        a(cVar, i, colorStateListG);
        return colorStateListG;
    }

    public static Drawable d(Resources resources, int i, Resources.Theme theme) {
        return Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(i, theme) : resources.getDrawable(i);
    }

    private static TypedValue f() {
        ThreadLocal<TypedValue> threadLocal = f1783a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ac */
    private static Typeface j(Context context, Resources resources, TypedValue typedValue, int i, int i2, d dVar, Handler handler, boolean z2, boolean z3) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (dVar != null) {
                dVar.a(-3, handler);
            }
            return null;
        }
        Typeface typefaceF = p.i.f(resources, i, i2);
        if (typefaceF != null) {
            if (dVar != null) {
                dVar.b(typefaceF, handler);
            }
            return typefaceF;
        }
        if (z3) {
            return null;
        }
        try {
            if (!string.toLowerCase().endsWith(".xml")) {
                Typeface typefaceD = p.i.d(context, resources, i, string, i2);
                if (dVar != null) {
                    if (typefaceD != null) {
                        dVar.b(typefaceD, handler);
                    } else {
                        dVar.a(-3, handler);
                    }
                }
                return typefaceD;
            }
            f.a aVarB = f.b(resources.getXml(i), resources);
            if (aVarB != null) {
                return p.i.c(context, aVarB, resources, i, i2, dVar, handler, z2);
            }
            Log.e("ResourcesCompat", "Failed to find font-family tag");
            if (dVar != null) {
                dVar.a(-3, handler);
            }
            return null;
        } catch (IOException e2) {
            Log.e("ResourcesCompat", "Failed to read xml resource " + string, e2);
            if (dVar != null) {
                dVar.a(-3, handler);
            }
            return null;
        } catch (XmlPullParserException e3) {
            Log.e("ResourcesCompat", "Failed to parse xml resource " + string, e3);
            if (dVar != null) {
                dVar.a(-3, handler);
            }
            return null;
        }
    }

    public static Typeface e(Context context, int i, TypedValue typedValue, int i2, d dVar) {
        if (context.isRestricted()) {
            return null;
        }
        return i(context, i, typedValue, i2, dVar, null, true, false);
    }

    private static ColorStateList g(Resources resources, int i, Resources.Theme theme) {
        if (h(resources, i)) {
            return null;
        }
        try {
            return o.c.a(resources, resources.getXml(i), theme);
        } catch (Exception e2) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            return null;
        }
    }

    private static boolean h(Resources resources, int i) {
        TypedValue typedValueF = f();
        resources.getValue(i, typedValueF, true);
        int i2 = typedValueF.type;
        if (i2 >= 28 && i2 <= 31) {
            return true;
        }
        return false;
    }

    private static Typeface i(Context context, int i, TypedValue typedValue, int i2, d dVar, Handler handler, boolean z2, boolean z3) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceJ = j(context, resources, typedValue, i, i2, dVar, handler, z2, z3);
        if (typefaceJ == null && dVar == null && !z3) {
            throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
        }
        return typefaceJ;
    }
}
