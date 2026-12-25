package p;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i {
    private static final o a;
    private static final l.g<String, Typeface> b;

    public static class a extends u.f.c {
        private o.i.d a;

        @Override // u.f.c
        public void a(int i) {
            o.i.d dVar = this.a;
            if (dVar != null) {
                dVar.d(i);
            }
        }

        @Override // u.f.c
        public void b(Typeface typeface) {
            o.i.d dVar = this.a;
            if (dVar != null) {
                dVar.e(typeface);
            }
        }

        public a(o.i.d dVar) {
            this.a = dVar;
        }
    }

    public static Typeface c(Context context, o.f.a aVar, Resources resources, int i, int i2, o.i.d dVar, Handler handler, boolean z) {
        Typeface typefaceB;
        if (aVar instanceof o.f.d) {
            o.f.d dVar2 = (o.f.d) aVar;
            Typeface typefaceH = h(dVar2.c());
            if (typefaceH != null) {
                if (dVar != null) {
                    dVar.b(typefaceH, handler);
                }
                return typefaceH;
            }
            typefaceB = u.f.a(context, dVar2.b(), i2, !z ? dVar != null : dVar2.a() != 0, z ? dVar2.d() : -1, o.i.d.c(handler), new a(dVar));
        } else {
            typefaceB = a.b(context, (o.f.b) aVar, resources, i2);
            if (dVar != null) {
                if (typefaceB != null) {
                    dVar.b(typefaceB, handler);
                } else {
                    dVar.a(-3, handler);
                }
            }
        }
        if (typefaceB != null) {
            b.f(e(resources, i, i2), typefaceB);
        }
        return typefaceB;
    }

    private static Typeface h(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new n();
        } else if (i >= 28) {
            a = new m();
        } else if (i >= 26) {
            a = new l();
        } else if (i >= 24 && k.m()) {
            a = new k();
        } else if (i >= 21) {
            a = new j();
        } else {
            a = new o();
        }
        b = new l.g<>(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i) {
        Typeface typefaceG;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (typefaceG = g(context, typeface, i)) == null) ? Typeface.create(typeface, i) : typefaceG;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, u.f.b[] bVarArr, int i) {
        return a.c(context, cancellationSignal, bVarArr, i);
    }

    public static Typeface d(Context context, Resources resources, int i, String str, int i2) {
        Typeface typefaceE = a.e(context, resources, i, str, i2);
        if (typefaceE != null) {
            b.f(e(resources, i, i2), typefaceE);
        }
        return typefaceE;
    }

    private static String e(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    public static Typeface f(Resources resources, int i, int i2) {
        return (Typeface) b.d(e(resources, i, i2));
    }

    private static Typeface g(Context context, Typeface typeface, int i) {
        o oVar = a;
        o.f.b bVarI = oVar.i(typeface);
        if (bVarI == null) {
            return null;
        }
        return oVar.b(context, bVarI, context.getResources(), i);
    }
}
