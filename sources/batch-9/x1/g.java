package x1;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.k;
import com.bumptech.glide.l;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class g {
    private final i1.a a;
    private final Handler b;
    private final List<b> c;
    final l d;
    private final n1.d e;
    private boolean f;
    private boolean g;
    private boolean h;
    private k<Bitmap> i;
    private a j;
    private boolean k;
    private a l;
    private Bitmap m;
    private k1.l<Bitmap> n;
    private a o;
    private int p;
    private int q;
    private int r;

    static class a extends c2.c<Bitmap> {
        private final Handler d;
        final int e;
        private final long f;
        private Bitmap g;

        public void onLoadCleared(Drawable drawable) {
            this.g = null;
        }

        Bitmap a() {
            return this.g;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void onResourceReady(Bitmap bitmap, d2.b<? super Bitmap> bVar) {
            this.g = bitmap;
            this.d.sendMessageAtTime(this.d.obtainMessage(1, this), this.f);
        }

        a(Handler handler, int i, long j) {
            this.d = handler;
            this.e = i;
            this.f = j;
        }
    }

    public interface b {
        void a();
    }

    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                g.this.n((a) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            g.this.d.f((a) message.obj);
            return false;
        }
    }

    g(com.bumptech.glide.c cVar, i1.a aVar, int i, int i2, k1.l<Bitmap> lVar, Bitmap bitmap) {
        this(cVar.g(), com.bumptech.glide.c.u(cVar.i()), aVar, null, j(com.bumptech.glide.c.u(cVar.i()), i, i2), lVar, bitmap);
    }

    private void s() {
        this.f = false;
    }

    void n(a aVar) {
        this.g = false;
        if (this.k) {
            this.b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f) {
            if (this.h) {
                this.b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.o = aVar;
                return;
            }
        }
        if (aVar.a() != null) {
            o();
            a aVar2 = this.j;
            this.j = aVar;
            for (int size = this.c.size() - 1; size >= 0; size--) {
                this.c.get(size).a();
            }
            if (aVar2 != null) {
                this.b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m();
    }

    private static k1.f g() {
        return new e2.b(Double.valueOf(Math.random()));
    }

    private void m() {
        if (!this.f || this.g) {
            return;
        }
        if (this.h) {
            f2.k.a(this.o == null, "Pending target must be null when starting from the first frame");
            this.a.f();
            this.h = false;
        }
        a aVar = this.o;
        if (aVar != null) {
            this.o = null;
            n(aVar);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.a.d());
        this.a.b();
        this.l = new a(this.b, this.a.g(), jUptimeMillis);
        this.i.u0(b2.i.v0(g())).H0(this.a).B0(this.l);
    }

    private void o() {
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.e.c(bitmap);
            this.m = null;
        }
    }

    private void r() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.k = false;
        m();
    }

    void a() {
        this.c.clear();
        o();
        s();
        a aVar = this.j;
        if (aVar != null) {
            this.d.f(aVar);
            this.j = null;
        }
        a aVar2 = this.l;
        if (aVar2 != null) {
            this.d.f(aVar2);
            this.l = null;
        }
        a aVar3 = this.o;
        if (aVar3 != null) {
            this.d.f(aVar3);
            this.o = null;
        }
        this.a.clear();
        this.k = true;
    }

    ByteBuffer b() {
        return this.a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.j;
        return aVar != null ? aVar.a() : this.m;
    }

    int d() {
        a aVar = this.j;
        if (aVar != null) {
            return aVar.e;
        }
        return -1;
    }

    Bitmap e() {
        return this.m;
    }

    int f() {
        return this.a.c();
    }

    int h() {
        return this.r;
    }

    int i() {
        return this.a.i();
    }

    int k() {
        return this.a.h() + this.p;
    }

    int l() {
        return this.q;
    }

    void q() {
        f2.k.a(!this.f, "Can't restart a running animation");
        this.h = true;
        a aVar = this.o;
        if (aVar != null) {
            this.d.f(aVar);
            this.o = null;
        }
    }

    void t(b bVar) {
        if (this.k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.c.isEmpty();
        this.c.add(bVar);
        if (zIsEmpty) {
            r();
        }
    }

    void u(b bVar) {
        this.c.remove(bVar);
        if (this.c.isEmpty()) {
            s();
        }
    }

    private static k<Bitmap> j(l lVar, int i, int i2) {
        return lVar.b().u0(((b2.i) ((b2.i) b2.i.u0(m1.j.b).s0(true)).m0(true)).b0(i, i2));
    }

    void p(k1.l<Bitmap> lVar, Bitmap bitmap) {
        this.n = (k1.l) f2.k.d(lVar);
        this.m = (Bitmap) f2.k.d(bitmap);
        this.i = this.i.u0(new b2.i().p0(lVar));
        this.p = f2.l.i(bitmap);
        this.q = bitmap.getWidth();
        this.r = bitmap.getHeight();
    }

    g(n1.d dVar, l lVar, i1.a aVar, Handler handler, k<Bitmap> kVar, k1.l<Bitmap> lVar2, Bitmap bitmap) {
        this.c = new ArrayList();
        this.d = lVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.e = dVar;
        this.b = handler;
        this.i = kVar;
        this.a = aVar;
        p(lVar2, bitmap);
    }
}
