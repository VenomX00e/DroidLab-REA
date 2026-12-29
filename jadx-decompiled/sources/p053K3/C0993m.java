package p053K3;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: K3.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0993m {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3792e = AtomicReferenceFieldUpdater.newUpdater(C0993m.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f3793f = AtomicLongFieldUpdater.newUpdater(C0993m.class, "_state$volatile");

    /* JADX INFO: renamed from: g */
    public static final C1000t f3794g = new C1000t(0, "REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a */
    public final int f3795a;

    /* JADX INFO: renamed from: b */
    public final boolean f3796b;

    /* JADX INFO: renamed from: c */
    public final int f3797c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f3798d;

    public C0993m(int i4, boolean z4) {
        this.f3795a = i4;
        this.f3796b = z4;
        int i5 = i4 - 1;
        this.f3797c = i5;
        this.f3798d = new AtomicReferenceArray(i4);
        if (i5 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i4 & i5) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m1806a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3793f;
            long j4 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j4) != 0) {
                return (2305843009213693952L & j4) != 0 ? 2 : 1;
            }
            int i4 = (int) (1073741823 & j4);
            int i5 = (int) ((1152921503533105152L & j4) >> 30);
            int i6 = this.f3797c;
            if (((i5 + 2) & i6) == (i4 & i6)) {
                return 1;
            }
            boolean z4 = this.f3796b;
            AtomicReferenceArray atomicReferenceArray = this.f3798d;
            if (z4 || atomicReferenceArray.get(i5 & i6) == null) {
                if (f3793f.compareAndSet(this, j4, ((-1152921503533105153L) & j4) | (((long) ((i5 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i5 & i6, obj);
                    C0993m c0993mM1808c = this;
                    while ((atomicLongFieldUpdater.get(c0993mM1808c) & 1152921504606846976L) != 0) {
                        c0993mM1808c = c0993mM1808c.m1808c();
                        AtomicReferenceArray atomicReferenceArray2 = c0993mM1808c.f3798d;
                        int i7 = c0993mM1808c.f3797c & i5;
                        Object obj2 = atomicReferenceArray2.get(i7);
                        if ((obj2 instanceof C0992l) && ((C0992l) obj2).f3791a == i5) {
                            atomicReferenceArray2.set(i7, obj);
                        } else {
                            c0993mM1808c = null;
                        }
                        if (c0993mM1808c == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                int i8 = this.f3795a;
                if (i8 < 1024 || ((i5 - i4) & 1073741823) > (i8 >> 1)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1807b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        do {
            atomicLongFieldUpdater = f3793f;
            j4 = atomicLongFieldUpdater.get(this);
            if ((j4 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j4) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j4, 2305843009213693952L | j4));
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final C0993m m1808c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        C0993m c0993m;
        while (true) {
            atomicLongFieldUpdater = f3793f;
            j4 = atomicLongFieldUpdater.get(this);
            if ((j4 & 1152921504606846976L) != 0) {
                c0993m = this;
                break;
            }
            long j5 = 1152921504606846976L | j4;
            c0993m = this;
            if (atomicLongFieldUpdater.compareAndSet(c0993m, j4, j5)) {
                j4 = j5;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3792e;
            C0993m c0993m2 = (C0993m) atomicReferenceFieldUpdater.get(this);
            if (c0993m2 != null) {
                return c0993m2;
            }
            C0993m c0993m3 = new C0993m(c0993m.f3795a * 2, c0993m.f3796b);
            int i4 = (int) (1073741823 & j4);
            int i5 = (int) ((1152921503533105152L & j4) >> 30);
            while (true) {
                int i6 = c0993m.f3797c;
                int i7 = i4 & i6;
                if (i7 == (i6 & i5)) {
                    break;
                }
                Object c0992l = c0993m.f3798d.get(i7);
                if (c0992l == null) {
                    c0992l = new C0992l(i4);
                }
                c0993m3.f3798d.set(c0993m3.f3797c & i4, c0992l);
                i4++;
            }
            atomicLongFieldUpdater.set(c0993m3, (-1152921504606846977L) & j4);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c0993m3) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final Object m1809d() {
        C0993m c0993mM1808c = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3793f;
            long j4 = atomicLongFieldUpdater.get(c0993mM1808c);
            if ((j4 & 1152921504606846976L) != 0) {
                return f3794g;
            }
            int i4 = (int) (j4 & 1073741823);
            int i5 = c0993mM1808c.f3797c;
            int i6 = i4 & i5;
            if ((((int) ((1152921503533105152L & j4) >> 30)) & i5) != i6) {
                AtomicReferenceArray atomicReferenceArray = c0993mM1808c.f3798d;
                Object obj = atomicReferenceArray.get(i6);
                boolean z4 = c0993mM1808c.f3796b;
                if (obj == null) {
                    if (z4) {
                    }
                } else if (!(obj instanceof C0992l)) {
                    long j5 = (i4 + 1) & 1073741823;
                    if (f3793f.compareAndSet(c0993mM1808c, j4, (j4 & (-1073741824)) | j5)) {
                        atomicReferenceArray.set(i6, null);
                        return obj;
                    }
                    c0993mM1808c = this;
                    if (z4) {
                        while (true) {
                            long j6 = atomicLongFieldUpdater.get(c0993mM1808c);
                            int i7 = (int) (j6 & 1073741823);
                            if ((j6 & 1152921504606846976L) != 0) {
                                c0993mM1808c = c0993mM1808c.m1808c();
                            } else {
                                C0993m c0993m = c0993mM1808c;
                                if (f3793f.compareAndSet(c0993m, j6, (j6 & (-1073741824)) | j5)) {
                                    c0993m.f3798d.set(i7 & c0993m.f3797c, null);
                                    c0993mM1808c = null;
                                } else {
                                    c0993mM1808c = c0993m;
                                }
                            }
                            if (c0993mM1808c == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
