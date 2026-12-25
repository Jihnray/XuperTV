package o3;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class p implements r0 {
    private final Context a;
    private final p3.d b;
    private final z c;

    @Override // o3.r0
    public void a(g3.o oVar, int i) {
        b(oVar, i, false);
    }

    @Override // o3.r0
    public void b(g3.o oVar, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobSchedulerA = e.a(this.a.getSystemService("jobscheduler"));
        int iC = c(oVar);
        if (!z && d(jobSchedulerA, iC, i)) {
            l3.a.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", oVar);
            return;
        }
        long jL = this.b.L(oVar);
        JobInfo.Builder builderC = this.c.c(new JobInfo.Builder(iC, componentName), oVar.d(), jL, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", oVar.b());
        persistableBundle.putInt("priority", s3.a.a(oVar.d()));
        if (oVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(oVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        l3.a.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", new Object[]{oVar, Integer.valueOf(iC), Long.valueOf(this.c.g(oVar.d(), jL, i)), Long.valueOf(jL), Integer.valueOf(i)});
        jobSchedulerA.schedule(builderC.build());
    }

    int c(g3.o oVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(oVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(s3.a.a(oVar.d())).array());
        if (oVar.c() != null) {
            adler32.update(oVar.c());
        }
        return (int) adler32.getValue();
    }

    public p(Context context, p3.d dVar, z zVar) {
        this.a = context;
        this.b = dVar;
        this.c = zVar;
    }

    private boolean d(JobScheduler jobScheduler, int i, int i2) {
        Iterator it = jobScheduler.getAllPendingJobs().iterator();
        while (it.hasNext()) {
            JobInfo jobInfoA = m.a(it.next());
            int i3 = jobInfoA.getExtras().getInt("attemptNumber");
            if (jobInfoA.getId() == i) {
                if (i3 < i2) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
