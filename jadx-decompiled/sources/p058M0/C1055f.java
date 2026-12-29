package p058M0;

import p045J0.EnumC0914j;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: M0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1055f extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1071v f3930j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC3202a f3931k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1075z f3932l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ String f3933m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ EnumC0914j f3934n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1055f(C1071v c1071v, InterfaceC3202a interfaceC3202a, C1075z c1075z, String str, EnumC0914j enumC0914j) {
        super(0);
        this.f3930j = c1071v;
        this.f3931k = interfaceC3202a;
        this.f3932l = c1075z;
        this.f3933m = str;
        this.f3934n = enumC0914j;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        this.f3930j.m1943i(this.f3931k, this.f3932l, this.f3933m, this.f3934n);
        return C2246m.f7694a;
    }
}
