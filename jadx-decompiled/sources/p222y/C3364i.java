package p222y;

import p029F3.AbstractC0624y;
import p152i3.C2246m;
import p158k0.C2403v;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3364i extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f11362m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f11363n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3359d f11364o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3364i(C3359d c3359d, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f11364o = c3359d;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3364i) mo584k((C2403v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3364i c3364i = new C3364i(this.f11364o, interfaceC2542c);
        c3364i.f11363n = obj;
        return c3364i;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f11362m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3363h c3363h = new C3363h((C2403v) this.f11363n, this.f11364o, null);
            this.f11362m = 1;
            Object objM1203f = AbstractC0624y.m1203f(c3363h, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM1203f == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return C2246m.f7694a;
    }
}
