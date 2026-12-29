package p190r;

import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p035H.C0713d;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2857e0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public float f9769m;

    /* JADX INFO: renamed from: n */
    public int f9770n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f9771o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C2861g0 f9772p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2857e0(C2861g0 c2861g0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f9772p = c2861g0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C2857e0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        C2857e0 c2857e0 = new C2857e0(this.f9772p, interfaceC2542c);
        c2857e0.f9771o = obj;
        return c2857e0;
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        float fM5483j;
        InterfaceC0620v interfaceC0620v;
        int i4 = this.f9770n;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            InterfaceC0620v interfaceC0620v2 = (InterfaceC0620v) this.f9771o;
            fM5483j = AbstractC2854d.m5483j(interfaceC0620v2.mo1127h());
            interfaceC0620v = interfaceC0620v2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fM5483j = this.f9769m;
            interfaceC0620v = (InterfaceC0620v) this.f9771o;
            AbstractC3457a.m6026U(obj);
        }
        while (AbstractC0624y.m1213p(interfaceC0620v)) {
            C2855d0 c2855d0 = new C2855d0(this.f9772p, fM5483j);
            this.f9771o = interfaceC0620v;
            this.f9769m = fM5483j;
            this.f9770n = 1;
            InterfaceC2547h interfaceC2547h = this.f9069j;
            AbstractC3284h.m5895b(interfaceC2547h);
            Object objMo1285g = C0713d.m1364B(interfaceC2547h).mo1285g(c2855d0, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo1285g == enumC2577a) {
                return enumC2577a;
            }
        }
        return C2246m.f7694a;
    }
}
