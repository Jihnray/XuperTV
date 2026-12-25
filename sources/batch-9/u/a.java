package u;

import android.graphics.Typeface;
import android.os.Handler;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class a {
    private final f.c a;
    private final Handler b;

    /* JADX INFO: renamed from: u.a$a, reason: collision with other inner class name */
    class RunnableC0000a implements Runnable {
        final /* synthetic */ f.c a;
        final /* synthetic */ Typeface b;

        RunnableC0000a(f.c cVar, Typeface typeface) {
            this.a = cVar;
            this.b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ f.c a;
        final /* synthetic */ int b;

        b(f.c cVar, int i) {
            this.a = cVar;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b);
        }
    }

    private void a(int i) {
        this.b.post(new b(this.a, i));
    }

    private void c(Typeface typeface) {
        this.b.post(new RunnableC0000a(this.a, typeface));
    }

    a(f.c cVar, Handler handler) {
        this.a = cVar;
        this.b = handler;
    }

    void b(e.C0001e c0001e) {
        if (c0001e.a()) {
            c(c0001e.a);
        } else {
            a(c0001e.b);
        }
    }
}
