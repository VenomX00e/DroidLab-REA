package androidx.compose.foundation;

import p035H.C0733m;
import p035H.C0741q;
import p087T.C1359g;
import p087T.InterfaceC1364l;
import p195s.AbstractC3023Q;
import p195s.C3007A;
import p207v.C3182g;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3207f;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: androidx.compose.foundation.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1651b extends AbstractC3285i implements InterfaceC3207f {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC3202a f5759j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1651b(InterfaceC3202a interfaceC3202a) {
        super(3);
        this.f5759j = interfaceC3202a;
    }

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        C3182g c3182g;
        InterfaceC1364l c1359g;
        InterfaceC1364l interfaceC1364lMo2415d;
        C0741q c0741q = (C0741q) obj2;
        ((Number) obj3).intValue();
        c0741q.m1446S(-756081143);
        C3007A c3007a = (C3007A) c0741q.m1470l(AbstractC3023Q.f10375a);
        if (c3007a != null) {
            c0741q.m1446S(617140216);
            c0741q.m1476r(false);
            c3182g = null;
        } else {
            c0741q.m1446S(617248189);
            Object objM1438J = c0741q.m1438J();
            if (objM1438J == C0733m.f2959a) {
                objM1438J = new C3182g();
                c0741q.m1457b0(objM1438J);
            }
            c3182g = (C3182g) objM1438J;
            c0741q.m1476r(false);
        }
        InterfaceC3202a interfaceC3202a = this.f5759j;
        if (c3007a != null) {
            interfaceC1364lMo2415d = new ClickableElement(c3182g, c3007a, interfaceC3202a);
        } else {
            if (c3007a == null) {
                c1359g = new ClickableElement(c3182g, null, interfaceC3202a);
            } else if (c3182g != null) {
                interfaceC1364lMo2415d = new IndicationModifierElement(c3182g, c3007a).mo2415d(new ClickableElement(c3182g, null, interfaceC3202a));
            } else {
                c1359g = new C1359g(new C1652c(c3007a, interfaceC3202a));
            }
            interfaceC1364lMo2415d = c1359g;
        }
        c0741q.m1476r(false);
        return interfaceC1364lMo2415d;
    }
}
