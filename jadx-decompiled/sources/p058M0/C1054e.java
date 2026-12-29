package p058M0;

import p045J0.EnumC0914j;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: M0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1054e extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1071v f3925j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC3202a f3926k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1075z f3927l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ String f3928m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ EnumC0914j f3929n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1054e(C1071v c1071v, InterfaceC3202a interfaceC3202a, C1075z c1075z, String str, EnumC0914j enumC0914j) {
        super(1);
        this.f3925j = c1071v;
        this.f3926k = interfaceC3202a;
        this.f3927l = c1075z;
        this.f3928m = str;
        this.f3929n = enumC0914j;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C1071v c1071v = this.f3925j;
        c1071v.f3983v.addView(c1071v, c1071v.f3984w);
        c1071v.m1943i(this.f3926k, this.f3927l, this.f3928m, this.f3929n);
        return new C1053d(0, c1071v);
    }
}
