package p199t;

import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3119m0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10708m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10709n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3121n0 f10710o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ AbstractC2672i f10711p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3119m0(C3121n0 c3121n0, InterfaceC3206e interfaceC3206e, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10710o = c3121n0;
        this.f10711p = (AbstractC2672i) interfaceC3206e;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3119m0) mo584k((InterfaceC3084P) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [o3.i, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3119m0 c3119m0 = new C3119m0(this.f10710o, this.f10711p, interfaceC2542c);
        c3119m0.f10709n = obj;
        return c3119m0;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [o3.i, v3.e] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10708m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            InterfaceC3084P interfaceC3084P = (InterfaceC3084P) this.f10709n;
            C3121n0 c3121n0 = this.f10710o;
            c3121n0.f10722g = interfaceC3084P;
            C3115k0 c3115k0 = c3121n0.f10723h;
            this.f10708m = 1;
            Object objMo63f = this.f10711p.mo63f(c3115k0, this);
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
