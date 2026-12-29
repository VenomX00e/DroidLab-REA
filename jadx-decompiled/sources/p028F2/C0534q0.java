package p028F2;

import p029F3.InterfaceC0620v;
import p035H.InterfaceC0706a1;
import p079R.C1301s;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;
import p231z3.AbstractC3500d;

/* JADX INFO: renamed from: F2.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0534q0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C1301s f2447m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC3500d f2448n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC0706a1 f2449o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0534q0(C1301s c1301s, AbstractC3500d abstractC3500d, InterfaceC0706a1 interfaceC0706a1, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2447m = c1301s;
        this.f2448n = abstractC3500d;
        this.f2449o = interfaceC0706a1;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C0534q0 c0534q0 = (C0534q0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c0534q0.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0534q0(this.f2447m, this.f2448n, this.f2449o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        AbstractC3500d abstractC3500d = this.f2448n;
        C0513g c0513g = new C0513g((abstractC3500d.mo6123c() * 0.7f) + 0.15f, (abstractC3500d.mo6123c() * 0.6f) + 0.2f, ((Number) this.f2449o.getValue()).floatValue());
        C1301s c1301s = this.f2447m;
        c1301s.add(c0513g);
        while (c1301s.size() > 5) {
            c1301s.remove(0);
        }
        return C2246m.f7694a;
    }
}
