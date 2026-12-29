package p035H;

import p043I3.InterfaceC0879g;
import p152i3.C2246m;
import p171m3.C2548i;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: H.X0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0699X0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2897m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f2898n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ InterfaceC2547h f2899o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0879g f2900p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0699X0(InterfaceC2547h interfaceC2547h, InterfaceC0879g interfaceC0879g, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2899o = interfaceC2547h;
        this.f2900p = interfaceC0879g;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0699X0) mo584k((C0744r0) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C0699X0 c0699x0 = new C0699X0(this.f2899o, this.f2900p, interfaceC2542c);
        c0699x0.f2898n = obj;
        return c0699x0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        if (r4.mo27q(r0, r6) == r5) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (p029F3.AbstractC0624y.m1196A(r3, r0, r6) == r5) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        return r5;
     */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo585n(Object obj) {
        int i4 = this.f2897m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C0744r0 c0744r0 = (C0744r0) this.f2898n;
            C2548i c2548i = C2548i.f8781i;
            InterfaceC2547h interfaceC2547h = this.f2899o;
            boolean zM5894a = AbstractC3284h.m5894a(interfaceC2547h, c2548i);
            InterfaceC0879g interfaceC0879g = this.f2900p;
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (zM5894a) {
                C0695V0 c0695v0 = new C0695V0(c0744r0, 0);
                this.f2897m = 1;
            } else {
                C0697W0 c0697w0 = new C0697W0(interfaceC0879g, c0744r0, null);
                this.f2897m = 2;
            }
        } else {
            if (i4 != 1 && i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return C2246m.f7694a;
    }
}
