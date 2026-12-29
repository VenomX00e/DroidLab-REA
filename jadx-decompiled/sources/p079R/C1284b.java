package p079R;

import p045J0.C0911g;
import p045J0.C0913i;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: R.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1284b extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f4660j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC3204c f4661k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1284b(InterfaceC3204c interfaceC3204c, int i4) {
        super(1);
        this.f4660j = i4;
        this.f4661k = interfaceC3204c;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        int i4;
        switch (this.f4660j) {
            case 0:
                C1295m c1295m = (C1295m) obj;
                synchronized (AbstractC1298p.f4705b) {
                    i4 = AbstractC1298p.f4707d;
                    AbstractC1298p.f4707d = i4 + 1;
                }
                return new C1289g(i4, c1295m, this.f4661k);
            case 1:
                return new C0911g(AbstractC2686a.m5192d(0, ((Number) this.f4661k.mo64h(Integer.valueOf((int) (((C0913i) obj).f3545a & 4294967295L)))).intValue()));
            default:
                return new C0911g(AbstractC2686a.m5192d(0, ((Number) this.f4661k.mo64h(Integer.valueOf((int) (((C0913i) obj).f3545a & 4294967295L)))).intValue()));
        }
    }
}
