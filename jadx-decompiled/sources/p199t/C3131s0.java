package p199t;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3131s0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C3083O f10741m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3131s0(C3083O c3083o, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10741m = c3083o;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C3131s0 c3131s0 = (C3131s0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c3131s0.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3131s0(this.f10741m, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        C3083O c3083o = this.f10741m;
        c3083o.f10584k = true;
        c3083o.f10585l.m2001e(null);
        return C2246m.f7694a;
    }
}
