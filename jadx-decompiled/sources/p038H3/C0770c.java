package p038H3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p005B.AbstractC0025a;
import p024E3.AbstractC0437g;
import p029F3.AbstractC0624y;
import p029F3.C0590g;
import p029F3.InterfaceC0588f;
import p029F3.InterfaceC0621v0;
import p053K3.AbstractC0981a;
import p053K3.AbstractC0982b;
import p053K3.AbstractC0998r;
import p053K3.AbstractC0999s;
import p053K3.C1000t;
import p106Y2.AbstractC1489d;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p156j3.AbstractC2350m;
import p171m3.InterfaceC2542c;
import p173n1.InterfaceC2568m;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3298v;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H3.c */
/* JADX INFO: loaded from: classes.dex */
public class C0770c implements InterfaceC0774g {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ AtomicLongFieldUpdater f3126j = AtomicLongFieldUpdater.newUpdater(C0770c.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicLongFieldUpdater f3127k = AtomicLongFieldUpdater.newUpdater(C0770c.class, "receivers$volatile");

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ AtomicLongFieldUpdater f3128l = AtomicLongFieldUpdater.newUpdater(C0770c.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ AtomicLongFieldUpdater f3129m = AtomicLongFieldUpdater.newUpdater(C0770c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3130n = AtomicReferenceFieldUpdater.newUpdater(C0770c.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3131o = AtomicReferenceFieldUpdater.newUpdater(C0770c.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3132p = AtomicReferenceFieldUpdater.newUpdater(C0770c.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3133q = AtomicReferenceFieldUpdater.newUpdater(C0770c.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3134r = AtomicReferenceFieldUpdater.newUpdater(C0770c.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* JADX INFO: renamed from: i */
    public final int f3135i;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public C0770c(int i4) {
        this.f3135i = i4;
        if (i4 < 0) {
            throw new IllegalArgumentException(AbstractC0025a.m46h(i4, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        C0778k c0778k = AbstractC0772e.f3137a;
        this.bufferEnd$volatile = i4 != 0 ? i4 != Integer.MAX_VALUE ? i4 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f3128l.get(this);
        C0778k c0778k2 = new C0778k(0L, null, this, 3);
        this.sendSegment$volatile = c0778k2;
        this.receiveSegment$volatile = c0778k2;
        if (m1557w()) {
            c0778k2 = AbstractC0772e.f3137a;
            AbstractC3284h.m5896c(c0778k2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = c0778k2;
        this._closeCause$volatile = AbstractC0772e.f3155s;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m1530B(Object obj) {
        if (!(obj instanceof InterfaceC0588f)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC0588f interfaceC0588f = (InterfaceC0588f) obj;
        C0778k c0778k = AbstractC0772e.f3137a;
        C1000t c1000tMo1165e = interfaceC0588f.mo1165e(C2246m.f7694a, null);
        if (c1000tMo1165e == null) {
            return false;
        }
        interfaceC0588f.mo1167v(c1000tMo1165e);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final C0778k m1531b(C0770c c0770c, long j4, C0778k c0778k) {
        Object objM1781b;
        C0770c c0770c2;
        C0778k c0778k2 = AbstractC0772e.f3137a;
        C0771d c0771d = C0771d.f3136q;
        loop0: while (true) {
            objM1781b = AbstractC0981a.m1781b(c0778k, j4, c0771d);
            if (!AbstractC0981a.m1784e(objM1781b)) {
                AbstractC0998r abstractC0998rM1782c = AbstractC0981a.m1782c(objM1781b);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3130n;
                    AbstractC0998r abstractC0998r = (AbstractC0998r) atomicReferenceFieldUpdater.get(c0770c);
                    if (abstractC0998r.f3803c >= abstractC0998rM1782c.f3803c) {
                        break loop0;
                    }
                    if (!abstractC0998rM1782c.m1815i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(c0770c, abstractC0998r, abstractC0998rM1782c)) {
                            if (!abstractC0998r.m1813e()) {
                                break loop0;
                            }
                            abstractC0998r.m1795d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(c0770c) == abstractC0998r);
                    if (abstractC0998rM1782c.m1813e()) {
                        abstractC0998rM1782c.m1795d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zM1784e = AbstractC0981a.m1784e(objM1781b);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3127k;
        if (zM1784e) {
            c0770c.m1555u();
            if (c0778k.f3803c * ((long) AbstractC0772e.f3138b) < atomicLongFieldUpdater.get(c0770c)) {
                c0778k.m1792a();
                return null;
            }
        } else {
            C0778k c0778k3 = (C0778k) AbstractC0981a.m1782c(objM1781b);
            long j5 = c0778k3.f3803c;
            if (j5 <= j4) {
                return c0778k3;
            }
            long j6 = ((long) AbstractC0772e.f3138b) * j5;
            while (true) {
                long j7 = f3126j.get(c0770c);
                long j8 = 1152921504606846975L & j7;
                if (j8 >= j6) {
                    c0770c2 = c0770c;
                    break;
                }
                c0770c2 = c0770c;
                if (f3126j.compareAndSet(c0770c2, j7, (((long) ((int) (j7 >> 60))) << 60) + j8)) {
                    break;
                }
                c0770c = c0770c2;
            }
            if (j5 * ((long) AbstractC0772e.f3138b) < atomicLongFieldUpdater.get(c0770c2)) {
                c0778k3.m1792a();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final void m1532c(C0770c c0770c, Object obj, C0590g c0590g) {
        c0590g.resumeWith(AbstractC3457a.m6062s(c0770c.m1549n()));
    }

    /* JADX INFO: renamed from: d */
    public static final int m1533d(C0770c c0770c, C0778k c0778k, int i4, Object obj, long j4, Object obj2, boolean z4) {
        c0778k.m1568m(i4, obj);
        if (z4) {
            return c0770c.m1537D(c0778k, i4, obj, j4, obj2, z4);
        }
        Object objM1566k = c0778k.m1566k(i4);
        if (objM1566k == null) {
            if (c0770c.m1540e(j4)) {
                if (c0778k.m1565j(null, i4, AbstractC0772e.f3140d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c0778k.m1565j(null, i4, obj2)) {
                    return 2;
                }
            }
        } else if (objM1566k instanceof InterfaceC0621v0) {
            c0778k.m1568m(i4, null);
            if (c0770c.m1535A(objM1566k, obj)) {
                c0778k.m1569n(i4, AbstractC0772e.f3145i);
                return 0;
            }
            C1000t c1000t = AbstractC0772e.f3147k;
            if (c0778k.f3162f.getAndSet((i4 * 2) + 1, c1000t) == c1000t) {
                return 5;
            }
            c0778k.m1567l(i4, true);
            return 5;
        }
        return c0770c.m1537D(c0778k, i4, obj, j4, obj2, z4);
    }

    /* JADX INFO: renamed from: s */
    public static void m1534s(C0770c c0770c) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3129m;
        if ((atomicLongFieldUpdater.addAndGet(c0770c, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(c0770c) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public final boolean m1535A(Object obj, Object obj2) {
        if (!(obj instanceof C0769b)) {
            if (!(obj instanceof InterfaceC0588f)) {
                throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
            }
            AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC0588f interfaceC0588f = (InterfaceC0588f) obj;
            C0778k c0778k = AbstractC0772e.f3137a;
            C1000t c1000tMo1165e = interfaceC0588f.mo1165e(obj2, null);
            if (c1000tMo1165e == null) {
                return false;
            }
            interfaceC0588f.mo1167v(c1000tMo1165e);
            return true;
        }
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        C0769b c0769b = (C0769b) obj;
        C0590g c0590g = c0769b.f3124j;
        AbstractC3284h.m5895b(c0590g);
        c0769b.f3124j = null;
        c0769b.f3123i = obj2;
        Boolean bool = Boolean.TRUE;
        c0769b.f3125k.getClass();
        C0778k c0778k2 = AbstractC0772e.f3137a;
        C1000t c1000tMo1165e2 = c0590g.mo1165e(bool, null);
        if (c1000tMo1165e2 == null) {
            return false;
        }
        c0590g.mo1167v(c1000tMo1165e2);
        return true;
    }

    /* JADX INFO: renamed from: C */
    public final Object m1536C(C0778k c0778k, int i4, long j4, Object obj) {
        AtomicReferenceArray atomicReferenceArray = c0778k.f3162f;
        Object objM1566k = c0778k.m1566k(i4);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3126j;
        if (objM1566k == null) {
            if (j4 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return AbstractC0772e.f3150n;
                }
                if (c0778k.m1565j(objM1566k, i4, obj)) {
                    m1544i();
                    return AbstractC0772e.f3149m;
                }
            }
        } else if (objM1566k == AbstractC0772e.f3140d && c0778k.m1565j(objM1566k, i4, AbstractC0772e.f3145i)) {
            m1544i();
            Object obj2 = atomicReferenceArray.get(i4 * 2);
            c0778k.m1568m(i4, null);
            return obj2;
        }
        while (true) {
            Object objM1566k2 = c0778k.m1566k(i4);
            if (objM1566k2 == null || objM1566k2 == AbstractC0772e.f3141e) {
                if (j4 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (c0778k.m1565j(objM1566k2, i4, AbstractC0772e.f3144h)) {
                        m1544i();
                        return AbstractC0772e.f3151o;
                    }
                } else {
                    if (obj == null) {
                        return AbstractC0772e.f3150n;
                    }
                    if (c0778k.m1565j(objM1566k2, i4, obj)) {
                        m1544i();
                        return AbstractC0772e.f3149m;
                    }
                }
            } else {
                if (objM1566k2 != AbstractC0772e.f3140d) {
                    C1000t c1000t = AbstractC0772e.f3146j;
                    if (objM1566k2 != c1000t && objM1566k2 != AbstractC0772e.f3144h) {
                        if (objM1566k2 == AbstractC0772e.f3148l) {
                            m1544i();
                            return AbstractC0772e.f3151o;
                        }
                        if (objM1566k2 != AbstractC0772e.f3143g && c0778k.m1565j(objM1566k2, i4, AbstractC0772e.f3142f)) {
                            boolean z4 = objM1566k2 instanceof C0788u;
                            if (z4) {
                                objM1566k2 = ((C0788u) objM1566k2).f3170a;
                            }
                            if (m1530B(objM1566k2)) {
                                c0778k.m1569n(i4, AbstractC0772e.f3145i);
                                m1544i();
                                Object obj3 = atomicReferenceArray.get(i4 * 2);
                                c0778k.m1568m(i4, null);
                                return obj3;
                            }
                            c0778k.m1569n(i4, c1000t);
                            c0778k.m1814h();
                            if (z4) {
                                m1544i();
                            }
                            return AbstractC0772e.f3151o;
                        }
                    }
                    return AbstractC0772e.f3151o;
                }
                if (c0778k.m1565j(objM1566k2, i4, AbstractC0772e.f3145i)) {
                    m1544i();
                    Object obj4 = atomicReferenceArray.get(i4 * 2);
                    c0778k.m1568m(i4, null);
                    return obj4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final int m1537D(C0778k c0778k, int i4, Object obj, long j4, Object obj2, boolean z4) {
        while (true) {
            Object objM1566k = c0778k.m1566k(i4);
            if (objM1566k == null) {
                if (!m1540e(j4) || z4) {
                    if (z4) {
                        if (c0778k.m1565j(null, i4, AbstractC0772e.f3146j)) {
                            c0778k.m1814h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c0778k.m1565j(null, i4, obj2)) {
                            return 2;
                        }
                    }
                } else if (c0778k.m1565j(null, i4, AbstractC0772e.f3140d)) {
                    break;
                }
            } else {
                if (objM1566k != AbstractC0772e.f3141e) {
                    C1000t c1000t = AbstractC0772e.f3147k;
                    if (objM1566k == c1000t) {
                        c0778k.m1568m(i4, null);
                        return 5;
                    }
                    if (objM1566k == AbstractC0772e.f3144h) {
                        c0778k.m1568m(i4, null);
                        return 5;
                    }
                    if (objM1566k == AbstractC0772e.f3148l) {
                        c0778k.m1568m(i4, null);
                        m1555u();
                        return 4;
                    }
                    c0778k.m1568m(i4, null);
                    if (objM1566k instanceof C0788u) {
                        objM1566k = ((C0788u) objM1566k).f3170a;
                    }
                    if (m1535A(objM1566k, obj)) {
                        c0778k.m1569n(i4, AbstractC0772e.f3145i);
                        return 0;
                    }
                    if (c0778k.f3162f.getAndSet((i4 * 2) + 1, c1000t) != c1000t) {
                        c0778k.m1567l(i4, true);
                    }
                    return 5;
                }
                if (c0778k.m1565j(objM1566k, i4, AbstractC0772e.f3140d)) {
                    break;
                }
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: E */
    public final void m1538E(long j4) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        C0770c c0770c = this;
        if (c0770c.m1557w()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = f3128l;
            if (atomicLongFieldUpdater.get(c0770c) > j4) {
                break;
            } else {
                c0770c = this;
            }
        }
        int i4 = AbstractC0772e.f3139c;
        int i5 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3129m;
            if (i5 < i4) {
                long j5 = atomicLongFieldUpdater.get(c0770c);
                if (j5 == (4611686018427387903L & atomicLongFieldUpdater2.get(c0770c)) && j5 == atomicLongFieldUpdater.get(c0770c)) {
                    return;
                } else {
                    i5++;
                }
            } else {
                while (true) {
                    long j6 = atomicLongFieldUpdater2.get(c0770c);
                    if (atomicLongFieldUpdater2.compareAndSet(c0770c, j6, (j6 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        c0770c = this;
                    }
                }
                while (true) {
                    long j7 = atomicLongFieldUpdater.get(c0770c);
                    long j8 = atomicLongFieldUpdater2.get(c0770c);
                    long j9 = j8 & 4611686018427387903L;
                    boolean z4 = (j8 & 4611686018427387904L) != 0;
                    if (j7 == j9 && j7 == atomicLongFieldUpdater.get(c0770c)) {
                        break;
                    }
                    if (z4) {
                        c0770c = this;
                    } else {
                        c0770c = this;
                        atomicLongFieldUpdater2.compareAndSet(c0770c, j8, 4611686018427387904L + j9);
                    }
                }
                while (true) {
                    long j10 = atomicLongFieldUpdater2.get(c0770c);
                    if (atomicLongFieldUpdater2.compareAndSet(c0770c, j10, j10 & 4611686018427387903L)) {
                        return;
                    } else {
                        c0770c = this;
                    }
                }
            }
        }
    }

    @Override // p038H3.InterfaceC0786s
    /* JADX INFO: renamed from: a */
    public final void mo1539a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m1541f(cancellationException, true);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m1540e(long j4) {
        return j4 < f3128l.get(this) || j4 < f3127k.get(this) + ((long) this.f3135i);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1541f(Throwable th, boolean z4) {
        C0770c c0770c;
        boolean z5;
        long j4;
        long j5;
        long j6;
        Object obj;
        long j7;
        long j8;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3126j;
        if (!z4) {
            c0770c = this;
            break;
        }
        do {
            j8 = atomicLongFieldUpdater.get(this);
            if (((int) (j8 >> 60)) != 0) {
                c0770c = this;
                break;
            }
            C0778k c0778k = AbstractC0772e.f3137a;
            c0770c = this;
        } while (!atomicLongFieldUpdater.compareAndSet(c0770c, j8, (j8 & 1152921504606846975L) + (((long) 1) << 60)));
        C1000t c1000t = AbstractC0772e.f3155s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3133q;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c1000t, th)) {
                z5 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != c1000t) {
                z5 = false;
                break;
            }
        }
        if (z4) {
            do {
                j7 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(c0770c, j7, (((long) 3) << 60) + (j7 & 1152921504606846975L)));
        } else {
            do {
                j4 = atomicLongFieldUpdater.get(this);
                int i4 = (int) (j4 >> 60);
                if (i4 == 0) {
                    j5 = j4 & 1152921504606846975L;
                    j6 = 2;
                } else {
                    if (i4 != 1) {
                        break;
                    }
                    j5 = j4 & 1152921504606846975L;
                    j6 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(c0770c, j4, (j6 << 60) + j5));
        }
        m1555u();
        if (z5) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3134r;
                obj = atomicReferenceFieldUpdater2.get(this);
                C1000t c1000t2 = obj == null ? AbstractC0772e.f3153q : AbstractC0772e.f3154r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, c1000t2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                AbstractC3298v.m5910d(1, obj);
                ((InterfaceC3204c) obj).mo64h(m1547l());
                return z5;
            }
        }
        return z5;
    }

    /* JADX INFO: renamed from: g */
    public final C0778k m1542g(long j4) {
        Object objM1785f;
        long j5;
        Object obj = f3132p.get(this);
        C0778k c0778k = (C0778k) f3130n.get(this);
        if (c0778k.f3803c > ((C0778k) obj).f3803c) {
            obj = c0778k;
        }
        C0778k c0778k2 = (C0778k) f3131o.get(this);
        if (c0778k2.f3803c > ((C0778k) obj).f3803c) {
            obj = c0778k2;
        }
        AbstractC0982b abstractC0982b = (AbstractC0982b) obj;
        loop0: while (true) {
            abstractC0982b.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC0982b.f3769a;
            Object obj2 = atomicReferenceFieldUpdater.get(abstractC0982b);
            C1000t c1000t = AbstractC0981a.f3762a;
            objM1785f = null;
            if (obj2 == c1000t) {
                break;
            }
            AbstractC0982b abstractC0982b2 = (AbstractC0982b) obj2;
            if (abstractC0982b2 == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC0982b, null, c1000t)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC0982b) == null);
            } else {
                abstractC0982b = abstractC0982b2;
            }
        }
        C0778k c0778k3 = (C0778k) abstractC0982b;
        if (mo1556v()) {
            C0778k c0778k4 = c0778k3;
            loop2: while (true) {
                int i4 = AbstractC0772e.f3138b - 1;
                while (true) {
                    if (-1 < i4) {
                        j5 = (c0778k4.f3803c * ((long) AbstractC0772e.f3138b)) + ((long) i4);
                        if (j5 >= f3127k.get(this)) {
                            while (true) {
                                Object objM1566k = c0778k4.m1566k(i4);
                                if (objM1566k != null && objM1566k != AbstractC0772e.f3141e) {
                                    if (objM1566k != AbstractC0772e.f3140d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (c0778k4.m1565j(objM1566k, i4, AbstractC0772e.f3148l)) {
                                    c0778k4.m1814h();
                                    break;
                                }
                            }
                            i4--;
                        }
                    } else {
                        c0778k4 = (C0778k) ((AbstractC0982b) AbstractC0982b.f3770b.get(c0778k4));
                        if (c0778k4 == null) {
                        }
                    }
                    j5 = -1;
                    break;
                }
            }
            if (j5 != -1) {
                m1543h(j5);
            }
        }
        loop5: for (C0778k c0778k5 = c0778k3; c0778k5 != null; c0778k5 = (C0778k) ((AbstractC0982b) AbstractC0982b.f3770b.get(c0778k5))) {
            for (int i5 = AbstractC0772e.f3138b - 1; -1 < i5; i5--) {
                if ((c0778k5.f3803c * ((long) AbstractC0772e.f3138b)) + ((long) i5) < j4) {
                    break loop5;
                }
                while (true) {
                    Object objM1566k2 = c0778k5.m1566k(i5);
                    if (objM1566k2 != null && objM1566k2 != AbstractC0772e.f3141e) {
                        if (!(objM1566k2 instanceof C0788u)) {
                            if (!(objM1566k2 instanceof InterfaceC0621v0)) {
                                break;
                            }
                            if (c0778k5.m1565j(objM1566k2, i5, AbstractC0772e.f3148l)) {
                                objM1785f = AbstractC0981a.m1785f(objM1785f, objM1566k2);
                                c0778k5.m1567l(i5, true);
                                break;
                            }
                        } else {
                            if (c0778k5.m1565j(objM1566k2, i5, AbstractC0772e.f3148l)) {
                                objM1785f = AbstractC0981a.m1785f(objM1785f, ((C0788u) objM1566k2).f3170a);
                                c0778k5.m1567l(i5, true);
                                break;
                            }
                        }
                    } else {
                        if (c0778k5.m1565j(objM1566k2, i5, AbstractC0772e.f3148l)) {
                            c0778k5.m1814h();
                            break;
                        }
                    }
                }
            }
        }
        if (objM1785f != null) {
            if (!(objM1785f instanceof ArrayList)) {
                m1560z((InterfaceC0621v0) objM1785f, true);
                return c0778k3;
            }
            ArrayList arrayList = (ArrayList) objM1785f;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m1560z((InterfaceC0621v0) arrayList.get(size), true);
            }
        }
        return c0778k3;
    }

    /* JADX INFO: renamed from: h */
    public final void m1543h(long j4) {
        C0778k c0778k = (C0778k) f3131o.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3127k;
            long j5 = atomicLongFieldUpdater.get(this);
            if (j4 < Math.max(((long) this.f3135i) + j5, f3128l.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j5, 1 + j5)) {
                long j6 = AbstractC0772e.f3138b;
                long j7 = j5 / j6;
                int i4 = (int) (j5 % j6);
                if (c0778k.f3803c != j7) {
                    C0778k c0778kM1545j = m1545j(j7, c0778k);
                    if (c0778kM1545j != null) {
                        c0778k = c0778kM1545j;
                    }
                }
                C0778k c0778k2 = c0778k;
                if (m1536C(c0778k2, i4, j5, null) != AbstractC0772e.f3151o || j5 < m1550o()) {
                    c0778k2.m1792a();
                }
                c0778k = c0778k2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1544i() {
        Object objM1781b;
        if (m1557w()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3132p;
        C0778k c0778k = (C0778k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f3128l.getAndIncrement(this);
            long j4 = andIncrement / ((long) AbstractC0772e.f3138b);
            if (m1550o() <= andIncrement) {
                if (c0778k.f3803c < j4 && c0778k.m1793b() != null) {
                    m1558x(j4, c0778k);
                }
                m1534s(this);
                return;
            }
            if (c0778k.f3803c != j4) {
                C0771d c0771d = C0771d.f3136q;
                while (true) {
                    objM1781b = AbstractC0981a.m1781b(c0778k, j4, c0771d);
                    if (!AbstractC0981a.m1784e(objM1781b)) {
                        AbstractC0998r abstractC0998rM1782c = AbstractC0981a.m1782c(objM1781b);
                        while (true) {
                            AbstractC0998r abstractC0998r = (AbstractC0998r) atomicReferenceFieldUpdater.get(this);
                            if (abstractC0998r.f3803c >= abstractC0998rM1782c.f3803c) {
                                break;
                            }
                            if (!abstractC0998rM1782c.m1815i()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC0998r, abstractC0998rM1782c)) {
                                    if (!abstractC0998r.m1813e()) {
                                        break;
                                    }
                                    abstractC0998r.m1795d();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == abstractC0998r);
                            if (abstractC0998rM1782c.m1813e()) {
                                abstractC0998rM1782c.m1795d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                C0778k c0778k2 = null;
                if (AbstractC0981a.m1784e(objM1781b)) {
                    m1555u();
                    m1558x(j4, c0778k);
                    m1534s(this);
                } else {
                    C0778k c0778k3 = (C0778k) AbstractC0981a.m1782c(objM1781b);
                    long j5 = c0778k3.f3803c;
                    if (j5 > j4) {
                        long j6 = j5 * ((long) AbstractC0772e.f3138b);
                        if (f3128l.compareAndSet(this, 1 + andIncrement, j6)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f3129m;
                            if ((atomicLongFieldUpdater.addAndGet(this, j6 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            m1534s(this);
                        }
                    } else {
                        c0778k2 = c0778k3;
                    }
                }
                if (c0778k2 == null) {
                    continue;
                } else {
                    c0778k = c0778k2;
                }
            }
            int i4 = (int) (andIncrement % ((long) AbstractC0772e.f3138b));
            Object objM1566k = c0778k.m1566k(i4);
            boolean z4 = objM1566k instanceof InterfaceC0621v0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3127k;
            if (!z4 || andIncrement < atomicLongFieldUpdater2.get(this) || !c0778k.m1565j(objM1566k, i4, AbstractC0772e.f3143g)) {
                while (true) {
                    Object objM1566k2 = c0778k.m1566k(i4);
                    if (objM1566k2 instanceof InterfaceC0621v0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (c0778k.m1565j(objM1566k2, i4, new C0788u((InterfaceC0621v0) objM1566k2))) {
                                m1534s(this);
                                return;
                            }
                        } else if (c0778k.m1565j(objM1566k2, i4, AbstractC0772e.f3143g)) {
                            if (!m1530B(objM1566k2)) {
                                c0778k.m1569n(i4, AbstractC0772e.f3146j);
                                c0778k.m1814h();
                                break;
                            } else {
                                c0778k.m1569n(i4, AbstractC0772e.f3140d);
                                m1534s(this);
                                return;
                            }
                        }
                    } else {
                        if (objM1566k2 == AbstractC0772e.f3146j) {
                            break;
                        }
                        if (objM1566k2 == null) {
                            if (c0778k.m1565j(objM1566k2, i4, AbstractC0772e.f3141e)) {
                                m1534s(this);
                                return;
                            }
                        } else if (objM1566k2 == AbstractC0772e.f3140d || objM1566k2 == AbstractC0772e.f3144h || objM1566k2 == AbstractC0772e.f3145i || objM1566k2 == AbstractC0772e.f3147k || objM1566k2 == AbstractC0772e.f3148l) {
                            m1534s(this);
                            return;
                        } else if (objM1566k2 != AbstractC0772e.f3142f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objM1566k2).toString());
                        }
                    }
                }
                m1534s(this);
            } else if (m1530B(objM1566k)) {
                c0778k.m1569n(i4, AbstractC0772e.f3140d);
                m1534s(this);
                return;
            } else {
                c0778k.m1569n(i4, AbstractC0772e.f3146j);
                c0778k.m1814h();
                m1534s(this);
            }
        }
    }

    @Override // p038H3.InterfaceC0786s
    public final C0769b iterator() {
        return new C0769b(this);
    }

    /* JADX INFO: renamed from: j */
    public final C0778k m1545j(long j4, C0778k c0778k) {
        Object objM1781b;
        long j5;
        C0778k c0778k2 = AbstractC0772e.f3137a;
        C0771d c0771d = C0771d.f3136q;
        loop0: while (true) {
            objM1781b = AbstractC0981a.m1781b(c0778k, j4, c0771d);
            if (!AbstractC0981a.m1784e(objM1781b)) {
                AbstractC0998r abstractC0998rM1782c = AbstractC0981a.m1782c(objM1781b);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3131o;
                    AbstractC0998r abstractC0998r = (AbstractC0998r) atomicReferenceFieldUpdater.get(this);
                    if (abstractC0998r.f3803c >= abstractC0998rM1782c.f3803c) {
                        break loop0;
                    }
                    if (!abstractC0998rM1782c.m1815i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC0998r, abstractC0998rM1782c)) {
                            if (!abstractC0998r.m1813e()) {
                                break loop0;
                            }
                            abstractC0998r.m1795d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == abstractC0998r);
                    if (abstractC0998rM1782c.m1813e()) {
                        abstractC0998rM1782c.m1795d();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC0981a.m1784e(objM1781b)) {
            m1555u();
            if (c0778k.f3803c * ((long) AbstractC0772e.f3138b) < m1550o()) {
                c0778k.m1792a();
                return null;
            }
        } else {
            C0778k c0778k3 = (C0778k) AbstractC0981a.m1782c(objM1781b);
            long j6 = c0778k3.f3803c;
            if (!m1557w() && j4 <= f3128l.get(this) / ((long) AbstractC0772e.f3138b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3132p;
                    AbstractC0998r abstractC0998r2 = (AbstractC0998r) atomicReferenceFieldUpdater2.get(this);
                    if (abstractC0998r2.f3803c >= j6 || !c0778k3.m1815i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, abstractC0998r2, c0778k3)) {
                            if (!abstractC0998r2.m1813e()) {
                                break loop3;
                            }
                            abstractC0998r2.m1795d();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == abstractC0998r2);
                    if (c0778k3.m1813e()) {
                        c0778k3.m1795d();
                    }
                }
            }
            if (j6 <= j4) {
                return c0778k3;
            }
            long j7 = j6 * ((long) AbstractC0772e.f3138b);
            do {
                j5 = f3127k.get(this);
                if (j5 >= j7) {
                    break;
                }
            } while (!f3127k.compareAndSet(this, j5, j7));
            if (j6 * ((long) AbstractC0772e.f3138b) < m1550o()) {
                c0778k3.m1792a();
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0160  */
    /* JADX WARN: Code duplicated, block: B:95:0x0163 A[RETURN] */
    @Override // p038H3.InterfaceC0787t
    /* JADX INFO: renamed from: k */
    public Object mo1546k(Object obj, InterfaceC2542c interfaceC2542c) throws Throwable {
        C2246m c2246m;
        Object objM1180q;
        Object obj2;
        C0770c c0770c;
        C0778k c0778k;
        int i4;
        C0770c c0770c2 = this;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3130n;
        C0778k c0778k2 = (C0778k) atomicReferenceFieldUpdater.get(c0770c2);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3126j;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(c0770c2);
            long j4 = andIncrement & 1152921504606846975L;
            boolean zM1554t = c0770c2.m1554t(andIncrement, false);
            int i5 = AbstractC0772e.f3138b;
            long j5 = i5;
            long j6 = j4 / j5;
            int i6 = (int) (j4 % j5);
            long j7 = c0778k2.f3803c;
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            c2246m = C2246m.f7694a;
            if (j7 != j6) {
                C0778k c0778kM1531b = m1531b(c0770c2, j6, c0778k2);
                if (c0778kM1531b != null) {
                    c0778k2 = c0778kM1531b;
                } else if (zM1554t) {
                    Object objM1559y = m1559y(obj, interfaceC2542c);
                    if (objM1559y != enumC2577a) {
                        break;
                    }
                    return objM1559y;
                }
            }
            int iM1533d = m1533d(c0770c2, c0778k2, i6, obj, j4, null, zM1554t);
            if (iM1533d == 0) {
                c0778k2.m1792a();
                return c2246m;
            }
            if (iM1533d == 1) {
                break;
            }
            if (iM1533d != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3127k;
                if (iM1533d == 3) {
                    C0590g c0590gM1210m = AbstractC0624y.m1210m(AbstractC2350m.m4589r(interfaceC2542c));
                    Object obj3 = obj;
                    try {
                        int iM1533d2 = m1533d(c0770c2, c0778k2, i6, obj3, j4, c0590gM1210m, false);
                        try {
                            if (iM1533d2 != 0) {
                                if (iM1533d2 == 1) {
                                    c0590gM1210m.resumeWith(c2246m);
                                } else if (iM1533d2 != 2) {
                                    if (iM1533d2 != 4) {
                                        String str = "unexpected";
                                        if (iM1533d2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c0778k2.m1792a();
                                        C0778k c0778k3 = (C0778k) atomicReferenceFieldUpdater.get(c0770c2);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(c0770c2);
                                            long j8 = andIncrement2 & 1152921504606846975L;
                                            boolean zM1554t2 = c0770c2.m1554t(andIncrement2, false);
                                            int i7 = AbstractC0772e.f3138b;
                                            long j9 = i7;
                                            str = str;
                                            long j10 = j8 / j9;
                                            int i8 = (int) (j8 % j9);
                                            if (c0778k3.f3803c != j10) {
                                                C0778k c0778kM1531b2 = m1531b(c0770c2, j10, c0778k3);
                                                if (c0778kM1531b2 != null) {
                                                    i4 = i7;
                                                    c0778k = c0778kM1531b2;
                                                } else if (zM1554t2) {
                                                    m1532c(c0770c2, obj3, c0590gM1210m);
                                                    break;
                                                }
                                            } else {
                                                c0778k = c0778k3;
                                                i4 = i7;
                                            }
                                            int iM1533d3 = m1533d(c0770c2, c0778k, i8, obj3, j8, c0590gM1210m, zM1554t2);
                                            Object obj4 = obj3;
                                            c0770c = c0770c2;
                                            C0778k c0778k4 = c0778k;
                                            obj2 = obj4;
                                            if (iM1533d3 == 0) {
                                                c0778k4.m1792a();
                                            } else if (iM1533d3 != 1) {
                                                if (iM1533d3 == 2) {
                                                    if (!zM1554t2) {
                                                        c0590gM1210m.mo1173a(c0778k4, i8 + i4);
                                                        break;
                                                    }
                                                    c0778k4.m1814h();
                                                } else {
                                                    if (iM1533d3 == 3) {
                                                        throw new IllegalStateException(str);
                                                    }
                                                    if (iM1533d3 != 4) {
                                                        if (iM1533d3 == 5) {
                                                            c0778k4.m1792a();
                                                        }
                                                        c0778k3 = c0778k4;
                                                        c0770c2 = c0770c;
                                                        obj3 = obj2;
                                                    } else if (j8 < atomicLongFieldUpdater2.get(c0770c)) {
                                                        c0778k4.m1792a();
                                                    }
                                                }
                                            }
                                        }
                                        c0590gM1210m.m1186z();
                                        throw th;
                                    }
                                    obj2 = obj3;
                                    c0770c = c0770c2;
                                    if (j4 < atomicLongFieldUpdater2.get(c0770c)) {
                                        c0778k2.m1792a();
                                    }
                                    m1532c(c0770c, obj2, c0590gM1210m);
                                    break;
                                } else {
                                    c0590gM1210m.mo1173a(c0778k2, i6 + i5);
                                }
                                objM1180q = c0590gM1210m.m1180q();
                                if (objM1180q != enumC2577a) {
                                    objM1180q = c2246m;
                                }
                                if (objM1180q == enumC2577a) {
                                    return objM1180q;
                                }
                            } else {
                                c0778k2.m1792a();
                            }
                            c0590gM1210m.resumeWith(c2246m);
                            objM1180q = c0590gM1210m.m1180q();
                            if (objM1180q != enumC2577a) {
                                objM1180q = c2246m;
                            }
                            if (objM1180q == enumC2577a) {
                                return objM1180q;
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (iM1533d == 4) {
                        if (j4 < atomicLongFieldUpdater2.get(c0770c2)) {
                            c0778k2.m1792a();
                        }
                        Object objM1559y2 = m1559y(obj, interfaceC2542c);
                        if (objM1559y2 != enumC2577a) {
                            break;
                        }
                        return objM1559y2;
                    }
                    if (iM1533d == 5) {
                        c0778k2.m1792a();
                    }
                }
            } else if (zM1554t) {
                c0778k2.m1814h();
                Object objM1559y3 = m1559y(obj, interfaceC2542c);
                if (objM1559y3 == enumC2577a) {
                    return objM1559y3;
                }
            }
            return c2246m;
        }
        return c2246m;
    }

    /* JADX INFO: renamed from: l */
    public final Throwable m1547l() {
        return (Throwable) f3133q.get(this);
    }

    /* JADX INFO: renamed from: m */
    public final Throwable m1548m() {
        Throwable thM1547l = m1547l();
        return thM1547l == null ? new C0779l("Channel was closed") : thM1547l;
    }

    /* JADX INFO: renamed from: n */
    public final Throwable m1549n() {
        Throwable thM1547l = m1547l();
        return thM1547l == null ? new C0780m("Channel was closed") : thM1547l;
    }

    /* JADX INFO: renamed from: o */
    public final long m1550o() {
        return f3126j.get(this) & 1152921504606846975L;
    }

    @Override // p038H3.InterfaceC0786s
    /* JADX INFO: renamed from: p */
    public final Object mo1551p() {
        C0778k c0778k;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3127k;
        long j4 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3126j;
        long j5 = atomicLongFieldUpdater2.get(this);
        if (m1554t(j5, true)) {
            return new C0775h(m1547l());
        }
        long j6 = j5 & 1152921504606846975L;
        C0776i c0776i = AbstractC0777j.f3160a;
        if (j4 >= j6) {
            return c0776i;
        }
        Object obj = AbstractC0772e.f3147k;
        C0778k c0778k2 = (C0778k) f3131o.get(this);
        while (!m1554t(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j7 = AbstractC0772e.f3138b;
            long j8 = andIncrement / j7;
            int i4 = (int) (andIncrement % j7);
            if (c0778k2.f3803c != j8) {
                C0778k c0778kM1545j = m1545j(j8, c0778k2);
                if (c0778kM1545j == null) {
                    continue;
                } else {
                    c0778k = c0778kM1545j;
                }
            } else {
                c0778k = c0778k2;
            }
            Object objM1536C = m1536C(c0778k, i4, andIncrement, obj);
            C0778k c0778k3 = c0778k;
            if (objM1536C == AbstractC0772e.f3149m) {
                InterfaceC0621v0 interfaceC0621v0 = obj instanceof InterfaceC0621v0 ? (InterfaceC0621v0) obj : null;
                if (interfaceC0621v0 != null) {
                    interfaceC0621v0.mo1173a(c0778k3, i4);
                }
                m1538E(andIncrement);
                c0778k3.m1814h();
                return c0776i;
            }
            if (objM1536C != AbstractC0772e.f3151o) {
                if (objM1536C == AbstractC0772e.f3150n) {
                    throw new IllegalStateException("unexpected");
                }
                c0778k3.m1792a();
                return objM1536C;
            }
            if (andIncrement < m1550o()) {
                c0778k3.m1792a();
            }
            c0778k2 = c0778k3;
        }
        return new C0775h(m1547l());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x007d A[SYNTHETIC] */
    @Override // p038H3.InterfaceC0787t
    /* JADX INFO: renamed from: q */
    public Object mo1552q(Object obj) {
        int iM1533d;
        C2246m c2246m;
        InterfaceC0621v0 interfaceC0621v0;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3126j;
        long j4 = atomicLongFieldUpdater.get(this);
        boolean z4 = false;
        long j5 = 1152921504606846975L;
        boolean z5 = m1554t(j4, false) ? false : !m1540e(j4 & 1152921504606846975L);
        C0776i c0776i = AbstractC0777j.f3160a;
        if (z5) {
            return c0776i;
        }
        InterfaceC2568m interfaceC2568m = AbstractC0772e.f3146j;
        C0778k c0778k = (C0778k) f3130n.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j6 = andIncrement & j5;
            boolean zM1554t = m1554t(andIncrement, z4);
            int i4 = AbstractC0772e.f3138b;
            long j7 = i4;
            long j8 = j6 / j7;
            int i5 = (int) (j6 % j7);
            if (c0778k.f3803c == j8) {
                iM1533d = m1533d(this, c0778k, i5, obj, j6, interfaceC2568m, zM1554t);
                c2246m = C2246m.f7694a;
                if (iM1533d != 0) {
                    c0778k.m1792a();
                    return c2246m;
                }
                if (iM1533d != 1) {
                    return c2246m;
                }
                if (iM1533d != 2) {
                    if (zM1554t) {
                        c0778k.m1814h();
                        return new C0775h(m1549n());
                    }
                    if (interfaceC2568m instanceof InterfaceC0621v0) {
                        interfaceC0621v0 = (InterfaceC0621v0) interfaceC2568m;
                    } else {
                        interfaceC0621v0 = null;
                    }
                    if (interfaceC0621v0 != null) {
                        interfaceC0621v0.mo1173a(c0778k, i5 + i4);
                    }
                    c0778k.m1814h();
                    return c0776i;
                }
                if (iM1533d != 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iM1533d != 4) {
                    if (j6 < f3127k.get(this)) {
                        c0778k.m1792a();
                    }
                    return new C0775h(m1549n());
                }
                if (iM1533d == 5) {
                    c0778k.m1792a();
                }
                z4 = false;
            } else {
                C0778k c0778kM1531b = m1531b(this, j8, c0778k);
                if (c0778kM1531b != null) {
                    c0778k = c0778kM1531b;
                    iM1533d = m1533d(this, c0778k, i5, obj, j6, interfaceC2568m, zM1554t);
                    c2246m = C2246m.f7694a;
                    if (iM1533d != 0) {
                        c0778k.m1792a();
                        return c2246m;
                    }
                    if (iM1533d != 1) {
                        return c2246m;
                    }
                    if (iM1533d != 2) {
                        if (zM1554t) {
                            c0778k.m1814h();
                            return new C0775h(m1549n());
                        }
                        if (interfaceC2568m instanceof InterfaceC0621v0) {
                            interfaceC0621v0 = (InterfaceC0621v0) interfaceC2568m;
                        } else {
                            interfaceC0621v0 = null;
                        }
                        if (interfaceC0621v0 != null) {
                            interfaceC0621v0.mo1173a(c0778k, i5 + i4);
                        }
                        c0778k.m1814h();
                        return c0776i;
                    }
                    if (iM1533d != 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iM1533d != 4) {
                        if (j6 < f3127k.get(this)) {
                            c0778k.m1792a();
                        }
                        return new C0775h(m1549n());
                    }
                    if (iM1533d == 5) {
                        c0778k.m1792a();
                    }
                    z4 = false;
                } else {
                    if (zM1554t) {
                        return new C0775h(m1549n());
                    }
                    z4 = false;
                }
            }
            j5 = 1152921504606846975L;
        }
    }

    @Override // p038H3.InterfaceC0786s
    /* JADX INFO: renamed from: r */
    public final Object mo1553r(AbstractC2672i abstractC2672i) throws Throwable {
        C0778k c0778kM1545j;
        C0770c c0770c = this;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3131o;
        C0778k c0778k = (C0778k) atomicReferenceFieldUpdater.get(c0770c);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3126j;
            if (c0770c.m1554t(atomicLongFieldUpdater.get(c0770c), true)) {
                Throwable thM1548m = m1548m();
                int i4 = AbstractC0999s.f3804a;
                throw thM1548m;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3127k;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(c0770c);
            long j4 = AbstractC0772e.f3138b;
            long j5 = andIncrement / j4;
            int i5 = (int) (andIncrement % j4);
            if (c0778k.f3803c != j5) {
                C0778k c0778kM1545j2 = c0770c.m1545j(j5, c0778k);
                if (c0778kM1545j2 == null) {
                    continue;
                } else {
                    c0778k = c0778kM1545j2;
                }
            }
            Object objM1536C = c0770c.m1536C(c0778k, i5, andIncrement, null);
            C1000t c1000t = AbstractC0772e.f3149m;
            if (objM1536C == c1000t) {
                throw new IllegalStateException("unexpected");
            }
            C1000t c1000t2 = AbstractC0772e.f3151o;
            if (objM1536C != c1000t2) {
                if (objM1536C != AbstractC0772e.f3150n) {
                    c0778k.m1792a();
                    return objM1536C;
                }
                C0590g c0590gM1210m = AbstractC0624y.m1210m(AbstractC2350m.m4589r(abstractC2672i));
                C0770c c0770c2 = this;
                try {
                    Object objM1536C2 = c0770c2.m1536C(c0778k, i5, andIncrement, c0590gM1210m);
                    if (objM1536C2 == c1000t) {
                        c0590gM1210m.mo1173a(c0778k, i5);
                    } else if (objM1536C2 == c1000t2) {
                        if (andIncrement < c0770c2.m1550o()) {
                            c0778k.m1792a();
                        }
                        C0778k c0778k2 = (C0778k) atomicReferenceFieldUpdater.get(c0770c2);
                        while (!c0770c2.m1554t(atomicLongFieldUpdater.get(c0770c2), true)) {
                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(c0770c2);
                            long j6 = AbstractC0772e.f3138b;
                            long j7 = andIncrement2 / j6;
                            int i6 = (int) (andIncrement2 % j6);
                            if (c0778k2.f3803c != j7) {
                                c0778kM1545j = c0770c2.m1545j(j7, c0778k2);
                                if (c0778kM1545j == null) {
                                }
                            } else {
                                c0778kM1545j = c0778k2;
                            }
                            Object objM1536C3 = c0770c2.m1536C(c0778kM1545j, i6, andIncrement2, c0590gM1210m);
                            if (objM1536C3 == AbstractC0772e.f3149m) {
                                c0590gM1210m.mo1173a(c0778kM1545j, i6);
                            } else if (objM1536C3 == AbstractC0772e.f3151o) {
                                if (andIncrement2 < m1550o()) {
                                    c0778kM1545j.m1792a();
                                }
                                c0770c2 = this;
                                c0778k2 = c0778kM1545j;
                            } else {
                                if (objM1536C3 == AbstractC0772e.f3150n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                c0778kM1545j.m1792a();
                                c0590gM1210m.m1170A(objM1536C3, null);
                            }
                        }
                        c0590gM1210m.resumeWith(AbstractC3457a.m6062s(c0770c2.m1548m()));
                    } else {
                        c0778k.m1792a();
                        c0590gM1210m.m1170A(objM1536C2, null);
                    }
                    return c0590gM1210m.m1180q();
                } catch (Throwable th) {
                    c0590gM1210m.m1186z();
                    throw th;
                }
            }
            if (andIncrement < m1550o()) {
                c0778k.m1792a();
            }
            c0770c = this;
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m1554t(long j4, boolean z4) {
        int i4 = (int) (j4 >> 60);
        if (i4 != 0 && i4 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3127k;
            if (i4 == 2) {
                m1542g(1152921504606846975L & j4);
                if (z4) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3131o;
                        C0778k c0778kM1545j = (C0778k) atomicReferenceFieldUpdater.get(this);
                        long j5 = atomicLongFieldUpdater.get(this);
                        if (m1550o() <= j5) {
                            break;
                        }
                        long j6 = AbstractC0772e.f3138b;
                        long j7 = j5 / j6;
                        if (c0778kM1545j.f3803c != j7 && (c0778kM1545j = m1545j(j7, c0778kM1545j)) == null) {
                            if (((C0778k) atomicReferenceFieldUpdater.get(this)).f3803c < j7) {
                                break;
                            }
                        } else {
                            c0778kM1545j.m1792a();
                            int i5 = (int) (j5 % j6);
                            while (true) {
                                Object objM1566k = c0778kM1545j.m1566k(i5);
                                if (objM1566k != null && objM1566k != AbstractC0772e.f3141e) {
                                    if (objM1566k != AbstractC0772e.f3140d && (objM1566k == AbstractC0772e.f3146j || objM1566k == AbstractC0772e.f3148l || objM1566k == AbstractC0772e.f3145i || objM1566k == AbstractC0772e.f3144h || (objM1566k != AbstractC0772e.f3143g && (objM1566k == AbstractC0772e.f3142f || j5 != atomicLongFieldUpdater.get(this))))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (c0778kM1545j.m1565j(objM1566k, i5, AbstractC0772e.f3144h)) {
                                    m1544i();
                                    break;
                                }
                            }
                            f3127k.compareAndSet(this, j5, j5 + 1);
                        }
                    }
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException(AbstractC1489d.m2665o(i4, "unexpected close status: ").toString());
                }
                C0778k c0778kM1542g = m1542g(1152921504606846975L & j4);
                Object objM1785f = null;
                loop0: do {
                    for (int i6 = AbstractC0772e.f3138b - 1; -1 < i6; i6--) {
                        long j8 = (c0778kM1542g.f3803c * ((long) AbstractC0772e.f3138b)) + ((long) i6);
                        while (true) {
                            Object objM1566k2 = c0778kM1542g.m1566k(i6);
                            if (objM1566k2 == AbstractC0772e.f3145i) {
                                break loop0;
                            }
                            if (objM1566k2 != AbstractC0772e.f3140d) {
                                if (objM1566k2 != AbstractC0772e.f3141e && objM1566k2 != null) {
                                    if (!(objM1566k2 instanceof InterfaceC0621v0) && !(objM1566k2 instanceof C0788u)) {
                                        C1000t c1000t = AbstractC0772e.f3143g;
                                        if (objM1566k2 == c1000t || objM1566k2 == AbstractC0772e.f3142f) {
                                            break loop0;
                                        }
                                        if (objM1566k2 != c1000t) {
                                            break;
                                        }
                                    } else {
                                        if (j8 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        InterfaceC0621v0 interfaceC0621v0 = objM1566k2 instanceof C0788u ? ((C0788u) objM1566k2).f3170a : (InterfaceC0621v0) objM1566k2;
                                        if (c0778kM1542g.m1565j(objM1566k2, i6, AbstractC0772e.f3148l)) {
                                            objM1785f = AbstractC0981a.m1785f(objM1785f, interfaceC0621v0);
                                            c0778kM1542g.m1568m(i6, null);
                                            c0778kM1542g.m1814h();
                                            break;
                                        }
                                    }
                                } else {
                                    if (c0778kM1542g.m1565j(objM1566k2, i6, AbstractC0772e.f3148l)) {
                                        c0778kM1542g.m1814h();
                                        break;
                                    }
                                }
                            } else {
                                if (j8 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (c0778kM1542g.m1565j(objM1566k2, i6, AbstractC0772e.f3148l)) {
                                    c0778kM1542g.m1568m(i6, null);
                                    c0778kM1542g.m1814h();
                                    break;
                                }
                            }
                        }
                    }
                    c0778kM1542g = (C0778k) ((AbstractC0982b) AbstractC0982b.f3770b.get(c0778kM1542g));
                } while (c0778kM1542g != null);
                if (objM1785f != null) {
                    if (objM1785f instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objM1785f;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            m1560z((InterfaceC0621v0) arrayList.get(size), false);
                        }
                    } else {
                        m1560z((InterfaceC0621v0) objM1785f, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i4 = (int) (f3126j.get(this) >> 60);
        if (i4 == 2) {
            sb.append("closed,");
        } else if (i4 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f3135i + ',');
        sb.append("data=[");
        int i5 = 0;
        boolean z4 = true;
        List listM4531m0 = AbstractC2348k.m4531m0(new C0778k[]{f3131o.get(this), f3130n.get(this), f3132p.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM4531m0) {
            if (((C0778k) obj) != AbstractC0772e.f3137a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j4 = ((C0778k) next).f3803c;
            do {
                Object next2 = it.next();
                long j5 = ((C0778k) next2).f3803c;
                if (j4 > j5) {
                    next = next2;
                    j4 = j5;
                }
            } while (it.hasNext());
        }
        C0778k c0778k = (C0778k) next;
        long j6 = f3127k.get(this);
        long jM1550o = m1550o();
        loop2: while (true) {
            int i6 = AbstractC0772e.f3138b;
            int i7 = i5;
            while (i7 < i6) {
                long j7 = (c0778k.f3803c * ((long) AbstractC0772e.f3138b)) + ((long) i7);
                if (j7 >= jM1550o && j7 >= j6) {
                    break loop2;
                }
                Object objM1566k = c0778k.m1566k(i7);
                boolean z5 = z4;
                Object obj2 = c0778k.f3162f.get(i7 * 2);
                if (objM1566k instanceof InterfaceC0588f) {
                    string = (j7 >= j6 || j7 < jM1550o) ? (j7 >= jM1550o || j7 < j6) ? "cont" : "send" : "receive";
                } else if (objM1566k instanceof C0788u) {
                    string = "EB(" + objM1566k + ')';
                } else if (AbstractC3284h.m5894a(objM1566k, AbstractC0772e.f3142f) || AbstractC3284h.m5894a(objM1566k, AbstractC0772e.f3143g)) {
                    string = "resuming_sender";
                } else {
                    if (objM1566k != null && !objM1566k.equals(AbstractC0772e.f3141e) && !objM1566k.equals(AbstractC0772e.f3145i) && !objM1566k.equals(AbstractC0772e.f3144h) && !objM1566k.equals(AbstractC0772e.f3147k) && !objM1566k.equals(AbstractC0772e.f3146j) && !objM1566k.equals(AbstractC0772e.f3148l)) {
                        string = objM1566k.toString();
                    }
                    i7++;
                    z4 = z5;
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
                i7++;
                z4 = z5;
            }
            boolean z6 = z4;
            c0778k = (C0778k) c0778k.m1793b();
            if (c0778k == null) {
                break;
            }
            z4 = z6;
            i5 = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(AbstractC0437g.m1013l0(sb)) == ',') {
            AbstractC3284h.m5897d(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final boolean m1555u() {
        return m1554t(f3126j.get(this), false);
    }

    /* JADX INFO: renamed from: v */
    public boolean mo1556v() {
        return false;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m1557w() {
        long j4 = f3128l.get(this);
        return j4 == 0 || j4 == Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: x */
    public final void m1558x(long j4, C0778k c0778k) {
        C0778k c0778k2;
        C0778k c0778k3;
        while (c0778k.f3803c < j4 && (c0778k3 = (C0778k) c0778k.m1793b()) != null) {
            c0778k = c0778k3;
        }
        while (true) {
            if (!c0778k.mo1794c() || (c0778k2 = (C0778k) c0778k.m1793b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3132p;
                    AbstractC0998r abstractC0998r = (AbstractC0998r) atomicReferenceFieldUpdater.get(this);
                    if (abstractC0998r.f3803c >= c0778k.f3803c) {
                        return;
                    }
                    if (!c0778k.m1815i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC0998r, c0778k)) {
                            if (abstractC0998r.m1813e()) {
                                abstractC0998r.m1795d();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == abstractC0998r);
                    if (c0778k.m1813e()) {
                        c0778k.m1795d();
                    }
                }
            } else {
                c0778k = c0778k2;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public final Object m1559y(Object obj, InterfaceC2542c interfaceC2542c) {
        C0590g c0590g = new C0590g(1, AbstractC2350m.m4589r(interfaceC2542c));
        c0590g.m1181r();
        c0590g.resumeWith(AbstractC3457a.m6062s(m1549n()));
        Object objM1180q = c0590g.m1180q();
        return objM1180q == EnumC2577a.f8847i ? objM1180q : C2246m.f7694a;
    }

    /* JADX INFO: renamed from: z */
    public final void m1560z(InterfaceC0621v0 interfaceC0621v0, boolean z4) {
        if (interfaceC0621v0 instanceof InterfaceC0588f) {
            ((InterfaceC2542c) interfaceC0621v0).resumeWith(AbstractC3457a.m6062s(z4 ? m1548m() : m1549n()));
            return;
        }
        if (!(interfaceC0621v0 instanceof C0769b)) {
            throw new IllegalStateException(("Unexpected waiter: " + interfaceC0621v0).toString());
        }
        C0769b c0769b = (C0769b) interfaceC0621v0;
        C0590g c0590g = c0769b.f3124j;
        AbstractC3284h.m5895b(c0590g);
        c0769b.f3124j = null;
        c0769b.f3123i = AbstractC0772e.f3148l;
        Throwable thM1547l = c0769b.f3125k.m1547l();
        if (thM1547l == null) {
            c0590g.resumeWith(Boolean.FALSE);
        } else {
            c0590g.resumeWith(AbstractC3457a.m6062s(thM1547l));
        }
    }
}
