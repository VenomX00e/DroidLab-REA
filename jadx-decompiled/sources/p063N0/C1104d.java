package p063N0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p183p2.AbstractC2686a;

/* JADX INFO: renamed from: N0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1104d extends AbstractC2686a {

    /* JADX INFO: renamed from: g */
    public final AtomicReferenceFieldUpdater f4099g;

    /* JADX INFO: renamed from: h */
    public final AtomicReferenceFieldUpdater f4100h;

    /* JADX INFO: renamed from: i */
    public final AtomicReferenceFieldUpdater f4101i;

    /* JADX INFO: renamed from: j */
    public final AtomicReferenceFieldUpdater f4102j;

    /* JADX INFO: renamed from: k */
    public final AtomicReferenceFieldUpdater f4103k;

    public C1104d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f4099g = atomicReferenceFieldUpdater;
        this.f4100h = atomicReferenceFieldUpdater2;
        this.f4101i = atomicReferenceFieldUpdater3;
        this.f4102j = atomicReferenceFieldUpdater4;
        this.f4103k = atomicReferenceFieldUpdater5;
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: J */
    public final void mo1989J(C1106f c1106f, C1106f c1106f2) {
        this.f4100h.lazySet(c1106f, c1106f2);
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: K */
    public final void mo1990K(C1106f c1106f, Thread thread) {
        this.f4099g.lazySet(c1106f, thread);
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: h */
    public final boolean mo1991h(AbstractFutureC1107g abstractFutureC1107g, C1103c c1103c) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f4102j;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC1107g, c1103c, C1103c.f4097b)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC1107g) == c1103c);
        return false;
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: i */
    public final boolean mo1992i(AbstractFutureC1107g abstractFutureC1107g, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f4103k;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC1107g, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC1107g) == obj);
        return false;
    }

    @Override // p183p2.AbstractC2686a
    /* JADX INFO: renamed from: j */
    public final boolean mo1993j(AbstractFutureC1107g abstractFutureC1107g, C1106f c1106f, C1106f c1106f2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f4101i;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC1107g, c1106f, c1106f2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC1107g) == c1106f);
        return false;
    }
}
