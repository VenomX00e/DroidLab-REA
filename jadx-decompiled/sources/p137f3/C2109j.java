package p137f3;

import p152i3.C2246m;
import p164l1.C2519b;
import p164l1.C2521d;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: f3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2109j extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f7298m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2521d f7299n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f7300o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2109j(C2521d c2521d, String str, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f7299n = c2521d;
        this.f7300o = str;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C2109j c2109j = (C2109j) mo584k((C2519b) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c2109j.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2109j c2109j = new C2109j(this.f7299n, this.f7300o, interfaceC2542c);
        c2109j.f7298m = obj;
        return c2109j;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C2519b c2519b = (C2519b) this.f7298m;
        AbstractC3457a.m6026U(obj);
        c2519b.m4929d(this.f7299n, this.f7300o);
        return C2246m.f7694a;
    }
}
