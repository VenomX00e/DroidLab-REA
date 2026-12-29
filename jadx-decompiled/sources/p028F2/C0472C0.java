package p028F2;

import p029F3.AbstractC0624y;
import p029F3.InterfaceC0620v;
import p035H.InterfaceC0717e0;
import p152i3.C2246m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p190r.AbstractC2854d;
import p190r.AbstractC2889y;
import p190r.C2835M;
import p190r.C2836N;
import p190r.C2850b;
import p190r.C2852c;
import p190r.C2869k0;
import p211v3.InterfaceC3206e;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: F2.C0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0472C0 extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public int f2218m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ char f2219n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C2852c f2220o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC0717e0 f2221p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0472C0(char c2, C2852c c2852c, InterfaceC0717e0 interfaceC0717e0, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f2219n = c2;
        this.f2220o = c2852c;
        this.f2221p = interfaceC0717e0;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C0472C0) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C0472C0(this.f2219n, this.f2220o, this.f2221p, interfaceC2542c);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        Object objM1203f;
        Float f;
        C2869k0 c2869k0M5487n;
        int i4 = this.f2218m;
        C2246m c2246m = C2246m.f7694a;
        C2852c c2852c = this.f2220o;
        InterfaceC0717e0 interfaceC0717e0 = this.f2221p;
        char c2 = this.f2219n;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            int i5 = AbstractC0476E0.f2232e;
            if (c2 != ((Character) interfaceC0717e0.getValue()).charValue()) {
                Float f4 = new Float(90.0f);
                C2869k0 c2869k0M5487n2 = AbstractC2854d.m5487n(160, 2, AbstractC2889y.f9878c);
                this.f2218m = 1;
                if (C2852c.m5468b(c2852c, f4, c2869k0M5487n2, this) != enumC2577a) {
                    int i6 = AbstractC0476E0.f2232e;
                    interfaceC0717e0.setValue(Character.valueOf(c2));
                    Float f5 = new Float(-90.0f);
                    this.f2218m = 2;
                    C2836N c2836n = c2852c.f9736f;
                    C2850b c2850b = new C2850b(c2852c, f5, null);
                    c2836n.getClass();
                    objM1203f = AbstractC0624y.m1203f(new C2835M(c2836n, c2850b, null), this);
                    if (objM1203f != enumC2577a) {
                        objM1203f = c2246m;
                    }
                    if (objM1203f != enumC2577a) {
                        f = new Float(0.0f);
                        c2869k0M5487n = AbstractC2854d.m5487n(240, 2, AbstractC2889y.f9877b);
                        this.f2218m = 3;
                        if (C2852c.m5468b(c2852c, f, c2869k0M5487n, this) == enumC2577a) {
                        }
                    }
                }
                return enumC2577a;
            }
            return c2246m;
        }
        if (i4 == 1) {
            AbstractC3457a.m6026U(obj);
            int i7 = AbstractC0476E0.f2232e;
            interfaceC0717e0.setValue(Character.valueOf(c2));
            Float f6 = new Float(-90.0f);
            this.f2218m = 2;
            C2836N c2836n2 = c2852c.f9736f;
            C2850b c2850b2 = new C2850b(c2852c, f6, null);
            c2836n2.getClass();
            objM1203f = AbstractC0624y.m1203f(new C2835M(c2836n2, c2850b2, null), this);
            if (objM1203f != enumC2577a) {
                objM1203f = c2246m;
            }
            if (objM1203f != enumC2577a) {
                f = new Float(0.0f);
                c2869k0M5487n = AbstractC2854d.m5487n(240, 2, AbstractC2889y.f9877b);
                this.f2218m = 3;
                if (C2852c.m5468b(c2852c, f, c2869k0M5487n, this) == enumC2577a) {
                }
            }
            return enumC2577a;
        }
        if (i4 == 2) {
            AbstractC3457a.m6026U(obj);
            f = new Float(0.0f);
            c2869k0M5487n = AbstractC2854d.m5487n(240, 2, AbstractC2889y.f9877b);
            this.f2218m = 3;
            if (C2852c.m5468b(c2852c, f, c2869k0M5487n, this) == enumC2577a) {
                return enumC2577a;
            }
        } else {
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
        }
        return c2246m;
    }
}
