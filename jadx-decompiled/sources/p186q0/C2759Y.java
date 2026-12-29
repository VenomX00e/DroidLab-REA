package p186q0;

import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q0.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C2759Y extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9474j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ AbstractC2760Z f9475k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2759Y(AbstractC2760Z abstractC2760Z, int i4) {
        super(0);
        this.f9474j = i4;
        this.f9475k = abstractC2760Z;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f9474j) {
            case 0:
                AbstractC2760Z abstractC2760Z = this.f9475k.f9493u;
                if (abstractC2760Z != null) {
                    abstractC2760Z.m5375M0();
                }
                return C2246m.f7694a;
            default:
                AbstractC2760Z abstractC2760Z2 = this.f9475k;
                if (!abstractC2760Z2.mo5369G0().f4914u) {
                    abstractC2760Z2 = null;
                }
                if (abstractC2760Z2 != null) {
                    return AbstractC3457a.m6046h(0L, AbstractC3457a.m6027V(abstractC2760Z2.f8987k));
                }
                return null;
        }
    }
}
