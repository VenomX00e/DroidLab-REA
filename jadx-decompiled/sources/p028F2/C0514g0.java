package p028F2;

import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p035H.InterfaceC0717e0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0514g0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public InterfaceC0717e0 f2377m;

    /* JADX INFO: renamed from: n */
    public C0488M f2378n;

    /* JADX INFO: renamed from: o */
    public int f2379o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0717e0 f2380p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ InterfaceC0717e0 f2381q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0514g0(InterfaceC0717e0 interfaceC0717e0, InterfaceC0717e0 interfaceC0717e1, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2380p = interfaceC0717e0;
        this.f2381q = interfaceC0717e1;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0514g0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0514g0(this.f2380p, this.f2381q, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C0488M c0488m;
        InterfaceC0717e0 interfaceC0717e0;
        int i4 = this.f2379o;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            c0488m = (C0488M) this.f2380p.getValue();
            if (c0488m != null) {
                InterfaceC0717e0 interfaceC0717e1 = this.f2381q;
                interfaceC0717e1.setValue(c0488m);
                this.f2377m = interfaceC0717e1;
                this.f2378n = c0488m;
                this.f2379o = 1;
                Object objM1204g = AbstractC0624y.m1204g(6000L, this);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objM1204g == enumC2577a) {
                    return enumC2577a;
                }
                interfaceC0717e0 = interfaceC0717e1;
            }
            return C2246m.f7694a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0488m = this.f2378n;
        interfaceC0717e0 = this.f2377m;
        AbstractC3457a.m6026U(obj);
        if (AbstractC3284h.m5894a((C0488M) interfaceC0717e0.getValue(), c0488m)) {
            interfaceC0717e0.setValue(null);
        }
        return C2246m.f7694a;
    }
}
