package p035H;

import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H.H0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0668H0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2790m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ InterfaceC3204c f2791n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0668H0(InterfaceC3204c interfaceC3204c, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2791n = interfaceC3204c;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0668H0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0668H0(this.f2791n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f2790m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            this.f2790m = 1;
            Object objM1204g = AbstractC0624y.m1204g(16L, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM1204g == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return this.f2791n.mo64h(new Long(System.nanoTime()));
    }
}
