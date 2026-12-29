package p029F3;

import p053K3.AbstractC0981a;
import p053K3.C0997q;
import p152i3.C2239f;
import p171m3.C2543d;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;

/* JADX INFO: renamed from: F3.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0617t0 extends C0997q {

    /* JADX INFO: renamed from: m */
    public final ThreadLocal f2592m;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0617t0(InterfaceC2542c interfaceC2542c, InterfaceC2547h interfaceC2547h) {
        C0619u0 c0619u0 = C0619u0.f2594i;
        super(interfaceC2542c, interfaceC2547h.mo1163s(c0619u0) == null ? interfaceC2547h.mo1162o(c0619u0) : interfaceC2547h);
        this.f2592m = new ThreadLocal();
        if (interfaceC2542c.getContext().mo1163s(C2543d.f8780i) instanceof AbstractC0612r) {
            return;
        }
        Object objM1791l = AbstractC0981a.m1791l(interfaceC2547h, null);
        AbstractC0981a.m1786g(interfaceC2547h, objM1791l);
        m1195i0(interfaceC2547h, objM1791l);
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m1194h0() {
        boolean z4 = this.threadLocalIsSet && this.f2592m.get() == null;
        this.f2592m.remove();
        return !z4;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m1195i0(InterfaceC2547h interfaceC2547h, Object obj) {
        this.threadLocalIsSet = true;
        this.f2592m.set(new C2239f(interfaceC2547h, obj));
    }

    @Override // p053K3.C0997q, p029F3.C0587e0
    /* JADX INFO: renamed from: y */
    public final void mo1085y(Object obj) {
        if (this.threadLocalIsSet) {
            C2239f c2239f = (C2239f) this.f2592m.get();
            if (c2239f != null) {
                AbstractC0981a.m1786g((InterfaceC2547h) c2239f.f7683i, c2239f.f7684j);
            }
            this.f2592m.remove();
        }
        Object objM1216s = AbstractC0624y.m1216s(obj);
        InterfaceC2542c interfaceC2542c = this.f3801l;
        InterfaceC2547h context = interfaceC2542c.getContext();
        Object objM1791l = AbstractC0981a.m1791l(context, null);
        C0617t0 c0617t0M1223z = objM1791l != AbstractC0981a.f3765d ? AbstractC0624y.m1223z(interfaceC2542c, context, objM1791l) : null;
        try {
            this.f3801l.resumeWith(objM1216s);
        } finally {
            if (c0617t0M1223z == null || c0617t0M1223z.m1194h0()) {
                AbstractC0981a.m1786g(context, objM1791l);
            }
        }
    }
}
