package p185q;

import p152i3.C2246m;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2719j extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC2624G[] f9254j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f9255k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f9256l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2719j(AbstractC2624G[] abstractC2624GArr, C2720k c2720k, int i4, int i5) {
        super(1);
        this.f9254j = abstractC2624GArr;
        this.f9255k = i4;
        this.f9256l = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        AbstractC2623F abstractC2623F = (AbstractC2623F) obj;
        for (AbstractC2624G abstractC2624G : this.f9254j) {
            if (abstractC2624G != null) {
                long jM6040e = AbstractC3457a.m6040e(abstractC2624G.f8985i, abstractC2624G.f8986j);
                long jM6040e2 = AbstractC3457a.m6040e(this.f9255k, this.f9256l);
                float f = 1;
                long jM5192d = AbstractC2686a.m5192d(Math.round((f - 1.0f) * ((((int) (jM6040e2 >> 32)) - ((int) (jM6040e >> 32))) / 2.0f)), Math.round((f - 1.0f) * ((((int) (jM6040e2 & 4294967295L)) - ((int) (jM6040e & 4294967295L))) / 2.0f)));
                AbstractC2623F.m5076d(abstractC2623F, abstractC2624G, (int) (jM5192d >> 32), (int) (jM5192d & 4294967295L));
            }
        }
        return C2246m.f7694a;
    }
}
