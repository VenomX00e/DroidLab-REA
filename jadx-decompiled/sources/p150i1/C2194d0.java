package p150i1;

import p043I3.InterfaceC0880h;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: i1.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2194d0 extends AbstractC2672i implements InterfaceC3206e {
    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C2194d0 c2194d0 = (C2194d0) mo584k((InterfaceC0880h) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c2194d0.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2194d0(2, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        return C2246m.f7694a;
    }
}
