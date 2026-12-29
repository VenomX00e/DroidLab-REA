package p053K3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: K3.k */
/* JADX INFO: loaded from: classes.dex */
public class C0991k {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3790a = AtomicReferenceFieldUpdater.newUpdater(C0991k.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new C0993m(8, false);

    /* JADX INFO: renamed from: a */
    public final boolean m1802a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3790a;
            C0993m c0993m = (C0993m) atomicReferenceFieldUpdater.get(this);
            int iM1806a = c0993m.m1806a(runnable);
            if (iM1806a == 0) {
                return true;
            }
            if (iM1806a == 1) {
                C0993m c0993mM1808c = c0993m.m1808c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c0993m, c0993mM1808c) && atomicReferenceFieldUpdater.get(this) == c0993m) {
                }
            } else if (iM1806a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1803b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3790a;
            C0993m c0993m = (C0993m) atomicReferenceFieldUpdater.get(this);
            if (c0993m.m1807b()) {
                return;
            }
            C0993m c0993mM1808c = c0993m.m1808c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c0993m, c0993mM1808c) && atomicReferenceFieldUpdater.get(this) == c0993m) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m1804c() {
        C0993m c0993m = (C0993m) f3790a.get(this);
        c0993m.getClass();
        long j4 = C0993m.f3793f.get(c0993m);
        return (((int) ((j4 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j4))) & 1073741823;
    }

    /* JADX INFO: renamed from: d */
    public final Object m1805d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3790a;
            C0993m c0993m = (C0993m) atomicReferenceFieldUpdater.get(this);
            Object objM1809d = c0993m.m1809d();
            if (objM1809d != C0993m.f3794g) {
                return objM1809d;
            }
            C0993m c0993mM1808c = c0993m.m1808c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c0993m, c0993mM1808c) && atomicReferenceFieldUpdater.get(this) == c0993m) {
            }
        }
    }
}
