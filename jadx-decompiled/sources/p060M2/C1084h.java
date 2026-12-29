package p060M2;

import java.util.List;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;
import p112a0.AbstractC1570n;
import p112a0.C1565i;
import p112a0.C1574r;
import p123c0.InterfaceC1850d;
import p152i3.C2239f;
import p152i3.C2243j;
import p156j3.AbstractC2350m;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: M2.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1084h implements InterfaceC1078b {

    /* JADX INFO: renamed from: a */
    public static final C1084h f4033a = new C1084h();

    /* JADX INFO: renamed from: b */
    public static final List f4034b = AbstractC2350m.m4592u(new C1574r(AbstractC1570n.m2962b(4293212469L)), new C1574r(AbstractC1570n.m2962b(4294826037L)), new C1574r(AbstractC1570n.m2962b(4280191205L)), new C1574r(AbstractC1570n.m2962b(4294308328L)));

    @Override // p060M2.InterfaceC1078b
    /* JADX INFO: renamed from: a */
    public final void mo1960a(InterfaceC1850d interfaceC1850d, float f, float f4, C1083g c1083g) {
        C1083g c1083g2 = c1083g;
        InterfaceC1850d interfaceC1850d2 = interfaceC1850d;
        AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
        List list = c1083g2.f4028a;
        float f5 = 0.0f;
        if (f4 <= 0.0f) {
            return;
        }
        C1085i c1085i = new C1085i(c1083g2.f4031d, interfaceC1850d2.mo3767c());
        if (list.size() < 4) {
            list = f4034b;
        }
        int i4 = 0;
        while (i4 < 42) {
            float f6 = i4;
            float f7 = 42;
            float f8 = f6 / f7;
            float f9 = (0.92f + f6) / f7;
            float fM6058o = AbstractC3457a.m6058o(AbstractC1489d.m2657g(f6, 0.022f, f, 5.0f), f5, 1.0f);
            float f10 = c1083g2.f4029b * 1.5f;
            C2243j c2243j = AbstractC1082f.f4027a;
            float fM6058o2 = AbstractC3457a.m6058o(fM6058o, f5, 1.0f) - 1.0f;
            float f11 = ((1.70158f * fM6058o2 * fM6058o2) + (2.70158f * fM6058o2 * fM6058o2 * fM6058o2) + 1.0f) * f10 * f4;
            if (f11 > 0.5f) {
                C2239f c2239fM1970c = c1085i.m1970c(f8);
                long j4 = ((C1506c) c2239fM1970c.f7683i).f5254a;
                long j5 = ((C1506c) c2239fM1970c.f7684j).f5254a;
                C2239f c2239fM1970c2 = c1085i.m1970c(f9);
                long j6 = ((C1506c) c2239fM1970c2.f7683i).f5254a;
                long j7 = ((C1506c) c2239fM1970c2.f7684j).f5254a;
                C1565i c1565iM2964d = AbstractC1570n.m2964d();
                if (i4 % 2 == 0) {
                    c1565iM2964d.m2954f(C1506c.m2722d(j4), C1506c.m2723e(j4));
                    c1565iM2964d.m2953e(C1506c.m2722d(j6), C1506c.m2723e(j6));
                    c1565iM2964d.m2953e((C1506c.m2722d(j7) * f11) + C1506c.m2722d(j6), (C1506c.m2723e(j7) * f11) + C1506c.m2723e(j6));
                    c1565iM2964d.m2953e((C1506c.m2722d(j5) * f11) + C1506c.m2722d(j4), (C1506c.m2723e(j5) * f11) + C1506c.m2723e(j4));
                } else {
                    long jM2727i = C1506c.m2727i(0.5f, C1506c.m2726h(j4, j6));
                    long jM1967g = AbstractC1082f.m1967g(C1506c.m2726h(j5, j7));
                    c1565iM2964d.m2954f(C1506c.m2722d(j4), C1506c.m2723e(j4));
                    c1565iM2964d.m2953e(C1506c.m2722d(j6), C1506c.m2723e(j6));
                    c1565iM2964d.m2953e((C1506c.m2722d(jM1967g) * f11 * 1.25f) + C1506c.m2722d(jM2727i), (C1506c.m2723e(jM1967g) * f11 * 1.25f) + C1506c.m2723e(jM2727i));
                }
                c1565iM2964d.m2951c();
                InterfaceC1850d.m3763m(interfaceC1850d2, c1565iM2964d, C1574r.m2986b(0.95f * f4, ((C1574r) list.get(i4 % list.size())).f5405a), null, 60);
            } else {
                i4 = i4;
            }
            i4++;
            interfaceC1850d2 = interfaceC1850d;
            c1083g2 = c1083g;
            c1085i = c1085i;
            f5 = 0.0f;
        }
    }

    @Override // p060M2.InterfaceC1078b
    public final String getName() {
        return "Kirigami";
    }
}
