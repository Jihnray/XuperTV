package g;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.j1;
import androidx.core.view.k1;
import androidx.core.view.l1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h {
    private Interpolator c;
    k1 d;
    private boolean e;
    private long b = -1L;
    private final l1 f = new a();
    final ArrayList<j1> a = new ArrayList<>();

    class a extends l1 {
        private boolean a = false;
        private int b = 0;

        void d() {
            this.b = 0;
            this.a = false;
            h.this.b();
        }

        a() {
        }

        public void b(View view) {
            int i8 = this.b + 1;
            this.b = i8;
            if (i8 == h.this.a.size()) {
                k1 k1Var = h.this.d;
                if (k1Var != null) {
                    k1Var.b(null);
                }
                d();
            }
        }

        public void c(View view) {
            if (this.a) {
                return;
            }
            this.a = true;
            k1 k1Var = h.this.d;
            if (k1Var != null) {
                k1Var.c(null);
            }
        }
    }

    void b() {
        this.e = false;
    }

    public void a() {
        if (this.e) {
            Iterator<j1> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.e = false;
        }
    }

    public h c(j1 j1Var) {
        if (!this.e) {
            this.a.add(j1Var);
        }
        return this;
    }

    public h d(j1 j1Var, j1 j1Var2) {
        this.a.add(j1Var);
        j1Var2.h(j1Var.c());
        this.a.add(j1Var2);
        return this;
    }

    public h e(long j2) {
        if (!this.e) {
            this.b = j2;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.e) {
            this.c = interpolator;
        }
        return this;
    }

    public h g(k1 k1Var) {
        if (!this.e) {
            this.d = k1Var;
        }
        return this;
    }

    public void h() {
        if (this.e) {
            return;
        }
        for (j1 j1Var : this.a) {
            long j2 = this.b;
            if (j2 >= 0) {
                j1Var.d(j2);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                j1Var.e(interpolator);
            }
            if (this.d != null) {
                j1Var.f(this.f);
            }
            j1Var.j();
        }
        this.e = true;
    }
}
