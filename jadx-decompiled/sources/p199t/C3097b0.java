package p199t;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p195s.EnumC3025T;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3097b0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10611m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3107g0 f10612n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f10613o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3097b0(C3107g0 c3107g0, long j4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10612n = c3107g0;
        this.f10613o = j4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3097b0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3097b0(this.f10612n, this.f10613o, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10611m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3121n0 c3121n0 = this.f10612n.f10648K;
            C3095a0 c3095a0 = new C3095a0(this.f10613o, null);
            this.f10611m = 1;
            Object objM5768e = c3121n0.m5768e(EnumC3025T.f10378j, c3095a0, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM5768e == enumC2577a) {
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
