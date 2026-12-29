package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p019D3.AbstractC0388i;
import p111a.AbstractC1541a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.J */
/* JADX INFO: loaded from: classes.dex */
public final class C1887J extends AbstractC1541a {

    /* JADX INFO: renamed from: b */
    public static final AtomicReferenceFieldUpdater f6559b = AtomicReferenceFieldUpdater.newUpdater(C1894M.class, Thread.class, "a");

    /* JADX INFO: renamed from: c */
    public static final AtomicReferenceFieldUpdater f6560c = AtomicReferenceFieldUpdater.newUpdater(C1894M.class, C1894M.class, "b");

    /* JADX INFO: renamed from: d */
    public static final AtomicReferenceFieldUpdater f6561d = AtomicReferenceFieldUpdater.newUpdater(AbstractC1896N.class, C1894M.class, "k");

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater f6562e = AtomicReferenceFieldUpdater.newUpdater(AbstractC1896N.class, C1881H.class, "j");

    /* JADX INFO: renamed from: f */
    public static final AtomicReferenceFieldUpdater f6563f = AtomicReferenceFieldUpdater.newUpdater(AbstractC1896N.class, Object.class, "i");

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: X */
    public final C1881H mo2845X(C1919Z c1919z) {
        return (C1881H) f6562e.getAndSet(c1919z, C1881H.f6549d);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: a0 */
    public final C1894M mo2846a0(C1919Z c1919z) {
        return (C1894M) f6561d.getAndSet(c1919z, C1894M.f6582c);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: c0 */
    public final void mo2847c0(C1894M c1894m, C1894M c1894m2) {
        f6560c.lazySet(c1894m, c1894m2);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: e0 */
    public final void mo2848e0(C1894M c1894m, Thread thread) {
        f6559b.lazySet(c1894m, thread);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: f0 */
    public final boolean mo2849f0(C1919Z c1919z, C1881H c1881h, C1881H c1881h2) {
        return AbstractC0388i.m926Y(f6562e, c1919z, c1881h, c1881h2);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: h0 */
    public final boolean mo2850h0(AbstractC1896N abstractC1896N, Object obj, Object obj2) {
        return AbstractC0388i.m926Y(f6563f, abstractC1896N, obj, obj2);
    }

    @Override // p111a.AbstractC1541a
    /* JADX INFO: renamed from: i0 */
    public final boolean mo2851i0(AbstractC1896N abstractC1896N, C1894M c1894m, C1894M c1894m2) {
        return AbstractC0388i.m926Y(f6561d, abstractC1896N, c1894m, c1894m2);
    }
}
