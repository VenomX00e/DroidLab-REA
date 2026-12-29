package p058M0;

import androidx.compose.animation.AbstractC1648a;
import p035H.C0713d;
import p035H.C0741q;
import p071P.C1192b;
import p152i3.C2246m;
import p185q.C2695G;
import p185q.C2696H;
import p190r.C2861g0;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: M0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1061l extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3948j = 0;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1192b f3949k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f3950l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f3951m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f3952n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f3953o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1061l(InterfaceC1074y interfaceC1074y, InterfaceC3202a interfaceC3202a, C1075z c1075z, C1192b c1192b, int i4) {
        super(2);
        this.f3951m = interfaceC1074y;
        this.f3952n = interfaceC3202a;
        this.f3953o = c1075z;
        this.f3949k = c1192b;
        this.f3950l = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f3948j) {
            case 0:
                ((Number) obj2).intValue();
                InterfaceC1074y interfaceC1074y = (InterfaceC1074y) this.f3951m;
                InterfaceC3202a interfaceC3202a = (InterfaceC3202a) this.f3952n;
                C1075z c1075z = (C1075z) this.f3953o;
                AbstractC1065p.m1932a(interfaceC1074y, interfaceC3202a, c1075z, this.f3949k, (C0741q) obj, C0713d.m1379Q(this.f3950l | 1));
                break;
            default:
                ((Number) obj2).intValue();
                C2861g0 c2861g0 = (C2861g0) this.f3951m;
                C2695G c2695g = (C2695G) this.f3952n;
                C2696H c2696h = (C2696H) this.f3953o;
                AbstractC1648a.m3272c(c2861g0, c2695g, c2696h, this.f3949k, (C0741q) obj, C0713d.m1379Q(this.f3950l | 1));
                break;
        }
        return C2246m.f7694a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1061l(C2861g0 c2861g0, C2695G c2695g, C2696H c2696h, C1192b c1192b, int i4) {
        super(2);
        this.f3951m = c2861g0;
        this.f3952n = c2695g;
        this.f3953o = c2696h;
        this.f3949k = c1192b;
        this.f3950l = i4;
    }
}
