package p185q;

import p045J0.C0911g;
import p045J0.EnumC0914j;
import p152i3.C2246m;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2747L;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.P */
/* JADX INFO: loaded from: classes.dex */
public final class C2704P extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f9196j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f9197k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f9198l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ AbstractC2747L f9199m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC2624G f9200n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2704P(C2705Q c2705q, long j4, int i4, int i5, AbstractC2747L abstractC2747L, AbstractC2624G abstractC2624G) {
        super(1);
        this.f9196j = j4;
        this.f9197k = i4;
        this.f9198l = i5;
        this.f9199m = abstractC2747L;
        this.f9200n = abstractC2624G;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        AbstractC2623F abstractC2623F = (AbstractC2623F) obj;
        long jM6040e = AbstractC3457a.m6040e(this.f9197k, this.f9198l);
        EnumC0914j layoutDirection = this.f9199m.getLayoutDirection();
        long j4 = this.f9196j;
        float f = (((int) (jM6040e >> 32)) - ((int) (j4 >> 32))) / 2.0f;
        float f4 = (((int) (jM6040e & 4294967295L)) - ((int) (j4 & 4294967295L))) / 2.0f;
        EnumC0914j enumC0914j = EnumC0914j.f3546i;
        float f5 = 1;
        long jM5192d = AbstractC2686a.m5192d(Math.round(((layoutDirection == enumC0914j ? -1.0f : (-1) * (-1.0f)) + f5) * f), Math.round((f5 - 1.0f) * f4));
        EnumC0914j enumC0914jMo5081b = abstractC2623F.mo5081b();
        AbstractC2624G abstractC2624G = this.f9200n;
        if (enumC0914jMo5081b == enumC0914j || abstractC2623F.mo5082c() == 0) {
            AbstractC2623F.m5075a(abstractC2623F, abstractC2624G);
            abstractC2624G.mo5085T(C0911g.m1716c(jM5192d, abstractC2624G.f8989m), 0.0f, null);
        } else {
            long jM5192d2 = AbstractC2686a.m5192d((abstractC2623F.mo5082c() - abstractC2624G.f8985i) - ((int) (jM5192d >> 32)), (int) (jM5192d & 4294967295L));
            AbstractC2623F.m5075a(abstractC2623F, abstractC2624G);
            abstractC2624G.mo5085T(C0911g.m1716c(jM5192d2, abstractC2624G.f8989m), 0.0f, null);
        }
        return C2246m.f7694a;
    }
}
