package androidx.compose.foundation;

import p035H.C0709b1;
import p035H.C0733m;
import p035H.C0741q;
import p087T.InterfaceC1364l;
import p195s.AbstractC3023Q;
import p195s.C3007A;
import p207v.C3182g;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3207f;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: androidx.compose.foundation.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1652c extends AbstractC3285i implements InterfaceC3207f {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3007A f5760j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC3202a f5761k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1652c(C3007A c3007a, InterfaceC3202a interfaceC3202a) {
        super(3);
        this.f5760j = c3007a;
        this.f5761k = interfaceC3202a;
    }

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        C0741q c0741q = (C0741q) obj2;
        ((Number) obj3).intValue();
        c0741q.m1446S(-1525724089);
        Object objM1438J = c0741q.m1438J();
        if (objM1438J == C0733m.f2959a) {
            objM1438J = new C3182g();
            c0741q.m1457b0(objM1438J);
        }
        C3182g c3182g = (C3182g) objM1438J;
        C0709b1 c0709b1 = AbstractC3023Q.f10375a;
        InterfaceC1364l interfaceC1364lMo2415d = new IndicationModifierElement(c3182g, this.f5760j).mo2415d(new ClickableElement(c3182g, null, this.f5761k));
        c0741q.m1476r(false);
        return interfaceC1364lMo2415d;
    }
}
