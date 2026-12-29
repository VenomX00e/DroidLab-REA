package p191r0;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r0.S0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2927S0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10034m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2933V0 f10035n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2927S0(C2933V0 c2933v0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10035n = c2933v0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2927S0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2927S0(this.f10035n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) throws Throwable {
        int i4 = this.f10034m;
        C2246m c2246m = C2246m.f7694a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        C2974r c2974r = this.f10035n.f10044i;
        this.f10034m = 1;
        Object objM5537g = c2974r.f10243u.m5537g(this);
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (objM5537g != enumC2577a) {
            objM5537g = c2246m;
        }
        return objM5537g == enumC2577a ? enumC2577a : c2246m;
    }
}
