package g3;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.inject.Singleton;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class j {
    @Singleton
    static Executor a() {
        return new m(Executors.newSingleThreadExecutor());
    }
}
