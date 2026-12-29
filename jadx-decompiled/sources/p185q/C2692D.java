package p185q;

import p002A1.C0017c;
import p045J0.C0911g;
import p045J0.C0913i;
import p152i3.C2246m;
import p159k1.C2412i;
import p177o0.AbstractC2623F;
import p177o0.AbstractC2624G;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: q.D */
/* JADX INFO: loaded from: classes.dex */
public final class C2692D extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9163j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9164k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f9165l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2692D(C2724o c2724o, AbstractC2624G abstractC2624G, long j4) {
        super(1);
        this.f9163j = 3;
        this.f9164k = abstractC2624G;
        this.f9165l = j4;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [v3.c, w3.i] */
    /* JADX WARN: Type inference failed for: r1v12, types: [v3.c, w3.i] */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        int iOrdinal;
        switch (this.f9163j) {
            case 0:
                C2694F c2694f = (C2694F) this.f9164k;
                int iOrdinal2 = ((EnumC2732w) obj).ordinal();
                if (iOrdinal2 != 0 && iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        throw new C0017c();
                    }
                    C2709V c2709v = c2694f.f9168A.f9184a;
                }
                return new C0913i(this.f9165l);
            case 1:
                EnumC2732w enumC2732w = (EnumC2732w) obj;
                C2694F c2694f2 = (C2694F) this.f9164k;
                if (c2694f2.f9172E != null && c2694f2.m5215C0() != null && !AbstractC3284h.m5894a(c2694f2.f9172E, c2694f2.m5215C0()) && (iOrdinal = enumC2732w.ordinal()) != 0 && iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new C0017c();
                    }
                    C2709V c2709v2 = c2694f2.f9168A.f9184a;
                }
                return new C0911g(0L);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                EnumC2732w enumC2732w2 = (EnumC2732w) obj;
                C2694F c2694f3 = (C2694F) this.f9164k;
                C2707T c2707t = c2694f3.f9179z.f9181a.f9211b;
                long j4 = this.f9165l;
                long j5 = 0;
                long j6 = c2707t != null ? ((C0911g) c2707t.f9207a.mo64h(new C0913i(j4))).f3539a : 0L;
                C2707T c2707t2 = c2694f3.f9168A.f9184a.f9211b;
                long j7 = c2707t2 != null ? ((C0911g) c2707t2.f9207a.mo64h(new C0913i(j4))).f3539a : 0L;
                int iOrdinal3 = enumC2732w2.ordinal();
                if (iOrdinal3 == 0) {
                    j5 = j6;
                } else if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        throw new C0017c();
                    }
                    j5 = j7;
                }
                return new C0911g(j5);
            default:
                AbstractC2624G abstractC2624G = (AbstractC2624G) this.f9164k;
                long jM6040e = AbstractC3457a.m6040e(abstractC2624G.f8985i, abstractC2624G.f8986j);
                long j8 = this.f9165l;
                float f = 1;
                AbstractC2623F.m5077e((AbstractC2623F) obj, abstractC2624G, AbstractC2686a.m5192d(Math.round((f - 1.0f) * ((((int) (j8 >> 32)) - ((int) (jM6040e >> 32))) / 2.0f)), Math.round((f - 1.0f) * ((((int) (j8 & 4294967295L)) - ((int) (jM6040e & 4294967295L))) / 2.0f))));
                return C2246m.f7694a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2692D(C2694F c2694f, long j4, int i4) {
        super(1);
        this.f9163j = i4;
        this.f9164k = c2694f;
        this.f9165l = j4;
    }
}
