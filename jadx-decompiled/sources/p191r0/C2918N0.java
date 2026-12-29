package p191r0;

import p002A1.C0017c;
import p029F3.InterfaceC0620v;
import p032G1.C0630a;
import p043I3.InterfaceC0868O;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r0.N0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2918N0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f9996m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ InterfaceC0868O f9997n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2965m0 f9998o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2918N0(InterfaceC0868O interfaceC0868O, C2965m0 c2965m0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f9997n = interfaceC0868O;
        this.f9998o = c2965m0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        ((C2918N0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
        return EnumC2577a.f8847i;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C2918N0(this.f9997n, this.f9998o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f9996m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C0630a c0630a = new C0630a(3, this.f9998o);
            this.f9996m = 1;
            Object objMo27q = this.f9997n.mo27q(c0630a, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo27q == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        throw new C0017c();
    }
}
