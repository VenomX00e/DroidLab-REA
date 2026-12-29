package p028F2;

import p029F3.InterfaceC0620v;
import p035H.InterfaceC0717e0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0531p extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC0717e0 f2438m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ InterfaceC0717e0 f2439n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0531p(InterfaceC0717e0 interfaceC0717e0, InterfaceC0717e0 interfaceC0717e1, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2438m = interfaceC0717e0;
        this.f2439n = interfaceC0717e1;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C0531p c0531p = (C0531p) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c0531p.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0531p(this.f2438m, this.f2439n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        if (((Boolean) this.f2438m.getValue()).booleanValue()) {
            this.f2439n.setValue(Boolean.TRUE);
        }
        return C2246m.f7694a;
    }
}
