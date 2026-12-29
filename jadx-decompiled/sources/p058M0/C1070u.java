package p058M0;

import p045J0.C0911g;
import p045J0.C0912h;
import p045J0.EnumC0914j;
import p087T.C1356d;
import p152i3.C2246m;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;
import p216w3.C3294r;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: M0.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1070u extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3294r f3965j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1071v f3966k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0912h f3967l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ long f3968m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1070u(C3294r c3294r, C1071v c1071v, C0912h c0912h, long j4, long j5) {
        super(0);
        this.f3965j = c3294r;
        this.f3966k = c1071v;
        this.f3967l = c0912h;
        this.f3968m = j5;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        C1071v c1071v = this.f3966k;
        InterfaceC1074y positionProvider = c1071v.getPositionProvider();
        EnumC0914j parentLayoutDirection = c1071v.getParentLayoutDirection();
        C1050a c1050a = (C1050a) positionProvider;
        C1356d c1356d = c1050a.f3913a;
        C0912h c0912h = this.f3967l;
        int i4 = c0912h.f3543c;
        int i5 = c0912h.f3541a;
        int i6 = c0912h.f3544d;
        int i7 = c0912h.f3542b;
        long jM2412a = c1356d.m2412a(0L, AbstractC3457a.m6040e(i4 - i5, i6 - i7), parentLayoutDirection);
        long jM2412a2 = c1356d.m2412a(0L, this.f3968m, parentLayoutDirection);
        long j4 = (((long) (-((int) (jM2412a2 & 4294967295L)))) & 4294967295L) | (((long) (-((int) (jM2412a2 >> 32)))) << 32);
        long j5 = c1050a.f3914b;
        this.f3965j.f11163i = C0911g.m1716c(C0911g.m1716c(C0911g.m1716c(AbstractC2686a.m5192d(i5, i7), jM2412a), j4), AbstractC2686a.m5192d(((int) (j5 >> 32)) * (parentLayoutDirection == EnumC0914j.f3546i ? 1 : -1), (int) (j5 & 4294967295L)));
        return C2246m.f7694a;
    }
}
