package p137f3;

import p152i3.C2246m;
import p164l1.C2519b;
import p164l1.C2521d;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.A */
/* JADX INFO: loaded from: classes.dex */
public final class C2086A extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f7234m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2521d f7235n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f7236o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2086A(C2521d c2521d, boolean z4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7235n = c2521d;
        this.f7236o = z4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C2086A c2086a = (C2086A) mo584k((C2519b) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c2086a.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2086A c2086a = new C2086A(this.f7235n, this.f7236o, interfaceC2542c);
        c2086a.f7234m = obj;
        return c2086a;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C2519b c2519b = (C2519b) this.f7234m;
        AbstractC3457a.m6026U(obj);
        c2519b.m4929d(this.f7235n, Boolean.valueOf(this.f7236o));
        return C2246m.f7694a;
    }
}
