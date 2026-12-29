package p177o0;

import p035H.AbstractC0747t;
import p152i3.C2246m;
import p186q0.C2736A;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: o0.M */
/* JADX INFO: loaded from: classes.dex */
public final class C2630M extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f8998j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2631N f8999k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2630M(C2631N c2631n, int i4) {
        super(2);
        this.f8998j = i4;
        this.f8999k = c2631n;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f8998j) {
            case 0:
                this.f8999k.m5093a().f9046j = (AbstractC0747t) obj2;
                break;
            case 1:
                C2736A c2736a = (C2736A) obj;
                C2651q c2651q = new C2651q(this.f8999k.m5093a(), (InterfaceC3206e) obj2);
                if (!AbstractC3284h.m5894a(c2736a.f9334w, c2651q)) {
                    c2736a.f9334w = c2651q;
                    c2736a.m5266z();
                }
                break;
            default:
                C2736A c2736a2 = (C2736A) obj;
                C2631N c2631n = this.f8999k;
                InterfaceC2634Q interfaceC2634Q = c2631n.f9000a;
                C2654t c2654t = c2736a2.f9311E;
                if (c2654t == null) {
                    c2654t = new C2654t(c2736a2, interfaceC2634Q);
                    c2736a2.f9311E = c2654t;
                }
                c2631n.f9001b = c2654t;
                c2631n.m5093a().m5117e();
                C2654t c2654tM5093a = c2631n.m5093a();
                if (c2654tM5093a.f9047k != interfaceC2634Q) {
                    c2654tM5093a.f9047k = interfaceC2634Q;
                    c2654tM5093a.m5118f(false);
                    C2736A.m5223P(c2654tM5093a.f9045i, false, 7);
                }
                break;
        }
        return C2246m.f7694a;
    }
}
