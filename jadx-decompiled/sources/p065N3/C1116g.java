package p065N3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p013C2.C0128o;
import p028F2.C0510e0;
import p029F3.C0590g;
import p029F3.InterfaceC0588f;
import p053K3.AbstractC0981a;
import p053K3.AbstractC0998r;
import p053K3.C1000t;
import p152i3.C2246m;

/* JADX INFO: renamed from: N3.g */
/* JADX INFO: loaded from: classes.dex */
public class C1116g {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4121b = AtomicReferenceFieldUpdater.newUpdater(C1116g.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicLongFieldUpdater f4122c = AtomicLongFieldUpdater.newUpdater(C1116g.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4123d = AtomicReferenceFieldUpdater.newUpdater(C1116g.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicLongFieldUpdater f4124e = AtomicLongFieldUpdater.newUpdater(C1116g.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4125f = AtomicIntegerFieldUpdater.newUpdater(C1116g.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a */
    public final C0510e0 f4126a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public C1116g() {
        C1118i c1118i = new C1118i(0L, null, 2);
        this.head$volatile = c1118i;
        this.tail$volatile = c1118i;
        this._availablePermits$volatile = 1;
        this.f4126a = new C0510e0(3, this);
    }

    /* JADX INFO: renamed from: a */
    public final void m2002a(C1111b c1111b) {
        Object objM1781b;
        C1118i c1118i;
        C0590g c0590g = c1111b.f4115i;
        C1112c c1112c = c1111b.f4116j;
        while (true) {
            int andDecrement = f4125f.getAndDecrement(this);
            if (andDecrement <= 1) {
                C2246m c2246m = C2246m.f7694a;
                if (andDecrement > 0) {
                    C1112c.f4117g.set(c1112c, null);
                    c0590g.m1171B(c2246m, c0590g.f2514k, new C0510e0(1, new C0128o(c1112c, c1111b)));
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4123d;
                C1118i c1118i2 = (C1118i) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f4124e.getAndIncrement(this);
                C1114e c1114e = C1114e.f4119q;
                long j4 = andIncrement / ((long) AbstractC1117h.f4132f);
                while (true) {
                    objM1781b = AbstractC0981a.m1781b(c1118i2, j4, c1114e);
                    if (AbstractC0981a.m1784e(objM1781b)) {
                        break;
                    }
                    AbstractC0998r abstractC0998rM1782c = AbstractC0981a.m1782c(objM1781b);
                    while (true) {
                        AbstractC0998r abstractC0998r = (AbstractC0998r) atomicReferenceFieldUpdater.get(this);
                        c1118i = c1118i2;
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
                        c1118i2 = c1118i;
                    }
                    c1118i2 = c1118i;
                }
                C1118i c1118i3 = (C1118i) AbstractC0981a.m1782c(objM1781b);
                AtomicReferenceArray atomicReferenceArray = c1118i3.f4133e;
                int i4 = (int) (andIncrement % ((long) AbstractC1117h.f4132f));
                do {
                    if (atomicReferenceArray.compareAndSet(i4, null, c1111b)) {
                        c1111b.mo1173a(c1118i3, i4);
                        return;
                    }
                } while (atomicReferenceArray.get(i4) == null);
                C1000t c1000t = AbstractC1117h.f4128b;
                C1000t c1000t2 = AbstractC1117h.f4129c;
                do {
                    if (atomicReferenceArray.compareAndSet(i4, c1000t, c1000t2)) {
                        C1112c.f4117g.set(c1112c, null);
                        c0590g.m1171B(c2246m, c0590g.f2514k, new C0510e0(1, new C0128o(c1112c, c1111b)));
                        return;
                    }
                } while (atomicReferenceArray.get(i4) == c1000t);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX INFO: renamed from: b */
    public final void m2003b() {
        boolean z4;
        int i4;
        Object objM1781b;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4125f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            z4 = true;
            if (andIncrement >= 1) {
                do {
                    i4 = atomicIntegerFieldUpdater.get(this);
                    if (i4 <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4121b;
            C1118i c1118i = (C1118i) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f4122c.getAndIncrement(this);
            long j4 = andIncrement2 / ((long) AbstractC1117h.f4132f);
            C1115f c1115f = C1115f.f4120q;
            while (true) {
                objM1781b = AbstractC0981a.m1781b(c1118i, j4, c1115f);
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
            C1118i c1118i2 = (C1118i) AbstractC0981a.m1782c(objM1781b);
            AtomicReferenceArray atomicReferenceArray = c1118i2.f4133e;
            c1118i2.m1792a();
            boolean z5 = false;
            if (c1118i2.f3803c <= j4) {
                int i5 = (int) (andIncrement2 % ((long) AbstractC1117h.f4132f));
                Object andSet = atomicReferenceArray.getAndSet(i5, AbstractC1117h.f4128b);
                if (andSet == null) {
                    int i6 = AbstractC1117h.f4127a;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= i6) {
                            C1000t c1000t = AbstractC1117h.f4128b;
                            C1000t c1000t2 = AbstractC1117h.f4130d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i5, c1000t, c1000t2)) {
                                    z5 = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i5) == c1000t);
                            z4 = true ^ z5;
                            break;
                        }
                        if (atomicReferenceArray.get(i5) == AbstractC1117h.f4129c) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                } else if (andSet == AbstractC1117h.f4131e) {
                    z4 = false;
                } else {
                    if (!(andSet instanceof InterfaceC0588f)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    InterfaceC0588f interfaceC0588f = (InterfaceC0588f) andSet;
                    C1000t c1000tMo1165e = interfaceC0588f.mo1165e(C2246m.f7694a, this.f4126a);
                    if (c1000tMo1165e != null) {
                        interfaceC0588f.mo1167v(c1000tMo1165e);
                    } else {
                        z4 = false;
                    }
                }
            } else {
                z4 = false;
            }
        } while (!z4);
    }
}
