package p035H;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H.T0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0691T0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2872m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f2873n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC3206e f2874o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0717e0 f2875p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0691T0(InterfaceC3206e interfaceC3206e, InterfaceC0717e0 interfaceC0717e0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2874o = interfaceC3206e;
        this.f2875p = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0691T0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0691T0 c0691t0 = new C0691T0(this.f2874o, this.f2875p, interfaceC2542c);
        c0691t0.f2873n = obj;
        return c0691t0;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f2872m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C0744r0 c0744r0 = new C0744r0(this.f2875p, ((InterfaceC0620v) this.f2873n).mo1127h());
            this.f2872m = 1;
            Object objMo63f = this.f2874o.mo63f(c0744r0, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo63f == enumC2577a) {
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
