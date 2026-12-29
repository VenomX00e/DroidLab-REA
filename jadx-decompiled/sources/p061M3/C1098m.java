package p061M3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: M3.m */
/* JADX INFO: loaded from: classes.dex */
public final class C1098m {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4083b = AtomicReferenceFieldUpdater.newUpdater(C1098m.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4084c = AtomicIntegerFieldUpdater.newUpdater(C1098m.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4085d = AtomicIntegerFieldUpdater.newUpdater(C1098m.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4086e = AtomicIntegerFieldUpdater.newUpdater(C1098m.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceArray f4087a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* JADX INFO: renamed from: a */
    public final AbstractRunnableC1094i m1986a(AbstractRunnableC1094i abstractRunnableC1094i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4084c;
        if (atomicIntegerFieldUpdater.get(this) - f4085d.get(this) == 127) {
            return abstractRunnableC1094i;
        }
        if (abstractRunnableC1094i.f4074j) {
            f4086e.incrementAndGet(this);
        }
        int i4 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f4087a;
            if (atomicReferenceArray.get(i4) == null) {
                atomicReferenceArray.lazySet(i4, abstractRunnableC1094i);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractRunnableC1094i m1987b() {
        AbstractRunnableC1094i abstractRunnableC1094i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4085d;
            int i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 - f4084c.get(this) == 0) {
                return null;
            }
            int i5 = i4 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i4, i4 + 1) && (abstractRunnableC1094i = (AbstractRunnableC1094i) this.f4087a.getAndSet(i5, null)) != null) {
                if (abstractRunnableC1094i.f4074j) {
                    f4086e.decrementAndGet(this);
                }
                return abstractRunnableC1094i;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractRunnableC1094i m1988c(int i4, boolean z4) {
        int i5 = i4 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f4087a;
        AbstractRunnableC1094i abstractRunnableC1094i = (AbstractRunnableC1094i) atomicReferenceArray.get(i5);
        if (abstractRunnableC1094i != null && abstractRunnableC1094i.f4074j == z4) {
            while (!atomicReferenceArray.compareAndSet(i5, abstractRunnableC1094i, null)) {
                if (atomicReferenceArray.get(i5) != abstractRunnableC1094i) {
                }
            }
            if (z4) {
                f4086e.decrementAndGet(this);
            }
            return abstractRunnableC1094i;
        }
        return null;
    }
}
