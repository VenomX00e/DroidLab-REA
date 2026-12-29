package p137f3;

import p152i3.C2246m;
import p164l1.C2519b;
import p164l1.C2521d;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.D */
/* JADX INFO: loaded from: classes.dex */
public final class C2089D extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f7245m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2521d f7246n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ double f7247o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2089D(C2521d c2521d, double d3, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7246n = c2521d;
        this.f7247o = d3;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C2089D c2089d = (C2089D) mo584k((C2519b) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c2089d.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2089D c2089d = new C2089D(this.f7246n, this.f7247o, interfaceC2542c);
        c2089d.f7245m = obj;
        return c2089d;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C2519b c2519b = (C2519b) this.f7245m;
        AbstractC3457a.m6026U(obj);
        c2519b.m4929d(this.f7246n, new Double(this.f7247o));
        return C2246m.f7694a;
    }
}
