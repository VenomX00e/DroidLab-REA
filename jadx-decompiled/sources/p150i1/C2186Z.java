package p150i1;

import p023E2.C0417j;
import p065N3.InterfaceC1110a;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: i1.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C2186Z extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public C0417j f7551l;

    /* JADX INFO: renamed from: m */
    public InterfaceC1110a f7552m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f7553n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0417j f7554o;

    /* JADX INFO: renamed from: p */
    public int f7555p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2186Z(C0417j c0417j, AbstractC2666c abstractC2666c) {
        super(abstractC2666c);
        this.f7554o = c0417j;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f7553n = obj;
        this.f7555p |= Integer.MIN_VALUE;
        return this.f7554o.m981m(this);
    }
}
