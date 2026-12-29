package p053K3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p029F3.AbstractC0624y;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: K3.j */
/* JADX INFO: loaded from: classes.dex */
public class C0990j {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3787i = AtomicReferenceFieldUpdater.newUpdater(C0990j.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3788j = AtomicReferenceFieldUpdater.newUpdater(C0990j.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3789k = AtomicReferenceFieldUpdater.newUpdater(C0990j.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX INFO: renamed from: e */
    public final boolean m1798e(C0990j c0990j, int i4) {
        while (true) {
            C0990j c0990jM1799f = m1799f();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3788j;
            if (c0990jM1799f == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    c0990jM1799f = (C0990j) obj;
                    if (!c0990jM1799f.mo1187i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c0990jM1799f);
                }
            }
            if (c0990jM1799f instanceof C0988h) {
                return (((C0988h) c0990jM1799f).f3785l & i4) == 0 && c0990jM1799f.m1798e(c0990j, i4);
            }
            atomicReferenceFieldUpdater.set(c0990j, c0990jM1799f);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3787i;
            atomicReferenceFieldUpdater2.set(c0990j, this);
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(c0990jM1799f, this, c0990j)) {
                    c0990j.m1800g(this);
                    return true;
                }
            } while (atomicReferenceFieldUpdater2.get(c0990jM1799f) == this);
        }
    }

    /* JADX INFO: renamed from: f */
    public final C0990j m1799f() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3788j;
            C0990j c0990j = (C0990j) atomicReferenceFieldUpdater2.get(this);
            C0990j c0990j2 = c0990j;
            while (true) {
                C0990j c0990j3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f3787i;
                    obj = atomicReferenceFieldUpdater.get(c0990j2);
                    if (obj == this) {
                        if (c0990j == c0990j2) {
                            return c0990j2;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, c0990j, c0990j2)) {
                            if (atomicReferenceFieldUpdater2.get(this) != c0990j) {
                                break;
                            }
                        }
                        return c0990j2;
                    }
                    if (mo1187i()) {
                        return null;
                    }
                    if (!(obj instanceof C0995o)) {
                        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        c0990j3 = c0990j2;
                        c0990j2 = (C0990j) obj;
                    } else {
                        if (c0990j3 != null) {
                            break;
                        }
                        c0990j2 = (C0990j) atomicReferenceFieldUpdater2.get(c0990j2);
                    }
                }
                C0990j c0990j4 = ((C0995o) obj).f3800a;
                while (!atomicReferenceFieldUpdater.compareAndSet(c0990j3, c0990j2, c0990j4)) {
                    if (atomicReferenceFieldUpdater.get(c0990j3) != c0990j2) {
                        break;
                    }
                }
                c0990j2 = c0990j3;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1800g(C0990j c0990j) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3788j;
            C0990j c0990j2 = (C0990j) atomicReferenceFieldUpdater.get(c0990j);
            if (f3787i.get(this) != c0990j) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(c0990j, c0990j2, this)) {
                    if (mo1187i()) {
                        c0990j.m1799f();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(c0990j) == c0990j2);
        }
    }

    /* JADX INFO: renamed from: h */
    public final C0990j m1801h() {
        C0990j c0990j;
        Object obj = f3787i.get(this);
        C0995o c0995o = obj instanceof C0995o ? (C0995o) obj : null;
        if (c0995o != null && (c0990j = c0995o.f3800a) != null) {
            return c0990j;
        }
        AbstractC3284h.m5896c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (C0990j) obj;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo1187i() {
        return f3787i.get(this) instanceof C0995o;
    }

    public String toString() {
        return new C0989i(this, AbstractC0624y.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1, 0) + '@' + AbstractC0624y.m1208k(this);
    }
}
