package p222y;

import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p199t.C3111i0;
import p199t.InterfaceC3077I;
import p204u.C3166g;
import p213w0.C3257r;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: y.K */
/* JADX INFO: loaded from: classes.dex */
public final class C3355K implements InterfaceC3077I {

    /* JADX INFO: renamed from: i */
    public final C3166g f11329i;

    /* JADX INFO: renamed from: j */
    public final C3359d f11330j;

    public C3355K(C3166g c3166g, C3359d c3359d) {
        this.f11329i = c3166g;
        this.f11330j = c3359d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p199t.InterfaceC3077I
    /* JADX INFO: renamed from: o */
    public final Object mo2761o(C3111i0 c3111i0, float f, InterfaceC2542c interfaceC2542c) throws Throwable {
        C3354J c3354j;
        if (interfaceC2542c instanceof C3354J) {
            c3354j = (C3354J) interfaceC2542c;
            int i4 = c3354j.f11328n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3354j.f11328n = i4 - Integer.MIN_VALUE;
            } else {
                c3354j = new C3354J(this, (AbstractC2666c) interfaceC2542c);
            }
        } else {
            c3354j = new C3354J(this, (AbstractC2666c) interfaceC2542c);
        }
        Object objM5803c = c3354j.f11326l;
        int i5 = c3354j.f11328n;
        if (i5 == 0) {
            AbstractC3457a.m6026U(objM5803c);
            C3257r c3257r = new C3257r(this, c3111i0);
            c3354j.f11328n = 1;
            objM5803c = this.f11329i.m5803c(c3111i0, f, c3257r, c3354j);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM5803c == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(objM5803c);
        }
        return new Float(((Number) objM5803c).floatValue());
    }
}
