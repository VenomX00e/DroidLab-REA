package p043I3;

import p011C0.C0072s;
import p029F3.InterfaceC0620v;
import p048J3.C0956s;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: I3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0882j extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f3445m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0072s f3446n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0882j(C0072s c0072s, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f3446n = c0072s;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0882j) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0882j(this.f3446n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        int i4 = this.f3445m;
        C2246m c2246m = C2246m.f7694a;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            this.f3445m = 1;
            Object objMo27q = this.f3446n.mo27q(C0956s.f3697i, this);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objMo27q != enumC2577a) {
                objMo27q = c2246m;
            }
            if (objMo27q == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return c2246m;
    }
}
