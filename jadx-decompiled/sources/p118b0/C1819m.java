package p118b0;

import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: b0.m */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1819m implements InterfaceC1815i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6366a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1823q f6367b;

    public /* synthetic */ C1819m(C1823q c1823q, int i4) {
        this.f6366a = i4;
        this.f6367b = c1823q;
    }

    @Override // p118b0.InterfaceC1815i
    /* JADX INFO: renamed from: b */
    public final double mo2245b(double d3) {
        switch (this.f6366a) {
            case 0:
                C1823q c1823q = this.f6367b;
                return AbstractC3457a.m6057n(c1823q.f6382k.mo2245b(d3), c1823q.f6376e, c1823q.f6377f);
            default:
                C1823q c1823q2 = this.f6367b;
                return c1823q2.f6385n.mo2245b(AbstractC3457a.m6057n(d3, c1823q2.f6376e, c1823q2.f6377f));
        }
    }
}
