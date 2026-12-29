package p195s;

import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p207v.C3179d;
import p207v.C3182g;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3040g extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C3055v f10423m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3040g(C3055v c3055v, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10423m = c3055v;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C3040g c3040g = (C3040g) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c3040g.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3040g(this.f10423m, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        C3055v c3055v = this.f10423m;
        if (c3055v.f10491G == null) {
            C3179d c3179d = new C3179d();
            C3182g c3182g = c3055v.f10496x;
            if (c3182g != null) {
                AbstractC0624y.m1215r(c3055v.m2418q0(), null, new C3032a(c3182g, c3179d, null), 3);
            }
            c3055v.f10491G = c3179d;
        }
        return C2246m.f7694a;
    }
}
