package p137f3;

import p171m3.InterfaceC2542c;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: f3.x */
/* JADX INFO: loaded from: classes.dex */
public final class C2123x extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f7353l;

    /* JADX INFO: renamed from: m */
    public int f7354m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2112m f7355n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2123x(C2112m c2112m, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f7355n = c2112m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f7353l = obj;
        this.f7354m |= Integer.MIN_VALUE;
        return this.f7355n.mo1227i(null, this);
    }
}
