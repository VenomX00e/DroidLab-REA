package p199t;

import p045J0.C0918n;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.C3294r;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: t.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3113j0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C3121n0 f10676m;

    /* JADX INFO: renamed from: n */
    public C3294r f10677n;

    /* JADX INFO: renamed from: o */
    public long f10678o;

    /* JADX INFO: renamed from: p */
    public int f10679p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Object f10680q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ C3121n0 f10681r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C3294r f10682s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ long f10683t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3113j0(C3121n0 c3121n0, C3294r c3294r, long j4, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10681r = c3121n0;
        this.f10682s = c3294r;
        this.f10683t = j4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3113j0) mo584k((C3115k0) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C3113j0 c3113j0 = new C3113j0(this.f10681r, this.f10682s, this.f10683t, interfaceC2542c);
        c3113j0.f10680q = obj;
        return c3113j0;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        C3121n0 c3121n0;
        C3294r c3294r;
        long j4;
        C3121n0 c3121n1;
        int i4 = this.f10679p;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C3115k0 c3115k0 = (C3115k0) this.f10680q;
            c3121n0 = this.f10681r;
            C3111i0 c3111i0 = new C3111i0(c3121n0, c3115k0);
            InterfaceC3077I interfaceC3077I = c3121n0.f10718c;
            c3294r = this.f10682s;
            long j5 = c3294r.f11163i;
            float fM5766c = c3121n0.m5766c(C0918n.m1728b(this.f10683t));
            this.f10680q = c3121n0;
            this.f10676m = c3121n0;
            this.f10677n = c3294r;
            this.f10678o = j5;
            this.f10679p = 1;
            obj = interfaceC3077I.mo2761o(c3111i0, fM5766c, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (obj == enumC2577a) {
                return enumC2577a;
            }
            j4 = j5;
            c3121n1 = c3121n0;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j4 = this.f10678o;
            c3294r = this.f10677n;
            c3121n0 = this.f10676m;
            c3121n1 = (C3121n0) this.f10680q;
            AbstractC3457a.m6026U(obj);
        }
        float fM5766c2 = c3121n1.m5766c(((Number) obj).floatValue());
        c3121n0.getClass();
        c3294r.f11163i = C0918n.m1727a(j4, fM5766c2, 0.0f, 2);
        return C2246m.f7694a;
    }
}
