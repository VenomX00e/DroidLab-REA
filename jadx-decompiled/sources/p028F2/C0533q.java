package p028F2;

import java.util.ListIterator;
import p013C2.RunnableC0131r;
import p034G3.C0651d;
import p035H.C0724h0;
import p035H.InterfaceC0706a1;
import p045J0.C0911g;
import p045J0.InterfaceC0906b;
import p079R.C1301s;
import p079R.C1306x;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1574r;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p152i3.C2244k;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p159k1.C2412i;
import p183p2.AbstractC2686a;
import p190r.C2852c;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.C3294r;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.q */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0533q implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2444i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f2445j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2446k;

    public /* synthetic */ C0533q(Object obj, int i4, Object obj2) {
        this.f2444i = i4;
        this.f2445j = obj;
        this.f2446k = obj2;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f2444i) {
            case 0:
                C3294r c3294r = (C3294r) this.f2445j;
                C0724h0 c0724h0 = (C0724h0) this.f2446k;
                long jLongValue = ((Long) obj).longValue();
                if (c3294r.f11163i < 0) {
                    c3294r.f11163i = jLongValue;
                }
                c0724h0.m1411h((jLongValue - c3294r.f11163i) / 1.0E9f);
                break;
            case 1:
                C2852c c2852c = (C2852c) this.f2445j;
                C2852c c2852c2 = (C2852c) this.f2446k;
                AbstractC3284h.m5898e((InterfaceC0906b) obj, "$this$offset");
                return new C0911g(AbstractC2686a.m5192d(AbstractC3457a.m6021P(((Number) c2852c.m5469c()).floatValue()), AbstractC3457a.m6021P(((Number) c2852c2.m5469c()).floatValue())));
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C1301s c1301s = (C1301s) this.f2445j;
                InterfaceC0706a1 interfaceC0706a1 = (InterfaceC0706a1) this.f2446k;
                InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
                float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c());
                int i4 = 0;
                while (true) {
                    float f = 0.3f;
                    if (i4 < 4) {
                        float f4 = i4;
                        float fFloatValue = ((6.5f * f4) + ((Number) interfaceC0706a1.getValue()).floatValue()) % 26.0f;
                        float fM2674x = AbstractC1489d.m2674x(f4, 0.2f, 0.2f, fM2739d);
                        float fM2674x2 = AbstractC1489d.m2674x(i4 % 2, 0.35f, 0.3f, fM2737b);
                        float f5 = (11.0f * fFloatValue) + 30.0f;
                        float f6 = (1.0f - (fFloatValue / 26.0f)) * 0.1f;
                        if (f6 > 0.005f) {
                            InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(f6, AbstractC1570n.m2962b(4293781206L))), new C1574r(C1574r.f5402f)}), AbstractC2686a.m5193e(fM2674x, fM2674x2), f5, 8), f5, AbstractC2686a.m5193e(fM2674x, fM2674x2), 0.0f, 120);
                        }
                        i4++;
                    } else {
                        ListIterator listIterator = c1301s.listIterator();
                        while (true) {
                            C1306x c1306x = (C1306x) listIterator;
                            if (!c1306x.hasNext()) {
                                long jM5193e = AbstractC2686a.m5193e(fM2739d * 0.5f, 0.46f * fM2737b);
                                float f7 = fM2737b * f;
                                for (C2244k c2244k : AbstractC2348k.m4531m0(new C2244k[]{new C2244k(Float.valueOf(305.0f), Float.valueOf(12.0f), Float.valueOf(0.35f)), new C2244k(Float.valueOf(300.0f), Float.valueOf(6.0f), Float.valueOf(0.5f)), new C2244k(Float.valueOf(290.0f), Float.valueOf(2.5f), Float.valueOf(0.7f))})) {
                                    float fFloatValue2 = c2244k.f7690i.floatValue();
                                    float fFloatValue3 = c2244k.f7691j.floatValue();
                                    float f8 = 2 * f7;
                                    interfaceC1850d.mo3744J(C1574r.m2986b(c2244k.f7692k.floatValue(), AbstractC1570n.m2962b(4293781206L)), 118.0f, fFloatValue2, AbstractC2686a.m5193e(C1506c.m2722d(jM5193e) - f7, C1506c.m2723e(jM5193e) - f7), AbstractC1541a.m2831k(f8, f8), new C1853g(fFloatValue3, 26));
                                }
                                return C2246m.f7694a;
                            }
                            C0513g c0513g = (C0513g) c1306x.next();
                            float fFloatValue4 = ((Number) interfaceC0706a1.getValue()).floatValue() - c0513g.f2376c;
                            float f9 = (10.0f * fFloatValue4) + 24.0f;
                            float f10 = 0.16f - (fFloatValue4 * 0.008f);
                            float f11 = f10 < 0.0f ? 0.0f : f10;
                            if (f11 > 0.004f) {
                                long jM5193e2 = AbstractC2686a.m5193e(c0513g.f2374a * fM2739d, c0513g.f2375b * fM2737b);
                                InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(f11, AbstractC1570n.m2962b(4293781206L))), new C1574r(C1574r.f5402f)}), jM5193e2, f9, 8), f9, jM5193e2, 0.0f, 120);
                                InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(f11 * 1.6f, AbstractC1570n.m2962b(4293781206L)), f9 * 0.35f, jM5193e2, new C1853g(2.0f, 30), 104);
                                f = f;
                            }
                        }
                    }
                }
                break;
            default:
                ((C0651d) this.f2445j).f2713k.removeCallbacks((RunnableC0131r) this.f2446k);
                break;
        }
        return C2246m.f7694a;
    }
}
