package p137f3;

import p171m3.InterfaceC2542c;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: f3.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2117r extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f7326l;

    /* JADX INFO: renamed from: m */
    public int f7327m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2112m f7328n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2117r(C2112m c2112m, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f7328n = c2112m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f7326l = obj;
        this.f7327m |= Integer.MIN_VALUE;
        return this.f7328n.mo1227i(null, this);
    }
}
