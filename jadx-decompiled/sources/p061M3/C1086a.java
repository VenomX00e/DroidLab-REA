package p061M3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p053K3.C1000t;
import p216w3.AbstractC3284h;
import p216w3.C3295s;

/* JADX INFO: renamed from: M3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1086a extends Thread {

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4042q = AtomicIntegerFieldUpdater.newUpdater(C1086a.class, "workerCtl$volatile");

    /* JADX INFO: renamed from: i */
    public final C1098m f4043i;
    private volatile int indexInArray;

    /* JADX INFO: renamed from: j */
    public final C3295s f4044j;

    /* JADX INFO: renamed from: k */
    public EnumC1087b f4045k;

    /* JADX INFO: renamed from: l */
    public long f4046l;

    /* JADX INFO: renamed from: m */
    public long f4047m;

    /* JADX INFO: renamed from: n */
    public int f4048n;
    private volatile Object nextParkedWorker;

    /* JADX INFO: renamed from: o */
    public boolean f4049o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ExecutorC1088c f4050p;
    private volatile /* synthetic */ int workerCtl$volatile;

    public C1086a(ExecutorC1088c executorC1088c, int i4) {
        this.f4050p = executorC1088c;
        setDaemon(true);
        setContextClassLoader(ExecutorC1088c.class.getClassLoader());
        this.f4043i = new C1098m();
        this.f4044j = new C3295s();
        this.f4045k = EnumC1087b.f4054l;
        this.nextParkedWorker = ExecutorC1088c.f4060s;
        int iNanoTime = (int) System.nanoTime();
        this.f4048n = iNanoTime == 0 ? 42 : iNanoTime;
        m1976f(i4);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractRunnableC1094i m1971a(boolean z4) {
        AbstractRunnableC1094i abstractRunnableC1094iM1975e;
        AbstractRunnableC1094i abstractRunnableC1094iM1975e2;
        long j4;
        EnumC1087b enumC1087b = this.f4045k;
        ExecutorC1088c executorC1088c = this.f4050p;
        AbstractRunnableC1094i abstractRunnableC1094i = null;
        C1098m c1098m = this.f4043i;
        EnumC1087b enumC1087b2 = EnumC1087b.f4051i;
        if (enumC1087b != enumC1087b2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC1088c.f4058q;
            do {
                j4 = atomicLongFieldUpdater.get(executorC1088c);
                if (((int) ((9223367638808264704L & j4) >> 42)) == 0) {
                    c1098m.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1098m.f4083b;
                        AbstractRunnableC1094i abstractRunnableC1094i2 = (AbstractRunnableC1094i) atomicReferenceFieldUpdater.get(c1098m);
                        if (abstractRunnableC1094i2 == null || !abstractRunnableC1094i2.f4074j) {
                            int i4 = C1098m.f4085d.get(c1098m);
                            int i5 = C1098m.f4084c.get(c1098m);
                            while (i4 != i5 && C1098m.f4086e.get(c1098m) != 0) {
                                i5--;
                                AbstractRunnableC1094i abstractRunnableC1094iM1988c = c1098m.m1988c(i5, true);
                                if (abstractRunnableC1094iM1988c != null) {
                                    abstractRunnableC1094i = abstractRunnableC1094iM1988c;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(c1098m, abstractRunnableC1094i2, null)) {
                                abstractRunnableC1094i = abstractRunnableC1094i2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(c1098m) == abstractRunnableC1094i2);
                    }
                    if (abstractRunnableC1094i != null) {
                        return abstractRunnableC1094i;
                    }
                    AbstractRunnableC1094i abstractRunnableC1094i3 = (AbstractRunnableC1094i) executorC1088c.f4066n.m1805d();
                    return abstractRunnableC1094i3 == null ? m1979i(1) : abstractRunnableC1094i3;
                }
            } while (!ExecutorC1088c.f4058q.compareAndSet(executorC1088c, j4, j4 - 4398046511104L));
            this.f4045k = enumC1087b2;
        }
        if (z4) {
            boolean z5 = m1974d(executorC1088c.f4061i * 2) == 0;
            if (z5 && (abstractRunnableC1094iM1975e2 = m1975e()) != null) {
                return abstractRunnableC1094iM1975e2;
            }
            c1098m.getClass();
            AbstractRunnableC1094i abstractRunnableC1094iM1987b = (AbstractRunnableC1094i) C1098m.f4083b.getAndSet(c1098m, null);
            if (abstractRunnableC1094iM1987b == null) {
                abstractRunnableC1094iM1987b = c1098m.m1987b();
            }
            if (abstractRunnableC1094iM1987b != null) {
                return abstractRunnableC1094iM1987b;
            }
            if (!z5 && (abstractRunnableC1094iM1975e = m1975e()) != null) {
                return abstractRunnableC1094iM1975e;
            }
        } else {
            AbstractRunnableC1094i abstractRunnableC1094iM1975e3 = m1975e();
            if (abstractRunnableC1094iM1975e3 != null) {
                return abstractRunnableC1094iM1975e3;
            }
        }
        return m1979i(3);
    }

    /* JADX INFO: renamed from: b */
    public final int m1972b() {
        return this.indexInArray;
    }

    /* JADX INFO: renamed from: c */
    public final Object m1973c() {
        return this.nextParkedWorker;
    }

    /* JADX INFO: renamed from: d */
    public final int m1974d(int i4) {
        int i5 = this.f4048n;
        int i6 = i5 ^ (i5 << 13);
        int i7 = i6 ^ (i6 >> 17);
        int i8 = i7 ^ (i7 << 5);
        this.f4048n = i8;
        int i9 = i4 - 1;
        return (i9 & i4) == 0 ? i8 & i9 : (i8 & Integer.MAX_VALUE) % i4;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractRunnableC1094i m1975e() {
        int iM1974d = m1974d(2);
        ExecutorC1088c executorC1088c = this.f4050p;
        if (iM1974d == 0) {
            AbstractRunnableC1094i abstractRunnableC1094i = (AbstractRunnableC1094i) executorC1088c.f4065m.m1805d();
            return abstractRunnableC1094i != null ? abstractRunnableC1094i : (AbstractRunnableC1094i) executorC1088c.f4066n.m1805d();
        }
        AbstractRunnableC1094i abstractRunnableC1094i2 = (AbstractRunnableC1094i) executorC1088c.f4066n.m1805d();
        return abstractRunnableC1094i2 != null ? abstractRunnableC1094i2 : (AbstractRunnableC1094i) executorC1088c.f4065m.m1805d();
    }

    /* JADX INFO: renamed from: f */
    public final void m1976f(int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4050p.f4064l);
        sb.append("-worker-");
        sb.append(i4 == 0 ? "TERMINATED" : String.valueOf(i4));
        setName(sb.toString());
        this.indexInArray = i4;
    }

    /* JADX INFO: renamed from: g */
    public final void m1977g(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m1978h(EnumC1087b enumC1087b) {
        EnumC1087b enumC1087b2 = this.f4045k;
        boolean z4 = enumC1087b2 == EnumC1087b.f4051i;
        if (z4) {
            ExecutorC1088c.f4058q.addAndGet(this.f4050p, 4398046511104L);
        }
        if (enumC1087b2 != enumC1087b) {
            this.f4045k = enumC1087b;
        }
        return z4;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractRunnableC1094i m1979i(int i4) {
        long j4;
        AbstractRunnableC1094i abstractRunnableC1094iM1988c;
        long j5;
        long j6;
        AbstractRunnableC1094i abstractRunnableC1094i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC1088c.f4058q;
        ExecutorC1088c executorC1088c = this.f4050p;
        int i5 = (int) (atomicLongFieldUpdater.get(executorC1088c) & 2097151);
        AbstractRunnableC1094i abstractRunnableC1094i2 = null;
        if (i5 < 2) {
            return null;
        }
        int iM1974d = m1974d(i5);
        int i6 = 0;
        long jMin = Long.MAX_VALUE;
        while (i6 < i5) {
            iM1974d++;
            if (iM1974d > i5) {
                iM1974d = 1;
            }
            C1086a c1086a = (C1086a) executorC1088c.f4067o.m1811b(iM1974d);
            if (c1086a != null && c1086a != this) {
                C1098m c1098m = c1086a.f4043i;
                if (i4 != 3) {
                    c1098m.getClass();
                    int i7 = C1098m.f4085d.get(c1098m);
                    int i8 = C1098m.f4084c.get(c1098m);
                    boolean z4 = i4 == 1;
                    while (true) {
                        if (i7 != i8) {
                            j4 = 0;
                            if (!z4 || C1098m.f4086e.get(c1098m) != 0) {
                                int i9 = i7 + 1;
                                abstractRunnableC1094iM1988c = c1098m.m1988c(i7, z4);
                                if (abstractRunnableC1094iM1988c != null) {
                                    break;
                                }
                                i7 = i9;
                            }
                        } else {
                            j4 = 0;
                        }
                        abstractRunnableC1094iM1988c = abstractRunnableC1094i2;
                        break;
                    }
                } else {
                    abstractRunnableC1094iM1988c = c1098m.m1987b();
                    j4 = 0;
                }
                C3295s c3295s = this.f4044j;
                if (abstractRunnableC1094iM1988c == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1098m.f4083b;
                        AbstractRunnableC1094i abstractRunnableC1094i3 = (AbstractRunnableC1094i) atomicReferenceFieldUpdater.get(c1098m);
                        if (abstractRunnableC1094i3 == null) {
                            j5 = -1;
                        } else {
                            j5 = -1;
                            if (((abstractRunnableC1094i3.f4074j ? 1 : 2) & i4) != 0) {
                                AbstractC1096k.f4081f.getClass();
                                C1098m c1098m2 = c1098m;
                                long jNanoTime = System.nanoTime() - abstractRunnableC1094i3.f4073i;
                                long j7 = AbstractC1096k.f4077b;
                                if (jNanoTime < j7) {
                                    j6 = j7 - jNanoTime;
                                    abstractRunnableC1094i = null;
                                    break;
                                }
                                do {
                                    abstractRunnableC1094i = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(c1098m2, abstractRunnableC1094i3, null)) {
                                        c3295s.f11164i = abstractRunnableC1094i3;
                                        j6 = -1;
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(c1098m2) == abstractRunnableC1094i3);
                                c1098m = c1098m2;
                                abstractRunnableC1094i2 = null;
                            }
                        }
                        j6 = -2;
                        abstractRunnableC1094i = abstractRunnableC1094i2;
                        break;
                    }
                } else {
                    c3295s.f11164i = abstractRunnableC1094iM1988c;
                    abstractRunnableC1094i = abstractRunnableC1094i2;
                    j6 = -1;
                    j5 = -1;
                }
                if (j6 == j5) {
                    AbstractRunnableC1094i abstractRunnableC1094i4 = (AbstractRunnableC1094i) c3295s.f11164i;
                    c3295s.f11164i = abstractRunnableC1094i;
                    return abstractRunnableC1094i4;
                }
                if (j6 > j4) {
                    jMin = Math.min(jMin, j6);
                }
            }
            i6++;
            abstractRunnableC1094i2 = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f4047m = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j4;
        loop0: while (true) {
            boolean z4 = false;
            while (true) {
                if (ExecutorC1088c.f4059r.get(this.f4050p) == 0) {
                    EnumC1087b enumC1087b = this.f4045k;
                    EnumC1087b enumC1087b2 = EnumC1087b.f4055m;
                    if (enumC1087b == enumC1087b2) {
                        break loop0;
                    }
                    AbstractRunnableC1094i abstractRunnableC1094iM1971a = m1971a(this.f4049o);
                    if (abstractRunnableC1094iM1971a != null) {
                        this.f4047m = 0L;
                        ExecutorC1088c executorC1088c = this.f4050p;
                        this.f4046l = 0L;
                        if (this.f4045k == EnumC1087b.f4053k) {
                            this.f4045k = EnumC1087b.f4052j;
                        }
                        if (!abstractRunnableC1094iM1971a.f4074j) {
                            try {
                                abstractRunnableC1094iM1971a.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (m1978h(EnumC1087b.f4052j) && !executorC1088c.m1985f() && !executorC1088c.m1984e(ExecutorC1088c.f4058q.get(executorC1088c))) {
                            executorC1088c.m1985f();
                        }
                        try {
                            abstractRunnableC1094iM1971a.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        ExecutorC1088c.f4058q.addAndGet(executorC1088c, -2097152L);
                        if (this.f4045k == enumC1087b2) {
                            break;
                        }
                        this.f4045k = EnumC1087b.f4054l;
                        break;
                    }
                    this.f4049o = false;
                    if (this.f4047m == 0) {
                        Object obj = this.nextParkedWorker;
                        C1000t c1000t = ExecutorC1088c.f4060s;
                        if (obj != c1000t) {
                            f4042q.set(this, -1);
                            while (this.nextParkedWorker != ExecutorC1088c.f4060s) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4042q;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                ExecutorC1088c executorC1088c2 = this.f4050p;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = ExecutorC1088c.f4059r;
                                if (atomicIntegerFieldUpdater2.get(executorC1088c2) != 0) {
                                    break;
                                }
                                EnumC1087b enumC1087b3 = this.f4045k;
                                EnumC1087b enumC1087b4 = EnumC1087b.f4055m;
                                if (enumC1087b3 == enumC1087b4) {
                                    break;
                                }
                                m1978h(EnumC1087b.f4053k);
                                Thread.interrupted();
                                if (this.f4046l == 0) {
                                    j4 = 2097151;
                                    this.f4046l = System.nanoTime() + this.f4050p.f4063k;
                                } else {
                                    j4 = 2097151;
                                }
                                LockSupport.parkNanos(this.f4050p.f4063k);
                                if (System.nanoTime() - this.f4046l >= 0) {
                                    this.f4046l = 0L;
                                    ExecutorC1088c executorC1088c3 = this.f4050p;
                                    synchronized (executorC1088c3.f4067o) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(executorC1088c3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC1088c.f4058q;
                                                if (((int) (atomicLongFieldUpdater.get(executorC1088c3) & j4)) > executorC1088c3.f4061i) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i4 = this.indexInArray;
                                                        m1976f(0);
                                                        executorC1088c3.m1983d(this, i4, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(executorC1088c3) & j4);
                                                        if (andDecrement != i4) {
                                                            Object objM1811b = executorC1088c3.f4067o.m1811b(andDecrement);
                                                            AbstractC3284h.m5895b(objM1811b);
                                                            C1086a c1086a = (C1086a) objM1811b;
                                                            executorC1088c3.f4067o.m1812c(i4, c1086a);
                                                            c1086a.m1976f(i4);
                                                            executorC1088c3.m1983d(c1086a, andDecrement, i4);
                                                        }
                                                        executorC1088c3.f4067o.m1812c(andDecrement, null);
                                                        this.f4045k = enumC1087b4;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                            }
                        } else {
                            ExecutorC1088c executorC1088c4 = this.f4050p;
                            if (this.nextParkedWorker == c1000t) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = ExecutorC1088c.f4057p;
                                while (true) {
                                    long j5 = atomicLongFieldUpdater2.get(executorC1088c4);
                                    int i5 = this.indexInArray;
                                    this.nextParkedWorker = executorC1088c4.f4067o.m1811b((int) (j5 & 2097151));
                                    ExecutorC1088c executorC1088c5 = executorC1088c4;
                                    if (ExecutorC1088c.f4057p.compareAndSet(executorC1088c5, j5, ((j5 + 2097152) & (-2097152)) | ((long) i5))) {
                                        break;
                                    } else {
                                        executorC1088c4 = executorC1088c5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z4) {
                            m1978h(EnumC1087b.f4053k);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f4047m);
                            this.f4047m = 0L;
                            break;
                        }
                        z4 = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        m1978h(EnumC1087b.f4055m);
    }
}
