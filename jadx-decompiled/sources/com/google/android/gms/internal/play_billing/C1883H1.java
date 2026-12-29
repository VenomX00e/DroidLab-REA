package com.google.android.gms.internal.play_billing;

import p005B.AbstractC0025a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.H1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1883H1 extends C1877F1 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C1886I1 f6555p;

    public C1883H1(C1886I1 c1886i1) {
        this.f6555p = c1886i1;
    }

    @Override // com.google.android.gms.internal.play_billing.C1877F1
    /* JADX INFO: renamed from: b */
    public final String mo3825b() {
        C1880G1 c1880g1 = (C1880G1) this.f6555p.f6557i.get();
        return c1880g1 == null ? "Completer object has been garbage collected, future will fail soon" : AbstractC0025a.m48j("tag=[", String.valueOf(c1880g1.f6545a), "]");
    }
}
