package p150i1;

import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.p */
/* JADX INFO: loaded from: classes.dex */
public final class C2212p extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f7624m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC2198f0 f7625n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2212p(AbstractC2198f0 abstractC2198f0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7625n = abstractC2198f0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2212p) mo584k((AbstractC2198f0) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2212p c2212p = new C2212p(this.f7625n, interfaceC2542c);
        c2212p.f7624m = obj;
        return c2212p;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        AbstractC2198f0 abstractC2198f0 = (AbstractC2198f0) this.f7624m;
        return Boolean.valueOf((abstractC2198f0 instanceof C2191c) && abstractC2198f0.f7582a <= this.f7625n.f7582a);
    }
}
