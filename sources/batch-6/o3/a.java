package o3;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a implements r0 {
    private final Context a;
    private final p3.d b;
    private AlarmManager c;
    private final z d;
    private final r3.a e;

    public a(Context context, p3.d dVar, r3.a aVar, z zVar) {
        this(context, dVar, (AlarmManager) context.getSystemService("alarm"), aVar, zVar);
    }

    @Override // o3.r0
    public void a(g3.o oVar, int i) {
        b(oVar, i, false);
    }

    @Override // o3.r0
    public void b(g3.o oVar, int i, boolean z) {
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("backendName", oVar.b());
        builder.appendQueryParameter("priority", String.valueOf(s3.a.a(oVar.d())));
        if (oVar.c() != null) {
            builder.appendQueryParameter("extras", Base64.encodeToString(oVar.c(), 0));
        }
        Intent intent = new Intent(this.a, (Class<?>) AlarmManagerSchedulerBroadcastReceiver.class);
        intent.setData(builder.build());
        intent.putExtra("attemptNumber", i);
        if (!z && c(intent)) {
            l3.a.b("AlarmManagerScheduler", "Upload for context %s is already scheduled. Returning...", oVar);
            return;
        }
        long jL = this.b.L(oVar);
        long jG = this.d.g(oVar.d(), jL, i);
        l3.a.c("AlarmManagerScheduler", "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", new Object[]{oVar, Long.valueOf(jG), Long.valueOf(jL), Integer.valueOf(i)});
        this.c.set(3, this.e.a() + jG, PendingIntent.getBroadcast(this.a, 0, intent, Build.VERSION.SDK_INT >= 23 ? 67108864 : 0));
    }

    boolean c(Intent intent) {
        return PendingIntent.getBroadcast(this.a, 0, intent, Build.VERSION.SDK_INT >= 23 ? 603979776 : 536870912) != null;
    }

    a(Context context, p3.d dVar, AlarmManager alarmManager, r3.a aVar, z zVar) {
        this.a = context;
        this.b = dVar;
        this.c = alarmManager;
        this.e = aVar;
        this.d = zVar;
    }
}
