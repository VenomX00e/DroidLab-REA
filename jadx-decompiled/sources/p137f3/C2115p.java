package p137f3;

import p043I3.C0888p;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: f3.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2115p extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f7318l;

    /* JADX INFO: renamed from: m */
    public int f7319m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0888p f7320n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2115p(C0888p c0888p, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f7320n = c0888p;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f7318l = obj;
        this.f7319m |= Integer.MIN_VALUE;
        return this.f7320n.mo1227i(null, this);
    }
}
