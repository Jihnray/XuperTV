package q6;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface b extends h9.a {

    public static final class a {
        public static /* synthetic */ void a(b bVar, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enterHome");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            bVar.n3(z);
        }
    }

    void n3(boolean z);
}
