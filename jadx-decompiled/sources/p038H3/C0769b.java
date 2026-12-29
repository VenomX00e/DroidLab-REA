package p038H3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p029F3.AbstractC0624y;
import p029F3.C0590g;
import p029F3.InterfaceC0621v0;
import p053K3.AbstractC0998r;
import p053K3.AbstractC0999s;
import p053K3.C1000t;
import p156j3.AbstractC2350m;
import p179o3.AbstractC2666c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0769b implements InterfaceC0621v0 {

    /* JADX INFO: renamed from: i */
    public Object f3123i = AbstractC0772e.f3152p;

    /* JADX INFO: renamed from: j */
    public C0590g f3124j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0770c f3125k;

    public C0769b(C0770c c0770c) {
        this.f3125k = c0770c;
    }

    @Override // p029F3.InterfaceC0621v0
    /* JADX INFO: renamed from: a */
    public final void mo1173a(AbstractC0998r abstractC0998r, int i4) {
        C0590g c0590g = this.f3124j;
        if (c0590g != null) {
            c0590g.mo1173a(abstractC0998r, i4);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m1528b(AbstractC2666c abstractC2666c) throws Throwable {
        C0778k c0778kM1545j;
        Boolean bool;
        Object obj = this.f3123i;
        boolean z4 = true;
        if (obj == AbstractC0772e.f3152p || obj == AbstractC0772e.f3148l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0770c.f3131o;
            C0770c c0770c = this.f3125k;
            C0778k c0778k = (C0778k) atomicReferenceFieldUpdater.get(c0770c);
            while (true) {
                c0770c.getClass();
                if (c0770c.m1554t(C0770c.f3126j.get(c0770c), true)) {
                    this.f3123i = AbstractC0772e.f3148l;
                    Throwable thM1547l = c0770c.m1547l();
                    if (thM1547l == null) {
                        z4 = false;
                        break;
                    }
                    int i4 = AbstractC0999s.f3804a;
                    throw thM1547l;
                }
                long andIncrement = C0770c.f3127k.getAndIncrement(c0770c);
                long j4 = AbstractC0772e.f3138b;
                long j5 = andIncrement / j4;
                int i5 = (int) (andIncrement % j4);
                if (c0778k.f3803c != j5) {
                    c0778kM1545j = c0770c.m1545j(j5, c0778k);
                    if (c0778kM1545j == null) {
                        continue;
                    }
                } else {
                    c0778kM1545j = c0778k;
                }
                Object objM1536C = c0770c.m1536C(c0778kM1545j, i5, andIncrement, null);
                C1000t c1000t = AbstractC0772e.f3149m;
                if (objM1536C == c1000t) {
                    throw new IllegalStateException("unreachable");
                }
                C1000t c1000t2 = AbstractC0772e.f3151o;
                if (objM1536C != c1000t2) {
                    if (objM1536C != AbstractC0772e.f3150n) {
                        c0778kM1545j.m1792a();
                        this.f3123i = objM1536C;
                        break;
                    }
                    C0770c c0770c2 = this.f3125k;
                    C0590g c0590gM1210m = AbstractC0624y.m1210m(AbstractC2350m.m4589r(abstractC2666c));
                    try {
                        this.f3124j = c0590gM1210m;
                        Object objM1536C2 = c0770c2.m1536C(c0778kM1545j, i5, andIncrement, this);
                        if (objM1536C2 != c1000t) {
                            if (objM1536C2 == c1000t2) {
                                if (andIncrement < c0770c2.m1550o()) {
                                    c0778kM1545j.m1792a();
                                }
                                C0778k c0778k2 = (C0778k) C0770c.f3131o.get(c0770c2);
                                while (true) {
                                    if (c0770c2.m1554t(C0770c.f3126j.get(c0770c2), true)) {
                                        C0590g c0590g = this.f3124j;
                                        AbstractC3284h.m5895b(c0590g);
                                        this.f3124j = null;
                                        this.f3123i = AbstractC0772e.f3148l;
                                        Throwable thM1547l2 = c0770c.m1547l();
                                        if (thM1547l2 != null) {
                                            c0590g.resumeWith(AbstractC3457a.m6062s(thM1547l2));
                                            break;
                                        }
                                        c0590g.resumeWith(Boolean.FALSE);
                                        break;
                                    }
                                    long andIncrement2 = C0770c.f3127k.getAndIncrement(c0770c2);
                                    long j6 = AbstractC0772e.f3138b;
                                    long j7 = andIncrement2 / j6;
                                    int i6 = (int) (andIncrement2 % j6);
                                    if (c0778k2.f3803c != j7) {
                                        C0778k c0778kM1545j2 = c0770c2.m1545j(j7, c0778k2);
                                        if (c0778kM1545j2 != null) {
                                            c0778k2 = c0778kM1545j2;
                                        }
                                    }
                                    Object objM1536C3 = c0770c2.m1536C(c0778k2, i6, andIncrement2, this);
                                    if (objM1536C3 == AbstractC0772e.f3149m) {
                                        mo1173a(c0778k2, i6);
                                        break;
                                    }
                                    if (objM1536C3 == AbstractC0772e.f3151o) {
                                        if (andIncrement2 < c0770c2.m1550o()) {
                                            c0778k2.m1792a();
                                        }
                                    } else {
                                        if (objM1536C3 == AbstractC0772e.f3150n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        c0778k2.m1792a();
                                        this.f3123i = objM1536C3;
                                        this.f3124j = null;
                                        bool = Boolean.TRUE;
                                    }
                                }
                            } else {
                                c0778kM1545j.m1792a();
                                this.f3123i = objM1536C2;
                                this.f3124j = null;
                                bool = Boolean.TRUE;
                            }
                            c0590gM1210m.m1170A(bool, null);
                            break;
                        }
                        mo1173a(c0778kM1545j, i5);
                        return c0590gM1210m.m1180q();
                    } catch (Throwable th) {
                        c0590gM1210m.m1186z();
                        throw th;
                    }
                }
                if (andIncrement < c0770c.m1550o()) {
                    c0778kM1545j.m1792a();
                }
                c0778k = c0778kM1545j;
            }
        }
        return Boolean.valueOf(z4);
    }

    /* JADX INFO: renamed from: c */
    public final Object m1529c() throws Throwable {
        Object obj = this.f3123i;
        C1000t c1000t = AbstractC0772e.f3152p;
        if (obj == c1000t) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f3123i = c1000t;
        if (obj != AbstractC0772e.f3148l) {
            return obj;
        }
        Throwable thM1548m = this.f3125k.m1548m();
        int i4 = AbstractC0999s.f3804a;
        throw thM1548m;
    }
}
