package ne;

import java.io.Closeable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class w0 extends y implements Closeable {
    public static final a c = new a(null);

    public static final class a extends wd.b<y, w0> {

        /* JADX INFO: renamed from: ne.w0$a$a, reason: collision with other inner class name */
        static final class C0039a extends kotlin.jvm.internal.l implements ee.l<wd.g.b, w0> {
            public static final C0039a e = new C0039a();

            C0039a() {
                super(1);
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final w0 invoke(wd.g.b bVar) {
                if (bVar instanceof w0) {
                    return (w0) bVar;
                }
                return null;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        private a() {
            super(y.b, C0039a.e);
        }
    }
}
