package p199t;

import p107Z.C1506c;
import p195s.InterfaceC3035b0;

/* JADX INFO: renamed from: t.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3111i0 implements InterfaceC3084P {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3121n0 f10669a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3115k0 f10670b;

    public C3111i0(C3121n0 c3121n0, C3115k0 c3115k0) {
        this.f10669a = c3121n0;
        this.f10670b = c3115k0;
    }

    @Override // p199t.InterfaceC3084P
    /* JADX INFO: renamed from: a */
    public final float mo5751a(float f) {
        C3121n0 c3121n0 = this.f10669a;
        long jM5767d = c3121n0.m5767d(c3121n0.m5769f(f));
        C3121n0 c3121n1 = this.f10670b.f10693a;
        c3121n1.f10721f = 2;
        InterfaceC3035b0 interfaceC3035b0 = c3121n1.f10717b;
        return c3121n0.m5766c(C1506c.m2722d((interfaceC3035b0 == null || !(c3121n1.f10716a.m5937f() || c3121n1.f10716a.m5936e())) ? C3121n0.m5764a(c3121n1, c3121n1.f10722g, jM5767d, 2) : interfaceC3035b0.mo5727b(jM5767d, c3121n1.f10721f, c3121n1.f10724i)));
    }
}
