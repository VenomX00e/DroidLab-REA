package p185q;

import p112a0.C1549H;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q.A */
/* JADX INFO: loaded from: classes.dex */
public final class C2689A extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f9152j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC3202a f9153k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2689A(boolean z4, InterfaceC3202a interfaceC3202a) {
        super(1);
        this.f9152j = z4;
        this.f9153k = interfaceC3202a;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C1549H c1549h = (C1549H) obj;
        boolean z4 = !this.f9152j && ((Boolean) this.f9153k.mo135a()).booleanValue();
        if (c1549h.f5350s != z4) {
            c1549h.f5340i |= 16384;
            c1549h.f5350s = z4;
        }
        return C2246m.f7694a;
    }
}
