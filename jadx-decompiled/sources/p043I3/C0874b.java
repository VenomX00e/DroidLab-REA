package p043I3;

import p038H3.InterfaceC0785r;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: I3.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0874b extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public InterfaceC0785r f3426l;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f3427m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0875c f3428n;

    /* JADX INFO: renamed from: o */
    public int f3429o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0874b(C0875c c0875c, AbstractC2666c abstractC2666c) {
        super(abstractC2666c);
        this.f3428n = c0875c;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f3427m = obj;
        this.f3429o |= Integer.MIN_VALUE;
        return this.f3428n.mo1672a(null, this);
    }
}
