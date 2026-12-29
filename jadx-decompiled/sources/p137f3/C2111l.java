package p137f3;

import p171m3.InterfaceC2542c;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: f3.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2111l extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f7304l;

    /* JADX INFO: renamed from: m */
    public int f7305m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2112m f7306n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2111l(C2112m c2112m, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f7306n = c2112m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f7304l = obj;
        this.f7305m |= Integer.MIN_VALUE;
        return this.f7306n.mo1227i(null, this);
    }
}
