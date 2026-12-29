package p199t;

import p029F3.InterfaceC0620v;
import p045J0.C0918n;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p195s.InterfaceC3035b0;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.Z */
/* JADX INFO: loaded from: classes.dex */
public final class C3093Z extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10605m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3107g0 f10606n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f10607o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3093Z(C3107g0 c3107g0, long j4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10606n = c3107g0;
        this.f10607o = j4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3093Z) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3093Z(this.f10606n, this.f10607o, interfaceC2542c);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        Object objMo585n;
        int i4 = this.f10605m;
        C2246m c2246m = C2246m.f7694a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        C3121n0 c3121n0 = this.f10606n.f10648K;
        this.f10605m = 1;
        c3121n0.getClass();
        long jM1727a = C0918n.m1727a(this.f10607o, 0.0f, 0.0f, 1);
        C3117l0 c3117l0 = new C3117l0(c3121n0, null);
        InterfaceC3035b0 interfaceC3035b0 = c3121n0.f10717b;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (interfaceC3035b0 == null || !(c3121n0.f10716a.m5937f() || c3121n0.f10716a.m5936e())) {
            C3117l0 c3117l1 = new C3117l0(c3117l0.f10703p, this);
            c3117l1.f10702o = jM1727a;
            objMo585n = c3117l1.mo585n(c2246m);
            if (objMo585n != enumC2577a) {
                objMo585n = c2246m;
            }
        } else {
            objMo585n = interfaceC3035b0.mo5729e(jM1727a, c3117l0, this);
            if (objMo585n != enumC2577a) {
                objMo585n = c2246m;
            }
        }
        return objMo585n == enumC2577a ? enumC2577a : c2246m;
    }
}
