package t8;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import com.mobile.autoupdate.R;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import v2.f;
import v8.d;
import w6.b;
import w8.c;
import z8.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a {
    private static a c;
    private final List<c> a = new ArrayList();
    private d7.a b;

    /* JADX INFO: renamed from: t8.a$a, reason: collision with other inner class name */
    class C0024a extends x6.a {
        final /* synthetic */ boolean a;
        final /* synthetic */ Context b;

        /* JADX INFO: renamed from: t8.a$a$a, reason: collision with other inner class name */
        class C0025a implements Observer<v8.c<String, String>> {
            public void onComplete() {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
            }

            C0025a() {
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public void onNext(v8.c<String, String> cVar) {
                a.this.k(cVar.a, cVar.b);
                Iterator it = new ArrayList(a.this.a).iterator();
                while (it.hasNext()) {
                    ((c) it.next()).P2();
                }
                a.this.b = null;
            }
        }

        /* JADX INFO: renamed from: t8.a$a$b */
        class b implements Callable<v8.c<String, String>> {
            b() {
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public v8.c<String, String> call() {
                String strB = e.b(new File(a.this.b.i()));
                if (strB == null || strB.isEmpty()) {
                    strB = "apkMd5 is empty";
                }
                String strI = a.this.b.i();
                if (strI == null || strI.trim().isEmpty()) {
                    strI = "pathMd5 is empty";
                }
                return new v8.c<>(strB, strI);
            }
        }

        C0024a(boolean z, Context context) {
            this.a = z;
            this.b = context;
        }

        public void a() {
            super.a();
            Observable.fromCallable(new b()).compose(f.b()).subscribe(new C0025a());
        }

        public void d(long j, long j2) {
            super.d(j, j2);
            Iterator it = a.this.a.iterator();
            while (it.hasNext()) {
                ((c) it.next()).h1(j, j2);
            }
        }

        public void e(e7.a aVar) {
            super.e(aVar);
            a.this.j(aVar);
            Iterator it = new ArrayList(a.this.a).iterator();
            while (it.hasNext()) {
                ((c) it.next()).r0(aVar);
            }
            if (this.a) {
                a9.a.a(this.b.getApplicationContext(), this.b.getApplicationContext().getString(R.string.normal_upgrade_download_fail), 0);
            }
            a.this.b = null;
        }

        public void onStart() {
            super.onStart();
            Iterator it = a.this.a.iterator();
            while (it.hasNext()) {
                ((c) it.next()).S();
            }
        }
    }

    public static a f() {
        if (c == null) {
            c = new a();
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Throwable th) {
        d7.a aVar = this.b;
        if (aVar == null) {
            return;
        }
        String strF = aVar.f();
        if (TextUtils.isEmpty(strF)) {
            return;
        }
        y8.a.b(Uri.parse(strF).getHost(), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(String str, String str2) {
        d7.a aVar = this.b;
        if (aVar == null) {
            return;
        }
        String strF = aVar.f();
        if (TextUtils.isEmpty(strF)) {
            return;
        }
        y8.a.c(Uri.parse(strF).getHost(), (System.currentTimeMillis() - this.b.c()) / 1000, this.b.b(), (g(this.b.i()) ? "externalStorage_" : "internalStorage_") + str2, this.b.k(), str);
    }

    public long h(Context context, d dVar) {
        d7.a aVarD;
        if (dVar == null) {
            return 0L;
        }
        String strE = dVar.e();
        if (TextUtils.isEmpty(strE) || (aVarD = b.a(context).d(strE)) == null) {
            return 0L;
        }
        return aVarD.j();
    }

    public void i(c cVar) {
        this.a.add(cVar);
    }

    public void l(Context context, d dVar, boolean z) {
        if (dVar == null) {
            return;
        }
        String strG = dVar.g();
        String strF = dVar.f();
        String strE = dVar.e();
        String strC = dVar.c();
        if (TextUtils.isEmpty(strG) || TextUtils.isEmpty(strC)) {
            return;
        }
        x6.c cVarA = b.a(context);
        if (TextUtils.isEmpty(strE)) {
            a9.a.a(context, context.getString(R.string.get_md5_fail), 1);
            return;
        }
        d7.a aVarD = cVarA.d(strE);
        if (aVarD != null) {
            aVarD.G(strG);
            aVarD.s(strF);
            File file = new File(strC);
            d7.a aVar = this.b;
            if (aVar != null && aVar.p()) {
                return;
            }
            if (file.exists()) {
                String strB = e.b(file);
                if (strB != null && !strB.equals(strE)) {
                    cVarA.c(aVarD);
                }
            } else {
                cVarA.c(aVarD);
            }
            aVarD = null;
        }
        if (aVarD == null) {
            aVarD = new d7.a.a().c(strE).e(strG).b(strF).d(strC).a();
        }
        d7.a aVar2 = this.b;
        if (aVar2 == null || aVar2 == aVarD) {
            this.b = aVarD;
            if (!aVarD.o()) {
                this.b.v(new C0024a(z, context));
                cVarA.b(this.b);
            } else {
                Iterator it = new ArrayList(this.a).iterator();
                while (it.hasNext()) {
                    ((c) it.next()).P2();
                }
                this.b = null;
            }
        }
    }

    public void m(c cVar) {
        this.a.remove(cVar);
    }

    private a() {
    }

    private boolean g(String str) {
        return str.startsWith(Environment.getExternalStorageDirectory().getAbsolutePath());
    }
}
