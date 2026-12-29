package p028F2;

import java.util.Iterator;
import java.util.List;
import p008B2.C0039g;
import p035H.C0724h0;
import p035H.InterfaceC0706a1;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p106Y2.C1496k;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1565i;
import p112a0.C1574r;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p152i3.C2244k;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0501a implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2336i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f2337j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List f2338k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC0706a1 f2339l;

    public /* synthetic */ C0501a(List list, List list2, C0724h0 c0724h0, int i4) {
        this.f2336i = i4;
        this.f2337j = list;
        this.f2338k = list2;
        this.f2339l = c0724h0;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) throws Throwable {
        long j4;
        long j5;
        InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
        switch (this.f2336i) {
            case 0:
                AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
                float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c());
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    InterfaceC0706a1 interfaceC0706a1 = this.f2339l;
                    if (i5 >= 3) {
                        while (true) {
                            float f = 0.5f;
                            float f4 = 2.0f;
                            if (i4 >= 4) {
                                Iterator it = this.f2337j.iterator();
                                while (it.hasNext()) {
                                    C0541u c0541u = (C0541u) it.next();
                                    float fFloatValue = ((Number) interfaceC0706a1.getValue()).floatValue();
                                    float f5 = c0541u.f2469b;
                                    boolean z4 = c0541u.f2472e;
                                    float f6 = c0541u.f2473f;
                                    float f7 = c0541u.f2470c;
                                    float f8 = (((fFloatValue * f5) + f6) % (160.0f + fM2739d)) - 80.0f;
                                    if (!z4) {
                                        f8 = fM2739d - f8;
                                    }
                                    float f9 = f8;
                                    Iterator it2 = it;
                                    float fSin = (((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * 0.8f) + f6)) * 10.0f) + (c0541u.f2468a * fM2737b);
                                    C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                                    long jM88F = c0039gMo3754y.m88F();
                                    c0039gMo3754y.m87E().mo2940l();
                                    try {
                                        C1496k c1496k = (C1496k) c0039gMo3754y.f98j;
                                        if (z4) {
                                            j5 = jM88F;
                                        } else {
                                            j5 = jM88F;
                                            try {
                                                c1496k.m2688B(-1.0f, 1.0f, AbstractC2686a.m5193e(f9, fSin));
                                            } catch (Throwable th) {
                                                th = th;
                                                j4 = j5;
                                                c0039gMo3754y.m87E().mo2939k();
                                                c0039gMo3754y.m101T(j4);
                                                throw th;
                                            }
                                        }
                                        float fSin2 = ((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * 6.0f) + f6)) * 6.0f;
                                        C1565i c1565iM2964d = AbstractC1570n.m2964d();
                                        float f10 = f9 - (f7 * 0.5f);
                                        c1565iM2964d.m2954f(f10, fSin);
                                        float f11 = f9 - (f7 * 0.8f);
                                        float f12 = 0.28f * f7;
                                        c1565iM2964d.m2953e(f11, (fSin - f12) + fSin2);
                                        c1565iM2964d.m2953e(f11, f12 + fSin + fSin2);
                                        c1565iM2964d.m2951c();
                                        interfaceC1850d = interfaceC1850d;
                                        float f13 = fM2737b;
                                        InterfaceC0706a1 interfaceC0706a2 = interfaceC0706a1;
                                        j4 = j5;
                                        try {
                                            InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d, C1574r.m2986b(0.85f, c0541u.f2471d), null, 60);
                                            interfaceC1850d.mo3742F(c0541u.f2471d, AbstractC2686a.m5193e(f10, fSin - (0.22f * f7)), AbstractC1541a.m2831k(f7, 0.44f * f7));
                                            InterfaceC1850d.m3756A(interfaceC1850d, AbstractC1570n.m2962b(4278457370L), 2.4f, AbstractC2686a.m5193e((f7 * 0.3f) + f9, fSin - 2.0f), null, 120);
                                            c0039gMo3754y.m87E().mo2939k();
                                            c0039gMo3754y.m101T(j4);
                                            it = it2;
                                            fM2737b = f13;
                                            interfaceC0706a1 = interfaceC0706a2;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            c0039gMo3754y.m87E().mo2939k();
                                            c0039gMo3754y.m101T(j4);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        j4 = jM88F;
                                    }
                                    break;
                                }
                                float f14 = fM2737b;
                                InterfaceC0706a1 interfaceC0706a3 = interfaceC0706a1;
                                for (C2244k c2244k : this.f2338k) {
                                    float fFloatValue2 = c2244k.f7690i.floatValue();
                                    float fFloatValue3 = c2244k.f7691j.floatValue();
                                    float fFloatValue4 = c2244k.f7692k.floatValue();
                                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.2f, C1574r.f5399c), (fFloatValue2 * 2.0f) + 2.5f, AbstractC2686a.m5193e((((float) Math.sin(((Number) interfaceC0706a3.getValue()).floatValue() + fFloatValue4)) * 8.0f) + AbstractC1489d.m2674x(fFloatValue2, 0.8f, 0.1f, fM2739d), f14 - (((((Number) interfaceC0706a3.getValue()).floatValue() * fFloatValue3) + fFloatValue4) % f14)), new C1853g(1.4f, 30), 104);
                                }
                                interfaceC1850d.mo3742F(AbstractC1570n.m2962b(4279447610L), AbstractC2686a.m5193e((-fM2739d) * 0.1f, f14 - 34.0f), AbstractC1541a.m2831k(fM2739d * 1.2f, 90.0f));
                            } else {
                                float f15 = i4;
                                float fM2674x = AbstractC1489d.m2674x(f15, 0.24f, 0.12f, fM2739d);
                                C1565i c1565iM2964d2 = AbstractC1570n.m2964d();
                                c1565iM2964d2.m2954f(fM2674x, fM2737b);
                                int i6 = 1;
                                while (i6 < 7) {
                                    float f16 = i6;
                                    c1565iM2964d2.m2953e((i6 * i6 * 1.4f * ((float) Math.sin((f16 * f) + (f15 * f4) + (((Number) interfaceC0706a1.getValue()).floatValue() * 0.4f)))) + fM2674x, fM2737b - ((f16 * fM2737b) * 0.09f));
                                    i6++;
                                    f = f;
                                    f4 = f4;
                                }
                                InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d2, AbstractC1570n.m2962b(4279127354L), new C1853g(9.0f, 26), 52);
                                i4++;
                            }
                        }
                    } else {
                        float f17 = i5;
                        float fSin3 = (((float) Math.sin((((Number) interfaceC0706a1.getValue()).floatValue() * 0.15f) + f17)) * 30.0f) + AbstractC1489d.m2674x(f17, 0.25f, 0.25f, fM2739d);
                        C1565i c1565iM2964d3 = AbstractC1570n.m2964d();
                        c1565iM2964d3.m2954f(fSin3 - 24.0f, 0.0f);
                        c1565iM2964d3.m2953e(24.0f + fSin3, 0.0f);
                        c1565iM2964d3.m2953e(150.0f + fSin3, fM2737b);
                        c1565iM2964d3.m2953e(fSin3 + 40.0f, fM2737b);
                        c1565iM2964d3.m2951c();
                        InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d3, C1574r.m2986b(0.05f, AbstractC1570n.m2962b(4288669951L)), null, 60);
                        i5++;
                    }
                    break;
                }
                break;
            default:
                AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                float fM2739d2 = C1509f.m2739d(interfaceC1850d.mo3767c());
                float fM2737b2 = C1509f.m2737b(interfaceC1850d.mo3767c());
                for (C2244k c2244k2 : this.f2337j) {
                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(c2244k2.f7692k.floatValue(), C1574r.f5399c), 1.2f, AbstractC2686a.m5193e(c2244k2.f7690i.floatValue() * fM2739d2, c2244k2.f7691j.floatValue() * fM2737b2), null, 120);
                }
                for (Iterator it3 = this.f2338k.iterator(); it3.hasNext(); it3 = it3) {
                    C0477F c0477f = (C0477F) it3.next();
                    InterfaceC0706a1 interfaceC0706a4 = this.f2339l;
                    float fFloatValue5 = ((Number) interfaceC0706a4.getValue()).floatValue();
                    float f18 = c0477f.f2234b;
                    float f19 = c0477f.f2236d;
                    float f20 = ((fFloatValue5 * f18) + f19) % (200.0f + fM2737b2);
                    float f21 = (80.0f + fM2737b2) - f20;
                    float fSin4 = (((float) Math.sin((f20 * 0.01f) + f19)) * 16.0f) + (c0477f.f2233a * fM2739d2);
                    float fSin5 = (((float) Math.sin((((Number) interfaceC0706a4.getValue()).floatValue() * 6.3f) + f19)) * 0.25f * ((float) Math.sin((((Number) interfaceC0706a4.getValue()).floatValue() * 3.1f) + f19))) + 0.75f;
                    float f22 = c0477f.f2235c;
                    float f23 = 1.35f * f22;
                    float f24 = 2.6f * f22;
                    InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.22f * fSin5, AbstractC1570n.m2962b(4294947422L))), new C1574r(C1574r.f5402f)}), AbstractC2686a.m5193e(fSin4, f21), f24, 8), f24, AbstractC2686a.m5193e(fSin4, f21), 0.0f, 120);
                    float f25 = 2;
                    float f26 = f23 / f25;
                    float f27 = f21 - f26;
                    float f28 = f21 + f26;
                    float f29 = f22 * 0.4f;
                    InterfaceC1850d.m3759U(interfaceC1850d, C1485d.m2642m(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4294956954L)), new C1574r(AbstractC1570n.m2962b(4292897055L))}), f27, f28, 8), AbstractC2686a.m5193e(fSin4 - (f22 / f25), f27), AbstractC1541a.m2831k(f22, f23), AbstractC1541a.m2825f(f29, f29), fSin5 * 0.95f, null, 224);
                    float f30 = f22 * 0.28f;
                    float f31 = fSin4 - f30;
                    float f32 = fSin4 + f30;
                    interfaceC1850d.mo3746N(AbstractC1570n.m2962b(4284100110L), AbstractC2686a.m5193e(f31, f27), AbstractC2686a.m5193e(f32, f27), 3.0f, (496 & 16) != 0 ? 0 : 0);
                    interfaceC1850d.mo3746N(AbstractC1570n.m2962b(4284100110L), AbstractC2686a.m5193e(f31, f28), AbstractC2686a.m5193e(f32, f28), 3.0f, (496 & 16) != 0 ? 0 : 0);
                }
                C1565i c1565iM2964d4 = AbstractC1570n.m2964d();
                c1565iM2964d4.m2954f(0.0f, fM2737b2);
                c1565iM2964d4.m2953e(0.0f, 0.72f * fM2737b2);
                c1565iM2964d4.m2953e(0.22f * fM2739d2, 0.56f * fM2737b2);
                float f33 = fM2737b2 * 0.7f;
                c1565iM2964d4.m2953e(fM2739d2 * 0.4f, f33);
                c1565iM2964d4.m2953e(0.62f * fM2739d2, 0.52f * fM2737b2);
                c1565iM2964d4.m2953e(0.8f * fM2739d2, 0.68f * fM2737b2);
                c1565iM2964d4.m2953e(fM2739d2, 0.6f * fM2737b2);
                c1565iM2964d4.m2953e(fM2739d2, fM2737b2);
                c1565iM2964d4.m2951c();
                InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d4, AbstractC1570n.m2962b(4278915368L), null, 60);
                C1565i c1565iM2964d5 = AbstractC1570n.m2964d();
                c1565iM2964d5.m2954f(0.0f, fM2737b2);
                c1565iM2964d5.m2953e(0.0f, 0.84f * fM2737b2);
                c1565iM2964d5.m2953e(0.3f * fM2739d2, f33);
                c1565iM2964d5.m2953e(0.55f * fM2739d2, 0.86f * fM2737b2);
                c1565iM2964d5.m2953e(0.78f * fM2739d2, 0.74f * fM2737b2);
                c1565iM2964d5.m2953e(fM2739d2, 0.88f * fM2737b2);
                c1565iM2964d5.m2953e(fM2739d2, fM2737b2);
                c1565iM2964d5.m2951c();
                InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d5, AbstractC1570n.m2962b(4278585880L), null, 60);
                break;
        }
        return C2246m.f7694a;
    }
}
