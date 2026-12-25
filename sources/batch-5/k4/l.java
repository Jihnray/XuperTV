package k4;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l implements u3.a {
    private static u3.a e;
    private final Context a;
    private boolean b;
    private final ScheduledExecutorService c;
    private final ExecutorService d;

    static synchronized u3.a d(Context context) {
        a4.n.j(context, "Context must not be null");
        if (e == null) {
            e = new l(context.getApplicationContext());
        }
        return e;
    }

    private static final SharedPreferences g(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    @Override // u3.a
    public final Task<u3.b> a() {
        final v4.i iVar = new v4.i();
        this.d.execute(new Runnable() { // from class: k4.h
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e(iVar);
            }
        });
        return iVar.a();
    }

    protected final long b() {
        long j2 = g(this.a).getLong("app_set_id_last_used_time", -1L);
        if (j2 != -1) {
            return j2 + 33696000000L;
        }
        return -1L;
    }

    final /* synthetic */ void e(v4.i iVar) {
        String string = g(this.a).getString("app_set_id", null);
        long jB = b();
        if (string == null || e4.g.b().currentTimeMillis() > jB) {
            string = UUID.randomUUID().toString();
            try {
                Context context = this.a;
                if (!g(context).edit().putString("app_set_id", string).commit()) {
                    String strValueOf = String.valueOf(context.getPackageName());
                    Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID generated for App ".concat(strValueOf) : new String("Failed to store app set ID generated for App "));
                    throw new k("Failed to store the app set ID.");
                }
                h(context);
                Context context2 = this.a;
                if (!g(context2).edit().putLong("app_set_id_creation_time", e4.g.b().currentTimeMillis()).commit()) {
                    String strValueOf2 = String.valueOf(context2.getPackageName());
                    Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to store app set ID creation time for App ".concat(strValueOf2) : new String("Failed to store app set ID creation time for App "));
                    throw new k("Failed to store the app set ID creation time.");
                }
            } catch (k e2) {
                iVar.b(e2);
                return;
            }
        } else {
            try {
                h(this.a);
            } catch (k e3) {
                iVar.b(e3);
                return;
            }
        }
        iVar.c(new u3.b(string, 1));
    }

    l(Context context) {
        this.b = false;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.c = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.d = Executors.newSingleThreadExecutor();
        this.a = context;
        if (!this.b) {
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(new j(this, null), 0L, 86400L, TimeUnit.SECONDS);
            this.b = true;
        }
    }

    protected static final void f(Context context) {
        String str;
        String str2;
        if (!g(context).edit().remove("app_set_id").commit()) {
            String strValueOf = String.valueOf(context.getPackageName());
            if (strValueOf.length() != 0) {
                str2 = "Failed to clear app set ID generated for App ".concat(strValueOf);
            } else {
                str2 = new String("Failed to clear app set ID generated for App ");
            }
            Log.e("AppSet", str2);
        }
        if (!g(context).edit().remove("app_set_id_last_used_time").commit()) {
            String strValueOf2 = String.valueOf(context.getPackageName());
            if (strValueOf2.length() != 0) {
                str = "Failed to clear app set ID last used time for App ".concat(strValueOf2);
            } else {
                str = new String("Failed to clear app set ID last used time for App ");
            }
            Log.e("AppSet", str);
        }
    }

    private static final void h(Context context) throws k {
        String str;
        SharedPreferences sharedPreferencesG = g(context);
        if (!sharedPreferencesG.edit().putLong("app_set_id_last_used_time", e4.g.b().currentTimeMillis()).commit()) {
            String strValueOf = String.valueOf(context.getPackageName());
            if (strValueOf.length() != 0) {
                str = "Failed to store app set ID last used time for App ".concat(strValueOf);
            } else {
                str = new String("Failed to store app set ID last used time for App ");
            }
            Log.e("AppSet", str);
            throw new k("Failed to store the app set ID last used time.");
        }
    }
}
