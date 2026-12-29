package p060M2;

import java.util.ArrayList;
import java.util.List;
import p005B.AbstractC0025a;
import p105Y1.C1485d;
import p106Y2.AbstractC1489d;
import p107Z.C1506c;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1574r;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p152i3.C2239f;
import p152i3.C2243j;
import p156j3.AbstractC2348k;
import p159k1.C2412i;
import p163l0.AbstractC2517d;
import p183p2.AbstractC2686a;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;
import p231z3.C3501e;

/* JADX INFO: renamed from: M2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1077a implements InterfaceC1078b {

    /* JADX INFO: renamed from: b */
    public static final C1077a f3990b = new C1077a(0);

    /* JADX INFO: renamed from: c */
    public static final C1077a f3991c = new C1077a(1);

    /* JADX INFO: renamed from: d */
    public static final C1077a f3992d = new C1077a(2);

    /* JADX INFO: renamed from: e */
    public static final C1077a f3993e = new C1077a(3);

    /* JADX INFO: renamed from: f */
    public static final C1077a f3994f = new C1077a(4);

    /* JADX INFO: renamed from: g */
    public static final C1077a f3995g = new C1077a(5);

    /* JADX INFO: renamed from: h */
    public static final C1077a f3996h = new C1077a(6);

    /* JADX INFO: renamed from: i */
    public static final C1077a f3997i = new C1077a(7);

    /* JADX INFO: renamed from: j */
    public static final C1077a f3998j = new C1077a(8);

    /* JADX INFO: renamed from: k */
    public static final C1077a f3999k = new C1077a(9);

    /* JADX INFO: renamed from: l */
    public static final C1077a f4000l = new C1077a(10);

    /* JADX INFO: renamed from: m */
    public static final C1077a f4001m = new C1077a(11);

    /* JADX INFO: renamed from: n */
    public static final C1077a f4002n = new C1077a(12);

    /* JADX INFO: renamed from: o */
    public static final C1077a f4003o = new C1077a(13);

    /* JADX INFO: renamed from: p */
    public static final C1077a f4004p = new C1077a(14);

    /* JADX INFO: renamed from: q */
    public static final C1077a f4005q = new C1077a(15);

    /* JADX INFO: renamed from: r */
    public static final C1077a f4006r = new C1077a(16);

    /* JADX INFO: renamed from: s */
    public static final C1077a f4007s = new C1077a(17);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4008a;

    public /* synthetic */ C1077a(int i4) {
        this.f4008a = i4;
    }

    /* JADX INFO: renamed from: b */
    private final void m1949b(InterfaceC1850d interfaceC1850d, float f, float f4, C1083g c1083g) {
        C2239f[] c2239fArr;
        C3501e c3501e;
        float f5;
        AbstractC3284h.m5898e(interfaceC1850d, "<this>");
        if (f4 <= 0.0f) {
            return;
        }
        float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
        float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c());
        float f6 = fM2739d * 0.34f;
        float f7 = fM2737b * 0.34f;
        float f8 = 1 - 0.34f;
        float f9 = fM2739d * f8;
        float f10 = 30.0f;
        float f11 = fM2739d + 30.0f;
        float f12 = f8 * fM2737b;
        float f13 = 0.0f;
        float f14 = fM2737b + 30.0f;
        C2239f[] c2239fArr2 = {new C2239f(new C1506c(AbstractC2686a.m5193e(f6, -30.0f)), new C1506c(AbstractC2686a.m5193e(-30.0f, f7))), new C2239f(new C1506c(AbstractC2686a.m5193e(f9, -30.0f)), new C1506c(AbstractC2686a.m5193e(f11, f7))), new C2239f(new C1506c(AbstractC2686a.m5193e(f11, f12)), new C1506c(AbstractC2686a.m5193e(f9, f14))), new C2239f(new C1506c(AbstractC2686a.m5193e(-30.0f, f12)), new C1506c(AbstractC2686a.m5193e(f6, f14)))};
        C3501e c3501eM4914g = AbstractC2517d.m4914g(3);
        int i4 = 0;
        while (i4 < 6) {
            C2239f c2239f = c2239fArr2[i4 % 4];
            long j4 = ((C1506c) c2239f.f7683i).f5254a;
            long j5 = ((C1506c) c2239f.f7684j).f5254a;
            float fMo6123c = f - ((c3501eM4914g.mo6123c() * 0.2f) + (i4 * 0.42f));
            if (fMo6123c < f13 || fMo6123c > 0.95000005f) {
                c2239fArr = c2239fArr2;
                c3501e = c3501eM4914g;
                f5 = f10;
            } else {
                float f15 = fMo6123c / 0.55f;
                float f16 = 1.0f;
                float f17 = f15 > 1.0f ? 1.0f : f15;
                float f18 = f17 * f17;
                long jM5193e = AbstractC2686a.m5193e(((C1506c.m2722d(j5) - C1506c.m2722d(j4)) * f18) + C1506c.m2722d(j4), ((C1506c.m2723e(j5) - C1506c.m2723e(j4)) * f18) + C1506c.m2723e(j4));
                float f19 = f13;
                c3501e = c3501eM4914g;
                long jM1967g = AbstractC1082f.m1967g(C1506c.m2725g(j5, j4));
                float f20 = f19;
                f5 = f10;
                int i5 = 0;
                while (i5 < 16) {
                    float f21 = i5 / 16.0f;
                    long j6 = j4;
                    long jM2725g = C1506c.m2725g(jM5193e, C1506c.m2727i(f21 * 150.0f, jM1967g));
                    float f22 = f16;
                    long j7 = jM5193e;
                    long jM1964d = AbstractC1082f.m1964d(c1083g, f21);
                    float f23 = (f22 - f21) * 0.7f * f4;
                    float f24 = fMo6123c - 0.55f;
                    if (f24 < f20) {
                        f24 = f20;
                    }
                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(AbstractC3457a.m6058o(f22 - (f24 * 2.5f), f20, f22) * f23, jM1964d), AbstractC1489d.m2657g(f21, 0.7f, f22, 4.5f), jM2725g, null, 120);
                    i5++;
                    f16 = f22;
                    j4 = j6;
                    j5 = j5;
                    c2239fArr2 = c2239fArr2;
                    jM5193e = j7;
                    f20 = 0.0f;
                }
                c2239fArr = c2239fArr2;
                long j8 = j4;
                long j9 = j5;
                float f25 = f16;
                long j10 = jM5193e;
                if (f17 < f25) {
                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(f4, C1574r.f5399c), 4.0f, j10, null, 120);
                }
                for (int i6 = 0; i6 < 5; i6++) {
                    float fMo6123c2 = c3501e.mo6123c();
                    float f26 = fMo6123c - (fMo6123c2 * 0.55f);
                    float f27 = f26 < 0.0f ? 0.0f : f26;
                    if (f27 > 0.0f && f27 <= 0.5f) {
                        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(AbstractC3457a.m6058o(f25 - (f27 * 2.0f), 0.0f, f25) * 0.8f * f4, AbstractC1082f.m1964d(c1083g, f25)), 1.8f, C1506c.m2726h(AbstractC2686a.m5193e(((C1506c.m2722d(j9) - C1506c.m2722d(j8)) * fMo6123c2) + C1506c.m2722d(j8), ((C1506c.m2723e(j9) - C1506c.m2723e(j8)) * fMo6123c2) + C1506c.m2723e(j8)), AbstractC2686a.m5193e((c3501e.mo6123c() - 0.5f) * 60.0f * f27, (f27 * f5) + (90.0f * f27 * f27))), null, 120);
                    }
                }
                f13 = 0.0f;
            }
            i4++;
            f10 = f5;
            c3501eM4914g = c3501e;
            c2239fArr2 = c2239fArr;
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m1950c(InterfaceC1850d interfaceC1850d, float f, float f4, C1083g c1083g) {
        int i4;
        float f5 = f;
        float f6 = f4;
        InterfaceC1850d interfaceC1850d2 = interfaceC1850d;
        AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
        float f7 = c1083g.f4029b;
        if (f6 <= 0.0f) {
            return;
        }
        C1085i c1085i = new C1085i(c1083g.f4031d, interfaceC1850d2.mo3767c());
        float fExp = ((1.0f - ((float) Math.exp((-f5) * 1.1f))) * 0.62f * 2.1f) + c1083g.f4032e;
        int i5 = 46;
        while (-1 < i5) {
            float f8 = i5;
            long jM1969b = c1085i.m1969b(fExp - (0.0042f * f8));
            float f9 = f8 / 46;
            float f10 = 1.0f - f9;
            float f11 = f10 * f10 * 0.85f * f6;
            C1085i c1085i2 = c1085i;
            if (f11 >= 0.01f) {
                i4 = i5;
                InterfaceC1850d.m3756A(interfaceC1850d2, C1574r.m2986b(f11, AbstractC1082f.m1964d(c1083g, f9)), AbstractC1489d.m2657g(f9, 0.8f, 1.0f, 0.45f * f7), jM1969b, null, 120);
            } else {
                i4 = i5;
            }
            i5 = i4 - 1;
            interfaceC1850d2 = interfaceC1850d;
            c1085i = c1085i2;
        }
        C1085i c1085i3 = c1085i;
        long jM1969b2 = c1085i3.m1969b(fExp);
        long j4 = C1574r.f5399c;
        float f12 = 2.2f * f7;
        InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.9f * f6, j4)), new C1574r(C1574r.f5402f)}), jM1969b2, f12, 8), f12, jM1969b2, 0.0f, 120);
        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(f6, j4), 0.3f * f7, jM1969b2, null, 120);
        C3501e c3501eM4914g = AbstractC2517d.m4914g(7);
        int i6 = 0;
        while (i6 < 10) {
            float fMo6123c = (c3501eM4914g.mo6123c() + ((c3501eM4914g.mo6123c() + 0.8f) * f5)) % 1.0f;
            C2239f c2239fM1970c = c1085i3.m1970c((fExp - 0.01f) - (c3501eM4914g.mo6123c() * 0.05f));
            InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b((1.0f - fMo6123c) * 0.6f * f6, AbstractC1082f.m1964d(c1083g, c3501eM4914g.mo6123c())), (((float) Math.sin(fMo6123c * 3.14f)) * 1.5f) + 2.0f, C1506c.m2726h(((C1506c) c2239fM1970c.f7683i).f5254a, C1506c.m2727i(fMo6123c * f7 * 3.0f, ((C1506c) c2239fM1970c.f7684j).f5254a)), null, 120);
            i6++;
            f5 = f;
            f6 = f4;
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m1951d(InterfaceC1850d interfaceC1850d, float f, float f4, C1083g c1083g) {
        AbstractC3284h.m5898e(interfaceC1850d, "<this>");
        float f5 = c1083g.f4032e;
        float f6 = 0.0f;
        if (f4 <= 0.0f) {
            return;
        }
        C1085i c1085i = new C1085i(c1083g.f4031d, interfaceC1850d.mo3767c());
        float f7 = ((0.15f * f) + f5) % 1.0f;
        if (f7 != 0.0f && Math.signum(f7) != Math.signum(1.0f)) {
            f7 += 1.0f;
        }
        float f8 = (((0.19f * f) + f5) + 0.36f) % 1.0f;
        if (f8 != 0.0f && Math.signum(f8) != Math.signum(1.0f)) {
            f8 += 1.0f;
        }
        float f9 = (((0.12f * f) + f5) + 0.71f) % 1.0f;
        if (f9 != 0.0f && Math.signum(f9) != Math.signum(1.0f)) {
            f9 += 1.0f;
        }
        int i4 = 3;
        float[] fArr = {f7, f8, f9};
        int i5 = 0;
        while (i5 < 92) {
            float f10 = i5 / 92;
            C2239f c2239fM1970c = c1085i.m1970c(f10);
            long jM2726h = C1506c.m2726h(((C1506c) c2239fM1970c.f7683i).f5254a, C1506c.m2727i(c1083g.f4029b * 0.38f, ((C1506c) c2239fM1970c.f7684j).f5254a));
            float fMax = f6;
            for (int i6 = 0; i6 < i4; i6++) {
                float f11 = (fArr[i6] - f10) % 1.0f;
                if (f11 != f6 && Math.signum(f11) != Math.signum(1.0f)) {
                    f11 += 1.0f;
                }
                if (f11 < 0.095f) {
                    fMax = Math.max(fMax, 1.0f - (f11 / 0.095f));
                }
            }
            float f12 = fMax;
            int i7 = i5;
            InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(AbstractC1489d.m2674x(fMax, 0.87f, 0.13f, f4), fMax > 0.82f ? C1574r.f5399c : AbstractC1082f.m1964d(c1083g, f10)), (3.5f * fMax) + 1.8f, jM2726h, null, 120);
            if (f12 > 0.45f) {
                InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(f12 * 0.18f * f4, AbstractC1082f.m1964d(c1083g, f10)), (f12 * 5.0f) + 7.0f, jM2726h, null, 120);
            }
            i5 = i7 + 1;
            i4 = 3;
            f6 = 0.0f;
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m1952e(InterfaceC1850d interfaceC1850d, float f, float f4, C1083g c1083g) {
        C1083g c1083g2 = c1083g;
        InterfaceC1850d interfaceC1850d2 = interfaceC1850d;
        AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
        float f5 = c1083g2.f4029b;
        float f6 = 0.0f;
        if (f4 <= 0.0f) {
            return;
        }
        C1085i c1085i = new C1085i(c1083g2.f4031d, interfaceC1850d2.mo3767c());
        float fSin = (((float) Math.sin(2.2f * f)) * 0.18f) + 0.82f;
        float f7 = 0.38f * f5;
        int i4 = 1;
        long jM2726h = C1506c.m2726h(c1085i.m1969b(0.0f), C1506c.m2727i(f7, ((C1506c) c1085i.m1970c(0.0f).f7684j).f5254a));
        while (true) {
            float f8 = i4 / 260;
            C2239f c2239fM1970c = c1085i.m1970c(f8);
            long jM2726h2 = C1506c.m2726h(((C1506c) c2239fM1970c.f7683i).f5254a, C1506c.m2727i(f7, ((C1506c) c2239fM1970c.f7684j).f5254a));
            float f9 = ((0.055f * f) + f8) % 1.0f;
            if (f9 != f6 && Math.signum(f9) != Math.signum(1.0f)) {
                f9 += 1.0f;
            }
            long jM1964d = AbstractC1082f.m1964d(c1083g2, f9);
            float f10 = f6;
            float f11 = ((f8 - (f * 0.16f)) + 0.5f) % 1.0f;
            if (f11 != f10 && Math.signum(f11) != Math.signum(1.0f)) {
                f11 += 1.0f;
            }
            float fM6058o = AbstractC3457a.m6058o(1.0f - (Math.abs(f11 - 0.5f) / 0.09f), f10, 1.0f);
            float f12 = f7;
            long j4 = jM2726h2;
            C1085i c1085i2 = c1085i;
            int i5 = i4;
            float f13 = fSin;
            interfaceC1850d2.mo3746N(C1574r.m2986b(fSin * 0.12f * f4, jM1964d), jM2726h, j4, 1.35f * f5, (496 & 16) != 0 ? 0 : 0);
            interfaceC1850d.mo3746N(C1574r.m2986b(AbstractC1489d.m2674x(fM6058o, 0.4f, 0.58f, f4), jM1964d), jM2726h, j4, AbstractC1489d.m2674x(fM6058o, 0.12f, 0.16f, f5), (496 & 16) != 0 ? 0 : 0);
            if (fM6058o > 0.08f) {
                InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(fM6058o * f4, C1574r.f5399c), (fM6058o * 3.5f) + 2.5f, j4, null, 120);
                j4 = j4;
            }
            if (i5 == 260) {
                return;
            }
            i4 = i5 + 1;
            interfaceC1850d2 = interfaceC1850d;
            c1083g2 = c1083g;
            jM2726h = j4;
            f7 = f12;
            c1085i = c1085i2;
            fSin = f13;
            f6 = 0.0f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0143 A[LOOP:0: B:6:0x0038->B:35:0x0143, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0153 A[EDGE_INSN: B:42:0x0153->B:36:0x0153 BREAK  A[LOOP:0: B:6:0x0038->B:35:0x0143], SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    private final void m1953f(InterfaceC1850d interfaceC1850d, float f, float f4, C1083g c1083g) {
        float f5;
        float f6;
        float fSin;
        float f7;
        C1085i c1085i;
        long jM2726h;
        int i4;
        long j4;
        InterfaceC1850d interfaceC1850d2 = interfaceC1850d;
        AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
        float f8 = c1083g.f4029b;
        float f9 = 0.0f;
        if (f4 <= 0.0f) {
            return;
        }
        C1085i c1085i2 = new C1085i(c1083g.f4031d, interfaceC1850d2.mo3767c());
        long jM1964d = AbstractC1082f.m1964d(c1083g, 0.0f);
        float f10 = c1083g.f4032e + (0.21f * f);
        float f11 = 1.0f;
        float f12 = f10 - 1.0f;
        long jM1969b = c1085i2.m1969b(f12 + 1.0E-4f);
        int i5 = 1;
        while (true) {
            float f13 = (i5 / 220) + f12;
            float f14 = f10 - f13;
            if (f9 <= f14 && f14 <= 0.16f) {
                float f15 = f14 / 0.16f;
                if (f15 < 0.1f) {
                    f5 = f14;
                    f6 = 0.15f;
                    fSin = ((float) Math.sin((f15 / 0.1f) * 3.1416f)) * 0.15f;
                } else {
                    f5 = f14;
                    f6 = 0.15f;
                    if (f15 >= 0.16f) {
                        if (f15 < 0.2f) {
                            fSin = ((f15 - 0.16f) / 0.04f) * (-0.22f);
                        } else if (f15 < 0.26f) {
                            fSin = (((f15 - 0.2f) / 0.06f) * 1.22f) - 0.22f;
                        } else if (f15 < 0.32f) {
                            fSin = f11 - (((f15 - 0.26f) / 0.06f) * 1.35f);
                        } else if (f15 < 0.4f) {
                            fSin = (((f15 - 0.32f) / 0.08f) * 0.35f) - 0.35f;
                        } else if (f15 < 0.62f) {
                            fSin = 0.22f * ((float) Math.sin(((f15 - 0.4f) / 0.22f) * 3.1416f));
                        }
                    }
                }
                C2239f c2239fM1970c = c1085i2.m1970c(f13);
                f7 = f9;
                c1085i = c1085i2;
                jM2726h = C1506c.m2726h(((C1506c) c2239fM1970c.f7683i).f5254a, C1506c.m2727i((f8 * 0.3f) + (1.8f * f8 * fSin), ((C1506c) c2239fM1970c.f7684j).f5254a));
                long jM2986b = C1574r.m2986b(AbstractC3457a.m6058o(f11 - f5, f6, f11) * 0.55f * f4, jM1964d);
                i4 = i5;
                j4 = jM1964d;
                interfaceC1850d2.mo3746N(jM2986b, jM1969b, jM2726h, 2.4f, (496 & 16) != 0 ? 0 : 0);
                if (i4 != 220) {
                    break;
                }
                jM1969b = jM2726h;
                f9 = f7;
                jM1964d = j4;
                c1085i2 = c1085i;
                f11 = 1.0f;
                i5 = i4 + 1;
                interfaceC1850d2 = interfaceC1850d;
            } else {
                f5 = f14;
                f6 = 0.15f;
            }
            fSin = f9;
            C2239f c2239fM1970c2 = c1085i2.m1970c(f13);
            f7 = f9;
            c1085i = c1085i2;
            jM2726h = C1506c.m2726h(((C1506c) c2239fM1970c2.f7683i).f5254a, C1506c.m2727i((f8 * 0.3f) + (1.8f * f8 * fSin), ((C1506c) c2239fM1970c2.f7684j).f5254a));
            long jM2986b2 = C1574r.m2986b(AbstractC3457a.m6058o(f11 - f5, f6, f11) * 0.55f * f4, jM1964d);
            i4 = i5;
            j4 = jM1964d;
            interfaceC1850d2.mo3746N(jM2986b2, jM1969b, jM2726h, 2.4f, (496 & 16) != 0 ? 0 : 0);
            if (i4 != 220) {
                break;
                break;
            }
            jM1969b = jM2726h;
            f9 = f7;
            jM1964d = j4;
            c1085i2 = c1085i;
            f11 = 1.0f;
            i5 = i4 + 1;
            interfaceC1850d2 = interfaceC1850d;
        }
        C2239f c2239fM1970c3 = c1085i.m1970c(f10);
        long j5 = ((C1506c) c2239fM1970c3.f7683i).f5254a;
        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(f4, C1574r.f5399c), 3.5f, C1506c.m2726h(j5, C1506c.m2727i(0.3f, C1506c.m2727i(f8, ((C1506c) c2239fM1970c3.f7684j).f5254a))), null, 120);
        float fSin2 = (float) Math.sin(6.7f * f);
        float f16 = f8 * 3.0f;
        InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b((fSin2 < f7 ? f7 : fSin2) * 0.5f * f4, j4)), new C1574r(C1574r.f5402f)}), j5, f16, 8), f16, j5, 0.0f, 120);
    }

    /* JADX INFO: renamed from: g */
    private final void m1954g(InterfaceC1850d interfaceC1850d, float f, float f4, C1083g c1083g) {
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        int i4;
        float f10;
        float f11;
        long jM2986b;
        InterfaceC1850d interfaceC1850d2 = interfaceC1850d;
        AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
        float f12 = c1083g.f4029b;
        float f13 = 0.0f;
        if (f4 <= 0.0f) {
            return;
        }
        float f14 = f12 * 0.42f;
        float f15 = f12 * 0.12f;
        int i5 = 0;
        while (i5 < 2) {
            float fM2739d = i5 == 0 ? f14 : C1509f.m2739d(interfaceC1850d2.mo3767c()) - f14;
            float f16 = i5 == 0 ? 1.0f : -1.0f;
            long jM1964d = AbstractC1082f.m1964d(c1083g, i5 == 0 ? 0.12f : 0.78f);
            long jM5193e = AbstractC2686a.m5193e(fM2739d, f13);
            int i6 = 1;
            while (true) {
                f5 = f13;
                f6 = f12;
                float f17 = i6 / 80;
                f7 = 1.8f * f;
                f8 = i5;
                f9 = f8 * 2.4f;
                long jM5193e2 = AbstractC2686a.m5193e((((float) Math.sin((f17 * 18.0f) + f7 + f9)) * f16 * f6 * 0.16f) + fM2739d, C1509f.m2737b(interfaceC1850d.mo3767c()) * f17);
                long jM2986b2 = C1574r.m2986b(f4 * 0.16f, jM1964d);
                int i7 = i6;
                i4 = i5;
                f10 = fM2739d;
                long j4 = jM1964d;
                long j5 = jM5193e;
                jM5193e = jM5193e2;
                interfaceC1850d.mo3746N(jM2986b2, j5, jM5193e, f15, (496 & 16) != 0 ? 0 : 0);
                f11 = f15;
                if (i7 == 80) {
                    break;
                }
                i5 = i4;
                f15 = f11;
                f13 = f5;
                f12 = f6;
                fM2739d = f10;
                jM1964d = j4;
                i6 = i7 + 1;
            }
            for (int i8 = 0; i8 < 3; i8++) {
                float f18 = i8;
                float fM2674x = ((0.17f * f8) + ((0.31f * f18) + AbstractC1489d.m2674x(f18, 0.025f, 0.24f, f))) % 1.0f;
                if (fM2674x != f5 && Math.signum(fM2674x) != Math.signum(1.0f)) {
                    fM2674x += 1.0f;
                }
                float f19 = fM2674x;
                for (int i9 = 0; i9 < 14; i9++) {
                    float f20 = (i4 == 0 ? f19 - (i9 * 0.008f) : (i9 * 0.008f) + (1.0f - f19)) % 1.0f;
                    if (f20 != f5 && Math.signum(f20) != Math.signum(1.0f)) {
                        f20 += 1.0f;
                    }
                    float fSin = (((float) Math.sin((f20 * 18.0f) + f7 + f9)) * f16 * f6 * 0.16f) + f10;
                    float f21 = 1.0f - (i9 / 14.0f);
                    if (i9 == 0) {
                        jM2986b = C1574r.m2986b(f4, C1574r.f5399c);
                    } else {
                        float f22 = ((0.2f * f18) + f20) % 1.0f;
                        if (f22 != f5 && Math.signum(f22) != Math.signum(1.0f)) {
                            f22 += 1.0f;
                        }
                        jM2986b = C1574r.m2986b(0.8f * f21 * f4, AbstractC1082f.m1964d(c1083g, f22));
                    }
                    InterfaceC1850d.m3756A(interfaceC1850d, jM2986b, (f21 * 2.4f) + 2.2f, AbstractC2686a.m5193e(fSin, C1509f.m2737b(interfaceC1850d.mo3767c()) * f20), null, 120);
                }
            }
            i5 = i4 + 1;
            interfaceC1850d2 = interfaceC1850d;
            f15 = f11;
            f13 = f5;
            f12 = f6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x00f0  */
    /* JADX INFO: renamed from: h */
    private final void m1955h(InterfaceC1850d interfaceC1850d, float f, float f4, C1083g c1083g) {
        long j4;
        int i4;
        InterfaceC1850d interfaceC1850d2 = interfaceC1850d;
        AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
        float f5 = 0.0f;
        if (f4 <= 0.0f) {
            return;
        }
        C1085i c1085i = new C1085i(c1083g.f4031d, interfaceC1850d2.mo3767c());
        float f6 = 2.0f;
        long jM5193e = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d2.mo3767c()) / 2.0f, C1509f.m2737b(interfaceC1850d2.mo3767c()) / 2.0f);
        long jM1969b = c1085i.m1969b(c1083g.f4032e);
        long jM2726h = C1506c.m2726h(jM1969b, C1506c.m2727i(0.55f, C1506c.m2725g(jM5193e, jM1969b)));
        C3501e c3501eM4914g = AbstractC2517d.m4914g(29);
        int i5 = 0;
        while (i5 < 64) {
            float fMo6123c = c3501eM4914g.mo6123c();
            float fMo6123c2 = (f - (c3501eM4914g.mo6123c() * 0.9f)) * 0.45f;
            if (fMo6123c2 > f5) {
                float f7 = fMo6123c2 % 1.15f;
                if (f7 <= 1.0f) {
                    long jM2725g = C1506c.m2725g(c1085i.m1969b(fMo6123c), jM2726h);
                    long jM2726h2 = C1506c.m2726h(jM2726h, C1506c.m2727i((1.0f - AbstractC1082f.m1966f(f7)) * f4, AbstractC1082f.m1965e(f7 * 2.6f, jM2725g)));
                    float f8 = f7 - 0.035f;
                    long jM2726h3 = C1506c.m2726h(jM2726h, C1506c.m2727i((1.0f - AbstractC1082f.m1966f(f8)) * f4, AbstractC1082f.m1965e(2.6f * f8, jM2725g)));
                    float f9 = (1.0f - (f7 * 0.4f)) * 0.75f * f4;
                    i4 = i5;
                    interfaceC1850d2.mo3746N(C1574r.m2986b(0.25f * f9, AbstractC1082f.m1964d(c1083g, fMo6123c)), jM2726h3, jM2726h2, 6.0f, (496 & 16) != 0 ? 0 : 0);
                    interfaceC1850d.mo3746N(C1574r.m2986b(f9, AbstractC1082f.m1964d(c1083g, fMo6123c)), jM2726h3, jM2726h2, 2.0f, (496 & 16) != 0 ? 0 : 0);
                } else {
                    i4 = i5;
                }
            } else {
                i4 = i5;
            }
            i5 = i4 + 1;
            interfaceC1850d2 = interfaceC1850d;
            f6 = f6;
            f5 = 0.0f;
        }
        float f10 = f4 * 44.0f;
        if (f10 > f6) {
            long j5 = C1574r.f5399c;
            InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.1f * f4, j5), f10, jM2726h, new C1853g(10.0f, 30), 104);
            float f11 = 2 * f10;
            interfaceC1850d.mo3744J(C1574r.m2986b(0.85f * f4, j5), (260.0f * f) % 360.0f, 110.0f, AbstractC2686a.m5193e(C1506c.m2722d(jM2726h) - f10, C1506c.m2723e(jM2726h) - f10), AbstractC1541a.m2831k(f11, f11), new C1853g(3.0f, 30));
            j4 = jM2726h;
            InterfaceC1850d.m3756A(interfaceC1850d, C1574r.f5398b, f10 * 0.62f, j4, null, 120);
        } else {
            j4 = jM2726h;
        }
        if (f4 >= 0.2f || f <= 1.0f) {
            return;
        }
        InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b((0.2f - f4) * 4.0f, C1574r.f5399c)), new C1574r(C1574r.f5402f)}), j4, 60.0f, 8), 60.0f, j4, 0.0f, 120);
    }

    /* JADX INFO: renamed from: i */
    private final void m1956i(InterfaceC1850d interfaceC1850d, float f, float f4, C1083g c1083g) {
        float f5;
        int i4;
        C1085i c1085i;
        float f6;
        InterfaceC1850d interfaceC1850d2 = interfaceC1850d;
        AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
        float f7 = c1083g.f4032e;
        float f8 = c1083g.f4029b;
        float f9 = 0.0f;
        if (f4 <= 0.0f) {
            return;
        }
        C1085i c1085i2 = new C1085i(c1083g.f4031d, interfaceC1850d2.mo3767c());
        float f10 = 0.5f;
        float fMin = Math.min(0.5f, 0.24f * f);
        C3501e c3501eM4914g = AbstractC2517d.m4914g(19);
        int[] iArr = {-1, 1};
        int i5 = 0;
        while (i5 < 2) {
            int i6 = iArr[i5];
            int i7 = 0;
            while (true) {
                float f11 = (i7 / 110) * fMin;
                if (f11 > fMin) {
                    f5 = f7;
                    i5 = i5;
                    i4 = i6;
                    c1085i = c1085i2;
                    f6 = f10;
                    break;
                }
                C2239f c2239fM1970c = c1085i2.m1970c((i6 * f11) + f7);
                long j4 = ((C1506c) c2239fM1970c.f7683i).f5254a;
                long j5 = ((C1506c) c2239fM1970c.f7684j).f5254a;
                float f12 = ((1.0f - (f11 / (fMin + 0.001f))) * f10) + f10;
                f5 = f7;
                f6 = f10;
                int i8 = i7;
                c1085i = c1085i2;
                InterfaceC1850d.m3756A(interfaceC1850d2, C1574r.m2986b(((AbstractC3457a.m6058o((fMin - f11) * 18.0f, f9, 1.0f) * 0.22f) + 0.1f) * f12 * f4, AbstractC1082f.m1964d(c1083g, f11 * 2.0f)), ((((((float) Math.sin((c3501eM4914g.mo6123c() * 6.0f) + (61.0f * f11))) * 0.45f) + 0.55f) * 0.55f) + 0.45f) * f8 * f12, j4, null, 120);
                if (i8 % 7 == 3) {
                    i4 = i6;
                    interfaceC1850d.mo3746N(C1574r.m2986b(0.12f * f4, AbstractC1082f.m1964d(c1083g, 0.1f)), j4, C1506c.m2726h(j4, C1506c.m2727i(((c3501eM4914g.mo6123c() * 2.2f) + 1.2f) * f8 * f12, j5)), 2.2f, (496 & 16) != 0 ? 0 : 0);
                } else {
                    i4 = i6;
                }
                if (i8 == 110) {
                    break;
                }
                i7 = i8 + 1;
                interfaceC1850d2 = interfaceC1850d;
                i5 = i5;
                i6 = i4;
                c1085i2 = c1085i;
                f10 = f6;
                f7 = f5;
                f9 = 0.0f;
            }
            C1085i c1085i3 = c1085i;
            interfaceC1850d2 = interfaceC1850d;
            InterfaceC1850d.m3756A(interfaceC1850d2, C1574r.m2986b(0.7f * f4, AbstractC1082f.m1964d(c1083g, 0.0f)), f8 * f6, ((C1506c) c1085i3.m1970c((i4 * fMin) + f5).f7683i).f5254a, null, 120);
            c1085i2 = c1085i3;
            f9 = 0.0f;
            f10 = f6;
            i5++;
            f7 = f5;
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m1957j(InterfaceC1850d interfaceC1850d, float f, float f4, C1083g c1083g) {
        C1083g c1083g2 = c1083g;
        InterfaceC1850d interfaceC1850d2 = interfaceC1850d;
        AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
        float f5 = c1083g2.f4029b;
        float f6 = 0.0f;
        if (f4 <= 0.0f) {
            return;
        }
        C1085i c1085i = new C1085i(c1083g2.f4031d, interfaceC1850d2.mo3767c());
        float f7 = 1.0f;
        float f8 = ((0.22f * f) + c1083g2.f4032e) % 1.0f;
        if (f8 != 0.0f && Math.signum(f8) != Math.signum(1.0f)) {
            f8 += 1.0f;
        }
        float f9 = f8;
        int i4 = 1;
        long jM1969b = c1085i.m1969b(0.0f);
        while (true) {
            float f10 = i4 / 120;
            C2239f c2239fM1970c = c1085i.m1970c(f10);
            float f11 = f6;
            long jM2726h = C1506c.m2726h(((C1506c) c2239fM1970c.f7683i).f5254a, C1506c.m2727i(i4 % 2 == 0 ? 1.05f * f5 : f5 * 0.18f, ((C1506c) c2239fM1970c.f7684j).f5254a));
            float f12 = ((f10 - f9) + 0.5f) % f7;
            if (f12 != f11 && Math.signum(f12) != Math.signum(f7)) {
                f12 += f7;
            }
            float fM6058o = AbstractC3457a.m6058o(f7 - (Math.abs(f12 - 0.5f) / 0.12f), f11, f7);
            long jM1964d = fM6058o > 0.65f ? C1574r.f5399c : AbstractC1082f.m1964d(c1083g2, f10);
            int i5 = i4;
            interfaceC1850d2.mo3746N(C1574r.m2986b(AbstractC1489d.m2674x(fM6058o, 0.18f, 0.1f, f4), AbstractC1082f.m1964d(c1083g2, f10)), jM1969b, jM2726h, 7.0f, (496 & 16) != 0 ? 0 : 0);
            interfaceC1850d.mo3746N(C1574r.m2986b(AbstractC1489d.m2674x(fM6058o, 0.7f, 0.3f, f4), jM1964d), jM1969b, jM2726h, (fM6058o * 1.2f) + 1.8f, (496 & 16) != 0 ? 0 : 0);
            if (i5 == 120) {
                return;
            }
            i4 = i5 + 1;
            interfaceC1850d2 = interfaceC1850d;
            c1083g2 = c1083g;
            jM1969b = jM2726h;
            f6 = 0.0f;
            f7 = 1.0f;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final long m1958k(long j4, long j5, long j6, float f) {
        float f4 = 1.0f - f;
        return C1506c.m2726h(C1506c.m2726h(C1506c.m2727i(f4 * f4, j4), C1506c.m2727i(f4 * 2.0f * f, j5)), C1506c.m2727i(f * f, j6));
    }

    /* JADX INFO: renamed from: l */
    public static final float m1959l(int i4, C1083g c1083g, float f, float f4, float f5) {
        return (c1083g.f4029b * 0.35f * ((float) Math.sin((f4 * 0.5f) + AbstractC0025a.m39a(f5, 44.0f, 3.1416f, f)))) + (i4 * 4.5f) + 6.0f;
    }

    /* JADX WARN: Code duplicated, block: B:206:0x0cfa  */
    @Override // p060M2.InterfaceC1078b
    /* JADX INFO: renamed from: a */
    public final void mo1960a(InterfaceC1850d interfaceC1850d, float f, float f4, C1083g c1083g) {
        float fMo6123c;
        long j4;
        int i4;
        int i5;
        ArrayList arrayList;
        int[] iArr;
        float f5;
        C1085i c1085i;
        long j5;
        int i6;
        String str;
        long j6;
        int i7;
        long j7;
        boolean z4;
        int i8;
        int i9;
        float f6;
        long j8;
        long j9;
        long j10;
        float f7;
        long j11;
        int i10;
        int i11;
        float f8;
        long j12;
        InterfaceC1850d interfaceC1850d2 = interfaceC1850d;
        float f9 = f;
        C1083g c1083g2 = c1083g;
        int i12 = 2;
        float f10 = 0.8f;
        float f11 = 0.3f;
        float f12 = 0.0f;
        switch (this.f4008a) {
            case 0:
                AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
                float f13 = c1083g2.f4029b;
                if (f4 > 0.0f) {
                    float fM2739d = C1509f.m2739d(interfaceC1850d2.mo3767c());
                    float fM2737b = C1509f.m2737b(interfaceC1850d2.mo3767c());
                    float f14 = 0.0f;
                    while (f14 < fM2739d) {
                        float f15 = f14 / fM2739d;
                        float fSin = ((((((float) Math.sin((f * 0.35f) + (0.006f * f14) + 5.0f)) * 0.15f) + (((float) Math.sin(((0.031f * f14) - (f * 0.6f)) + 2.0f)) * 0.3f) + (((float) Math.sin((f * 0.9f) + (0.014f * f14))) * 0.55f)) * 1.9f) + 2.6f) * f13 * f4;
                        float fSin2 = ((((float) Math.sin(0.2f * f)) * 0.15f) + f15) % 1.0f;
                        if (fSin2 != 0.0f && Math.signum(fSin2) != Math.signum(1.0f)) {
                            fSin2 += 1.0f;
                        }
                        long jM1964d = AbstractC1082f.m1964d(c1083g2, fSin2);
                        float f16 = f4 * 0.3f;
                        float f17 = fM2737b;
                        float f18 = f13;
                        float f19 = fM2739d;
                        interfaceC1850d2.mo3746N(C1574r.m2986b(f16, jM1964d), AbstractC2686a.m5193e(f14, 0.0f), AbstractC2686a.m5193e(f14, fSin), 9.0f, (496 & 16) != 0 ? 0 : 0);
                        float f20 = 0.18f * f4;
                        interfaceC1850d.mo3746N(C1574r.m2986b(f20, jM1964d), AbstractC2686a.m5193e(f14, 0.0f), AbstractC2686a.m5193e(f14, fSin * 1.6f), 9.0f, (496 & 16) != 0 ? 0 : 0);
                        float f21 = f4 * 0.55f;
                        interfaceC1850d.mo3746N(C1574r.m2986b(f21, jM1964d), AbstractC2686a.m5193e(f14, 0.0f), AbstractC2686a.m5193e(f14, fSin * 0.35f), 9.0f, (496 & 16) != 0 ? 0 : 0);
                        float fSin3 = ((((((float) Math.sin(((0.007f * f14) - (f * 0.3f)) + 1.0f)) * 0.15f) + (((float) Math.sin((f * 0.5f) + (0.027f * f14))) * 0.3f) + (((float) Math.sin(((0.012f * f14) - (f * 0.8f)) + 3.0f)) * 0.55f)) * 1.9f) + 2.6f) * f18 * f4;
                        float fSin4 = ((((float) Math.sin((0.17f * f) + 2.0f)) * 0.15f) + (1.0f - f15)) % 1.0f;
                        if (fSin4 != 0.0f && Math.signum(fSin4) != Math.signum(1.0f)) {
                            fSin4 += 1.0f;
                        }
                        long jM1964d2 = AbstractC1082f.m1964d(c1083g2, fSin4);
                        fM2737b = f17;
                        interfaceC1850d.mo3746N(C1574r.m2986b(f16, jM1964d2), AbstractC2686a.m5193e(f14, fM2737b), AbstractC2686a.m5193e(f14, fM2737b - fSin3), 9.0f, (496 & 16) != 0 ? 0 : 0);
                        interfaceC1850d.mo3746N(C1574r.m2986b(f20, jM1964d2), AbstractC2686a.m5193e(f14, fM2737b), AbstractC2686a.m5193e(f14, fM2737b - (fSin3 * 1.6f)), 9.0f, (496 & 16) != 0 ? 0 : 0);
                        interfaceC1850d.mo3746N(C1574r.m2986b(f21, jM1964d2), AbstractC2686a.m5193e(f14, fM2737b), AbstractC2686a.m5193e(f14, fM2737b - (fSin3 * 0.35f)), 9.0f, (496 & 16) != 0 ? 0 : 0);
                        f14 += 10.0f;
                        interfaceC1850d2 = interfaceC1850d;
                        c1083g2 = c1083g;
                        f13 = f18;
                        fM2739d = f19;
                    }
                    break;
                }
                break;
            case 1:
                AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
                float f22 = c1083g2.f4029b;
                if (f4 > 0.0f) {
                    C1085i c1085i2 = new C1085i(c1083g2.f4031d, interfaceC1850d2.mo3767c());
                    C3501e c3501eM4914g = AbstractC2517d.m4914g((((int) (13 * f)) * 31) + 7);
                    if (f < 0.1f) {
                        fMo6123c = 1.0f;
                    } else if (f < 0.18f) {
                        fMo6123c = 0.15f;
                    } else if (f < 0.3f) {
                        fMo6123c = 1.0f;
                    } else {
                        fMo6123c = (c3501eM4914g.mo6123c() * 0.2f) + 0.55f;
                    }
                    float f23 = fMo6123c * f4;
                    long j13 = C1574r.f5399c;
                    long jM1964d3 = AbstractC1082f.m1964d(c1083g2, 0.0f);
                    long jM2726h = C1506c.m2726h(c1085i2.m1969b(0.0f), C1506c.m2727i((c3501eM4914g.mo6123c() - 0.5f) * f22, ((C1506c) c1085i2.m1970c(0.0f).f7684j).f5254a));
                    int i13 = 1;
                    while (true) {
                        float f24 = i13 / 150;
                        C2239f c2239fM1970c = c1085i2.m1970c(f24);
                        float f25 = f22;
                        long j14 = ((C1506c) c2239fM1970c.f7683i).f5254a;
                        long j15 = ((C1506c) c2239fM1970c.f7684j).f5254a;
                        long j16 = j13;
                        long jM2726h2 = C1506c.m2726h(j14, C1506c.m2727i((c3501eM4914g.mo6123c() - 0.5f) * f25 * 1.4f, j15));
                        long jM2986b = C1574r.m2986b(f23 * 0.2f, jM1964d3);
                        long j17 = jM1964d3;
                        float f26 = f23;
                        long j18 = jM2726h;
                        C3501e c3501e = c3501eM4914g;
                        int i14 = i13;
                        interfaceC1850d.mo3746N(jM2986b, j18, jM2726h2, 7.0f, (496 & 16) != 0 ? 0 : 0);
                        interfaceC1850d.mo3746N(C1574r.m2986b(0.85f * f26, j16), j18, jM2726h2, 1.8f, (496 & 16) != 0 ? 0 : 0);
                        if (c3501e.mo6123c() < 0.05f) {
                            long j19 = jM2726h2;
                            int i15 = 0;
                            for (int i16 = 3; i15 < i16; i16 = 3) {
                                long jM2726h3 = C1506c.m2726h(C1506c.m2726h(j19, C1506c.m2727i((c3501e.mo6123c() + 0.8f) * f25, j15)), C1506c.m2727i((c3501e.mo6123c() - 0.5f) * f25, AbstractC1082f.m1967g(C1506c.m2725g(c1085i2.m1969b(f24 + 0.002f), c1085i2.m1969b(f24 - 0.002f)))));
                                interfaceC1850d.mo3746N(C1574r.m2986b(AbstractC1489d.m2657g(i15, 0.15f, 0.5f, f26), j17), j19, jM2726h3, 1.4f, (496 & 16) != 0 ? 0 : 0);
                                i15++;
                                j19 = jM2726h3;
                            }
                        }
                        if (i14 != 150) {
                            i13 = i14 + 1;
                            f23 = f26;
                            j13 = j16;
                            f22 = f25;
                            jM2726h = jM2726h2;
                            jM1964d3 = j17;
                            c3501eM4914g = c3501e;
                        }
                        break;
                    }
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
                float f27 = c1083g2.f4031d;
                float f28 = c1083g2.f4029b;
                if (f4 > 0.0f) {
                    C1085i c1085i3 = new C1085i(f27, interfaceC1850d2.mo3767c());
                    float f29 = f28 * 0.5f;
                    long jM2726h4 = C1506c.m2726h(c1085i3.m1969b(0.0f), C1506c.m2727i(f29, ((C1506c) c1085i3.m1970c(0.0f).f7684j).f5254a));
                    int i17 = 1;
                    while (true) {
                        float f30 = i17 / 240;
                        C2239f c2239fM1970c2 = c1085i3.m1970c(f30);
                        long jM2726h5 = C1506c.m2726h(((C1506c) c2239fM1970c2.f7683i).f5254a, C1506c.m2727i(f29, ((C1506c) c2239fM1970c2.f7684j).f5254a));
                        float f31 = ((((14.0f * f) + (f30 * 360.0f)) % 360.0f) + 360.0f) % 360.0f;
                        float fSin5 = (((float) Math.sin(((f30 * 80.0f) * 3.1416f) - (f * 1.6f))) * 0.35f) + 0.55f;
                        int i18 = C1574r.f5404h;
                        float f32 = f27;
                        interfaceC1850d2.mo3746N(C1574r.m2986b(0.45f * fSin5 * f4, C1485d.m2638i(f31, f11)), jM2726h4, jM2726h5, c1083g2.f4029b, (496 & 16) != 0 ? 0 : 0);
                        long j20 = C1574r.f5399c;
                        C1085i c1085i4 = c1085i3;
                        float f33 = f29;
                        interfaceC1850d.mo3746N(C1574r.m2986b(fSin5 * 0.1f * f4, j20), jM2726h4, jM2726h5, f28 * 0.3f, (496 & 16) != 0 ? 0 : 0);
                        if (i17 != 240) {
                            i17++;
                            interfaceC1850d2 = interfaceC1850d;
                            jM2726h4 = jM2726h5;
                            c1085i3 = c1085i4;
                            f29 = f33;
                            f27 = f32;
                            f11 = 0.3f;
                        } else if (f4 < 1.0f && f > 0.6f) {
                            float f34 = (-(1.0f - f4)) * 60.0f;
                            float f35 = 2 * f34;
                            float f36 = f32 - f34;
                            interfaceC1850d.mo3745L(C1574r.m2986b(f4 * 0.5f, j20), AbstractC2686a.m5193e(f34, f34), AbstractC1541a.m2831k(C1509f.m2739d(interfaceC1850d.mo3767c()) - f35, C1509f.m2737b(interfaceC1850d.mo3767c()) - f35), AbstractC1541a.m2825f(f36, f36), new C1853g(2.5f, 30));
                            break;
                        }
                    }
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                float f37 = 0.8f;
                AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
                float f38 = c1083g2.f4029b;
                float f39 = c1083g2.f4032e;
                if (f4 > 0.0f) {
                    C1085i c1085i5 = new C1085i(c1083g2.f4031d, interfaceC1850d2.mo3767c());
                    long jM2962b = AbstractC1570n.m2962b(4294955642L);
                    long jM2962b2 = AbstractC1570n.m2962b(4294964182L);
                    long jM2962b3 = AbstractC1570n.m2962b(4290362820L);
                    int[] iArr2 = {-1, 1};
                    int i19 = 0;
                    while (i19 < 2) {
                        int i20 = iArr2[i19];
                        int i21 = 0;
                        while (i21 < 3) {
                            C3501e c3501eM4914g2 = AbstractC2517d.m4914g((i21 * 101) + (i20 * 37) + 5);
                            ArrayList arrayList2 = new ArrayList(40);
                            long j21 = jM2962b2;
                            float f40 = f39;
                            float f41 = 0.0f;
                            int i22 = 0;
                            while (i22 < 34) {
                                float fMo6123c2 = (((c3501eM4914g2.mo6123c() * 0.009f) + 0.006f) * i20) + f40;
                                int i23 = i22;
                                float fM6058o = AbstractC3457a.m6058o(((c3501eM4914g2.mo6123c() - 0.42f) * f38 * f37) + f41, 0.0f, f38 * 2.6f);
                                C2239f c2239fM1970c3 = c1085i5.m1970c(fMo6123c2);
                                arrayList2.add(new C1506c(C1506c.m2726h(((C1506c) c2239fM1970c3.f7683i).f5254a, C1506c.m2727i(fM6058o, ((C1506c) c2239fM1970c3.f7684j).f5254a))));
                                int i24 = i23 + 1;
                                f40 = fMo6123c2;
                                f41 = fM6058o;
                                i22 = i24;
                                jM2962b3 = jM2962b3;
                            }
                            long j22 = jM2962b3;
                            float f42 = i21;
                            int iM6059p = AbstractC3457a.m6059p((int) ((55.0f * f9) - (6.0f * f42)), 0, arrayList2.size() - 1);
                            int iM6059p2 = AbstractC3457a.m6059p((int) (((f9 - 0.55f) * 22.0f) - (4.0f * f42)), 0, arrayList2.size() - 1);
                            String str2 = "get(...)";
                            if (1 <= iM6059p) {
                                i4 = i20;
                                int i25 = 1;
                                while (true) {
                                    Object obj = arrayList2.get(i25 - 1);
                                    AbstractC3284h.m5897d(obj, str2);
                                    iArr = iArr2;
                                    f5 = f39;
                                    long j23 = ((C1506c) obj).f5254a;
                                    Object obj2 = arrayList2.get(i25);
                                    AbstractC3284h.m5897d(obj2, str2);
                                    String str3 = str2;
                                    long j24 = ((C1506c) obj2).f5254a;
                                    if (i25 <= iM6059p2) {
                                        float fSin6 = (((float) Math.sin((i25 * 0.9f) + (5.0f * f9) + f42)) * 0.25f) + 0.75f;
                                        j7 = jM2962b;
                                        i5 = i21;
                                        i7 = iM6059p2;
                                        j5 = j22;
                                        i8 = iM6059p;
                                        i9 = i25;
                                        z4 = true;
                                        interfaceC1850d.mo3746N(C1574r.m2986b(f4 * 0.22f, jM2962b), j23, j24, 9.0f, (496 & 16) != 0 ? 0 : 0);
                                        interfaceC1850d.mo3746N(C1574r.m2986b(fSin6 * 0.95f * f4, j7), j23, j24, 2.8f, (496 & 16) != 0 ? 0 : 0);
                                    } else {
                                        i7 = iM6059p2;
                                        i5 = i21;
                                        j7 = jM2962b;
                                        j5 = j22;
                                        z4 = true;
                                        i8 = iM6059p;
                                        i9 = i25;
                                        interfaceC1850d.mo3746N(C1574r.m2986b(f4 * 0.3f, j5), j23, j24, 1.2f, (496 & 16) != 0 ? 0 : 0);
                                    }
                                    if (i9 % 9 != 4 || i9 > i8) {
                                        j4 = j7;
                                        c1085i = c1085i5;
                                        arrayList = arrayList2;
                                        i6 = i7;
                                        str = str3;
                                    } else {
                                        C1085i c1085i6 = c1085i5;
                                        long j25 = ((C1506c) c1085i6.m1970c((i4 * i9 * 0.008f) + f5).f7684j).f5254a;
                                        int i26 = i7;
                                        long jM2986b2 = i9 <= i26 ? C1574r.m2986b(f4 * 0.6f, j7) : C1574r.m2986b(f4 * 0.25f, j5);
                                        ArrayList arrayList3 = arrayList2;
                                        Object obj3 = arrayList3.get(i9);
                                        AbstractC3284h.m5897d(obj3, str3);
                                        long j26 = ((C1506c) obj3).f5254a;
                                        Object obj4 = arrayList3.get(i9);
                                        AbstractC3284h.m5897d(obj4, str3);
                                        float f43 = f38;
                                        long j27 = j7;
                                        i6 = i26;
                                        j4 = j27;
                                        str = str3;
                                        c1085i = c1085i6;
                                        f38 = f43;
                                        arrayList = arrayList3;
                                        interfaceC1850d.mo3746N(jM2986b2, j26, C1506c.m2726h(((C1506c) obj4).f5254a, C1506c.m2727i(AbstractC1489d.m2674x(i9 % 3, 0.5f, f37, f43), j25)), 1.4f, (496 & 16) != 0 ? 0 : 0);
                                    }
                                    if (i9 != i8) {
                                        i25 = i9 + 1;
                                        arrayList2 = arrayList;
                                        c1085i5 = c1085i;
                                        iM6059p2 = i6;
                                        str2 = str;
                                        iM6059p = i8;
                                        f39 = f5;
                                        iArr2 = iArr;
                                        f38 = f38;
                                        i4 = i4;
                                        i21 = i5;
                                        i19 = i19;
                                        f42 = f42;
                                        jM2962b = j4;
                                        j21 = j21;
                                        j22 = j5;
                                        f37 = 0.8f;
                                        f9 = f;
                                    }
                                }
                            } else {
                                j4 = jM2962b;
                                f42 = f42;
                                i4 = i20;
                                i5 = i21;
                                arrayList = arrayList2;
                                f38 = f38;
                                iArr = iArr2;
                                f5 = f39;
                                c1085i = c1085i5;
                                j21 = j21;
                                j5 = j22;
                                i6 = iM6059p2;
                                str = "get(...)";
                                i19 = i19;
                            }
                            if (i6 > 2) {
                                int iM6059p3 = AbstractC3457a.m6059p((int) (((f42 * 7.0f) + (30.0f * f)) % i6), 0, i6);
                                j6 = j21;
                                long jM2986b3 = C1574r.m2986b(f4 * 0.9f, j6);
                                Object obj5 = arrayList.get(iM6059p3);
                                AbstractC3284h.m5897d(obj5, str);
                                InterfaceC1850d.m3756A(interfaceC1850d, jM2986b3, 3.2f, ((C1506c) obj5).f5254a, null, 120);
                            } else {
                                j6 = j21;
                            }
                            f9 = f;
                            jM2962b2 = j6;
                            c1085i5 = c1085i;
                            f39 = f5;
                            iArr2 = iArr;
                            f38 = f38;
                            i20 = i4;
                            i19 = i19;
                            jM2962b = j4;
                            jM2962b3 = j5;
                            f37 = 0.8f;
                            i21 = i5 + 1;
                        }
                        i19++;
                        f9 = f;
                        c1085i5 = c1085i5;
                        f38 = f38;
                        f37 = 0.8f;
                    }
                    long j28 = ((C1506c) c1085i5.m1970c(f39).f7683i).f5254a;
                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(f4 * 0.3f, jM2962b), AbstractC1489d.m2674x((float) Math.sin(f * 3.0f), 0.15f, 0.9f, f38), j28, null, 120);
                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.85f * f4, jM2962b2), 4.0f, j28, null, 120);
                    break;
                }
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                float f44 = 0.9f;
                int i27 = 5;
                float f45 = 0.22f;
                AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
                float f46 = c1083g2.f4032e;
                if (f4 > 0.0f) {
                    C1085i c1085i7 = new C1085i(c1083g2.f4031d, interfaceC1850d2.mo3767c());
                    long jM1969b = c1085i7.m1969b(f46);
                    long jM1969b2 = c1085i7.m1969b(f46 + 0.5f);
                    long jM2727i = C1506c.m2727i(0.5f, C1506c.m2726h(jM1969b, jM1969b2));
                    long jM2725g = C1506c.m2725g(jM1969b2, jM1969b);
                    long jM1967g = AbstractC1082f.m1967g(AbstractC2686a.m5193e(-C1506c.m2723e(jM2725g), C1506c.m2722d(jM2725g)));
                    int i28 = 2;
                    int i29 = 0;
                    while (i29 < i28) {
                        float f47 = i29 == 0 ? 1.0f : -1.0f;
                        int i30 = 1;
                        while (true) {
                            float f48 = i30;
                            f6 = f44;
                            float f49 = f48 / i27;
                            j8 = jM1969b2;
                            long jM2726h6 = C1506c.m2726h(jM2727i, C1506c.m2727i(Math.min(C1509f.m2739d(interfaceC1850d2.mo3767c()), C1509f.m2737b(interfaceC1850d2.mo3767c())) * 0.62f * f47 * f49, jM1967g));
                            long jM1964d4 = AbstractC1082f.m1964d(c1083g2, f49);
                            float fM1966f = AbstractC1082f.m1966f(AbstractC3457a.m6058o((1.4f * f9) - (0.12f * f48), 0.0f, 1.0f));
                            long j29 = jM1969b;
                            long jM1958k = m1958k(j29, jM2726h6, j8, 0.0f);
                            int i31 = 1;
                            while (true) {
                                int i32 = i29;
                                float f50 = i31 / 46;
                                if (f50 <= fM1966f) {
                                    long jM1958k2 = m1958k(j29, jM2726h6, j8, f50);
                                    j10 = jM1967g;
                                    j9 = jM1964d4;
                                    i11 = i30;
                                    j11 = jM2727i;
                                    f8 = f48;
                                    f7 = fM1966f;
                                    i10 = i32;
                                    interfaceC1850d.mo3746N(C1574r.m2986b(0.2f * f4, jM1964d4), jM1958k, jM1958k2, 2.0f, (496 & 16) != 0 ? 0 : 0);
                                    if (i31 != 46) {
                                        i31++;
                                        jM1958k = jM1958k2;
                                        i29 = i10;
                                        f48 = f8;
                                        fM1966f = f7;
                                        i30 = i11;
                                        jM1967g = j10;
                                        jM2727i = j11;
                                        jM1964d4 = j9;
                                    }
                                } else {
                                    j9 = jM1964d4;
                                    j10 = jM1967g;
                                    f7 = fM1966f;
                                    j11 = jM2727i;
                                    i10 = i32;
                                    i11 = i30;
                                    f8 = f48;
                                }
                            }
                            if (f7 >= 1.0f) {
                                float fM2674x = ((i10 * 0.31f) + ((f8 * 0.13f) + AbstractC1489d.m2674x(f8, 0.03f, f45, f9))) % 1.0f;
                                int i33 = 0;
                                while (i33 < 8) {
                                    float f51 = i33;
                                    float f52 = fM2674x - (0.012f * f51);
                                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b((1.0f - (f51 / 8.0f)) * f6 * f4, j9), (1.0f - (f51 / 10.0f)) * 3.2f, m1958k(j29, jM2726h6, j8, f52 < 0.0f ? 0.0f : f52), null, 120);
                                    fM2674x = fM2674x;
                                    i33++;
                                    j29 = j29;
                                }
                            }
                            j12 = j29;
                            int i34 = i11;
                            if (i34 != 5) {
                                jM1969b2 = j8;
                                i29 = i10;
                                jM1969b = j12;
                                f44 = f6;
                                jM1967g = j10;
                                jM2727i = j11;
                                i27 = 5;
                                f45 = 0.22f;
                                c1083g2 = c1083g;
                                i30 = i34 + 1;
                                interfaceC1850d2 = interfaceC1850d;
                            }
                        }
                        i29 = i10 + 1;
                        interfaceC1850d2 = interfaceC1850d;
                        jM1969b2 = j8;
                        jM1969b = j12;
                        f44 = f6;
                        jM1967g = j10;
                        jM2727i = j11;
                        i28 = 2;
                        i27 = 5;
                        f45 = 0.22f;
                        c1083g2 = c1083g;
                    }
                    for (C2239f c2239f : AbstractC2348k.m4531m0(new C2239f[]{new C2239f(new C1506c(jM1969b), new C1574r(AbstractC1570n.m2962b(4294930030L))), new C2239f(new C1506c(jM1969b2), new C1574r(AbstractC1570n.m2962b(4285442303L)))})) {
                        long j30 = ((C1506c) c2239f.f7683i).f5254a;
                        long j31 = ((C1574r) c2239f.f7684j).f5405a;
                        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.25f * f4, j31), c1083g.f4029b, j30, null, 120);
                        InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.95f * f4, j31), 5.0f, j30, null, 120);
                    }
                    break;
                }
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                int i35 = 1;
                AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
                if (f4 > 0.0f) {
                    C1085i c1085i8 = new C1085i(c1083g2.f4031d, interfaceC1850d2.mo3767c());
                    int i36 = 0;
                    while (i36 < 6) {
                        C2243j c2243j = AbstractC1082f.f4027a;
                        List list = c1083g2.f4028a;
                        long j32 = list.isEmpty() ? C1574r.f5399c : ((C1574r) list.get(i36 % list.size())).f5405a;
                        float f53 = i36;
                        float f54 = f53 * 1.05f;
                        float f55 = f;
                        long jM2726h7 = C1506c.m2726h(c1085i8.m1969b(0.0f), C1506c.m2727i(m1959l(i36, c1083g2, f54, f55, 0.0f), ((C1506c) c1085i8.m1970c(0.0f).f7684j).f5254a));
                        int i37 = i35;
                        while (true) {
                            float f56 = i37 / 150;
                            C2239f c2239fM1970c4 = c1085i8.m1970c(f56);
                            float f57 = f54;
                            long j33 = jM2726h7;
                            long jM2726h8 = C1506c.m2726h(((C1506c) c2239fM1970c4.f7683i).f5254a, C1506c.m2727i(m1959l(i36, c1083g2, f57, f55, f56), ((C1506c) c2239fM1970c4.f7684j).f5254a));
                            long j34 = j32;
                            int i38 = i36;
                            int i39 = i37;
                            interfaceC1850d2.mo3746N(C1574r.m2986b(0.09f * f4, j32), j33, jM2726h8, 1.4f, (496 & 16) != 0 ? 0 : 0);
                            if (i39 != 150) {
                                int i40 = i39 + 1;
                                c1083g2 = c1083g;
                                jM2726h7 = jM2726h8;
                                f55 = f;
                                i36 = i38;
                                j32 = j34;
                                i37 = i40;
                                f54 = f57;
                                interfaceC1850d2 = interfaceC1850d;
                            } else {
                                float fM2674x2 = ((f53 * 0.17f) + AbstractC1489d.m2674x(f53, 0.025f, 0.16f, f)) % 1.0f;
                                int i41 = 0;
                                while (i41 < 14) {
                                    float f58 = i41;
                                    float f59 = fM2674x2 - (0.004f * f58);
                                    C2239f c2239fM1970c5 = c1085i8.m1970c(f59);
                                    int i42 = i38;
                                    float f60 = f58 / 14.0f;
                                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b((1.0f - f60) * 0.9f * f4, j34), AbstractC1489d.m2657g(f60, 0.6f, 1.0f, 3.4f), C1506c.m2726h(((C1506c) c2239fM1970c5.f7683i).f5254a, C1506c.m2727i(m1959l(i42, c1083g, f57, f, ((f59 % 1.0f) + 1.0f) % 1.0f), ((C1506c) c2239fM1970c5.f7684j).f5254a)), null, 120);
                                    i41++;
                                    i38 = i42;
                                }
                                interfaceC1850d2 = interfaceC1850d;
                                c1083g2 = c1083g;
                                i35 = 1;
                                i36 = i38 + 1;
                            }
                        }
                    }
                    break;
                }
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                float f61 = 0.0f;
                float f62 = 1.0f;
                AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
                List list2 = c1083g2.f4028a;
                if (f4 > 0.0f) {
                    C1085i c1085i9 = new C1085i(c1083g2.f4031d, interfaceC1850d2.mo3767c());
                    C3501e c3501eM4914g3 = AbstractC2517d.m4914g(41);
                    long jM2962b4 = !list2.isEmpty() ? ((C1574r) list2.get(0)).f5405a : AbstractC1570n.m2962b(4292473454L);
                    int i43 = 0;
                    while (i43 < 24) {
                        float fMo6123c3 = ((c3501eM4914g3.mo6123c() - 0.5f) * 0.42f) + c1083g2.f4032e;
                        float fM1966f2 = AbstractC1082f.m1966f(AbstractC3457a.m6058o((f9 - (c3501eM4914g3.mo6123c() * 0.5f)) / 1.2f, f61, f62)) * ((c3501eM4914g3.mo6123c() * 4.0f) + 2.0f) * c1083g2.f4029b * f4;
                        C2239f c2239fM1970c6 = c1085i9.m1970c(fMo6123c3);
                        long j35 = ((C1506c) c2239fM1970c6.f7683i).f5254a;
                        long j36 = ((C1506c) c2239fM1970c6.f7684j).f5254a;
                        C1085i c1085i10 = c1085i9;
                        long jM2726h9 = C1506c.m2726h(C1506c.m2726h(C1506c.m2726h(j35, C1506c.m2727i(fM1966f2, j36)), C1506c.m2727i(((float) Math.sin((c3501eM4914g3.mo6123c() * 6.0f) + (((c3501eM4914g3.mo6123c() * 0.5f) + 0.5f) * f9))) * 10.0f, AbstractC1082f.m1965e(1.5708f, j36))), C1506c.m2727i(((float) Math.sin((f * 0.8f) + i43)) * 5.0f, j36));
                        float fPow = (float) Math.pow((((float) Math.sin((c3501eM4914g3.mo6123c() * 6.28f) + (((c3501eM4914g3.mo6123c() * 1.6f) + 0.8f) * f))) + 1.0f) / 2.0f, 3);
                        if (fPow >= 0.04f) {
                            InterfaceC1850d.m3765u(interfaceC1850d2, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.45f * fPow * f4, jM2962b4)), new C1574r(C1574r.f5402f)}), jM2726h9, 20.0f, 8), 20.0f, jM2726h9, 0.0f, 120);
                            interfaceC1850d2 = interfaceC1850d;
                            InterfaceC1850d.m3756A(interfaceC1850d2, C1574r.m2986b(fPow * f4, jM2962b4), 2.2f, jM2726h9, null, 120);
                        }
                        i43++;
                        f9 = f;
                        c1085i9 = c1085i10;
                        f62 = 1.0f;
                        f61 = 0.0f;
                    }
                    break;
                }
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                char c2 = 2;
                AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
                float f63 = c1083g2.f4032e;
                float f64 = c1083g2.f4029b;
                if (f4 > 0.0f) {
                    C1085i c1085i11 = new C1085i(c1083g2.f4031d, interfaceC1850d2.mo3767c());
                    float f65 = f9 / 2.6f;
                    float fM1966f3 = AbstractC1082f.m1966f(f65 <= 1.0f ? f65 : 1.0f) * 0.75f;
                    float f66 = f63 + fM1966f3;
                    float fSin7 = ((float) Math.sin(9.0f * f9)) * 0.004f;
                    float f67 = 0.03f;
                    while (f67 < fM1966f3) {
                        long j37 = ((C1506c) c1085i11.m1970c(f63 + f67).f7683i).f5254a;
                        float f68 = (f64 * 0.22f) - (((fM1966f3 - f67) * 8.0f) * 1.2f);
                        if (f68 < 0.0f) {
                            f68 = 0.0f;
                        }
                        if (f68 > 0.5f) {
                            InterfaceC1850d.m3756A(interfaceC1850d2, C1574r.m2986b(f4 * 0.6f, AbstractC1570n.m2962b(4290364108L)), f68, j37, null, 120);
                            float f69 = f68 * 0.3f;
                            float f70 = (-f68) * 0.3f;
                            InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(f4 * 0.5f, C1574r.f5399c), f69, C1506c.m2726h(j37, AbstractC2686a.m5193e(f70, f70)), null, 120);
                        }
                        f67 += 0.045f;
                        interfaceC1850d2 = interfaceC1850d;
                        c1085i11 = c1085i11;
                        f64 = f64;
                        c2 = c2;
                    }
                    float f71 = f64;
                    C1085i c1085i12 = c1085i11;
                    float[] fArr = new float[5];
                    fArr[0] = -0.016f;
                    fArr[1] = -0.008f;
                    fArr[c2] = 0.0f;
                    fArr[3] = fSin7 + 0.008f;
                    fArr[4] = fSin7 + 0.015f;
                    float[] fArr2 = {0.34f, 0.52f, 0.62f, 0.52f, 0.36f};
                    for (int i44 = 0; i44 < 5; i44++) {
                        long j38 = ((C1506c) c1085i12.m1970c(f66 + fArr[i44]).f7683i).f5254a;
                        float f72 = f71 * fArr2[i44];
                        float f73 = (-f72) * 0.35f;
                        InterfaceC1850d.m3765u(interfaceC1850d, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4293455604L)), new C1574r(AbstractC1570n.m2962b(4288127661L)), new C1574r(AbstractC1570n.m2962b(4283587686L))}), C1506c.m2726h(j38, AbstractC2686a.m5193e(f73, f73)), 1.7f * f72, 8), f72, j38, f4, 112);
                    }
                    C2239f c2239fM1970c7 = c1085i12.m1970c((((float) Math.sin(f9 * 3.0f)) * 0.002f) + f66);
                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(f4 * 0.9f, C1574r.f5399c), 0.14f * f71, C1506c.m2726h(((C1506c) c2239fM1970c7.f7683i).f5254a, C1506c.m2727i(0.18f * f71, ((C1506c) c2239fM1970c7.f7684j).f5254a)), null, 120);
                    break;
                }
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                m1949b(interfaceC1850d, f, f4, c1083g);
                break;
            case 9:
                m1950c(interfaceC1850d, f, f4, c1083g);
                break;
            case 10:
                m1951d(interfaceC1850d, f, f4, c1083g);
                break;
            case 11:
                m1952e(interfaceC1850d, f, f4, c1083g);
                break;
            case 12:
                m1953f(interfaceC1850d, f, f4, c1083g);
                break;
            case 13:
                m1954g(interfaceC1850d, f, f4, c1083g);
                break;
            case 14:
                m1955h(interfaceC1850d, f, f4, c1083g);
                break;
            case 15:
                m1956i(interfaceC1850d, f, f4, c1083g);
                break;
            case 16:
                m1957j(interfaceC1850d, f, f4, c1083g);
                break;
            default:
                AbstractC3284h.m5898e(interfaceC1850d2, "<this>");
                float f74 = c1083g2.f4029b;
                if (f4 > 0.0f) {
                    float fM2739d2 = C1509f.m2739d(interfaceC1850d2.mo3767c());
                    float fM2737b2 = C1509f.m2737b(interfaceC1850d2.mo3767c());
                    float fSin8 = (((float) Math.sin(f9 * 2.0f * 3.1416f * 1.7f)) * 0.35f) + 0.65f;
                    float f75 = 1.6f * f74 * fSin8 * f4;
                    int i45 = 0;
                    while (i45 < i12) {
                        float f76 = f74 * f10;
                        if (i45 != 0) {
                            f76 = fM2737b2 - f76;
                        }
                        float f77 = i45 == 0 ? 1.0f : -1.0f;
                        long jM5193e = AbstractC2686a.m5193e(f12, f76);
                        float f78 = f12;
                        while (f78 <= fM2739d2) {
                            long j39 = jM5193e;
                            long jM5193e2 = AbstractC2686a.m5193e(f78, (((((float) Math.sin((9.3f * f9) + (0.09f * f78))) * 0.15f) + (((float) Math.sin((0.02f * f78) - (4.1f * f9))) * 0.3f) + (((float) Math.sin((i45 * 2.0f) + (6.5f * f9) + (0.045f * f78))) * 0.55f)) * f77 * f75) + f76);
                            float f79 = f78 / fM2739d2;
                            interfaceC1850d2.mo3746N(C1574r.m2986b(f4 * 0.75f, AbstractC1082f.m1964d(c1083g2, f79)), j39, jM5193e2, 2.6f, (496 & 16) != 0 ? 0 : 0);
                            interfaceC1850d.mo3746N(C1574r.m2986b(0.16f * f4, AbstractC1082f.m1964d(c1083g2, f79)), j39, jM5193e2, 8.0f, (496 & 16) != 0 ? 0 : 0);
                            f78 += 9.0f;
                            interfaceC1850d2 = interfaceC1850d;
                            jM5193e = jM5193e2;
                            i12 = 2;
                            f74 = f74;
                            f76 = f76;
                            f12 = f12;
                            i45 = i45;
                        }
                        i45++;
                        interfaceC1850d2 = interfaceC1850d;
                        f10 = 0.8f;
                    }
                    float f80 = f74;
                    int i46 = i12;
                    for (int i47 = 0; i47 < i46; i47++) {
                        float f81 = 0.7f;
                        float f82 = f80 * 0.7f;
                        if (i47 != 0) {
                            f82 = fM2739d2 - f82;
                        }
                        float f83 = f82;
                        int i48 = 0;
                        while (i48 < 7) {
                            float f84 = i48;
                            float f85 = (((0.56f * f84) / (7 - 1.0f)) + 0.22f) * fM2737b2;
                            float fAbs = Math.abs((float) Math.sin((i47 * 3.0f) + AbstractC1489d.m2674x(f84, f81, 2.3f, f9) + f84)) * fSin8;
                            float f86 = ((((2.4f * fAbs) + 0.6f) * f80) * f4) / i46;
                            interfaceC1850d.mo3746N(C1574r.m2986b(f4 * 0.8f, AbstractC1082f.m1964d(c1083g2, fAbs)), AbstractC2686a.m5193e(f83, f85 - f86), AbstractC2686a.m5193e(f83, f85 + f86), 5.0f, (496 & 16) != 0 ? 0 : 1);
                            i48++;
                            f83 = f83;
                            f81 = 0.7f;
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // p060M2.InterfaceC1078b
    public final String getName() {
        switch (this.f4008a) {
            case 0:
                return "Borealis";
            case 1:
                return "Filament";
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return "Iridesce";
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return "Kintsugi";
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return "Lodestone";
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return "Loom";
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return "Lucciole";
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                return "Mercury Drip";
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return "Meteoric";
            case 9:
                return "Perihelion";
            case 10:
                return "Pixel Orbit";
            case 11:
                return "Prism Halo";
            case 12:
                return "Pulse Line";
            case 13:
                return "Side Current";
            case 14:
                return "Singularity";
            case 15:
                return "Sumi Burst";
            case 16:
                return "Volt Stitch";
            default:
                return "Waveform";
        }
    }
}
