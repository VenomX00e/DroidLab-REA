package p029F3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p053K3.C0993m;
import p053K3.C1000t;
import p053K3.C1002v;
import p156j3.C2347j;
import p171m3.InterfaceC2547h;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F3.N */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0566N extends AbstractC0567O implements InterfaceC0554B {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2526o = AtomicReferenceFieldUpdater.newUpdater(AbstractC0566N.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2527p = AtomicReferenceFieldUpdater.newUpdater(AbstractC0566N.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2528q = AtomicIntegerFieldUpdater.newUpdater(AbstractC0566N.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: A */
    public void mo1099A(Runnable runnable) {
        m1100B();
        if (!m1101C(runnable)) {
            RunnableC0625z.f2610r.mo1099A(runnable);
            return;
        }
        Thread threadMo1108r = mo1108r();
        if (Thread.currentThread() != threadMo1108r) {
            LockSupport.unpark(threadMo1108r);
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m1100B() {
        AbstractRunnableC0564L abstractRunnableC0564LM1819b;
        C0565M c0565m = (C0565M) f2527p.get(this);
        if (c0565m == null || C1002v.f3808b.get(c0565m) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (c0565m) {
                try {
                    AbstractRunnableC0564L[] abstractRunnableC0564LArr = c0565m.f3809a;
                    abstractRunnableC0564LM1819b = null;
                    AbstractRunnableC0564L abstractRunnableC0564L = abstractRunnableC0564LArr != null ? abstractRunnableC0564LArr[0] : null;
                    if (abstractRunnableC0564L != null) {
                        abstractRunnableC0564LM1819b = ((jNanoTime - abstractRunnableC0564L.f2523i) > 0L ? 1 : ((jNanoTime - abstractRunnableC0564L.f2523i) == 0L ? 0 : -1)) >= 0 ? m1101C(abstractRunnableC0564L) : false ? c0565m.m1819b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (abstractRunnableC0564LM1819b != null);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m1101C(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2526o;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f2528q.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof C0993m)) {
                if (obj == AbstractC0624y.f2602c) {
                    return false;
                }
                C0993m c0993m = new C0993m(8, true);
                c0993m.m1806a((Runnable) obj);
                c0993m.m1806a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0993m)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            C0993m c0993m2 = (C0993m) obj;
            int iM1806a = c0993m2.m1806a(runnable);
            if (iM1806a == 0) {
                return true;
            }
            if (iM1806a == 1) {
                C0993m c0993mM1808c = c0993m2.m1808c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0993mM1808c) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iM1806a == 2) {
                return false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0034  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX INFO: renamed from: D */
    public final boolean m1102D() {
        Object obj;
        long j4;
        C2347j c2347j = this.f2532m;
        if (c2347j != null ? c2347j.isEmpty() : true) {
            C0565M c0565m = (C0565M) f2527p.get(this);
            if (c0565m == null) {
                obj = f2526o.get(this);
                if (obj != null) {
                    if (obj instanceof C0993m) {
                        j4 = C0993m.f3793f.get((C0993m) obj);
                        if (((int) (1073741823 & j4)) == ((int) ((j4 & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == AbstractC0624y.f2602c) {
                    }
                }
                return true;
            }
            if (C1002v.f3808b.get(c0565m) == 0) {
                obj = f2526o.get(this);
                if (obj != null) {
                    if (obj instanceof C0993m) {
                        j4 = C0993m.f3793f.get((C0993m) obj);
                        if (((int) (1073741823 & j4)) == ((int) ((j4 & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == AbstractC0624y.f2602c) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public final void m1103E(long j4, AbstractRunnableC0564L abstractRunnableC0564L) {
        int iM1097b;
        Thread threadMo1108r;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2527p;
        AbstractRunnableC0564L abstractRunnableC0564L2 = null;
        if (f2528q.get(this) != 0) {
            iM1097b = 1;
        } else {
            C0565M c0565m = (C0565M) atomicReferenceFieldUpdater.get(this);
            if (c0565m == null) {
                C0565M c0565m2 = new C0565M();
                c0565m2.f2525c = j4;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c0565m2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                AbstractC3284h.m5895b(obj);
                c0565m = (C0565M) obj;
            }
            iM1097b = abstractRunnableC0564L.m1097b(j4, c0565m, this);
        }
        if (iM1097b != 0) {
            if (iM1097b == 1) {
                mo1111z(j4, abstractRunnableC0564L);
                return;
            } else {
                if (iM1097b != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        C0565M c0565m3 = (C0565M) atomicReferenceFieldUpdater.get(this);
        if (c0565m3 != null) {
            synchronized (c0565m3) {
                AbstractRunnableC0564L[] abstractRunnableC0564LArr = c0565m3.f3809a;
                abstractRunnableC0564L2 = abstractRunnableC0564LArr != null ? abstractRunnableC0564LArr[0] : null;
            }
        }
        if (abstractRunnableC0564L2 != abstractRunnableC0564L || Thread.currentThread() == (threadMo1108r = mo1108r())) {
            return;
        }
        LockSupport.unpark(threadMo1108r);
    }

    @Override // p029F3.InterfaceC0554B
    /* JADX INFO: renamed from: d */
    public InterfaceC0559G mo1082d(long j4, RunnableC0611q0 runnableC0611q0, InterfaceC2547h interfaceC2547h) {
        return AbstractC0553A.f2512a.mo1082d(j4, runnableC0611q0, interfaceC2547h);
    }

    @Override // p029F3.InterfaceC0554B
    /* JADX INFO: renamed from: e */
    public final void mo1083e(long j4, C0590g c0590g) {
        long j5 = 0;
        if (j4 > 0) {
            j5 = j4 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j4;
        }
        if (j5 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            C0562J c0562j = new C0562J(this, j5 + jNanoTime, c0590g);
            m1103E(jNanoTime, c0562j);
            c0590g.m1184u(new C0586e(2, c0562j));
        }
    }

    @Override // p029F3.AbstractC0612r
    /* JADX INFO: renamed from: h */
    public final void mo1104h(InterfaceC2547h interfaceC2547h, Runnable runnable) {
        mo1099A(runnable);
    }

    @Override // p029F3.AbstractC0567O
    public void shutdown() {
        AbstractRunnableC0564L abstractRunnableC0564LM1819b;
        AbstractC0607o0.f2579a.set(null);
        f2528q.set(this, 1);
        C1000t c1000t = AbstractC0624y.f2602c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2526o;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, c1000t)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof C0993m) {
                ((C0993m) obj).m1807b();
                break;
            } else {
                if (obj == c1000t) {
                    break;
                }
                C0993m c0993m = new C0993m(8, true);
                c0993m.m1806a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0993m)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (mo1105x() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            C0565M c0565m = (C0565M) f2527p.get(this);
            if (c0565m == null) {
                return;
            }
            synchronized (c0565m) {
                abstractRunnableC0564LM1819b = C1002v.f3808b.get(c0565m) > 0 ? c0565m.m1819b(0) : null;
            }
            if (abstractRunnableC0564LM1819b == null) {
                return;
            } else {
                mo1111z(jNanoTime, abstractRunnableC0564LM1819b);
            }
        }
    }

    @Override // p029F3.AbstractC0567O
    /* JADX INFO: renamed from: x */
    public final long mo1105x() {
        Runnable runnable;
        AbstractRunnableC0564L abstractRunnableC0564L;
        C1000t c1000t = AbstractC0624y.f2602c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2526o;
        if (!m1110y()) {
            m1100B();
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj != null) {
                    if (obj instanceof C0993m) {
                        C0993m c0993m = (C0993m) obj;
                        Object objM1809d = c0993m.m1809d();
                        if (objM1809d != C0993m.f3794g) {
                            runnable = (Runnable) objM1809d;
                            break;
                        }
                        C0993m c0993mM1808c = c0993m.m1808c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0993mM1808c) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (obj != c1000t) {
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                                runnable = (Runnable) obj;
                                break loop0;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == obj);
                    }
                }
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            C2347j c2347j = this.f2532m;
            if (((c2347j == null || c2347j.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof C0993m) {
                        long j4 = C0993m.f3793f.get((C0993m) obj2);
                        if (((int) (1073741823 & j4)) != ((int) ((j4 & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == c1000t) {
                        return Long.MAX_VALUE;
                    }
                }
                C0565M c0565m = (C0565M) f2527p.get(this);
                if (c0565m != null) {
                    synchronized (c0565m) {
                        AbstractRunnableC0564L[] abstractRunnableC0564LArr = c0565m.f3809a;
                        abstractRunnableC0564L = abstractRunnableC0564LArr != null ? abstractRunnableC0564LArr[0] : null;
                    }
                    if (abstractRunnableC0564L != null) {
                        long jNanoTime = abstractRunnableC0564L.f2523i - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }
}
