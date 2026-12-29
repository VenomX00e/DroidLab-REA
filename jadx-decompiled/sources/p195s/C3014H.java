package p195s;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p186q0.AbstractC2739D;
import p186q0.AbstractC2760Z;
import p186q0.C2759Y;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;
import p227z.C3463f;
import p227z.C3464g;
import p227z.InterfaceC3458a;

/* JADX INFO: renamed from: s.H */
/* JADX INFO: loaded from: classes.dex */
public final class C3014H extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f10354m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3015I f10355n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3014H(C3015I c3015i, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10355n = c3015i;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3014H) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3014H(this.f10355n, interfaceC2542c);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        Object objMo6068e;
        InterfaceC3458a interfaceC3458a;
        int i4 = this.f10354m;
        C2246m c2246m = C2246m.f7694a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        this.f10354m = 1;
        C3015I c3015i = this.f10355n;
        boolean z4 = c3015i.f4902i.f4914u;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (z4) {
            AbstractC2760Z abstractC2760ZM5295s = AbstractC2739D.m5295s(c3015i);
            if (c3015i.f4902i.f4914u) {
                InterfaceC3458a c3464g = (InterfaceC3458a) AbstractC2739D.m5286j(c3015i, C3463f.f11749x);
                if (c3464g == null) {
                    c3464g = new C3464g(c3015i);
                }
                interfaceC3458a = c3464g;
            } else {
                interfaceC3458a = null;
            }
            if (interfaceC3458a == null || (objMo6068e = interfaceC3458a.mo6068e(abstractC2760ZM5295s, new C2759Y(abstractC2760ZM5295s, 1), this)) != enumC2577a) {
                objMo6068e = c2246m;
            }
        } else {
            objMo6068e = c2246m;
        }
        return objMo6068e == enumC2577a ? enumC2577a : c2246m;
    }
}
