package p190r;

import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.G */
/* JADX INFO: loaded from: classes.dex */
public final class C2829G extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ float f9648m;

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2829G) mo584k(Float.valueOf(((Number) obj).floatValue()), (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2829G c2829g = new C2829G(2, interfaceC2542c);
        c2829g.f9648m = ((Number) obj).floatValue();
        return c2829g;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        AbstractC3457a.m6026U(obj);
        return Boolean.valueOf(this.f9648m > 0.0f);
    }
}
