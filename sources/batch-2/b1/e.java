package b1;

import com.bigbee.db.EventDbModel;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface e {

    public static final class a {
        public static /* synthetic */ void a(e eVar, d dVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i & 1) != 0) {
                dVar = null;
            }
            eVar.a(dVar);
        }
    }

    void a(d dVar);

    void b(EventDbModel eventDbModel);

    void c(EventDbModel eventDbModel);
}
