package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import p008B2.C0039g;
import p013C2.RunnableC0077C;
import p013C2.RunnableC0095V;
import p089T1.C1385i;
import p089T1.C1393q;
import p109Z1.C1520j;
import p129d2.AbstractC2017a;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f6450i = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i4 = jobParameters.getExtras().getInt("priority");
        int i5 = jobParameters.getExtras().getInt("attemptNumber");
        C1393q.m2458b(getApplicationContext());
        C0039g c0039gM2454a = C1385i.m2454a();
        c0039gM2454a.m97P(string);
        c0039gM2454a.f100l = AbstractC2017a.m4262b(i4);
        if (string2 != null) {
            c0039gM2454a.f99k = Base64.decode(string2, 0);
        }
        C1520j c1520j = C1393q.m2457a().f4985d;
        c1520j.f5301e.execute(new RunnableC0077C(i5, 2, c1520j, c0039gM2454a.m122v(), new RunnableC0095V(this, 26, jobParameters)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
