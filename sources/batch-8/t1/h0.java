package t1;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h0 implements k1.j<InputStream, Bitmap> {
    private final u a;
    private final n1.b b;

    static class a implements u.b {
        private final e0 a;
        private final f2.d b;

        @Override // t1.u.b
        public void a(n1.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.b.a();
            if (iOExceptionA != null) {
                if (bitmap == null) {
                    throw iOExceptionA;
                }
                dVar.c(bitmap);
                throw iOExceptionA;
            }
        }

        @Override // t1.u.b
        public void b() {
            this.a.b();
        }

        a(e0 e0Var, f2.d dVar) {
            this.a = e0Var;
            this.b = dVar;
        }
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public m1.v<Bitmap> b(InputStream inputStream, int i, int i2, k1.h hVar) {
        e0 e0Var;
        boolean z;
        if (inputStream instanceof e0) {
            e0Var = (e0) inputStream;
            z = false;
        } else {
            e0Var = new e0(inputStream, this.b);
            z = true;
        }
        f2.d dVarB = f2.d.b(e0Var);
        try {
            return this.a.e(new f2.i(dVarB), i, i2, hVar, new a(e0Var, dVarB));
        } finally {
            dVarB.c();
            if (z) {
                e0Var.c();
            }
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(InputStream inputStream, k1.h hVar) {
        return this.a.p(inputStream);
    }

    public h0(u uVar, n1.b bVar) {
        this.a = uVar;
        this.b = bVar;
    }
}
