package m0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import c2.j;
import ee.l;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.k;
import m1.q;
import me.u;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b {
    public static final b a = new b();
    private static final String b = b.class.getSimpleName();
    private static final String c = "image_manager_ad";
    private static final long d = 31457280L;
    private static volatile h1.b e;

    public static final class a implements b2.h<x1.c> {
        final /* synthetic */ l<Boolean, t> a;
        final /* synthetic */ int b;

        /* JADX WARN: Multi-variable type inference failed */
        a(l<? super Boolean, t> lVar, int i) {
            this.a = lVar;
            this.b = i;
        }

        public boolean b(q qVar, Object obj, j<x1.c> jVar, boolean z) {
            k.f(jVar, "target");
            l<Boolean, t> lVar = this.a;
            if (lVar == null) {
                return false;
            }
            lVar.invoke(Boolean.FALSE);
            return false;
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public boolean a(x1.c cVar, Object obj, j<x1.c> jVar, k1.a aVar, boolean z) {
            k.f(cVar, "resource");
            k.f(obj, "model");
            k.f(aVar, "dataSource");
            int i = this.b;
            if (i > 0) {
                cVar.n(i);
            }
            l<Boolean, t> lVar = this.a;
            if (lVar == null) {
                return false;
            }
            lVar.invoke(Boolean.TRUE);
            return false;
        }
    }

    /* JADX INFO: renamed from: m0.b$b, reason: collision with other inner class name */
    public static final class C0000b implements b2.h<Drawable> {
        final /* synthetic */ l<Boolean, t> a;

        /* JADX WARN: Multi-variable type inference failed */
        C0000b(l<? super Boolean, t> lVar) {
            this.a = lVar;
        }

        public boolean b(q qVar, Object obj, j<Drawable> jVar, boolean z) {
            k.f(jVar, "target");
            l<Boolean, t> lVar = this.a;
            if (lVar == null) {
                return false;
            }
            lVar.invoke(Boolean.FALSE);
            return false;
        }

        /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
        public boolean a(Drawable drawable, Object obj, j<Drawable> jVar, k1.a aVar, boolean z) {
            k.f(drawable, "resource");
            k.f(obj, "model");
            k.f(aVar, "dataSource");
            l<Boolean, t> lVar = this.a;
            if (lVar == null) {
                return false;
            }
            lVar.invoke(Boolean.TRUE);
            return false;
        }
    }

    public static final class c implements b2.h<x1.c> {
        final /* synthetic */ String a;
        final /* synthetic */ ImageView b;
        final /* synthetic */ Context c;
        final /* synthetic */ Integer d;
        final /* synthetic */ l<Boolean, t> e;
        final /* synthetic */ Integer f;
        final /* synthetic */ boolean g;
        final /* synthetic */ int h;

        /* JADX WARN: Multi-variable type inference failed */
        c(String str, ImageView imageView, Context context, Integer num, l<? super Boolean, t> lVar, Integer num2, boolean z, int i) {
            this.a = str;
            this.b = imageView;
            this.c = context;
            this.d = num;
            this.e = lVar;
            this.f = num2;
            this.g = z;
            this.h = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(Context context, ImageView imageView, String str, Integer num, l lVar, Integer num2, boolean z) {
            k.f(context, "$context");
            k.f(imageView, "$iv");
            k.f(str, "$url");
            b.g(b.a, context, imageView, str, num, lVar, num2, z, 0, 128, null);
        }

        public boolean b(q qVar, Object obj, j<x1.c> jVar, boolean z) {
            k.f(jVar, "target");
            final ImageView imageView = this.b;
            final Context context = this.c;
            final String str = this.a;
            final Integer num = this.d;
            final l<Boolean, t> lVar = this.e;
            final Integer num2 = this.f;
            final boolean z2 = this.g;
            imageView.post(new Runnable() { // from class: m0.c
                @Override // java.lang.Runnable
                public final void run() {
                    b.c.d(context, imageView, str, num, lVar, num2, z2);
                }
            });
            return false;
        }

        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public boolean a(x1.c cVar, Object obj, j<x1.c> jVar, k1.a aVar, boolean z) {
            k.f(cVar, "resource");
            k.f(obj, "model");
            k.f(jVar, "target");
            k.f(aVar, "dataSource");
            int i = this.h;
            if (i > 0) {
                cVar.n(i);
            }
            l<Boolean, t> lVar = this.e;
            if (lVar == null) {
                return false;
            }
            lVar.invoke(Boolean.TRUE);
            return false;
        }
    }

    public static final class d implements b2.h<Drawable> {
        final /* synthetic */ String a;
        final /* synthetic */ ImageView b;
        final /* synthetic */ Context c;
        final /* synthetic */ Integer d;
        final /* synthetic */ l<Boolean, t> e;
        final /* synthetic */ Integer f;
        final /* synthetic */ boolean g;

        /* JADX WARN: Multi-variable type inference failed */
        d(String str, ImageView imageView, Context context, Integer num, l<? super Boolean, t> lVar, Integer num2, boolean z) {
            this.a = str;
            this.b = imageView;
            this.c = context;
            this.d = num;
            this.e = lVar;
            this.f = num2;
            this.g = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(Context context, ImageView imageView, String str, Integer num, l lVar, Integer num2, boolean z) {
            k.f(context, "$context");
            k.f(imageView, "$iv");
            k.f(str, "$url");
            b.g(b.a, context, imageView, str, num, lVar, num2, z, 0, 128, null);
        }

        public boolean b(q qVar, Object obj, j<Drawable> jVar, boolean z) {
            k.f(jVar, "target");
            final ImageView imageView = this.b;
            final Context context = this.c;
            final String str = this.a;
            final Integer num = this.d;
            final l<Boolean, t> lVar = this.e;
            final Integer num2 = this.f;
            final boolean z2 = this.g;
            imageView.post(new Runnable() { // from class: m0.d
                @Override // java.lang.Runnable
                public final void run() {
                    b.d.d(context, imageView, str, num, lVar, num2, z2);
                }
            });
            return false;
        }

        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public boolean a(Drawable drawable, Object obj, j<Drawable> jVar, k1.a aVar, boolean z) {
            k.f(drawable, "resource");
            k.f(obj, "model");
            k.f(jVar, "target");
            k.f(aVar, "dataSource");
            l<Boolean, t> lVar = this.e;
            if (lVar == null) {
                return false;
            }
            lVar.invoke(Boolean.TRUE);
            return false;
        }
    }

    private b() {
    }

    public final void h(Context context, ImageView imageView, String str, File file, Integer num, l<? super Boolean, t> lVar, Integer num2, boolean z, int i) {
        k.f(context, "context");
        k.f(imageView, "iv");
        k.f(str, "url");
        if (file == null || !file.exists() || file.isDirectory()) {
            g(this, context, imageView, str, num, lVar, num2, z, 0, 128, null);
            return;
        }
        if (a(context)) {
            return;
        }
        if (!u.g(str, ".gif", false, 2, null)) {
            com.bumptech.glide.k kVarL = com.bumptech.glide.c.u(context.getApplicationContext()).l(file);
            k.e(kVarL, "with(context.applicationContext).load(cache)");
            if (num2 != null) {
                b2.a aVarB0 = kVarL.b0(num2.intValue(), num2.intValue());
                k.e(aVarB0, "requestBuilder.override(size,size)");
                kVarL = (com.bumptech.glide.k) aVarB0;
            }
            if (z) {
                b2.a aVarG = kVarL.g();
                k.e(aVarG, "requestBuilder.dontAnimate()");
                kVarL = (com.bumptech.glide.k) aVarG;
            }
            if (num != null) {
                b2.a aVarI = ((com.bumptech.glide.k) kVarL.c0(num.intValue())).i(num.intValue());
                k.e(aVarI, "requestBuilder.placehold…).error(placeholderResId)");
                kVarL = (com.bumptech.glide.k) aVarI;
            }
            kVarL.t0(new d(str, imageView, context, num, lVar, num2, z)).E0(imageView);
            return;
        }
        b2.a aVarN0 = com.bumptech.glide.c.u(context.getApplicationContext()).d().G0(file).n0(0);
        k.e(aVarN0, "with(context.application…().load(cache).timeout(0)");
        com.bumptech.glide.k kVar = (com.bumptech.glide.k) aVarN0;
        if (num2 != null) {
            b2.a aVarB1 = kVar.b0(num2.intValue(), num2.intValue());
            k.e(aVarB1, "requestBuilder.override(size,size)");
            kVar = (com.bumptech.glide.k) aVarB1;
        }
        if (z) {
            b2.a aVarG2 = kVar.g();
            k.e(aVarG2, "requestBuilder.dontAnimate()");
            kVar = (com.bumptech.glide.k) aVarG2;
        }
        if (num != null) {
            b2.a aVarI2 = ((com.bumptech.glide.k) kVar.c0(num.intValue())).i(num.intValue());
            k.e(aVarI2, "requestBuilder.placehold…).error(placeholderResId)");
            kVar = (com.bumptech.glide.k) aVarI2;
        }
        kVar.t0(new c(str, imageView, context, num, lVar, num2, z, i)).E0(imageView);
    }

    private final h1.b c(Context context) {
        if (e == null) {
            synchronized (b.class) {
                if (e == null) {
                    e = h1.b.a0(new File(context.getCacheDir(), c), 1, 1, d);
                }
                t tVar = t.a;
            }
        }
        h1.b bVar = e;
        k.c(bVar);
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void g(b bVar, Context context, ImageView imageView, String str, Integer num, l lVar, Integer num2, boolean z, int i, int i2, Object obj) {
        bVar.f(context, imageView, str, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : lVar, (i2 & 32) != 0 ? null : num2, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? -1 : i);
    }

    public final boolean a(Context context) {
        k.f(context, "context");
        if (context instanceof Activity) {
            return ((Activity) context).isDestroyed();
        }
        if (!(context instanceof ContextWrapper)) {
            return false;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        k.e(baseContext, "context.baseContext");
        return a(baseContext);
    }

    public final File b(Context context, String str) {
        k.f(context, "context");
        k.f(str, "url");
        e2.a aVarC = e2.a.c();
        k.e(aVarC, "obtain()");
        try {
            h1.b.e eVarY = c(context).Y(new o1.k().b(new i(str, aVarC)));
            if (eVarY != null) {
                return eVarY.a(0);
            }
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void d(Context context, String str, File file) throws Throwable {
        Throwable th;
        Exception e2;
        File fileB;
        File fileB2;
        BufferedOutputStream bufferedOutputStream;
        Throwable th2;
        Throwable th3;
        k.f(context, "context");
        k.f(str, "url");
        if (file == null || file.isDirectory()) {
            return;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                e2.a aVarC = e2.a.c();
                k.e(aVarC, "obtain()");
                h1.b.c cVarO = c(context).O(new o1.k().b(new i(str, aVarC)));
                if (cVarO != null) {
                    try {
                        try {
                            File fileF = cVarO.f(0);
                            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                            try {
                                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileF));
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i = bufferedInputStream2.read(bArr);
                                        if (i == -1) {
                                            break;
                                        } else {
                                            bufferedOutputStream.write(bArr, 0, i);
                                        }
                                    }
                                    bufferedOutputStream.flush();
                                    cVarO.e();
                                    cVarO.b();
                                    bufferedInputStream = bufferedInputStream2;
                                } catch (Throwable th4) {
                                    th3 = th4;
                                    cVarO.b();
                                    throw th3;
                                }
                            } catch (Throwable th5) {
                                th2 = th5;
                                th3 = th2;
                                cVarO.b();
                                throw th3;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            f fVar = f.a;
                            fVar.a(null);
                            fVar.a(null);
                            String strB = h.b(file);
                            fileB2 = b(context, str);
                            if (fileB2 == null || TextUtils.equals(strB, h.b(fileB2))) {
                                return;
                            }
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                    }
                } else {
                    bufferedOutputStream = null;
                }
                f fVar2 = f.a;
                fVar2.a(bufferedInputStream);
                fVar2.a(bufferedOutputStream);
                String strB2 = h.b(file);
                fileB2 = b(context, str);
                if (fileB2 == null || TextUtils.equals(strB2, h.b(fileB2))) {
                    return;
                }
            } catch (Throwable th7) {
                th = th7;
                f fVar3 = f.a;
                fVar3.a(null);
                fVar3.a(null);
                String strB3 = h.b(file);
                fileB = b(context, str);
                if (fileB != null && !TextUtils.equals(strB3, h.b(fileB))) {
                    fileB.delete();
                }
                throw th;
            }
        } catch (Exception e4) {
            e2 = e4;
        } catch (Throwable th8) {
            th = th8;
            f fVar4 = f.a;
            fVar4.a(null);
            fVar4.a(null);
            String strB4 = h.b(file);
            fileB = b(context, str);
            if (fileB != null) {
                fileB.delete();
            }
            throw th;
        }
        fileB2.delete();
    }

    public final boolean e(Context context, String str) throws Throwable {
        k.f(context, "context");
        k.f(str, "url");
        File fileB = b(context, str);
        if (fileB != null && !fileB.isDirectory()) {
            return true;
        }
        try {
            if (a(context)) {
                return false;
            }
            d(context, str, (File) com.bumptech.glide.c.u(context.getApplicationContext()).h().H0(g.a(str)).L0().get());
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final void f(Context context, ImageView imageView, String str, Integer num, l<? super Boolean, t> lVar, Integer num2, boolean z, int i) {
        if (a(context)) {
            return;
        }
        if (u.g(str, ".gif", false, 2, null)) {
            com.bumptech.glide.k kVarH0 = com.bumptech.glide.c.u(context.getApplicationContext()).d().H0(g.a(str));
            k.e(kVarH0, "with(context.application…().load(url.toGlideUrl())");
            if (num2 != null) {
                b2.a aVarB0 = kVarH0.b0(num2.intValue(), num2.intValue());
                k.e(aVarB0, "requestBuilder.override(size,size)");
                kVarH0 = (com.bumptech.glide.k) aVarB0;
            }
            if (z) {
                b2.a aVarG = kVarH0.g();
                k.e(aVarG, "requestBuilder.dontAnimate()");
                kVarH0 = (com.bumptech.glide.k) aVarG;
            }
            if (num != null) {
                b2.a aVarI = ((com.bumptech.glide.k) kVarH0.c0(num.intValue())).i(num.intValue());
                k.e(aVarI, "requestBuilder.placehold…urceId).error(resourceId)");
                kVarH0 = (com.bumptech.glide.k) aVarI;
            }
            ((com.bumptech.glide.k) kVarH0.t0(new a(lVar, i)).f(m1.j.d)).E0(imageView);
            return;
        }
        com.bumptech.glide.k kVarM = com.bumptech.glide.c.u(context.getApplicationContext()).m(g.a(str));
        k.e(kVarM, "with(context.application…t).load(url.toGlideUrl())");
        if (num2 != null) {
            b2.a aVarB1 = kVarM.b0(num2.intValue(), num2.intValue());
            k.e(aVarB1, "requestBuilder.override(size,size)");
            kVarM = (com.bumptech.glide.k) aVarB1;
        }
        if (z) {
            b2.a aVarG2 = kVarM.g();
            k.e(aVarG2, "requestBuilder.dontAnimate()");
            kVarM = (com.bumptech.glide.k) aVarG2;
        }
        if (num != null) {
            b2.a aVarI2 = ((com.bumptech.glide.k) kVarM.c0(num.intValue())).i(num.intValue());
            k.e(aVarI2, "requestBuilder.placehold…urceId).error(resourceId)");
            kVarM = (com.bumptech.glide.k) aVarI2;
        }
        ((com.bumptech.glide.k) kVarM.t0(new C0000b(lVar)).f(m1.j.d)).E0(imageView);
    }
}
