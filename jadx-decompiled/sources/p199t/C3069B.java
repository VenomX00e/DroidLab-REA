package p199t;

import p035H.C0709b1;
import p038H3.C0770c;
import p045J0.InterfaceC0906b;
import p152i3.C2246m;
import p158k0.C2396o;
import p186q0.AbstractC2739D;
import p190r.C2887w;
import p191r0.AbstractC2943b0;
import p195s.InterfaceC3035b0;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: t.B */
/* JADX INFO: loaded from: classes.dex */
public final class C3069B extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10528j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3107g0 f10529k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3069B(C3107g0 c3107g0, int i4) {
        super(0);
        this.f10528j = i4;
        this.f10529k = c3107g0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        boolean z4;
        switch (this.f10528j) {
            case 0:
                C0770c c0770c = this.f10529k.f10639B;
                if (c0770c != null) {
                    c0770c.mo1552q(C3124p.f10726a);
                }
                return C2246m.f7694a;
            case 1:
                C3121n0 c3121n0 = this.f10529k.f10648K;
                if (!c3121n0.f10716a.f11297j.m2241g()) {
                    InterfaceC3035b0 interfaceC3035b0 = c3121n0.f10717b;
                    z4 = interfaceC3035b0 != null ? interfaceC3035b0.mo5726a() : false;
                }
                return Boolean.valueOf(!z4);
            default:
                C0709b1 c0709b1 = AbstractC2943b0.f10075f;
                C3107g0 c3107g0 = this.f10529k;
                c3107g0.f10647J.f5312j = new C2887w(new C2396o((InterfaceC0906b) AbstractC2739D.m5285i(c3107g0, c0709b1)));
                return C2246m.f7694a;
        }
    }
}
