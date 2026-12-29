package p217x;

import p035H.C0713d;
import p035H.C0741q;
import p087T.InterfaceC1364l;
import p152i3.C2246m;
import p156j3.AbstractC2362y;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: x.q */
/* JADX INFO: loaded from: classes.dex */
public final class C3324q extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC3202a f11238j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC1364l f11239k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C3330w f11240l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC3206e f11241m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3324q(InterfaceC3202a interfaceC3202a, InterfaceC1364l interfaceC1364l, C3330w c3330w, InterfaceC3206e interfaceC3206e, int i4) {
        super(2);
        this.f11238j = interfaceC3202a;
        this.f11239k = interfaceC1364l;
        this.f11240l = c3330w;
        this.f11241m = interfaceC3206e;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iM1379Q = C0713d.m1379Q(1);
        AbstractC2362y.m4632c(this.f11238j, this.f11239k, this.f11240l, this.f11241m, (C0741q) obj, iM1379Q);
        return C2246m.f7694a;
    }
}
