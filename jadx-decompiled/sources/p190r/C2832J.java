package p190r;

import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: r.J */
/* JADX INFO: loaded from: classes.dex */
public final class C2832J extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Float f9658j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C2827E f9659k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Float f9660l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C2826D f9661m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2832J(Float f, C2827E c2827e, Float f4, C2826D c2826d) {
        super(0);
        this.f9658j = f;
        this.f9659k = c2827e;
        this.f9660l = f4;
        this.f9661m = c2826d;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        C2827E c2827e = this.f9659k;
        Float f = c2827e.f9635i;
        Float f4 = this.f9658j;
        boolean zEquals = f4.equals(f);
        Float f5 = this.f9660l;
        if (!zEquals || !f5.equals(c2827e.f9636j)) {
            c2827e.f9635i = f4;
            c2827e.f9636j = f5;
            c2827e.f9638l = new C2845X(this.f9661m, AbstractC2873m0.f9837a, f4, f5, null);
            c2827e.f9642p.f9655b.setValue(Boolean.TRUE);
            c2827e.f9639m = false;
            c2827e.f9640n = true;
        }
        return C2246m.f7694a;
    }
}
