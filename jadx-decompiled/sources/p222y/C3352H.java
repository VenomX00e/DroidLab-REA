package p222y;

import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: y.H */
/* JADX INFO: loaded from: classes.dex */
public final class C3352H extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11321j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC3202a f11322k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3352H(int i4, InterfaceC3202a interfaceC3202a) {
        super(0);
        this.f11321j = i4;
        this.f11322k = interfaceC3202a;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        return new C3359d(this.f11321j, 0.0f, this.f11322k);
    }
}
