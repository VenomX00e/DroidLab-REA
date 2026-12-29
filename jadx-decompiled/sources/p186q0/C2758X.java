package p186q0;

import p087T.AbstractC1363k;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q0.X */
/* JADX INFO: loaded from: classes.dex */
public final class C2758X extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9465j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ AbstractC2760Z f9466k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AbstractC1363k f9467l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C2756V f9468m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ long f9469n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2789o f9470o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f9471p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f9472q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ float f9473r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2758X(AbstractC2760Z abstractC2760Z, AbstractC1363k abstractC1363k, C2756V c2756v, long j4, C2789o c2789o, boolean z4, boolean z5, float f, int i4) {
        super(0);
        this.f9465j = i4;
        this.f9466k = abstractC2760Z;
        this.f9467l = abstractC1363k;
        this.f9468m = c2756v;
        this.f9469n = j4;
        this.f9470o = c2789o;
        this.f9471p = z4;
        this.f9472q = z5;
        this.f9473r = f;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f9465j) {
            case 0:
                AbstractC1363k abstractC1363kM5281e = AbstractC2739D.m5281e(this.f9467l, this.f9468m.m5362a());
                AbstractC2760Z abstractC2760Z = this.f9466k;
                C2756V c2756v = this.f9468m;
                long j4 = this.f9469n;
                C2789o c2789o = this.f9470o;
                boolean z4 = this.f9471p;
                boolean z5 = this.f9472q;
                if (abstractC1363kM5281e == null) {
                    abstractC2760Z.mo5374L0(c2756v, j4, c2789o, z4, z5);
                } else {
                    float f = this.f9473r;
                    c2789o.m5427c(abstractC1363kM5281e, f, z5, new C2758X(abstractC2760Z, abstractC1363kM5281e, c2756v, j4, c2789o, z4, z5, f, 0));
                }
                break;
            default:
                this.f9466k.m5386X0(AbstractC2739D.m5281e(this.f9467l, this.f9468m.m5362a()), this.f9468m, this.f9469n, this.f9470o, this.f9471p, this.f9472q, this.f9473r);
                break;
        }
        return C2246m.f7694a;
    }
}
