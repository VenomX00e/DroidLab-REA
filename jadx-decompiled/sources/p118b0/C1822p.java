package p118b0;

import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: b0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C1822p extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f6372j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1823q f6373k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1822p(C1823q c1823q, int i4) {
        super(1);
        this.f6372j = i4;
        this.f6373k = c1823q;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f6372j) {
            case 0:
                double dDoubleValue = ((Number) obj).doubleValue();
                C1823q c1823q = this.f6373k;
                return Double.valueOf(c1823q.f6385n.mo2245b(AbstractC3457a.m6057n(dDoubleValue, c1823q.f6376e, c1823q.f6377f)));
            default:
                double dDoubleValue2 = ((Number) obj).doubleValue();
                C1823q c1823q2 = this.f6373k;
                return Double.valueOf(AbstractC3457a.m6057n(c1823q2.f6382k.mo2245b(dDoubleValue2), c1823q2.f6376e, c1823q2.f6377f));
        }
    }
}
