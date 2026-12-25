package q2;

import android.app.Application;
import com.core.sysopt.so.SoOptimizer;
import io.reactivex.functions.Consumer;
import io.reactivex.plugins.RxJavaPlugins;
import s2.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Throwable th) {
    }

    public static void b(Application application) {
        t2.a.a();
        SoOptimizer.bindApplication(application);
        new d().f(application);
        RxJavaPlugins.setErrorHandler(new Consumer() { // from class: q2.a
            public final void accept(Object obj) {
                b.c((Throwable) obj);
            }
        });
    }

    public static void d(Application application) {
        r2.b.a(application);
    }
}
