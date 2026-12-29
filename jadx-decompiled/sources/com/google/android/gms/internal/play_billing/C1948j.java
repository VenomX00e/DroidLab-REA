package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1948j extends AbstractC2686a {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f6655g;

    public /* synthetic */ C1948j(int i4) {
        this.f6655g = i4;
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: T */
    public final long mo3996T() {
        switch (this.f6655g) {
            case 0:
                return SystemClock.elapsedRealtimeNanos();
            default:
                return SystemClock.elapsedRealtime() * 1000000;
        }
    }
}
