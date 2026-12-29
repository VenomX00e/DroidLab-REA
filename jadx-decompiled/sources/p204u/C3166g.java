package p204u;

import androidx.compose.foundation.gestures.AbstractC1653a;
import p023E2.C0417j;
import p029F3.AbstractC0624y;
import p110Z2.C1522a;
import p158k0.C2396o;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p190r.AbstractC2854d;
import p190r.AbstractC2873m0;
import p190r.C2838P;
import p190r.C2871l0;
import p190r.C2874n;
import p190r.C2887w;
import p199t.C3086S;
import p199t.C3102e;
import p199t.C3111i0;
import p199t.InterfaceC3077I;
import p199t.InterfaceC3084P;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: u.g */
/* JADX INFO: loaded from: classes.dex */
public final class C3166g implements InterfaceC3077I {

    /* JADX INFO: renamed from: i */
    public final C1522a f10839i;

    /* JADX INFO: renamed from: j */
    public final C2887w f10840j;

    /* JADX INFO: renamed from: k */
    public final C2838P f10841k;

    /* JADX INFO: renamed from: l */
    public final C3086S f10842l = AbstractC1653a.f5770b;

    public C3166g(C1522a c1522a, C2887w c2887w, C2838P c2838p) {
        this.f10839i = c1522a;
        this.f10840j = c2887w;
        this.f10841k = c2838p;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: a */
    public static final Object m5801a(C3166g c3166g, InterfaceC3084P interfaceC3084P, float f, float f4, C3162c c3162c, AbstractC2666c abstractC2666c) {
        C3165f c3165f;
        Object objM5804a;
        if (abstractC2666c instanceof C3165f) {
            c3165f = (C3165f) abstractC2666c;
            int i4 = c3165f.f10838n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3165f.f10838n = i4 - Integer.MIN_VALUE;
            } else {
                c3165f = new C3165f(c3166g, abstractC2666c);
            }
        } else {
            c3165f = new C3165f(c3166g, abstractC2666c);
        }
        C3165f c3165f2 = c3165f;
        Object obj = c3165f2.f10836l;
        int i5 = c3165f2.f10838n;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            if (Math.abs(f) == 0.0f || Math.abs(f4) == 0.0f) {
                return AbstractC2854d.m5475b(f, f4);
            }
            c3165f2.f10838n = 1;
            C2887w c2887w = c3166g.f10840j;
            C2871l0 c2871l0 = AbstractC2873m0.f9837a;
            C2396o c2396o = Math.abs(((C2874n) new C0417j(c2887w.f9875a).m976h(new C2874n(0.0f), new C2874n(f4))).f9846a) >= Math.abs(f) ? new C2396o(16, c2887w) : new C2396o(17, c3166g.f10841k);
            Float f5 = new Float(f);
            Float f6 = new Float(f4);
            int i6 = c2396o.f8323i;
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            Object obj2 = c2396o.f8324j;
            switch (i6) {
                case 16:
                    objM5804a = AbstractC3170k.m5804a(interfaceC3084P, f5.floatValue(), AbstractC2854d.m5475b(0.0f, f6.floatValue()), (C2887w) obj2, c3162c, c3165f2);
                    if (objM5804a != enumC2577a) {
                        objM5804a = (C3160a) objM5804a;
                    }
                    break;
                default:
                    float fFloatValue = f5.floatValue();
                    float fFloatValue2 = f6.floatValue();
                    objM5804a = AbstractC3170k.m5805b(interfaceC3084P, Math.signum(fFloatValue2) * Math.abs(fFloatValue), fFloatValue, AbstractC2854d.m5475b(0.0f, fFloatValue2), (C2838P) obj2, c3162c, c3165f2);
                    if (objM5804a != enumC2577a) {
                        objM5804a = (C3160a) objM5804a;
                    }
                    break;
            }
            obj = objM5804a;
            if (obj == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return ((C3160a) obj).f10819b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m5802b(InterfaceC3084P interfaceC3084P, float f, InterfaceC3204c interfaceC3204c, AbstractC2666c abstractC2666c) throws Throwable {
        C3161b c3161b;
        InterfaceC3204c interfaceC3204c2;
        if (abstractC2666c instanceof C3161b) {
            c3161b = (C3161b) abstractC2666c;
            int i4 = c3161b.f10823o;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3161b.f10823o = i4 - Integer.MIN_VALUE;
            } else {
                c3161b = new C3161b(this, abstractC2666c);
            }
        } else {
            c3161b = new C3161b(this, abstractC2666c);
        }
        Object objM1196A = c3161b.f10821m;
        int i5 = c3161b.f10823o;
        if (i5 == 0) {
            AbstractC3457a.m6026U(objM1196A);
            C3163d c3163d = new C3163d(this, f, interfaceC3204c, interfaceC3084P, null);
            c3161b.f10820l = interfaceC3204c;
            c3161b.f10823o = 1;
            objM1196A = AbstractC0624y.m1196A(this.f10842l, c3163d, c3161b);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM1196A == enumC2577a) {
                return enumC2577a;
            }
            interfaceC3204c2 = interfaceC3204c;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC3204c2 = c3161b.f10820l;
            AbstractC3457a.m6026U(objM1196A);
        }
        C3160a c3160a = (C3160a) objM1196A;
        interfaceC3204c2.mo64h(new Float(0.0f));
        return c3160a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m5803c(InterfaceC3084P interfaceC3084P, float f, InterfaceC3204c interfaceC3204c, AbstractC2666c abstractC2666c) throws Throwable {
        C3164e c3164e;
        if (abstractC2666c instanceof C3164e) {
            c3164e = (C3164e) abstractC2666c;
            int i4 = c3164e.f10835n;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3164e.f10835n = i4 - Integer.MIN_VALUE;
            } else {
                c3164e = new C3164e(this, abstractC2666c);
            }
        } else {
            c3164e = new C3164e(this, abstractC2666c);
        }
        Object objM5802b = c3164e.f10833l;
        int i5 = c3164e.f10835n;
        if (i5 == 0) {
            AbstractC3457a.m6026U(objM5802b);
            c3164e.f10835n = 1;
            objM5802b = m5802b(interfaceC3084P, f, interfaceC3204c, c3164e);
            Object obj = EnumC2577a.f8847i;
            if (objM5802b == obj) {
                return obj;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(objM5802b);
        }
        C3160a c3160a = (C3160a) objM5802b;
        return new Float(c3160a.f10818a.floatValue() != 0.0f ? ((Number) c3160a.f10819b.m5510b()).floatValue() : 0.0f);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3166g)) {
            return false;
        }
        C3166g c3166g = (C3166g) obj;
        return c3166g.f10841k.equals(this.f10841k) && AbstractC3284h.m5894a(c3166g.f10840j, this.f10840j) && c3166g.f10839i.equals(this.f10839i);
    }

    public final int hashCode() {
        return this.f10839i.hashCode() + ((this.f10840j.hashCode() + (this.f10841k.hashCode() * 31)) * 31);
    }

    @Override // p199t.InterfaceC3077I
    /* JADX INFO: renamed from: o */
    public Object mo2761o(C3111i0 c3111i0, float f, InterfaceC2542c interfaceC2542c) {
        return m5803c(c3111i0, f, C3102e.f10626n, (AbstractC2666c) interfaceC2542c);
    }
}
