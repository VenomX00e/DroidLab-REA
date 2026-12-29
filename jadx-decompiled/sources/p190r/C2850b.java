package p190r;

import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2850b extends AbstractC2672i implements InterfaceC3204c {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C2852c f9727m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Float f9728n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2850b(C2852c c2852c, Float f, InterfaceC2542c interfaceC2542c) {
        super(1, interfaceC2542c);
        this.f9727m = c2852c;
        this.f9728n = f;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        C2850b c2850b = new C2850b(this.f9727m, this.f9728n, (InterfaceC2542c) obj);
        C2246m c2246m = C2246m.f7694a;
        c2850b.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        C2852c c2852c = this.f9727m;
        C2872m c2872m = c2852c.f9733c;
        c2872m.f9833k.mo5514d();
        c2872m.f9834l = Long.MIN_VALUE;
        c2852c.f9734d.setValue(Boolean.FALSE);
        Object objM5467a = C2852c.m5467a(c2852c, this.f9728n);
        c2872m.f9832j.setValue(objM5467a);
        c2852c.f9735e.setValue(objM5467a);
        return C2246m.f7694a;
    }
}
