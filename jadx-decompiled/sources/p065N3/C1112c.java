package p065N3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p029F3.AbstractC0624y;
import p029F3.C0590g;
import p053K3.C1000t;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: N3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1112c extends C1116g implements InterfaceC1110a {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4117g = AtomicReferenceFieldUpdater.newUpdater(C1112c.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile = AbstractC1113d.f4118a;

    /* JADX INFO: renamed from: c */
    public final Object m1999c(AbstractC2666c abstractC2666c) {
        boolean zM2000d = m2000d();
        C2246m c2246m = C2246m.f7694a;
        if (!zM2000d) {
            C0590g c0590gM1210m = AbstractC0624y.m1210m(AbstractC2350m.m4589r(abstractC2666c));
            try {
                m2002a(new C1111b(this, c0590gM1210m));
                Object objM1180q = c0590gM1210m.m1180q();
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM1180q != enumC2577a) {
                    objM1180q = c2246m;
                }
                if (objM1180q == enumC2577a) {
                    return objM1180q;
                }
            } catch (Throwable th) {
                c0590gM1210m.m1186z();
                throw th;
            }
        }
        return c2246m;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2000d() {
        int i4;
        char c2;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C1116g.f4125f;
            int i5 = atomicIntegerFieldUpdater.get(this);
            if (i5 > 1) {
                do {
                    i4 = atomicIntegerFieldUpdater.get(this);
                    if (i4 <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 1));
            } else {
                if (i5 <= 0) {
                    c2 = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i5, i5 - 1)) {
                    f4117g.set(this, null);
                    c2 = 0;
                    break;
                }
            }
        }
        if (c2 == 0) {
            return true;
        }
        if (c2 == 1) {
            return false;
        }
        if (c2 != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
    }

    /* JADX INFO: renamed from: e */
    public final void m2001e(Object obj) {
        while (Math.max(C1116g.f4125f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f4117g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C1000t c1000t = AbstractC1113d.f4118a;
            if (obj2 != c1000t) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c1000t)) {
                        m2003b();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(AbstractC0624y.m1208k(this));
        sb.append("[isLocked=");
        sb.append(Math.max(C1116g.f4125f.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(f4117g.get(this));
        sb.append(']');
        return sb.toString();
    }
}
