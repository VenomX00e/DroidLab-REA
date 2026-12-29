package p029F3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p053K3.C0990j;
import p053K3.C0995o;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F3.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0579a0 extends C0990j implements InterfaceC0559G, InterfaceC0571T {

    /* JADX INFO: renamed from: l */
    public C0587e0 f2542l;

    @Override // p029F3.InterfaceC0559G
    /* JADX INFO: renamed from: a */
    public final void mo1092a() {
        C0587e0 c0587e0M1128j = m1128j();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0587e0.f2558i;
            Object obj = atomicReferenceFieldUpdater.get(c0587e0M1128j);
            if (obj instanceof AbstractC0579a0) {
                if (obj != this) {
                    return;
                }
                C0561I c0561i = AbstractC0624y.f2609j;
                while (!atomicReferenceFieldUpdater.compareAndSet(c0587e0M1128j, obj, c0561i)) {
                    if (atomicReferenceFieldUpdater.get(c0587e0M1128j) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof InterfaceC0571T) || ((InterfaceC0571T) obj).mo1096d() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0990j.f3787i;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof C0995o) {
                    C0990j c0990j = ((C0995o) obj2).f3800a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                AbstractC3284h.m5896c(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                C0990j c0990j2 = (C0990j) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = C0990j.f3789k;
                C0995o c0995o = (C0995o) atomicReferenceFieldUpdater3.get(c0990j2);
                if (c0995o == null) {
                    c0995o = new C0995o(c0990j2);
                    atomicReferenceFieldUpdater3.set(c0990j2, c0995o);
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, c0995o)) {
                        c0990j2.m1799f();
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
            }
        }
    }

    @Override // p029F3.InterfaceC0571T
    /* JADX INFO: renamed from: b */
    public final boolean mo1095b() {
        return true;
    }

    @Override // p029F3.InterfaceC0571T
    /* JADX INFO: renamed from: d */
    public final C0591g0 mo1096d() {
        return null;
    }

    public InterfaceC0574W getParent() {
        return m1128j();
    }

    /* JADX INFO: renamed from: j */
    public final C0587e0 m1128j() {
        C0587e0 c0587e0 = this.f2542l;
        if (c0587e0 != null) {
            return c0587e0;
        }
        AbstractC3284h.m5903j("job");
        throw null;
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo1093k();

    /* JADX INFO: renamed from: l */
    public abstract void mo1094l(Throwable th);

    @Override // p053K3.C0990j
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0624y.m1208k(this) + "[job@" + AbstractC0624y.m1208k(m1128j()) + ']';
    }
}
