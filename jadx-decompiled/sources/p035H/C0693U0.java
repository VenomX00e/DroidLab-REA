package p035H;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H.U0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0693U0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2880m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f2881n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC3206e f2882o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0717e0 f2883p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0693U0(InterfaceC3206e interfaceC3206e, InterfaceC0717e0 interfaceC0717e0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2882o = interfaceC3206e;
        this.f2883p = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0693U0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0693U0 c0693u0 = new C0693U0(this.f2882o, this.f2883p, interfaceC2542c);
        c0693u0.f2881n = obj;
        return c0693u0;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f2880m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C0744r0 c0744r0 = new C0744r0(this.f2883p, ((InterfaceC0620v) this.f2881n).mo1127h());
            this.f2880m = 1;
            Object objMo63f = this.f2882o.mo63f(c0744r0, this);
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
