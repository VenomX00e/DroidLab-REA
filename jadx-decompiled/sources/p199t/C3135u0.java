package p199t;

import p011C0.C0058e;
import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p158k0.C2394m;
import p158k0.C2401t;
import p158k0.EnumC2389h;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2671h;
import p195s.C3054u;
import p195s.C3055v;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3135u0 extends AbstractC2671h implements InterfaceC3206e {

    /* JADX INFO: renamed from: k */
    public int f10751k;

    /* JADX INFO: renamed from: l */
    public /* synthetic */ Object f10752l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC0620v f10753m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3054u f10754n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0058e f10755o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C3083O f10756p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3135u0(InterfaceC0620v interfaceC0620v, C3054u c3054u, C0058e c0058e, C3083O c3083o, InterfaceC2542c interfaceC2542c) {
        super(interfaceC2542c);
        this.f10753m = interfaceC0620v;
        this.f10754n = c3054u;
        this.f10755o = c0058e;
        this.f10756p = c3083o;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3135u0) mo584k((C2401t) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3135u0 c3135u0 = new C3135u0(this.f10753m, this.f10754n, this.f10755o, this.f10756p, interfaceC2542c);
        c3135u0.f10752l = obj;
        return c3135u0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        if (r10 == r7) goto L18;
     */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        C2401t c2401t;
        int i4 = this.f10751k;
        InterfaceC0620v interfaceC0620v = this.f10753m;
        C3083O c3083o = this.f10756p;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            c2401t = (C2401t) this.f10752l;
            AbstractC0624y.m1215r(interfaceC0620v, null, new C3127q0(c3083o, null), 3);
            this.f10752l = c2401t;
            this.f10751k = 1;
            obj = AbstractC3141x0.m5770a(c2401t, (2 & 1) != 0, EnumC2389h.f8301j, this);
            if (obj != enumC2577a) {
            }
            return enumC2577a;
        }
        if (i4 == 1) {
            c2401t = (C2401t) this.f10752l;
            AbstractC3457a.m6026U(obj);
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        C2394m c2394m = (C2394m) obj;
        if (c2394m == null) {
            AbstractC0624y.m1215r(interfaceC0620v, null, new C3131s0(c3083o, null), 3);
        } else {
            c2394m.m4711a();
            AbstractC0624y.m1215r(interfaceC0620v, null, new C3133t0(c3083o, null), 3);
            C3055v c3055v = (C3055v) this.f10755o.f166k;
            if (c3055v.f10498z) {
                c3055v.f10485A.mo135a();
            }
        }
        return C2246m.f7694a;
        C2394m c2394m2 = (C2394m) obj;
        c2394m2.m4711a();
        C3123o0 c3123o0 = AbstractC3141x0.f10794a;
        C3054u c3054u = this.f10754n;
        if (c3054u != c3123o0) {
            AbstractC0624y.m1215r(interfaceC0620v, null, new C3129r0(c3054u, c3083o, c2394m2, null), 3);
        }
        this.f10752l = null;
        this.f10751k = 2;
        obj = AbstractC3141x0.m5772c(c2401t, EnumC2389h.f8301j, this);
    }
}
