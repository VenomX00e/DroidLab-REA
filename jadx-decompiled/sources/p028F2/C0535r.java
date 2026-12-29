package p028F2;

import p029F3.InterfaceC0620v;
import p035H.C0713d;
import p035H.C0724h0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.C3294r;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0535r extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C3294r f2450m;

    /* JADX INFO: renamed from: n */
    public int f2451n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0724h0 f2452o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0535r(C0724h0 c0724h0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2452o = c0724h0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        ((C0535r) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
        return EnumC2577a.f8847i;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0535r(this.f2452o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C3294r c3294r;
        Object objMo1285g;
        EnumC2577a enumC2577a;
        int i4 = this.f2451n;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3294r c3294r2 = new C3294r();
            c3294r2.f11163i = -1L;
            c3294r = c3294r2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3294r = this.f2450m;
            AbstractC3457a.m6026U(obj);
        }
        do {
            C0533q c0533q = new C0533q(c3294r, 0, this.f2452o);
            this.f2450m = c3294r;
            this.f2451n = 1;
            InterfaceC2547h interfaceC2547h = this.f9069j;
            AbstractC3284h.m5895b(interfaceC2547h);
            objMo1285g = C0713d.m1364B(interfaceC2547h).mo1285g(c0533q, this);
            enumC2577a = EnumC2577a.f8847i;
        } while (objMo1285g != enumC2577a);
        return enumC2577a;
    }
}
