package r1;

import com.bumptech.glide.load.data.j;
import java.io.InputStream;
import k1.h;
import q1.i;
import q1.o;
import q1.p;
import q1.q;
import q1.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements p<i, InputStream> {
    public static final k1.g<Integer> b = k1.g.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);
    private final o<i, i> a;

    /* JADX INFO: renamed from: r1.a$a, reason: collision with other inner class name */
    public static class C0005a implements q<i, InputStream> {
        private final o<i, i> a = new o<>(500L);

        public void e() {
        }

        public p<i, InputStream> c(t tVar) {
            return new a(this.a);
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public boolean a(i iVar) {
        return true;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public p.a<InputStream> b(i iVar, int i, int i2, h hVar) {
        o<i, i> oVar = this.a;
        if (oVar != null) {
            i iVarA = oVar.a(iVar, 0, 0);
            if (iVarA == null) {
                this.a.b(iVar, 0, 0, iVar);
            } else {
                iVar = iVarA;
            }
        }
        return new p.a<>(iVar, new j(iVar, ((Integer) hVar.c(b)).intValue()));
    }

    public a(o<i, i> oVar) {
        this.a = oVar;
    }
}
