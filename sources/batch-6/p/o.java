package p;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class o {

    @SuppressLint({"BanConcurrentHashMap"})
    private ConcurrentHashMap<Long, o.f.b> a = new ConcurrentHashMap<>();

    class a implements c<u.f.b> {
        a() {
        }

        @Override // p.o.c
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public int a(u.f.b bVar) {
            return bVar.e();
        }

        @Override // p.o.c
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public boolean b(u.f.b bVar) {
            return bVar.f();
        }
    }

    class b implements c<o.f.c> {
        b() {
        }

        @Override // p.o.c
        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public int a(o.f.c cVar) {
            return cVar.e();
        }

        @Override // p.o.c
        /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
        public boolean b(o.f.c cVar) {
            return cVar.f();
        }
    }

    private interface c<T> {
        int a(T t);

        boolean b(T t);
    }

    public Typeface c(Context context, CancellationSignal cancellationSignal, u.f.b[] bVarArr, int i) throws Throwable {
        Throwable th;
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (bVarArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(h(bVarArr, i).d());
            try {
                Typeface typefaceD = d(context, inputStreamOpenInputStream);
                p.a(inputStreamOpenInputStream);
                return typefaceD;
            } catch (IOException unused) {
                p.a(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpenInputStream;
                p.a(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static <T> T g(T[] tArr, int i, c<T> cVar) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        T t = null;
        int i3 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int iAbs = (Math.abs(cVar.a(t2) - i2) * 2) + (cVar.b(t2) == z ? 0 : 1);
            if (t == null || i3 > iAbs) {
                t = t2;
                i3 = iAbs;
            }
        }
        return t;
    }

    private static long j(Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e("TypefaceCompatBaseImpl", "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    protected u.f.b h(u.f.b[] bVarArr, int i) {
        return (u.f.b) g(bVarArr, i, new a());
    }

    o() {
    }

    private void a(Typeface typeface, o.f.b bVar) {
        long j = j(typeface);
        if (j != 0) {
            this.a.put(Long.valueOf(j), bVar);
        }
    }

    private o.f.c f(o.f.b bVar, int i) {
        return (o.f.c) g(bVar.a(), i, new b());
    }

    public Typeface b(Context context, o.f.b bVar, Resources resources, int i) {
        o.f.c cVarF = f(bVar, i);
        if (cVarF == null) {
            return null;
        }
        Typeface typefaceD = i.d(context, resources, cVarF.b(), cVarF.a(), i);
        a(typefaceD, bVar);
        return typefaceD;
    }

    protected Typeface d(Context context, InputStream inputStream) {
        File fileE = p.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (!p.d(fileE, inputStream)) {
                return null;
            }
            return Typeface.createFromFile(fileE.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    public Typeface e(Context context, Resources resources, int i, String str, int i2) {
        File fileE = p.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (!p.c(fileE, resources, i)) {
                return null;
            }
            return Typeface.createFromFile(fileE.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    o.f.b i(Typeface typeface) {
        long j = j(typeface);
        if (j == 0) {
            return null;
        }
        return this.a.get(Long.valueOf(j));
    }
}
