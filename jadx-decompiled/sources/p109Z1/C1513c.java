package p109Z1;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Set;
import java.util.zip.Adler32;
import p077Q1.EnumC1266c;
import p089T1.C1385i;
import p114a2.C1641i;
import p114a2.InterfaceC1636d;
import p129d2.AbstractC2017a;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: Z1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1513c {

    /* JADX INFO: renamed from: a */
    public final Context f5274a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1636d f5275b;

    /* JADX INFO: renamed from: c */
    public final C1511a f5276c;

    public C1513c(Context context, InterfaceC1636d interfaceC1636d, C1511a c1511a) {
        this.f5274a = context;
        this.f5275b = interfaceC1636d;
        this.f5276c = c1511a;
    }

    /* JADX INFO: renamed from: a */
    public final void m2743a(C1385i c1385i, int i4, boolean z4) {
        Context context = this.f5274a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = c1385i.f4965a;
        String str2 = c1385i.f4965a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        EnumC1266c enumC1266c = c1385i.f4967c;
        adler32.update(byteBufferAllocate.putInt(AbstractC2017a.m4261a(enumC1266c)).array());
        byte[] bArr = c1385i.f4966b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z4) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i5 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i5 < i4) {
                        break;
                    }
                    AbstractC3457a.m6065v("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", c1385i);
                    return;
                }
            }
        }
        Cursor cursorRawQuery = ((C1641i) this.f5275b).m3205a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str2, String.valueOf(AbstractC2017a.m4261a(enumC1266c))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            C1511a c1511a = this.f5276c;
            builder.setMinimumLatency(c1511a.m2742a(enumC1266c, jLongValue, i4));
            Set set = ((C1512b) c1511a.f5270b.get(enumC1266c)).f5273c;
            if (set.contains(EnumC1514d.f5277i)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(EnumC1514d.f5279k)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(EnumC1514d.f5278j)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i4);
            persistableBundle.putString("backendName", str2);
            persistableBundle.putInt("priority", AbstractC2017a.m4261a(enumC1266c));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {c1385i, Integer.valueOf(value), Long.valueOf(c1511a.m2742a(enumC1266c, jLongValue, i4)), lValueOf, Integer.valueOf(i4)};
            String strConcat = "TRuntime.".concat("JobInfoScheduler");
            if (Log.isLoggable(strConcat, 3)) {
                Log.d(strConcat, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }
}
