package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1974r1 extends AbstractC2686a {

    /* JADX INFO: renamed from: g */
    public final AtomicReferenceFieldUpdater f6699g;

    /* JADX INFO: renamed from: h */
    public final AtomicReferenceFieldUpdater f6700h;

    /* JADX INFO: renamed from: i */
    public final AtomicReferenceFieldUpdater f6701i;

    /* JADX INFO: renamed from: j */
    public final AtomicReferenceFieldUpdater f6702j;

    /* JADX INFO: renamed from: k */
    public final AtomicReferenceFieldUpdater f6703k;

    public C1974r1(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f6699g = atomicReferenceFieldUpdater;
        this.f6700h = atomicReferenceFieldUpdater2;
        this.f6701i = atomicReferenceFieldUpdater3;
        this.f6702j = atomicReferenceFieldUpdater4;
        this.f6703k = atomicReferenceFieldUpdater5;
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: U */
    public final void mo3816U(C1874E1 c1874e1, C1874E1 c1874e2) {
        this.f6700h.lazySet(c1874e1, c1874e2);
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: W */
    public final void mo3817W(C1874E1 c1874e1, Thread thread) {
        this.f6699g.lazySet(c1874e1, thread);
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: X */
    public final boolean mo3818X(C1877F1 c1877f1, C1908T0 c1908t0, C1908T0 c1908t1) {
        return AbstractC2686a.m5188V(this.f6702j, c1877f1, c1908t0, c1908t1);
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: Y */
    public final boolean mo3819Y(C1877F1 c1877f1, Object obj, Object obj2) {
        return AbstractC2686a.m5188V(this.f6703k, c1877f1, obj, obj2);
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: Z */
    public final boolean mo3820Z(C1877F1 c1877f1, C1874E1 c1874e1, C1874E1 c1874e2) {
        return AbstractC2686a.m5188V(this.f6701i, c1877f1, c1874e1, c1874e2);
    }
}
