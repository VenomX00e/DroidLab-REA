package p043I3;

import p003A2.C0020c;
import p048J3.C0957t;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: I3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0873a extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public C0957t f3422l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f3423m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0020c f3424n;

    /* JADX INFO: renamed from: o */
    public int f3425o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0873a(C0020c c0020c, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f3424n = c0020c;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f3423m = obj;
        this.f3425o |= Integer.MIN_VALUE;
        return this.f3424n.mo27q(null, this);
    }
}
