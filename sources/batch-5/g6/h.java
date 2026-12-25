package g6;

import android.content.Context;
import z4.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h {

    public interface a<T> {
        String a(T t);
    }

    public static z4.d<?> c(final String str, final a<Context> aVar) {
        return z4.d.k(f.class).b(r.j(Context.class)).f(new z4.h() { // from class: g6.g
            public final Object a(z4.e eVar) {
                return h.d(str, aVar, eVar);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f d(String str, a aVar, z4.e eVar) {
        return f.a(str, aVar.a((Context) eVar.a(Context.class)));
    }

    public static z4.d<?> b(String str, String str2) {
        return z4.d.j(f.a(str, str2), f.class);
    }
}
