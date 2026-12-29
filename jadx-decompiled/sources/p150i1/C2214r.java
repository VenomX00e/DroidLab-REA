package p150i1;

import p137f3.C2125z;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: i1.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2214r extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f7629l;

    /* JADX INFO: renamed from: m */
    public int f7630m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2125z f7631n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2214r(C2125z c2125z, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f7631n = c2125z;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f7629l = obj;
        this.f7630m |= Integer.MIN_VALUE;
        return this.f7631n.mo1227i(null, this);
    }
}
