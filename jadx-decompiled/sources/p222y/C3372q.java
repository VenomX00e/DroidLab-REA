package p222y;

import p014C3.InterfaceC0144e;
import p053K3.C0983c;
import p152i3.C2246m;
import p211v3.InterfaceC3204c;
import p213w0.AbstractC3247h;
import p213w0.AbstractC3258s;
import p213w0.C3240a;
import p213w0.C3248i;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: y.q */
/* JADX INFO: loaded from: classes.dex */
public final class C3372q extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f11399j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3359d f11400k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0983c f11401l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3372q(boolean z4, C3359d c3359d, C0983c c0983c) {
        super(1);
        this.f11399j = z4;
        this.f11400k = c3359d;
        this.f11401l = c0983c;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C3248i c3248i = (C3248i) obj;
        boolean z4 = this.f11399j;
        C0983c c0983c = this.f11401l;
        C3359d c3359d = this.f11400k;
        if (z4) {
            C3371p c3371p = new C3371p(c3359d, c0983c, 0);
            InterfaceC0144e[] interfaceC0144eArr = AbstractC3258s.f11091a;
            c3248i.m5836d(AbstractC3247h.f11026v, new C3240a(null, c3371p));
            c3248i.m5836d(AbstractC3247h.f11028x, new C3240a(null, new C3371p(c3359d, c0983c, 1)));
        } else {
            C3371p c3371p2 = new C3371p(c3359d, c0983c, 2);
            InterfaceC0144e[] interfaceC0144eArr2 = AbstractC3258s.f11091a;
            c3248i.m5836d(AbstractC3247h.f11027w, new C3240a(null, c3371p2));
            c3248i.m5836d(AbstractC3247h.f11029y, new C3240a(null, new C3371p(c3359d, c0983c, 3)));
        }
        return C2246m.f7694a;
    }
}
