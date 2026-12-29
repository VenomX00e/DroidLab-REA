package p061M3;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p002A1.C0017c;
import p005B.AbstractC0025a;
import p029F3.AbstractC0624y;
import p053K3.C0996p;
import p053K3.C1000t;
import p106Y2.AbstractC1489d;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: M3.c */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1088c implements Executor, Closeable {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicLongFieldUpdater f4057p = AtomicLongFieldUpdater.newUpdater(ExecutorC1088c.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ AtomicLongFieldUpdater f4058q = AtomicLongFieldUpdater.newUpdater(ExecutorC1088c.class, "controlState$volatile");

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4059r = AtomicIntegerFieldUpdater.newUpdater(ExecutorC1088c.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: s */
    public static final C1000t f4060s = new C1000t(0, "NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: i */
    public final int f4061i;

    /* JADX INFO: renamed from: j */
    public final int f4062j;

    /* JADX INFO: renamed from: k */
    public final long f4063k;

    /* JADX INFO: renamed from: l */
    public final String f4064l;

    /* JADX INFO: renamed from: m */
    public final C1091f f4065m;

    /* JADX INFO: renamed from: n */
    public final C1091f f4066n;

    /* JADX INFO: renamed from: o */
    public final C0996p f4067o;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public ExecutorC1088c(int i4, int i5, long j4, String str) {
        this.f4061i = i4;
        this.f4062j = i5;
        this.f4063k = j4;
        this.f4064l = str;
        if (i4 < 1) {
            throw new IllegalArgumentException(AbstractC0025a.m46h(i4, "Core pool size ", " should be at least 1").toString());
        }
        if (i5 < i4) {
            throw new IllegalArgumentException(AbstractC0025a.m45g(i5, i4, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i5 > 2097150) {
            throw new IllegalArgumentException(AbstractC0025a.m46h(i5, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j4 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j4 + " must be positive").toString());
        }
        this.f4065m = new C1091f();
        this.f4066n = new C1091f();
        this.f4067o = new C0996p((i4 + 1) * 2);
        this.controlState$volatile = ((long) i4) << 42;
        this._isTerminated$volatile = 0;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m1980c(ExecutorC1088c executorC1088c, Runnable runnable, int i4) {
        executorC1088c.m1982b(runnable, false, (i4 & 4) == 0);
    }

    /* JADX INFO: renamed from: a */
    public final int m1981a() {
        synchronized (this.f4067o) {
            try {
                if (f4059r.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f4058q;
                long j4 = atomicLongFieldUpdater.get(this);
                int i4 = (int) (j4 & 2097151);
                int i5 = i4 - ((int) ((j4 & 4398044413952L) >> 21));
                if (i5 < 0) {
                    i5 = 0;
                }
                if (i5 >= this.f4061i) {
                    return 0;
                }
                if (i4 >= this.f4062j) {
                    return 0;
                }
                int i6 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i6 <= 0 || this.f4067o.m1811b(i6) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C1086a c1086a = new C1086a(this, i6);
                this.f4067o.m1812c(i6, c1086a);
                if (i6 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i7 = i5 + 1;
                c1086a.start();
                return i7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1982b(Runnable runnable, boolean z4, boolean z5) {
        AbstractRunnableC1094i c1095j;
        EnumC1087b enumC1087b;
        AbstractC1096k.f4081f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC1094i) {
            c1095j = (AbstractRunnableC1094i) runnable;
            c1095j.f4073i = jNanoTime;
            c1095j.f4074j = z4;
        } else {
            c1095j = new C1095j(runnable, jNanoTime, z4);
        }
        boolean z6 = c1095j.f4074j;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4058q;
        long jAddAndGet = z6 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        C1086a c1086a = threadCurrentThread instanceof C1086a ? (C1086a) threadCurrentThread : null;
        if (c1086a == null || !AbstractC3284h.m5894a(c1086a.f4050p, this)) {
            c1086a = null;
        }
        if (c1086a != null && (enumC1087b = c1086a.f4045k) != EnumC1087b.f4055m && (c1095j.f4074j || enumC1087b != EnumC1087b.f4052j)) {
            c1086a.f4049o = true;
            C1098m c1098m = c1086a.f4043i;
            if (z5) {
                c1095j = c1098m.m1986a(c1095j);
            } else {
                c1098m.getClass();
                AbstractRunnableC1094i abstractRunnableC1094i = (AbstractRunnableC1094i) C1098m.f4083b.getAndSet(c1098m, c1095j);
                c1095j = abstractRunnableC1094i == null ? null : c1098m.m1986a(abstractRunnableC1094i);
            }
        }
        if (c1095j != null) {
            if (!(c1095j.f4074j ? this.f4066n.m1802a(c1095j) : this.f4065m.m1802a(c1095j))) {
                throw new RejectedExecutionException(AbstractC1489d.m2667q(new StringBuilder(), this.f4064l, " was terminated"));
            }
        }
        boolean z7 = z5 && c1086a != null;
        if (z6) {
            if (z7 || m1985f() || m1984e(jAddAndGet)) {
                return;
            }
            m1985f();
            return;
        }
        if (z7 || m1985f() || m1984e(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m1985f();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i4;
        AbstractRunnableC1094i abstractRunnableC1094iM1971a;
        if (f4059r.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            C1086a c1086a = threadCurrentThread instanceof C1086a ? (C1086a) threadCurrentThread : null;
            if (c1086a == null || !AbstractC3284h.m5894a(c1086a.f4050p, this)) {
                c1086a = null;
            }
            synchronized (this.f4067o) {
                i4 = (int) (f4058q.get(this) & 2097151);
            }
            if (1 <= i4) {
                int i5 = 1;
                while (true) {
                    Object objM1811b = this.f4067o.m1811b(i5);
                    AbstractC3284h.m5895b(objM1811b);
                    C1086a c1086a2 = (C1086a) objM1811b;
                    if (c1086a2 != c1086a) {
                        while (c1086a2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(c1086a2);
                            c1086a2.join(10000L);
                        }
                        C1098m c1098m = c1086a2.f4043i;
                        C1091f c1091f = this.f4066n;
                        c1098m.getClass();
                        AbstractRunnableC1094i abstractRunnableC1094i = (AbstractRunnableC1094i) C1098m.f4083b.getAndSet(c1098m, null);
                        if (abstractRunnableC1094i != null) {
                            c1091f.m1802a(abstractRunnableC1094i);
                        }
                        while (true) {
                            AbstractRunnableC1094i abstractRunnableC1094iM1987b = c1098m.m1987b();
                            if (abstractRunnableC1094iM1987b == null) {
                                break;
                            } else {
                                c1091f.m1802a(abstractRunnableC1094iM1987b);
                            }
                        }
                    }
                    if (i5 == i4) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
            this.f4066n.m1803b();
            this.f4065m.m1803b();
            while (true) {
                if (c1086a != null) {
                    abstractRunnableC1094iM1971a = c1086a.m1971a(true);
                    if (abstractRunnableC1094iM1971a == null) {
                        abstractRunnableC1094iM1971a = (AbstractRunnableC1094i) this.f4065m.m1805d();
                        if (abstractRunnableC1094iM1971a == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    abstractRunnableC1094iM1971a = (AbstractRunnableC1094i) this.f4065m.m1805d();
                    if (abstractRunnableC1094iM1971a == null && (abstractRunnableC1094iM1971a = (AbstractRunnableC1094i) this.f4066n.m1805d()) == null) {
                        break;
                    }
                }
                try {
                    abstractRunnableC1094iM1971a.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (c1086a != null) {
                c1086a.m1978h(EnumC1087b.f4055m);
            }
            f4057p.set(this, 0L);
            f4058q.set(this, 0L);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1983d(C1086a c1086a, int i4, int i5) {
        while (true) {
            long j4 = f4057p.get(this);
            int i6 = (int) (2097151 & j4);
            long j5 = (2097152 + j4) & (-2097152);
            if (i6 == i4) {
                if (i5 == 0) {
                    Object objM1973c = c1086a.m1973c();
                    while (true) {
                        if (objM1973c == f4060s) {
                            i6 = -1;
                            break;
                        }
                        if (objM1973c == null) {
                            i6 = 0;
                            break;
                        }
                        C1086a c1086a2 = (C1086a) objM1973c;
                        int iM1972b = c1086a2.m1972b();
                        if (iM1972b != 0) {
                            i6 = iM1972b;
                            break;
                        }
                        objM1973c = c1086a2.m1973c();
                    }
                } else {
                    i6 = i5;
                }
            }
            if (i6 >= 0) {
                if (f4057p.compareAndSet(this, j4, ((long) i6) | j5)) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1984e(long j4) {
        int i4 = ((int) (2097151 & j4)) - ((int) ((j4 & 4398044413952L) >> 21));
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = this.f4061i;
        if (i4 < i5) {
            int iM1981a = m1981a();
            if (iM1981a == 1 && i5 > 1) {
                m1981a();
            }
            if (iM1981a > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m1980c(this, runnable, 6);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1985f() {
        C1000t c1000t;
        int iM1972b;
        while (true) {
            long j4 = f4057p.get(this);
            C1086a c1086a = (C1086a) this.f4067o.m1811b((int) (2097151 & j4));
            if (c1086a == null) {
                c1086a = null;
            } else {
                long j5 = (2097152 + j4) & (-2097152);
                Object objM1973c = c1086a.m1973c();
                while (true) {
                    c1000t = f4060s;
                    if (objM1973c == c1000t) {
                        iM1972b = -1;
                        break;
                    }
                    if (objM1973c == null) {
                        iM1972b = 0;
                        break;
                    }
                    C1086a c1086a2 = (C1086a) objM1973c;
                    iM1972b = c1086a2.m1972b();
                    if (iM1972b != 0) {
                        break;
                    }
                    objM1973c = c1086a2.m1973c();
                }
                if (iM1972b >= 0) {
                    if (f4057p.compareAndSet(this, j4, ((long) iM1972b) | j5)) {
                        c1086a.m1977g(c1000t);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (c1086a == null) {
                return false;
            }
            if (C1086a.f4042q.compareAndSet(c1086a, -1, 0)) {
                LockSupport.unpark(c1086a);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        C0996p c0996p = this.f4067o;
        int iM1810a = c0996p.m1810a();
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 1; i9 < iM1810a; i9++) {
            C1086a c1086a = (C1086a) c0996p.m1811b(i9);
            if (c1086a != null) {
                C1098m c1098m = c1086a.f4043i;
                c1098m.getClass();
                int i10 = C1098m.f4083b.get(c1098m) != null ? (C1098m.f4084c.get(c1098m) - C1098m.f4085d.get(c1098m)) + 1 : C1098m.f4084c.get(c1098m) - C1098m.f4085d.get(c1098m);
                int iOrdinal = c1086a.f4045k.ordinal();
                if (iOrdinal == 0) {
                    i4++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i10);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i5++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i10);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i6++;
                } else if (iOrdinal == 3) {
                    i7++;
                    if (i10 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i10);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        throw new C0017c();
                    }
                    i8++;
                }
            }
        }
        long j4 = f4058q.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f4064l);
        sb4.append('@');
        sb4.append(AbstractC0624y.m1208k(this));
        sb4.append("[Pool Size {core = ");
        int i11 = this.f4061i;
        sb4.append(i11);
        sb4.append(", max = ");
        sb4.append(this.f4062j);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i4);
        sb4.append(", blocking = ");
        sb4.append(i5);
        sb4.append(", parked = ");
        sb4.append(i6);
        sb4.append(", dormant = ");
        sb4.append(i7);
        sb4.append(", terminated = ");
        sb4.append(i8);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f4065m.m1804c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f4066n.m1804c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j4));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j4) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i11 - ((int) ((j4 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
