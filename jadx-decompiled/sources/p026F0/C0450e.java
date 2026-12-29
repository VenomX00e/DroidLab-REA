package p026F0;

import p112a0.AbstractC1550I;
import p112a0.AbstractC1570n;
import p152i3.C2246m;
import p186q0.AbstractC2748M;
import p186q0.C2744I;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: F0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0450e extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f2154j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f2155k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f2156l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0450e(Object obj, long j4, int i4) {
        super(0);
        this.f2154j = i4;
        this.f2156l = obj;
        this.f2155k = j4;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f2154j) {
            case 0:
                return ((AbstractC1550I) ((AbstractC1570n) this.f2156l)).mo2857x(this.f2155k);
            default:
                AbstractC2748M abstractC2748MMo5367E0 = ((C2744I) this.f2156l).m5321a().mo5367E0();
                AbstractC3284h.m5895b(abstractC2748MMo5367E0);
                abstractC2748MMo5367E0.mo5123d(this.f2155k);
                return C2246m.f7694a;
        }
    }
}
