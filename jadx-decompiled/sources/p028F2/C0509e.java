package p028F2;

import p008B2.C0039g;
import p106Y2.C1496k;
import p107Z.C1506c;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1565i;
import p112a0.C1574r;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0509e implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2362i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f2363j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f2364k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ float f2365l;

    public /* synthetic */ C0509e(float f, float f4, float f5, int i4) {
        this.f2362i = i4;
        this.f2363j = f;
        this.f2364k = f4;
        this.f2365l = f5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) throws Throwable {
        C0039g c0039g;
        long j4;
        long j5;
        switch (this.f2362i) {
            case 0:
                InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
                float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c());
                int i4 = 1;
                int i5 = 1;
                while (true) {
                    float f = 0.0f;
                    if (i5 < 6) {
                        float f4 = (i5 * fM2739d) / 6.0f;
                        interfaceC1850d.mo3746N(C1574r.m2986b(0.06f, C1574r.f5399c), AbstractC2686a.m5193e(f4, 0.0f), AbstractC2686a.m5193e(f4, fM2737b), 1.0f, (496 & 16) != 0 ? 0 : 0);
                        i5++;
                    } else {
                        while (i4 < 4) {
                            float f5 = (i4 * fM2737b) / 4.0f;
                            interfaceC1850d.mo3746N(C1574r.m2986b(0.06f, C1574r.f5399c), AbstractC2686a.m5193e(f, f5), AbstractC2686a.m5193e(fM2739d, f5), 1.0f, (496 & 16) != 0 ? 0 : 0);
                            i4++;
                            f = f;
                        }
                        long jM5193e = AbstractC2686a.m5193e(0.72f * fM2739d, 0.34f * fM2737b);
                        float f6 = fM2737b * 0.24f;
                        InterfaceC1850d.m3756A(interfaceC1850d, AbstractC1570n.m2962b(4293212469L), f6, jM5193e, null, 120);
                        float f7 = (this.f2363j * 360.0f) - 90.0f;
                        C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                        long jM88F = c0039gMo3754y.m88F();
                        c0039gMo3754y.m87E().mo2940l();
                        try {
                            ((C1496k) c0039gMo3754y.f98j).m2687A(f7, jM5193e);
                            c0039g = c0039gMo3754y;
                            try {
                                j4 = jM88F;
                                try {
                                    interfaceC1850d.mo3746N(AbstractC1570n.m2962b(4279374354L), jM5193e, AbstractC2686a.m5193e((0.92f * f6) + C1506c.m2722d(jM5193e), C1506c.m2723e(jM5193e)), 6.0f, (496 & 16) != 0 ? 0 : 0);
                                    c0039g.m87E().mo2939k();
                                    c0039g.m101T(j4);
                                    InterfaceC1850d.m3756A(interfaceC1850d, AbstractC1570n.m2962b(4279374354L), 7.0f, jM5193e, null, 120);
                                    long jM5193e2 = AbstractC2686a.m5193e(fM2739d * 0.62f, 0.74f * fM2737b);
                                    float f8 = 0.15f * fM2737b;
                                    float f9 = this.f2364k * 360.0f;
                                    C0039g c0039gMo3754y2 = interfaceC1850d.mo3754y();
                                    long jM88F2 = c0039gMo3754y2.m88F();
                                    c0039gMo3754y2.m87E().mo2940l();
                                    try {
                                        ((C1496k) c0039gMo3754y2.f98j).m2687A(f9, jM5193e2);
                                        C1565i c1565iM2964d = AbstractC1570n.m2964d();
                                        c1565iM2964d.m2954f(C1506c.m2722d(jM5193e2), C1506c.m2723e(jM5193e2) - f8);
                                        float f10 = 0.87f * f8;
                                        float f11 = f8 * 0.5f;
                                        c1565iM2964d.m2953e(C1506c.m2722d(jM5193e2) + f10, C1506c.m2723e(jM5193e2) + f11);
                                        c1565iM2964d.m2953e(C1506c.m2722d(jM5193e2) - f10, C1506c.m2723e(jM5193e2) + f11);
                                        c1565iM2964d.m2951c();
                                        InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d, AbstractC1570n.m2962b(4294826037L), null, 60);
                                        c0039gMo3754y2.m87E().mo2939k();
                                        c0039gMo3754y2.m101T(jM88F2);
                                        long jM5193e3 = AbstractC2686a.m5193e(0.88f * fM2739d, 0.7f * fM2737b);
                                        float f12 = 0.13f * fM2737b;
                                        float f13 = this.f2365l * 90.0f;
                                        C0039g c0039gMo3754y3 = interfaceC1850d.mo3754y();
                                        long jM88F3 = c0039gMo3754y3.m88F();
                                        c0039gMo3754y3.m87E().mo2940l();
                                        try {
                                            ((C1496k) c0039gMo3754y3.f98j).m2687A(f13, jM5193e3);
                                            long jM2962b = AbstractC1570n.m2962b(4280191205L);
                                            long jM5193e4 = AbstractC2686a.m5193e(C1506c.m2722d(jM5193e3) - f12, C1506c.m2723e(jM5193e3) - f12);
                                            float f14 = f12 * 2;
                                            j5 = jM88F3;
                                            try {
                                                InterfaceC1850d.m3757B(interfaceC1850d, jM2962b, jM5193e4, AbstractC1541a.m2831k(f14, f14), null, 120);
                                                c0039gMo3754y3.m87E().mo2939k();
                                                c0039gMo3754y3.m101T(j5);
                                                InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.25f, C1574r.f5399c), f6 * 0.4f, AbstractC2686a.m5193e(fM2739d * 0.4f, fM2737b * 0.62f), new C1853g(2.0f, 30), 104);
                                            } catch (Throwable th) {
                                                th = th;
                                                c0039gMo3754y3.m87E().mo2939k();
                                                c0039gMo3754y3.m101T(j5);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j5 = jM88F3;
                                        }
                                    } catch (Throwable th3) {
                                        c0039gMo3754y2.m87E().mo2939k();
                                        c0039gMo3754y2.m101T(jM88F2);
                                        throw th3;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    c0039g = c0039g;
                                    c0039g.m87E().mo2939k();
                                    c0039g.m101T(j4);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                j4 = jM88F;
                                c0039g.m87E().mo2939k();
                                c0039g.m101T(j4);
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            c0039g = c0039gMo3754y;
                        }
                    }
                    break;
                }
                break;
            default:
                InterfaceC1850d interfaceC1850d2 = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d2, "$this$Canvas");
                float fM2737b2 = C1509f.m2737b(interfaceC1850d2.mo3767c());
                long jM5193e5 = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d2.mo3767c()) * 0.7f, 0.3f * fM2737b2);
                long jM5193e6 = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d2.mo3767c()) * 0.55f, 0.62f * fM2737b2);
                AbstractC2686a.m5204s(0.19f * fM2737b2, (-(this.f2363j / 12.0f)) * 360.0f, 0.75f, 24, AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d2.mo3767c()) * 0.78f, 0.78f * fM2737b2), interfaceC1850d2);
                AbstractC2686a.m5204s(0.155f * fM2737b2, (this.f2364k / 60.0f) * 360.0f, 0.9f, 18, jM5193e6, interfaceC1850d2);
                AbstractC2686a.m5204s(0.1f * fM2737b2, (-(this.f2365l / 60.0f)) * 360.0f, 1.0f, 12, jM5193e5, interfaceC1850d2);
                break;
        }
        return C2246m.f7694a;
    }
}
