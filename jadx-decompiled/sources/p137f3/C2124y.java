package p137f3;

import p171m3.InterfaceC2542c;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: f3.y */
/* JADX INFO: loaded from: classes.dex */
public final class C2124y extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f7356l;

    /* JADX INFO: renamed from: m */
    public int f7357m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2125z f7358n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2124y(C2125z c2125z, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f7358n = c2125z;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f7356l = obj;
        this.f7357m |= Integer.MIN_VALUE;
        return this.f7358n.mo1227i(null, this);
    }
}
