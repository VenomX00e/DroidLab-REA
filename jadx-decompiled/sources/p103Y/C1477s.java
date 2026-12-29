package p103Y;

import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: Y.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1477s extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f5154j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1475q f5155k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1477s(C1475q c1475q, int i4) {
        super(0);
        this.f5154j = i4;
        this.f5155k = c1475q;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f5154j) {
            case 0:
                this.f5155k.m2600C0();
                break;
            default:
                C1475q c1475q = this.f5155k;
                if (c1475q.f4902i.f4914u) {
                    AbstractC1461c.m2556A(c1475q);
                }
                break;
        }
        return C2246m.f7694a;
    }
}
