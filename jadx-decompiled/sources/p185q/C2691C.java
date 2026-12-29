package p185q;

import p045J0.C0911g;
import p075Q.C1251h;
import p112a0.AbstractC1570n;
import p123c0.AbstractC1849c;
import p123c0.InterfaceC1850d;
import p152i3.C2246m;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p183p2.AbstractC2686a;
import p186q0.C2738C;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q.C */
/* JADX INFO: loaded from: classes.dex */
public final class C2691C extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9158j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f9159k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f9160l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f9161m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f9162n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2691C(Object obj, long j4, long j5, Object obj2, int i4) {
        super(1);
        this.f9158j = i4;
        this.f9161m = obj;
        this.f9159k = j4;
        this.f9160l = j5;
        this.f9162n = obj2;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f9158j) {
            case 0:
                AbstractC2623F abstractC2623F = (AbstractC2623F) obj;
                AbstractC2624G abstractC2624G = (AbstractC2624G) this.f9161m;
                long j4 = this.f9159k;
                long j5 = this.f9160l;
                C1251h c1251h = (C1251h) this.f9162n;
                abstractC2623F.getClass();
                long jM5192d = AbstractC2686a.m5192d(((int) (j4 >> 32)) + ((int) (j5 >> 32)), ((int) (j4 & 4294967295L)) + ((int) (j5 & 4294967295L)));
                AbstractC2623F.m5075a(abstractC2623F, abstractC2624G);
                abstractC2624G.mo5085T(C0911g.m1716c(jM5192d, abstractC2624G.f8989m), 0.0f, c1251h);
                break;
            default:
                C2738C c2738c = (C2738C) obj;
                c2738c.m5275b();
                InterfaceC1850d.m3758D(c2738c, (AbstractC1570n) this.f9161m, this.f9159k, this.f9160l, 0.0f, (AbstractC1849c) this.f9162n, 104);
                break;
        }
        return C2246m.f7694a;
    }
}
