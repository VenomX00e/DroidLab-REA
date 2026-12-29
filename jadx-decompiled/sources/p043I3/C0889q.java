package p043I3;

import p011C0.C0072s;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: I3.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0889q extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f3472l;

    /* JADX INFO: renamed from: m */
    public int f3473m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0072s f3474n;

    /* JADX INFO: renamed from: o */
    public C0877e f3475o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0889q(C0072s c0072s, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f3474n = c0072s;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f3472l = obj;
        this.f3473m |= Integer.MIN_VALUE;
        return this.f3474n.mo27q(null, this);
    }
}
