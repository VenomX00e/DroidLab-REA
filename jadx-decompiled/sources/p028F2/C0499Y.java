package p028F2;

import p107Z.C1509f;
import p111a.AbstractC1541a;
import p112a0.AbstractC1570n;
import p112a0.C1565i;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: F2.Y */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0499Y implements InterfaceC3204c {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2331i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f2332j;

    public /* synthetic */ C0499Y(long j4, int i4) {
        this.f2331i = i4;
        this.f2332j = j4;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f2331i) {
            case 0:
                InterfaceC1850d interfaceC1850d = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d, "$this$Canvas");
                float fM2739d = C1509f.m2739d(interfaceC1850d.mo3767c());
                float fM2737b = C1509f.m2737b(interfaceC1850d.mo3767c());
                float f = fM2739d * 0.22f;
                long jM5193e = AbstractC2686a.m5193e(0.0f, 0.0f);
                long jM2831k = AbstractC1541a.m2831k(f, fM2737b);
                long j4 = this.f2332j;
                InterfaceC1850d.m3757B(interfaceC1850d, j4, jM5193e, jM2831k, null, 120);
                C1565i c1565iM2964d = AbstractC1570n.m2964d();
                c1565iM2964d.m2954f(fM2739d, 0.0f);
                c1565iM2964d.m2953e(f + 2.0f, fM2737b / 2.0f);
                c1565iM2964d.m2953e(fM2739d, fM2737b);
                c1565iM2964d.m2951c();
                InterfaceC1850d.m3763m(interfaceC1850d, c1565iM2964d, j4, null, 60);
                break;
            default:
                InterfaceC1850d interfaceC1850d2 = (InterfaceC1850d) obj;
                AbstractC3284h.m5898e(interfaceC1850d2, "$this$Canvas");
                float fM2739d2 = C1509f.m2739d(interfaceC1850d2.mo3767c());
                float fM2737b2 = C1509f.m2737b(interfaceC1850d2.mo3767c());
                float f4 = fM2739d2 * 0.22f;
                C1565i c1565iM2964d2 = AbstractC1570n.m2964d();
                c1565iM2964d2.m2954f(0.0f, 0.0f);
                float f5 = fM2739d2 - f4;
                c1565iM2964d2.m2953e(f5 - 2.0f, fM2737b2 / 2.0f);
                c1565iM2964d2.m2953e(0.0f, fM2737b2);
                c1565iM2964d2.m2951c();
                long j5 = this.f2332j;
                InterfaceC1850d.m3763m(interfaceC1850d2, c1565iM2964d2, j5, null, 60);
                InterfaceC1850d.m3757B(interfaceC1850d2, j5, AbstractC2686a.m5193e(f5, 0.0f), AbstractC1541a.m2831k(f4, fM2737b2), null, 120);
                break;
        }
        return C2246m.f7694a;
    }
}
