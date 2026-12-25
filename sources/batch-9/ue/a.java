package ue;

import android.content.Context;
import ee.l;
import kotlin.jvm.internal.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private static final l<Throwable, t> a = C0007a.e;

    /* JADX INFO: renamed from: ue.a$a, reason: collision with other inner class name */
    static final class C0007a extends kotlin.jvm.internal.l implements l<Throwable, t> {
        public static final C0007a e = new C0007a();

        C0007a() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return t.a;
        }

        public final void invoke(Throwable th) {
            k.g(th, "throwable");
            th.printStackTrace();
        }
    }

    static final class b implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ l b;

        b(Context context, l lVar) {
            this.a = context;
            this.b = lVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.invoke(this.a);
        }
    }

    public static final void a(Context context, l<? super Context, t> lVar) {
        k.g(context, "$receiver");
        k.g(lVar, "f");
        ue.b bVar = ue.b.c;
        if (k.a(bVar.b(), Thread.currentThread())) {
            lVar.invoke(context);
        } else {
            bVar.a().post(new b(context, lVar));
        }
    }
}
