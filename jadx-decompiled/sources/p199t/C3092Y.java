package p199t;

import p035H.C0721g;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.Y */
/* JADX INFO: loaded from: classes.dex */
public final class C3092Y extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10601m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f10602n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3075G f10603o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C3121n0 f10604p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3092Y(C3075G c3075g, C3121n0 c3121n0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10603o = c3075g;
        this.f10604p = c3121n0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3092Y) mo584k((C3115k0) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3092Y c3092y = new C3092Y(this.f10603o, this.f10604p, interfaceC2542c);
        c3092y.f10602n = obj;
        return c3092y;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f10601m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C0721g c0721g = new C0721g((C3115k0) this.f10602n, 24, this.f10604p);
            this.f10601m = 1;
            Object objMo63f = this.f10603o.mo63f(c0721g, this);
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
