package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import p008B2.C0039g;
import p013C2.RunnableC0077C;
import p013C2.RunnableC0083I;
import p089T1.C1385i;
import p089T1.C1393q;
import p109Z1.C1520j;
import p129d2.AbstractC2017a;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f6449a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i4 = intent.getExtras().getInt("attemptNumber");
        C1393q.m2458b(context);
        C0039g c0039gM2454a = C1385i.m2454a();
        c0039gM2454a.m97P(queryParameter);
        c0039gM2454a.f100l = AbstractC2017a.m4262b(iIntValue);
        if (queryParameter2 != null) {
            c0039gM2454a.f99k = Base64.decode(queryParameter2, 0);
        }
        C1520j c1520j = C1393q.m2457a().f4985d;
        c1520j.f5301e.execute(new RunnableC0077C(i4, 2, c1520j, c0039gM2454a.m122v(), new RunnableC0083I(9)));
    }
}
