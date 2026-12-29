package p043I3;

import p002A1.C0017c;
import p053K3.C1000t;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I3.y */
/* JADX INFO: loaded from: classes.dex */
public final class C0897y extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f3501m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f3502n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC0879g f3503o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0870Q f3504p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Float f3505q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0897y(InterfaceC0879g interfaceC0879g, C0870Q c0870q, Float f, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f3503o = interfaceC0879g;
        this.f3504p = c0870q;
        this.f3505q = f;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0897y) mo584k((EnumC0862I) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0897y c0897y = new C0897y(this.f3503o, this.f3504p, this.f3505q, interfaceC2542c);
        c0897y.f3502n = obj;
        return c0897y;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f3501m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            int iOrdinal = ((EnumC0862I) this.f3502n).ordinal();
            C0870Q c0870q = this.f3504p;
            if (iOrdinal == 0) {
                this.f3501m = 1;
                Object objMo27q = this.f3503o.mo27q(c0870q, this);
                EnumC2577a enumC2577a = EnumC2577a.f8847i;
                if (objMo27q == enumC2577a) {
                    return enumC2577a;
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new C0017c();
                }
                C1000t c1000t = AbstractC0860G.f3393a;
                Float f = this.f3505q;
                if (f == c1000t) {
                    throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
                }
                c0870q.m1671g(null, f);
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
