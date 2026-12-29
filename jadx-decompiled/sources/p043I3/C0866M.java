package p043I3;

import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I3.M */
/* JADX INFO: loaded from: classes.dex */
public final class C0866M extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f3409m;

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0866M) mo584k((EnumC0862I) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0866M c0866m = new C0866M(2, interfaceC2542c);
        c0866m.f3409m = obj;
        return c0866m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        return Boolean.valueOf(((EnumC0862I) this.f3409m) != EnumC0862I.f3398i);
    }
}
