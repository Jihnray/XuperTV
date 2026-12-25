package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import o3.o;
import o3.q;
import o3.r;
import o3.s;
import o3.t;
import o3.u;
import s3.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class JobInfoSchedulerService extends JobService {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(JobParameters jobParameters) {
        t.a(this, jobParameters, false);
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        String strA = r.a(q.a(jobParameters), "backendName");
        String strA2 = r.a(q.a(jobParameters), "extras");
        int iA = o.a(q.a(jobParameters), "priority");
        int iA2 = o.a(q.a(jobParameters), "attemptNumber");
        g3.t.f(s.a(this));
        g3.o.a aVarD = g3.o.a().b(strA).d(a.b(iA));
        if (strA2 != null) {
            aVarD.c(Base64.decode(strA2, 0));
        }
        g3.t.c().e().v(aVarD.a(), iA2, new u(this, jobParameters));
        return true;
    }
}
