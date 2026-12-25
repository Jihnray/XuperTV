package l8;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface a extends h9.a {

    /* JADX INFO: renamed from: l8.a$a, reason: collision with other inner class name */
    public static final class C0005a {
        public static /* synthetic */ void a(a aVar, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getQrToken");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            aVar.y(z);
        }
    }

    void y(boolean z);
}
