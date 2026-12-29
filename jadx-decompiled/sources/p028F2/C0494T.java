package p028F2;

import java.util.Calendar;
import java.util.Iterator;
import p035H.InterfaceC0706a1;
import p035H.InterfaceC0717e0;
import p105Y1.C1485d;
import p107Z.C1506c;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1574r;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p156j3.AbstractC2348k;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.T */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0494T implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2313i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0497W f2314j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC0706a1 f2315k;

    public /* synthetic */ C0494T(C0497W c0497w, InterfaceC0717e0 interfaceC0717e0, int i4) {
        this.f2313i = i4;
        this.f2314j = c0497w;
        this.f2315k = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C0494T c0494t = this;
        switch (c0494t.f2313i) {
            case 0:
                InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                long jM5193e = AbstractC2686a.m5193e(C1509f.m2739d(interfaceC1850d.mo3767c()) / 2.0f, C1509f.m2737b(interfaceC1850d.mo3767c()) / 2.0f);
                float fMin = Math.min(C1509f.m2739d(interfaceC1850d.mo3767c()), C1509f.m2737b(interfaceC1850d.mo3767c()));
                float f = fMin * 0.42f;
                float f4 = fMin * 0.32f;
                float f5 = fMin * 0.22f;
                Iterator it = AbstractC2348k.m4531m0(new Float[]{Float.valueOf(f), Float.valueOf(f4), Float.valueOf(f5)}).iterator();
                while (it.hasNext()) {
                    long j4 = jM5193e;
                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.1f, C1574r.f5399c), ((Number) it.next()).floatValue(), j4, new C1853g(1.5f, 30), 104);
                    jM5193e = j4;
                }
                long j5 = jM5193e;
                int i4 = 0;
                while (i4 < 12) {
                    double radians = (float) Math.toRadians((((double) i4) * 30.0d) - ((double) 90));
                    float f6 = f;
                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.25f, C1574r.f5399c), 2.5f, AbstractC2686a.m5193e((f6 * ((float) Math.cos(radians))) + C1506c.m2722d(j5), (((float) Math.sin(radians)) * f6) + C1506c.m2723e(j5)), null, 120);
                    i4++;
                    f = f6;
                }
                float f7 = f;
                Calendar calendar = this.f2314j.f2324a;
                float fLongValue = (((((Number) this.f2315k.getValue()).longValue() % 1000) / 1000.0f) + calendar.get(13)) / 60.0f;
                float f8 = (calendar.get(12) + fLongValue) / 60.0f;
                float f9 = calendar.get(10) + f8;
                float f10 = (fLongValue * 360.0f) - 90.0f;
                float f11 = 2 * f7;
                interfaceC1850d.mo3744J(C1574r.m2986b(0.35f, AbstractC1570n.m2962b(4284999929L)), f10 - 38.0f, 38.0f, AbstractC2686a.m5193e(C1506c.m2722d(j5) - f7, C1506c.m2723e(j5) - f7), AbstractC1541a.m2831k(f11, f11), new C1853g(4.0f, 30));
                AbstractC3457a.m6015J(interfaceC1850d, j5, f7, f10, 7.0f, AbstractC1570n.m2962b(4284999929L));
                AbstractC3457a.m6015J(interfaceC1850d, j5, f4, (f8 * 360.0f) - 90.0f, 11.0f, AbstractC1570n.m2962b(4289170426L));
                AbstractC3457a.m6015J(interfaceC1850d, j5, f5, ((f9 / 12.0f) * 360.0f) - 90.0f, 15.0f, AbstractC1570n.m2962b(4294688548L));
                break;
            default:
                InterfaceC1850d interfaceC1850d2 = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d2, "$this$Canvas");
                float fM2739d = C1509f.m2739d(interfaceC1850d2.mo3767c());
                float fM2737b = C1509f.m2737b(interfaceC1850d2.mo3767c());
                boolean z4 = c0494t.f2314j.f2329f;
                float f12 = (z4 ? 0.62f : 0.56f) * fM2737b;
                InterfaceC1850d.m3758D(interfaceC1850d2, C1485d.m2642m(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4279631931L)), new C1574r(AbstractC1570n.m2962b(4282581099L)), new C1574r(AbstractC1570n.m2962b(4287241580L))}), 0.0f, f12, 10), 0L, AbstractC1541a.m2831k(fM2739d, f12), 0.0f, null, 122);
                float f13 = fM2739d * 0.5f;
                long jM5193e2 = AbstractC2686a.m5193e(f13, f12 - 10.0f);
                float f14 = z4 ? 0.38f * fM2739d : 0.24f * fM2737b;
                InterfaceC1850d.m3765u(interfaceC1850d2, C1485d.m2642m(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(AbstractC1570n.m2962b(4294959738L)), new C1574r(AbstractC1570n.m2962b(4294930894L))}), C1506c.m2723e(jM5193e2) - f14, C1506c.m2723e(jM5193e2) + f14, 8), f14, jM5193e2, 0.0f, 120);
                float fM2723e = (0.05f * f14) + C1506c.m2723e(jM5193e2);
                float f15 = 4.0f;
                while (fM2723e < C1506c.m2723e(jM5193e2) + f14) {
                    float f16 = f15;
                    InterfaceC1850d.m3757B(interfaceC1850d2, AbstractC1570n.m2962b(4281008976L), AbstractC2686a.m5193e(C1506c.m2722d(jM5193e2) - f14, fM2723e), AbstractC1541a.m2831k(2 * f14, f15), null, 120);
                    fM2723e = f16 + 14.0f + fM2723e;
                    f15 = f16 + 3.0f;
                    jM5193e2 = jM5193e2;
                    f13 = f13;
                }
                long j6 = jM5193e2;
                float f17 = f13;
                float f18 = 2.0f * f14;
                InterfaceC1850d.m3765u(interfaceC1850d2, C1485d.m2641l(AbstractC2348k.m4531m0(new C1574r[]{new C1574r(C1574r.m2986b(0.25f, AbstractC1570n.m2962b(4294930894L))), new C1574r(C1574r.f5402f)}), j6, f18, 8), f18, j6, 0.0f, 120);
                float f19 = fM2737b - f12;
                InterfaceC1850d.m3757B(interfaceC1850d2, AbstractC1570n.m2962b(4278976536L), AbstractC2686a.m5193e(0.0f, f12), AbstractC1541a.m2831k(fM2739d, f19), null, 120);
                long jM2962b = AbstractC1570n.m2962b(4294912982L);
                int i5 = -9;
                for (int i6 = 10; i5 < i6; i6 = i6) {
                    float f20 = i5 * fM2739d;
                    interfaceC1850d2.mo3746N(C1574r.m2986b(0.45f, jM2962b), AbstractC2686a.m5193e((0.016f * f20) + f17, f12), AbstractC2686a.m5193e((f20 * 0.135f) + f17, fM2737b), 1.6f, (496 & 16) != 0 ? 0 : 0);
                    i5++;
                    jM2962b = jM2962b;
                    f19 = f19;
                }
                float f21 = f19;
                long j7 = jM2962b;
                int i7 = 0;
                while (i7 < 12) {
                    float fFloatValue = (((((Number) c0494t.f2315k.getValue()).floatValue() * 0.35f) + i7) % 12.0f) / 12.0f;
                    float f22 = (fFloatValue * fFloatValue * f21) + f12;
                    interfaceC1850d2.mo3746N(C1574r.m2986b(0.1f, j7), AbstractC2686a.m5193e(0.0f, f22), AbstractC2686a.m5193e(fM2739d, f22), 5.0f, (496 & 16) != 0 ? 0 : 0);
                    interfaceC1850d2.mo3746N(C1574r.m2986b(0.55f, j7), AbstractC2686a.m5193e(0.0f, f22), AbstractC2686a.m5193e(fM2739d, f22), 1.8f, (496 & 16) != 0 ? 0 : 0);
                    i7++;
                    c0494t = this;
                }
                interfaceC1850d2.mo3746N(C1574r.m2986b(0.8f, AbstractC1570n.m2962b(4286446079L)), AbstractC2686a.m5193e(0.0f, f12), AbstractC2686a.m5193e(fM2739d, f12), 2.5f, (496 & 16) != 0 ? 0 : 0);
                break;
        }
        return C2246m.f7694a;
    }
}
