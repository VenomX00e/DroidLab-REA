package p117b;

import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: b.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1801o extends AbstractC3285i implements InterfaceC3202a {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f6303j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1805s f6304k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1801o(C1805s c1805s, int i4) {
        super(0);
        this.f6303j = i4;
        this.f6304k = c1805s;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        switch (this.f6303j) {
            case 0:
                this.f6304k.m3687b();
                break;
            case 1:
                this.f6304k.m3686a();
                break;
            default:
                this.f6304k.m3687b();
                break;
        }
        return C2246m.f7694a;
    }
}
