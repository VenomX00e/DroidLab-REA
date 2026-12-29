package p195s;

import p011C0.C0058e;
import p029F3.AbstractC0624y;
import p152i3.C2246m;
import p158k0.C2403v;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p199t.AbstractC3141x0;
import p199t.C3083O;
import p199t.C3123o0;
import p199t.C3137v0;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: s.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3042i extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10425m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10426n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3055v f10427o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3042i(C3055v c3055v, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10427o = c3055v;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3042i) mo584k((C2403v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3042i c3042i = new C3042i(this.f10427o, interfaceC2542c);
        c3042i.f10426n = obj;
        return c3042i;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10425m;
        C2246m c2246m = C2246m.f7694a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        C2403v c2403v = (C2403v) this.f10426n;
        this.f10425m = 1;
        C3055v c3055v = this.f10427o;
        C3054u c3054u = new C3054u(c3055v, null);
        C0058e c0058e = new C0058e(25, c3055v);
        C3123o0 c3123o0 = AbstractC3141x0.f10794a;
        Object objM1203f = AbstractC0624y.m1203f(new C3137v0(c2403v, c3054u, c0058e, new C3083O(c2403v), null), this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (objM1203f != enumC2577a) {
            objM1203f = c2246m;
        }
        if (objM1203f != enumC2577a) {
            objM1203f = c2246m;
        }
        return objM1203f == enumC2577a ? enumC2577a : c2246m;
    }
}
