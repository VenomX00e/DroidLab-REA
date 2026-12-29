package p154j0;

import p008B2.C0039g;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: j0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2311b extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f8027l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0039g f8028m;

    /* JADX INFO: renamed from: n */
    public int f8029n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2311b(C0039g c0039g, AbstractC2666c abstractC2666c) {
        super(abstractC2666c);
        this.f8028m = c0039g;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f8027l = obj;
        this.f8029n |= Integer.MIN_VALUE;
        return this.f8028m.m125y(0L, 0L, this);
    }
}
