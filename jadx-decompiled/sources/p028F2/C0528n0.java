package p028F2;

import p018D2.C0200K2;
import p035H.C0724h0;
import p152i3.C2246m;
import p156j3.AbstractC2360w;
import p158k0.C2403v;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p199t.AbstractC3144z;
import p199t.C3102e;
import p199t.C3138w;
import p199t.C3140x;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0528n0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2426m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f2427n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0724h0 f2428o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0528n0(C0724h0 c0724h0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2428o = c0724h0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0528n0) mo584k((C2403v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0528n0 c0528n0 = new C0528n0(this.f2428o, interfaceC2542c);
        c0528n0.f2427n = obj;
        return c0528n0;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C2403v c2403v = (C2403v) this.f2427n;
        int i4 = this.f2426m;
        C2246m c2246m = C2246m.f7694a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        C0200K2 c0200k2 = new C0200K2(3, this.f2428o);
        this.f2427n = null;
        this.f2426m = 1;
        float f = AbstractC3144z.f10805a;
        Object objM4604c = AbstractC2360w.m4604c(c2403v, new C3140x(C3102e.f10624l, c0200k2, C3138w.f10780k, C3138w.f10781l, null), this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (objM4604c != enumC2577a) {
            objM4604c = c2246m;
        }
        return objM4604c == enumC2577a ? enumC2577a : c2246m;
    }
}
