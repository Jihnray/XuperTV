package o3;

import android.app.job.JobParameters;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class u implements Runnable {
    public final /* synthetic */ JobInfoSchedulerService a;
    public final /* synthetic */ JobParameters b;

    public /* synthetic */ u(JobInfoSchedulerService jobInfoSchedulerService, JobParameters jobParameters) {
        this.a = jobInfoSchedulerService;
        this.b = jobParameters;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JobInfoSchedulerService.a(this.a, this.b);
    }
}
