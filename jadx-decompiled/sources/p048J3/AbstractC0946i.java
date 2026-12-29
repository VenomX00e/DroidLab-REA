package p048J3;

import p029F3.AbstractC0624y;
import p029F3.C0608p;
import p038H3.EnumC0768a;
import p038H3.InterfaceC0785r;
import p043I3.C0888p;
import p043I3.InterfaceC0879g;
import p043I3.InterfaceC0880h;
import p053K3.AbstractC0981a;
import p152i3.C2246m;
import p171m3.C2543d;
import p171m3.InterfaceC2542c;
import p171m3.InterfaceC2547h;
import p175n3.EnumC2577a;
import p216w3.AbstractC3284h;

/* JADX INFO: renamed from: J3.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0946i extends AbstractC0944g {

    /* JADX INFO: renamed from: l */
    public final InterfaceC0879g f3674l;

    public AbstractC0946i(InterfaceC0879g interfaceC0879g, InterfaceC2547h interfaceC2547h, int i4, EnumC0768a enumC0768a) {
        super(interfaceC2547h, i4, enumC0768a);
        this.f3674l = interfaceC0879g;
    }

    @Override // p048J3.AbstractC0944g
    /* JADX INFO: renamed from: a */
    public final Object mo1672a(InterfaceC0785r interfaceC0785r, InterfaceC2542c interfaceC2542c) {
        Object objMo1762d = mo1762d(new C0960w(interfaceC0785r), interfaceC2542c);
        return objMo1762d == EnumC2577a.f8847i ? objMo1762d : C2246m.f7694a;
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo1762d(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c);

    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[RETURN] */
    @Override // p048J3.AbstractC0944g, p043I3.InterfaceC0879g
    /* JADX INFO: renamed from: q */
    public final Object mo27q(InterfaceC0880h interfaceC0880h, InterfaceC2542c interfaceC2542c) {
        Object objMo27q;
        int i4 = this.f3669j;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == -3) {
            InterfaceC2547h context = interfaceC2542c.getContext();
            Boolean bool = Boolean.FALSE;
            C0608p c0608p = new C0608p(2);
            InterfaceC2547h interfaceC2547h = this.f3668i;
            InterfaceC2547h interfaceC2547hMo1162o = !((Boolean) interfaceC2547h.mo1161i(bool, c0608p)).booleanValue() ? context.mo1162o(interfaceC2547h) : AbstractC0624y.m1206i(context, interfaceC2547h, false);
            if (AbstractC3284h.m5894a(interfaceC2547hMo1162o, context)) {
                Object objMo1762d = mo1762d(interfaceC0880h, interfaceC2542c);
                if (objMo1762d == enumC2577a) {
                    return objMo1762d;
                }
            } else {
                C2543d c2543d = C2543d.f8780i;
                if (AbstractC3284h.m5894a(interfaceC2547hMo1162o.mo1163s(c2543d), context.mo1163s(c2543d))) {
                    InterfaceC2547h context2 = interfaceC2542c.getContext();
                    if (!(interfaceC0880h instanceof C0960w) && !(interfaceC0880h instanceof C0956s)) {
                        interfaceC0880h = new C0888p(interfaceC0880h, context2);
                    }
                    Object objM1760b = AbstractC0940c.m1760b(interfaceC2547hMo1162o, interfaceC0880h, AbstractC0981a.m1790k(interfaceC2547hMo1162o), new C0945h(this, null), interfaceC2542c);
                    if (objM1760b == enumC2577a) {
                        return objM1760b;
                    }
                } else {
                    objMo27q = super.mo27q(interfaceC0880h, interfaceC2542c);
                    if (objMo27q == enumC2577a) {
                        return objMo27q;
                    }
                }
            }
        } else {
            objMo27q = super.mo27q(interfaceC0880h, interfaceC2542c);
            if (objMo27q == enumC2577a) {
                return objMo27q;
            }
        }
        return C2246m.f7694a;
    }

    @Override // p048J3.AbstractC0944g
    public final String toString() {
        return this.f3674l + " -> " + super.toString();
    }
}
