package p028F2;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p190r.AbstractC2854d;
import p190r.C2852c;
import p190r.C2869k0;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;
import p231z3.AbstractC3500d;

/* JADX INFO: renamed from: F2.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0520j0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2397m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C2852c f2398n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0520j0(C2852c c2852c, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2398n = c2852c;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0520j0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0520j0(this.f2398n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f2397m;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            Float f = new Float(AbstractC3500d.f11821i.mo37f(-8, 9));
            C2869k0 c2869k0M5487n = AbstractC2854d.m5487n(4000, 6, null);
            this.f2397m = 1;
            Object objM5468b = C2852c.m5468b(this.f2398n, f, c2869k0M5487n, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM5468b == enumC2577a) {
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
