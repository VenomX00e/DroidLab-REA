package p222y;

import p029F3.InterfaceC0620v;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p190r.AbstractC2854d;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y.s */
/* JADX INFO: loaded from: classes.dex */
public final class C3374s extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f11404m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C3359d f11405n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3374s(C3359d c3359d, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f11405n = c3359d;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3374s) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3374s(this.f11405n, interfaceC2542c);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        Object objM5933a;
        int i4 = this.f11404m;
        C2246m c2246m = C2246m.f7694a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return c2246m;
        }
        AbstractC3457a.m6026U(obj);
        this.f11404m = 1;
        float f = AbstractC3353I.f11323a;
        C3359d c3359d = this.f11405n;
        int iM5938g = c3359d.m5938g() + 1;
        int iMo5940i = c3359d.mo5940i();
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (iM5938g >= iMo5940i || (objM5933a = c3359d.m5933a(c3359d.m5938g() + 1, AbstractC2854d.m5486m(7, null), this)) != enumC2577a) {
            objM5933a = c2246m;
        }
        return objM5933a == enumC2577a ? enumC2577a : c2246m;
    }
}
