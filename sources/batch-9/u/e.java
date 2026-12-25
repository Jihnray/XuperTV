package u;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import l.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class e {
    static final l.g<String, Typeface> a = new l.g<>(16);
    private static final ExecutorService b = g.a("fonts-androidx", 10, 10000);
    static final Object c = new Object();
    static final i<String, ArrayList<w.a<C0001e>>> d = new i<>();

    class a implements Callable<C0001e> {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;
        final /* synthetic */ u.d c;
        final /* synthetic */ int d;

        a(String str, Context context, u.d dVar, int i) {
            this.a = str;
            this.b = context;
            this.c = dVar;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public C0001e call() {
            return e.c(this.a, this.b, this.c, this.d);
        }
    }

    class b implements w.a<C0001e> {
        final /* synthetic */ u.a a;

        b(u.a aVar) {
            this.a = aVar;
        }

        @Override // w.a
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(C0001e c0001e) {
            if (c0001e == null) {
                c0001e = new C0001e(-3);
            }
            this.a.b(c0001e);
        }
    }

    class c implements Callable<C0001e> {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;
        final /* synthetic */ u.d c;
        final /* synthetic */ int d;

        c(String str, Context context, u.d dVar, int i) {
            this.a = str;
            this.b = context;
            this.c = dVar;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public C0001e call() {
            try {
                return e.c(this.a, this.b, this.c, this.d);
            } catch (Throwable unused) {
                return new C0001e(-3);
            }
        }
    }

    class d implements w.a<C0001e> {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // w.a
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public void accept(C0001e c0001e) {
            synchronized (e.c) {
                i<String, ArrayList<w.a<C0001e>>> iVar = e.d;
                ArrayList arrayList = (ArrayList) iVar.get(this.a);
                if (arrayList == null) {
                    return;
                }
                iVar.remove(this.a);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((w.a) arrayList.get(i)).accept(c0001e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u.e$e, reason: collision with other inner class name */
    static final class C0001e {
        final Typeface a;
        final int b;

        C0001e(int i) {
            this.a = null;
            this.b = i;
        }

        @SuppressLint({"WrongConstant"})
        boolean a() {
            return this.b == 0;
        }

        @SuppressLint({"WrongConstant"})
        C0001e(Typeface typeface) {
            this.a = typeface;
            this.b = 0;
        }
    }

    private static String a(u.d dVar, int i) {
        return dVar.d() + "-" + i;
    }

    static C0001e c(String str, Context context, u.d dVar, int i) {
        l.g<String, Typeface> gVar = a;
        Typeface typeface = (Typeface) gVar.d(str);
        if (typeface != null) {
            return new C0001e(typeface);
        }
        try {
            f.a aVarD = u.c.d(context, dVar, null);
            int iB = b(aVarD);
            if (iB != 0) {
                return new C0001e(iB);
            }
            Typeface typefaceB = p.i.b(context, null, aVarD.b(), i);
            if (typefaceB == null) {
                return new C0001e(-3);
            }
            gVar.f(str, typefaceB);
            return new C0001e(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C0001e(-1);
        }
    }

    @SuppressLint({"WrongConstant"})
    private static int b(f.a aVar) {
        int i = 1;
        if (aVar.c() != 0) {
            if (aVar.c() != 1) {
                return -3;
            }
            return -2;
        }
        f.b[] bVarArrB = aVar.b();
        if (bVarArrB != null && bVarArrB.length != 0) {
            i = 0;
            for (f.b bVar : bVarArrB) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i;
    }

    static Typeface d(Context context, u.d dVar, int i, Executor executor, u.a aVar) {
        String strA = a(dVar, i);
        Typeface typeface = (Typeface) a.d(strA);
        if (typeface != null) {
            aVar.b(new C0001e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (c) {
            i<String, ArrayList<w.a<C0001e>>> iVar = d;
            ArrayList arrayList = (ArrayList) iVar.get(strA);
            if (arrayList != null) {
                arrayList.add(bVar);
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bVar);
            iVar.put(strA, arrayList2);
            c cVar = new c(strA, context, dVar, i);
            if (executor == null) {
                executor = b;
            }
            g.b(executor, cVar, new d(strA));
            return null;
        }
    }

    static Typeface e(Context context, u.d dVar, u.a aVar, int i, int i2) {
        String strA = a(dVar, i);
        Typeface typeface = (Typeface) a.d(strA);
        if (typeface != null) {
            aVar.b(new C0001e(typeface));
            return typeface;
        }
        if (i2 == -1) {
            C0001e c0001eC = c(strA, context, dVar, i);
            aVar.b(c0001eC);
            return c0001eC.a;
        }
        try {
            C0001e c0001e = (C0001e) g.c(b, new a(strA, context, dVar, i), i2);
            aVar.b(c0001e);
            return c0001e.a;
        } catch (InterruptedException unused) {
            aVar.b(new C0001e(-3));
            return null;
        }
    }
}
