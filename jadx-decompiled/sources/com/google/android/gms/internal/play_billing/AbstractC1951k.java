package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1951k {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2686a f6657a;

    static {
        C1948j c1948j;
        try {
            SystemClock.elapsedRealtimeNanos();
            c1948j = new C1948j(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            c1948j = new C1948j(1);
        }
        f6657a = c1948j;
    }
}
