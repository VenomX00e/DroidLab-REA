package p185q;

import java.util.LinkedHashMap;
import p045J0.C0911g;
import p045J0.C0913i;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2360w;
import p183p2.AbstractC2686a;
import p190r.AbstractC2854d;
import p190r.AbstractC2873m0;
import p190r.AbstractC2881q0;
import p190r.C2838P;
import p190r.C2869k0;
import p190r.C2871l0;
import p190r.InterfaceC2890z;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.B */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2690B {

    /* JADX INFO: renamed from: a */
    public static final C2871l0 f9154a;

    /* JADX INFO: renamed from: b */
    public static final C2838P f9155b;

    /* JADX INFO: renamed from: c */
    public static final C2838P f9156c;

    /* JADX INFO: renamed from: d */
    public static final C2838P f9157d;

    static {
        C2712c c2712c = C2712c.f9220n;
        C2712c c2712c2 = C2712c.f9221o;
        C2871l0 c2871l0 = AbstractC2873m0.f9837a;
        f9154a = new C2871l0(c2712c, c2712c2);
        f9155b = AbstractC2854d.m5486m(5, null);
        Object obj = AbstractC2881q0.f9859a;
        f9156c = AbstractC2854d.m5486m(1, new C0911g(AbstractC2686a.m5192d(1, 1)));
        f9157d = AbstractC2854d.m5486m(1, new C0913i(AbstractC3457a.m6040e(1, 1)));
    }

    /* JADX INFO: renamed from: a */
    public static C2695G m5213a(C2869k0 c2869k0, int i4) {
        InterfaceC2890z interfaceC2890zM5486m = c2869k0;
        if ((i4 & 1) != 0) {
            interfaceC2890zM5486m = AbstractC2854d.m5486m(5, null);
        }
        return new C2695G(new C2709V(new C2697I(interfaceC2890zM5486m), (C2707T) null, (AbstractC2350m) null, (AbstractC2360w) null, (LinkedHashMap) null, 62));
    }

    /* JADX INFO: renamed from: b */
    public static C2696H m5214b(C2869k0 c2869k0, int i4) {
        InterfaceC2890z interfaceC2890zM5486m = c2869k0;
        if ((i4 & 1) != 0) {
            interfaceC2890zM5486m = AbstractC2854d.m5486m(5, null);
        }
        return new C2696H(new C2709V(new C2697I(interfaceC2890zM5486m), (C2707T) null, (AbstractC2350m) null, (AbstractC2360w) null, (LinkedHashMap) null, 62));
    }
}
