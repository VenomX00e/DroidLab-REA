package p038H3;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p029F3.AbstractC0578a;
import p029F3.AbstractC0624y;
import p029F3.C0575X;
import p029F3.C0585d0;
import p029F3.C0587e0;
import p029F3.C0606o;
import p053K3.C1000t;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p179o3.AbstractC2672i;

/* JADX INFO: renamed from: H3.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0784q extends AbstractC0578a implements InterfaceC0785r, InterfaceC0774g {

    /* JADX INFO: renamed from: l */
    public final C0770c f3169l;

    public C0784q(InterfaceC2547h interfaceC2547h, C0770c c0770c) {
        super(interfaceC2547h, true);
        this.f3169l = c0770c;
    }

    @Override // p029F3.C0587e0
    /* JADX INFO: renamed from: A */
    public final void mo1137A(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        this.f3169l.m1541f(cancellationException, true);
        m1164z(cancellationException);
    }

    @Override // p029F3.C0587e0, p029F3.InterfaceC0574W
    /* JADX INFO: renamed from: a */
    public final void mo1112a(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        Object obj = C0587e0.f2558i.get(this);
        if (obj instanceof C0606o) {
            return;
        }
        if ((obj instanceof C0585d0) && ((C0585d0) obj).m1133e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C0575X(mo1121C(), null, this);
        }
        mo1137A(cancellationException);
    }

    @Override // p029F3.AbstractC0578a
    /* JADX INFO: renamed from: e0 */
    public final void mo1124e0(Throwable th, boolean z4) {
        if (this.f3169l.m1541f(th, false) || z4) {
            return;
        }
        AbstractC0624y.m1211n(th, this.f2541k);
    }

    @Override // p029F3.AbstractC0578a
    /* JADX INFO: renamed from: f0 */
    public final void mo1125f0(Object obj) {
        this.f3169l.m1541f(null, false);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m1571h0(C0783p c0783p) {
        C0770c c0770c = this.f3169l;
        c0770c.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0770c.f3134r;
        while (!atomicReferenceFieldUpdater.compareAndSet(c0770c, null, c0783p)) {
            if (atomicReferenceFieldUpdater.get(c0770c) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(c0770c);
                    C1000t c1000t = AbstractC0772e.f3153q;
                    if (obj != c1000t) {
                        if (obj == AbstractC0772e.f3154r) {
                            throw new IllegalStateException("Another handler was already registered and successfully invoked");
                        }
                        throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                    }
                    C1000t c1000t2 = AbstractC0772e.f3154r;
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(c0770c, c1000t, c1000t2)) {
                            c0783p.mo64h(c0770c.m1547l());
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(c0770c) == c1000t);
                }
            }
        }
    }

    @Override // p038H3.InterfaceC0786s
    public final C0769b iterator() {
        C0770c c0770c = this.f3169l;
        c0770c.getClass();
        return new C0769b(c0770c);
    }

    @Override // p038H3.InterfaceC0787t
    /* JADX INFO: renamed from: k */
    public final Object mo1546k(Object obj, InterfaceC2542c interfaceC2542c) {
        return this.f3169l.mo1546k(obj, interfaceC2542c);
    }

    @Override // p038H3.InterfaceC0786s
    /* JADX INFO: renamed from: p */
    public final Object mo1551p() {
        return this.f3169l.mo1551p();
    }

    @Override // p038H3.InterfaceC0787t
    /* JADX INFO: renamed from: q */
    public final Object mo1552q(Object obj) {
        return this.f3169l.mo1552q(obj);
    }

    @Override // p038H3.InterfaceC0786s
    /* JADX INFO: renamed from: r */
    public final Object mo1553r(AbstractC2672i abstractC2672i) {
        return this.f3169l.mo1553r(abstractC2672i);
    }
}
