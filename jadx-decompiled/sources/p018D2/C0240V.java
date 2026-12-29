package p018D2;

import p023E2.C0415h;
import p023E2.C0419l;
import p023E2.C0422o;
import p023E2.C0429v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: D2.V */
/* JADX INFO: loaded from: classes.dex */
public final class C0240V extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f904m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0419l f905n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0240V(C0419l c0419l, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f905n = c0419l;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        C0240V c0240v = (C0240V) mo584k((C0422o) obj, (InterfaceC2542c) obj2);
        C2246m c2246m = C2246m.f7694a;
        c0240v.mo585n(c2246m);
        return c2246m;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0240V c0240v = new C0240V(this.f905n, interfaceC2542c);
        c0240v.f904m = obj;
        return c0240v;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C0422o c0422o = (C0422o) this.f904m;
        AbstractC3457a.m6026U(obj);
        AbstractC3284h.m5898e(c0422o, "state");
        C0419l c0419l = this.f905n;
        C0415h c0415h = c0419l.f2056h;
        if (c0415h != null) {
            C0429v c0429v = c0415h.f2028n;
            if (c0422o.f2080a) {
                c0415h.f2024j = c0422o.f2082c;
                c0415h.f2025k = c0422o.f2083d;
                c0415h.f2026l = c0422o.f2084e;
                c0415h.f2030p.m1000a(c0422o.f2085f, 0.0f);
                c0415h.invalidate();
                c0429v.m1000a(1.0f, 0.0f);
                c0419l.m991h();
            } else {
                c0429v.m1000a(0.0f, 0.0f);
            }
        }
        return C2246m.f7694a;
    }
}
