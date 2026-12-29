package p217x;

import p035H.C0724h0;
import p199t.EnumC3080L;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;
import p222y.AbstractC3353I;
import p222y.C3359d;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: x.y */
/* JADX INFO: loaded from: classes.dex */
public final class C3332y extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11258j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3300B f11259k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3332y(C3300B c3300b, int i4) {
        super(0);
        this.f11258j = i4;
        this.f11259k = c3300b;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f11258j) {
            case 0:
                C3300B c3300b = this.f11259k;
                C3359d c3359d = c3300b.f11171w.f11365a;
                int iM5954a = (int) (c3359d.m5939h().f11422e == EnumC3080L.f10571i ? c3359d.m5939h().m5954a() & 4294967295L : c3359d.m5939h().m5954a() >> 32);
                C3359d c3359d2 = c3300b.f11171w.f11365a;
                return Float.valueOf(iM5954a - ((-c3359d2.m5939h().f11423f) + c3359d2.m5939h().f11421d));
            case 1:
                C3359d c3359d3 = this.f11259k.f11171w.f11365a;
                return Float.valueOf(AbstractC3457a.m6022Q(((C0724h0) c3359d3.f11290c.f4259d).m1410g() * c3359d3.m5942k()) + (((long) c3359d3.m5938g()) * ((long) c3359d3.m5942k())));
            default:
                C3359d c3359d4 = this.f11259k.f11171w.f11365a;
                return Float.valueOf(AbstractC3353I.m5947a(c3359d4.m5939h(), c3359d4.mo5940i()));
        }
    }
}
