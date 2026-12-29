package p199t;

import p152i3.C2246m;
import p190r.C2874n;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.A0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3068A0 extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C3070B0 f10525j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f10526k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC3204c f10527l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3068A0(C3070B0 c3070b0, float f, InterfaceC3204c interfaceC3204c) {
        super(1);
        this.f10525j = c3070b0;
        this.f10526k = f;
        this.f10527l = interfaceC3204c;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        C3070B0 c3070b0 = this.f10525j;
        if (c3070b0.f10532b == Long.MIN_VALUE) {
            c3070b0.f10532b = jLongValue;
        }
        float f = c3070b0.f10535e;
        C2874n c2874n = new C2874n(f);
        float f4 = this.f10526k;
        C2874n c2874n2 = C3070B0.f10530f;
        long jMo975g = f4 == 0.0f ? c3070b0.f10531a.mo975g(new C2874n(f), c2874n2, c3070b0.f10533c) : AbstractC3457a.m6022Q((jLongValue - c3070b0.f10532b) / f4);
        float f5 = ((C2874n) c3070b0.f10531a.mo972c(jMo975g, c2874n, c2874n2, c3070b0.f10533c)).f9846a;
        c3070b0.f10533c = (C2874n) c3070b0.f10531a.mo974e(jMo975g, c2874n, c2874n2, c3070b0.f10533c);
        c3070b0.f10532b = jLongValue;
        float f6 = c3070b0.f10535e - f5;
        c3070b0.f10535e = f5;
        this.f10527l.mo64h(Float.valueOf(f6));
        return C2246m.f7694a;
    }
}
