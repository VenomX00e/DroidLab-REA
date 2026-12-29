package p028F2;

import java.util.Iterator;
import java.util.List;
import p008B2.C0039g;
import p035H.C0724h0;
import p035H.InterfaceC0706a1;
import p060M2.C1083g;
import p060M2.InterfaceC1078b;
import p106Y2.C1496k;
import p107Z.AbstractC1504a;
import p107Z.C1508e;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1565i;
import p112a0.C1574r;
import p112a0.InterfaceC1546E;
import p123c0.C1853g;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.G */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0479G implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2238i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f2239j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2240k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f2241l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC0706a1 f2242m;

    public /* synthetic */ C0479G(Object obj, float f, Object obj2, C0724h0 c0724h0, int i4) {
        this.f2238i = i4;
        this.f2240k = obj;
        this.f2239j = f;
        this.f2241l = obj2;
        this.f2242m = c0724h0;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) throws Throwable {
        float fM2737b;
        float f;
        C0039g c0039g;
        long j4;
        switch (this.f2238i) {
            case 0:
                C0497W c0497w = (C0497W) this.f2240k;
                List list = (List) this.f2241l;
                InterfaceC0706a1 interfaceC0706a1 = this.f2242m;
                InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                boolean z4 = c0497w.f2329f;
                float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c()) * (z4 ? 0.82f : 0.58f);
                long jMo3767c = interfaceC1850d.mo3767c();
                if (z4) {
                    fM2737b = C1509f.m2737b(jMo3767c);
                    f = 0.72f;
                } else {
                    fM2737b = C1509f.m2737b(jMo3767c);
                    f = 0.62f;
                }
                float f4 = fM2737b * f;
                float fM2739d2 = (C1509f.m2739d(interfaceC1850d.mo3767c()) - fM2739d) / 2.0f;
                float fM2737b2 = (C1509f.m2737b(interfaceC1850d.mo3767c()) - f4) / 2.0f;
                long jM2825f = AbstractC1541a.m2825f(44.0f, 44.0f);
                float f5 = fM2737b2 + f4;
                long jM2825f2 = AbstractC1541a.m2825f(AbstractC1504a.m2714b(jM2825f), AbstractC1504a.m2715c(jM2825f));
                C1508e c1508e = new C1508e(fM2739d2, fM2737b2, fM2739d2 + fM2739d, f5, jM2825f2, jM2825f2, jM2825f2, jM2825f2);
                float f6 = f4 * this.f2239j;
                float f7 = f5 - f6;
                C1565i c1565iM2964d = AbstractC1570n.m2964d();
                InterfaceC1546E.m2856b(c1565iM2964d, c1508e);
                C0039g c0039gMo3754y = interfaceC1850d.mo3754y();
                long jM88F = c0039gMo3754y.m88F();
                c0039gMo3754y.m87E().mo2940l();
                try {
                    ((C0039g) ((C1496k) c0039gMo3754y.f98j).f5212j).m87E().mo2935f(c1565iM2964d);
                    float fFloatValue = ((Number) interfaceC0706a1.getValue()).floatValue() * 1.1f;
                    c0039g = c0039gMo3754y;
                    j4 = jM88F;
                    try {
                        AbstractC1541a.m2815V(interfaceC1850d, f7, fM2739d2, fM2739d, f5, fFloatValue, 14.0f, C1574r.m2986b(0.85f, AbstractC1570n.m2962b(4279137424L)));
                        AbstractC1541a.m2815V(interfaceC1850d, f7, fM2739d2, fM2739d, f5, (((Number) interfaceC0706a1.getValue()).floatValue() * 1.7f) + 2.0f, 9.0f, C1574r.m2986b(0.45f, AbstractC1570n.m2962b(4280472558L)));
                        if (f6 > 40.0f) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                C0521k c0521k = (C0521k) it.next();
                                float fFloatValue2 = ((Number) interfaceC0706a1.getValue()).floatValue();
                                float f8 = c0521k.f2400b;
                                float f9 = c0521k.f2402d;
                                float f10 = (f5 - 10.0f) - (((fFloatValue2 * f8) + f9) % (f6 - 20.0f));
                                if (f10 > f7 + 14.0f) {
                                    InterfaceC1850d interfaceC1850d2 = interfaceC1850d;
                                    float f11 = fM2739d2;
                                    Iterator it2 = it;
                                    interfaceC1850d = interfaceC1850d2;
                                    InterfaceC1850d.m3756A(interfaceC1850d, C1574r.m2986b(0.22f, C1574r.f5399c), c0521k.f2401c, AbstractC2686a.m5193e((((float) Math.sin(((Number) interfaceC0706a1.getValue()).floatValue() + f9)) * 6.0f) + (c0521k.f2399a * fM2739d) + fM2739d2, f10), null, 120);
                                    fM2739d2 = f11;
                                    it = it2;
                                }
                            }
                        }
                        c0039g.m87E().mo2939k();
                        c0039g.m101T(j4);
                        interfaceC1850d.mo3745L(C1574r.m2986b(0.16f, C1574r.f5399c), AbstractC2686a.m5193e(fM2739d2, fM2737b2), AbstractC1541a.m2831k(fM2739d, f4), jM2825f, new C1853g(3.0f, 30));
                    } catch (Throwable th) {
                        th = th;
                        c0039g.m87E().mo2939k();
                        c0039g.m101T(j4);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c0039g = c0039gMo3754y;
                    j4 = jM88F;
                }
                break;
            default:
                InterfaceC1078b interfaceC1078b = (InterfaceC1078b) this.f2240k;
                C1083g c1083g = (C1083g) this.f2241l;
                C0724h0 c0724h0 = (C0724h0) this.f2242m;
                InterfaceC1850d interfaceC1850d3 = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d3, "$this$Canvas");
                interfaceC1078b.mo1960a(interfaceC1850d3, c0724h0.m1410g(), this.f2239j * c1083g.f4030c, c1083g);
                break;
        }
        return C2246m.f7694a;
    }
}
