package p186q0;

import p152i3.C2246m;
import p177o0.AbstractC2623F;
import p191r0.C2974r;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q0.F */
/* JADX INFO: loaded from: classes.dex */
public final class C2741F extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C2744I f9353j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC2772f0 f9354k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f9355l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2741F(C2744I c2744i, InterfaceC2772f0 interfaceC2772f0, long j4) {
        super(0);
        this.f9353j = c2744i;
        this.f9354k = interfaceC2772f0;
        this.f9355l = j4;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        AbstractC2748M abstractC2748MMo5367E0;
        C2744I c2744i = this.f9353j;
        AbstractC2623F placementScope = null;
        if (AbstractC2739D.m5292p(c2744i.f9400a)) {
            AbstractC2760Z abstractC2760Z = c2744i.m5321a().f9493u;
            if (abstractC2760Z != null) {
                placementScope = abstractC2760Z.f9429p;
            }
        } else {
            AbstractC2760Z abstractC2760Z2 = c2744i.m5321a().f9493u;
            if (abstractC2760Z2 != null && (abstractC2748MMo5367E0 = abstractC2760Z2.mo5367E0()) != null) {
                placementScope = abstractC2748MMo5367E0.f9429p;
            }
        }
        if (placementScope == null) {
            placementScope = ((C2974r) this.f9354k).getPlacementScope();
        }
        AbstractC2748M abstractC2748MMo5367E1 = c2744i.m5321a().mo5367E0();
        AbstractC3284h.m5895b(abstractC2748MMo5367E1);
        AbstractC2623F.m5077e(placementScope, abstractC2748MMo5367E1, this.f9355l);
        return C2246m.f7694a;
    }
}
