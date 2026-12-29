package p222y;

import p011C0.C0072s;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p075Q.AbstractC1258o;
import p075Q.C1247d;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3298v;

/* JADX INFO: renamed from: y.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3359d extends AbstractC3348D {

    /* JADX INFO: renamed from: H */
    public static final C0072s f11337H;

    /* JADX INFO: renamed from: G */
    public final C0732l0 f11338G;

    static {
        C3358c c3358c = C3358c.f11334k;
        int i4 = 2;
        C1247d c1247d = new C1247d(i4, i4);
        AbstractC3298v.m5910d(1, c3358c);
        C0072s c0072s = AbstractC1258o.f4595a;
        f11337H = new C0072s(c1247d, 19, c3358c);
    }

    public C3359d(int i4, float f, InterfaceC3202a interfaceC3202a) {
        super(f, i4);
        this.f11338G = C0713d.m1369G(interfaceC3202a, C0702Z.f2914n);
    }

    @Override // p222y.AbstractC3348D
    /* JADX INFO: renamed from: i */
    public final int mo5940i() {
        return ((Number) ((InterfaceC3202a) this.f11338G.getValue()).mo135a()).intValue();
    }
}
