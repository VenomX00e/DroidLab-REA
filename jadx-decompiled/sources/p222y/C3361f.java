package p222y;

import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: y.f */
/* JADX INFO: loaded from: classes.dex */
public final class C3361f extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11352j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3359d f11353k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3361f(C3359d c3359d, int i4) {
        super(0);
        this.f11352j = i4;
        this.f11353k = c3359d;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f11352j) {
            case 0:
                break;
        }
        return Integer.valueOf(this.f11353k.mo5940i());
    }
}
