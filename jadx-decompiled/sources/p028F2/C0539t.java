package p028F2;

import java.util.Iterator;
import java.util.List;
import p035H.C0724h0;
import p035H.InterfaceC0706a1;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p107Z.C1509f;
import p112a0.AbstractC1570n;
import p112a0.C1565i;
import p112a0.C1574r;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.t */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0539t implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2460i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f2461j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f2462k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ List f2463l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC0706a1 f2464m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f2465n;

    public /* synthetic */ C0539t(C0497W c0497w, int i4, List list, List list2, C0724h0 c0724h0) {
        this.f2465n = c0497w;
        this.f2462k = i4;
        this.f2461j = list;
        this.f2463l = list2;
        this.f2464m = c0724h0;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f2460i) {
            case 0:
                C0497W c0497w = (C0497W) this.f2465n;
                InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
                float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c());
                float f = (c0497w.f2324a.get(11) % 12) / 12.0f;
                List listM4531m0 = AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.35f, AbstractC1570n.m2962b(4291417320L))), new C1574r(C1574r.f5402f)});
                float fM2674x = AbstractC1489d.m2674x(f, 0.7f, 0.15f, fM2739d);
                float f4 = 0.14f * fM2737b;
                InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(listM4531m0, AbstractC2686a.m5193e(fM2674x, f4), 90.0f, 8), 90.0f, AbstractC2686a.m5193e(fM2674x, f4), 0.0f, 120);
                int i4 = 0;
                while (true) {
                    int i5 = this.f2462k;
                    InterfaceC0706a1 interfaceC0706a1 = this.f2464m;
                    if (i4 >= i5) {
                        float f5 = fM2739d;
                        for (C0511f c0511f : this.f2463l) {
                            float f6 = f5 * c0511f.f2368a;
                            float fSin = ((float) Math.sin((c0511f.f2368a * 9.0f) + (((Number) interfaceC0706a1.getValue()).floatValue() * 0.5f))) * 6.0f;
                            C1565i c1565iM2964d = AbstractC1570n.m2964d();
                            c1565iM2964d.m2954f(f6, fM2737b);
                            float f7 = c0511f.f2369b;
                            float f8 = c0511f.f2370c;
                            c1565iM2964d.f5384a.quadTo((0.4f * f7) + f6, fM2737b - (0.6f * f8), f6 + f7 + fSin, fM2737b - f8);
                            InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d, AbstractC1570n.m2962b(4278325770L), new C1853g(3.0f, 30), 52);
                        }
                    } else {
                        C0551z c0551z = (C0551z) this.f2461j.get(i4);
                        float f9 = c0551z.f2504a;
                        float f10 = c0551z.f2509f;
                        float fSin2 = (((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * 0.12f * c0551z.f2506c) + f10)) * 26.0f) + (f9 * fM2739d);
                        float f11 = fM2739d;
                        float fSin3 = (((float) Math.sin((f10 * 2.0f) + (((Number) interfaceC0706a1.getValue()).floatValue() * 0.1f * c0551z.f2507d))) * 18.0f) + (c0551z.f2505b * fM2737b);
                        float fPow = (float) Math.pow((((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * c0551z.f2508e) + f10)) + 1.0f) / 2.0f, 3);
                        if (fPow >= 0.03f) {
                            long jM2962b = AbstractC1570n.m2962b(4292473454L);
                            InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(fPow * 0.5f, jM2962b)), new C1574r(C1574r.f5402f)}), AbstractC2686a.m5193e(fSin2, fSin3), 26.0f, 8), 26.0f, AbstractC2686a.m5193e(fSin2, fSin3), 0.0f, 120);
                            InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(fPow, jM2962b), 2.6f, AbstractC2686a.m5193e(fSin2, fSin3), null, 120);
                        }
                        i4++;
                        fM2739d = f11;
                    }
                    break;
                }
                break;
            default:
                List list = (List) this.f2465n;
                InterfaceC1850d interfaceC1850d2 = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d2, "$this$Canvas");
                float fM2739d2 = C1509f.m2739d(interfaceC1850d2.mo3767c());
                float fM2737b2 = C1509f.m2737b(interfaceC1850d2.mo3767c());
                Iterator it = this.f2461j.iterator();
                int i6 = 0;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    InterfaceC0706a1 interfaceC0706a2 = this.f2464m;
                    float f12 = 0.3f;
                    if (!zHasNext) {
                        for (int i7 = 0; i7 < this.f2462k; i7++) {
                            C0532p0 c0532p0 = (C0532p0) this.f2463l.get(i7);
                            float fFloatValue = ((Number) interfaceC0706a2.getValue()).floatValue();
                            float f13 = c0532p0.f2441b;
                            float f14 = c0532p0.f2442c;
                            float f15 = (((fFloatValue * f13) + c0532p0.f2443d) % (fM2737b2 + f14)) - f14;
                            float f16 = c0532p0.f2440a * fM2739d2;
                            interfaceC1850d2.mo3746N(C1574r.m2986b(0.2f, AbstractC1570n.m2962b(4290761966L)), AbstractC2686a.m5193e(f16, f15), AbstractC2686a.m5193e(f16 - 4.0f, f14 + f15), 1.4f, (496 & 16) != 0 ? 0 : 0);
                        }
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            C0495U c0495u = (C0495U) it2.next();
                            float fFloatValue2 = ((Number) interfaceC0706a2.getValue()).floatValue();
                            float f17 = c0495u.f2317b;
                            float f18 = c0495u.f2318c;
                            float f19 = fFloatValue2 * f17;
                            float f20 = c0495u.f2319d;
                            float f21 = ((f19 + f20) % (120.0f + fM2737b2)) - 60.0f;
                            float fSin4 = (((float) Math.sin((0.02f * f21) + f20)) * 7.0f) + (c0495u.f2316a * fM2739d2);
                            long jM2986b = C1574r.m2986b(0.1f, AbstractC1570n.m2962b(4292733695L));
                            float f22 = f21 - 90.0f;
                            if (f22 < 0.0f) {
                                f22 = 0.0f;
                            }
                            float f23 = f12;
                            interfaceC1850d2.mo3746N(jM2986b, AbstractC2686a.m5193e(fSin4, f22), AbstractC2686a.m5193e(fSin4, f21), 1.2f * f18, (496 & 16) != 0 ? 0 : 0);
                            InterfaceC1850d.m3756A(interfaceC1850d2, C1574r.m2986b(0.55f, AbstractC1570n.m2962b(4292733695L)), c0495u.f2318c, AbstractC2686a.m5193e(fSin4, f21), null, 120);
                            float f24 = 0.35f * f18;
                            float f25 = f18 * f23;
                            InterfaceC1850d.m3756A(interfaceC1850d2, C1574r.m2986b(0.5f, C1574r.f5399c), f24, AbstractC2686a.m5193e(fSin4 - f25, f21 - f25), null, 120);
                            f12 = f23;
                            it2 = it2;
                            fM2739d2 = fM2739d2;
                        }
                    } else {
                        int i8 = i6 + 1;
                        C0515h c0515h = (C0515h) it.next();
                        long jM2962b2 = AbstractC1570n.m2962b(c0515h.f2385d ? 4294947422L : 4286559487L);
                        float fSin5 = (((float) Math.sin((((Number) interfaceC0706a2.getValue()).floatValue() * 0.3f) + i6)) * 0.05f) + 0.14f;
                        long jM5193e = AbstractC2686a.m5193e(c0515h.f2382a * fM2739d2, c0515h.f2383b * fM2737b2);
                        InterfaceC1850d.m3765u(interfaceC1850d2, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(fSin5, jM2962b2)), new C1574r(C1574r.f5402f)}), jM5193e, c0515h.f2384c, 8), c0515h.f2384c, jM5193e, 0.0f, 120);
                        i6 = i8;
                    }
                    break;
                }
                break;
        }
        return C2246m.f7694a;
    }

    public /* synthetic */ C0539t(List list, int i4, List list2, List list3, C0724h0 c0724h0) {
        this.f2461j = list;
        this.f2462k = i4;
        this.f2463l = list2;
        this.f2465n = list3;
        this.f2464m = c0724h0;
    }
}
