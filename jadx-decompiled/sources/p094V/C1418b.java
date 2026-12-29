package p094V;

import p038H3.C0769b;
import p179o3.AbstractC2666c;

/* JADX INFO: renamed from: V.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1418b extends AbstractC2666c {

    /* JADX INFO: renamed from: l */
    public ViewOnAttachStateChangeListenerC1419c f5024l;

    /* JADX INFO: renamed from: m */
    public C0769b f5025m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f5026n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC1419c f5027o;

    /* JADX INFO: renamed from: p */
    public int f5028p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1418b(ViewOnAttachStateChangeListenerC1419c viewOnAttachStateChangeListenerC1419c, AbstractC2666c abstractC2666c) {
        super(abstractC2666c);
        this.f5027o = viewOnAttachStateChangeListenerC1419c;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        this.f5026n = obj;
        this.f5028p |= Integer.MIN_VALUE;
        return this.f5027o.m2514e(this);
    }
}
