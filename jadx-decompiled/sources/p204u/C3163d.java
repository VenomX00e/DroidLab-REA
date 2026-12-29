package p204u;

import p023E2.C0417j;
import p029F3.InterfaceC0620v;
import p031G0.C0629b;
import p110Z2.C1522a;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p171m3.InterfaceC2542c;
import p175n3.EnumC2577a;
import p179o3.AbstractC2672i;
import p190r.AbstractC2854d;
import p190r.AbstractC2873m0;
import p190r.C2838P;
import p190r.C2871l0;
import p190r.C2872m;
import p190r.C2874n;
import p190r.C2887w;
import p199t.EnumC3080L;
import p199t.InterfaceC3084P;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.C3292p;
import p222y.C3359d;
import p222y.C3366k;
import p222y.C3378w;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: u.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3163d extends AbstractC2672i implements InterfaceC3206e {

    /* JADX INFO: renamed from: m */
    public C3292p f10827m;

    /* JADX INFO: renamed from: n */
    public int f10828n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C3166g f10829o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f10830p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ InterfaceC3204c f10831q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ InterfaceC3084P f10832r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3163d(C3166g c3166g, float f, InterfaceC3204c interfaceC3204c, InterfaceC3084P interfaceC3084P, InterfaceC2542c interfaceC2542c) {
        super(2, interfaceC2542c);
        this.f10829o = c3166g;
        this.f10830p = f;
        this.f10831q = interfaceC3204c;
        this.f10832r = interfaceC3084P;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        return ((C3163d) mo584k((InterfaceC0620v) obj, (InterfaceC2542c) obj2)).mo585n(C2246m.f7694a);
    }

    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: k */
    public final InterfaceC2542c mo584k(Object obj, InterfaceC2542c interfaceC2542c) {
        return new C3163d(this.f10829o, this.f10830p, this.f10831q, this.f10832r, interfaceC2542c);
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, java.util.List] */
    @Override // p179o3.AbstractC2664a
    /* JADX INFO: renamed from: n */
    public final Object mo585n(Object obj) {
        InterfaceC3204c interfaceC3204c;
        float fSignum;
        C3292p c3292p;
        Object objM5801a;
        float f;
        float f4;
        C3166g c3166g = this.f10829o;
        C1522a c1522a = c3166g.f10839i;
        int i4 = this.f10828n;
        InterfaceC3204c interfaceC3204c2 = this.f10831q;
        float f5 = 0.0f;
        EnumC2577a enumC2577a = EnumC2577a.f8847i;
        if (i4 == 0) {
            AbstractC3457a.m6026U(obj);
            C2887w c2887w = c3166g.f10840j;
            C2871l0 c2871l0 = AbstractC2873m0.f9837a;
            C0417j c0417j = new C0417j(c2887w.f9875a);
            C2874n c2874n = new C2874n(0.0f);
            float f6 = this.f10830p;
            float f7 = ((C2874n) c0417j.m976h(c2874n, new C2874n(f6))).f9846a;
            C3359d c3359d = (C3359d) c1522a.f5312j;
            int iM5941j = ((C3378w) c3359d.f11302o.getValue()).f11420c + c3359d.m5941j();
            if (iM5941j == 0) {
                interfaceC3204c = interfaceC3204c2;
                fSignum = 0.0f;
                f5 = 0.0f;
            } else {
                int i5 = f6 < 0.0f ? c3359d.f11291d + 1 : c3359d.f11291d;
                int iM6059p = AbstractC3457a.m6059p(((int) (f7 / iM5941j)) + i5, 0, c3359d.mo5940i());
                c3359d.m5941j();
                int i6 = ((C3378w) c3359d.f11302o.getValue()).f11420c;
                long j4 = i5;
                interfaceC3204c = interfaceC3204c2;
                long j5 = 1;
                long j6 = j4 - j5;
                int i7 = (int) (j6 < 0 ? 0L : j6);
                long j7 = j4 + j5;
                if (j7 > 2147483647L) {
                    j7 = 2147483647L;
                }
                int iAbs = Math.abs((AbstractC3457a.m6059p(AbstractC3457a.m6059p(iM6059p, i7, (int) j7), 0, c3359d.mo5940i()) - i5) * iM5941j) - iM5941j;
                if (iAbs < 0) {
                    iAbs = 0;
                }
                fSignum = iAbs == 0 ? iAbs : iAbs * Math.signum(f6);
            }
            if (Float.isNaN(fSignum)) {
                throw new IllegalStateException("calculateApproachOffset returned NaN. Please use a valid value.");
            }
            c3292p = new C3292p();
            float fSignum2 = Math.signum(f6) * Math.abs(fSignum);
            c3292p.f11161i = fSignum2;
            interfaceC3204c2 = interfaceC3204c;
            interfaceC3204c2.mo64h(new Float(fSignum2));
            float f8 = c3292p.f11161i;
            C3162c c3162c = new C3162c(c3292p, interfaceC3204c2, 1);
            this.f10827m = c3292p;
            this.f10828n = 1;
            objM5801a = C3166g.m5801a(c3166g, this.f10832r, f8, this.f10830p, c3162c, this);
            if (objM5801a != enumC2577a) {
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC3457a.m6026U(obj);
            return obj;
        }
        C3292p c3292p2 = this.f10827m;
        AbstractC3457a.m6026U(obj);
        c3292p = c3292p2;
        f5 = 0.0f;
        objM5801a = obj;
        C2872m c2872m = (C2872m) objM5801a;
        float fFloatValue = ((Number) c2872m.m5510b()).floatValue();
        C3359d c3359d2 = (C3359d) c1522a.f5312j;
        C3171l c3171l = c3359d2.m5939h().f11430m;
        ?? r11 = c3359d2.m5939h().f11418a;
        int size = r11.size();
        int i8 = 0;
        float f9 = Float.NEGATIVE_INFINITY;
        float f10 = Float.POSITIVE_INFINITY;
        while (i8 < size) {
            C3366k c3366k = (C3366k) r11.get(i8);
            C3378w c3378wM5939h = c3359d2.m5939h();
            EnumC3080L enumC3080L = c3378wM5939h.f11422e;
            float f11 = fFloatValue;
            EnumC3080L enumC3080L2 = EnumC3080L.f10571i;
            c3378wM5939h.m5954a();
            int i9 = c3359d2.m5939h().f11423f;
            int i10 = c3359d2.m5939h().f11421d;
            int i11 = c3359d2.m5939h().f11419b;
            int i12 = c3366k.f11378l;
            c3359d2.mo5940i();
            c3171l.getClass();
            float f12 = i12 - 0;
            if (f12 <= f5 && f12 > f9) {
                f9 = f12;
            }
            if (f12 >= f5 && f12 < f10) {
                f10 = f12;
            }
            i8++;
            fFloatValue = f11;
        }
        float f13 = fFloatValue;
        if (f9 == Float.NEGATIVE_INFINITY) {
            f9 = f10;
        }
        if (f10 == Float.POSITIVE_INFINITY) {
            f10 = f9;
        }
        boolean z4 = AbstractC2350m.m4585n(c3359d2) == f5;
        if (!c3359d2.m5937f()) {
            if (z4 || !AbstractC2350m.m4590s(c3359d2)) {
                f10 = f5;
            } else {
                f9 = f5;
                f10 = f9;
            }
        }
        if (c3359d2.m5936e()) {
            f = f9;
            f4 = f10;
        } else if (z4 || AbstractC2350m.m4590s(c3359d2)) {
            f4 = f10;
            f = f5;
        } else {
            f = f5;
            f4 = f;
        }
        float fFloatValue2 = ((Number) ((C0629b) c1522a.f5313k).mo955c(Float.valueOf(f13), Float.valueOf(f), Float.valueOf(f4))).floatValue();
        if (fFloatValue2 != f && fFloatValue2 != f4 && fFloatValue2 != f5) {
            throw new IllegalStateException(("Final Snapping Offset Should Be one of " + f + ", " + f4 + " or 0.0").toString());
        }
        if (fFloatValue2 == Float.POSITIVE_INFINITY || fFloatValue2 == Float.NEGATIVE_INFINITY) {
            fFloatValue2 = f5;
        }
        if (Float.isNaN(fFloatValue2)) {
            throw new IllegalStateException("calculateSnapOffset returned NaN. Please use a valid value.");
        }
        c3292p.f11161i = fFloatValue2;
        C2872m c2872mM5481h = AbstractC2854d.m5481h(c2872m, f5, 30);
        C2838P c2838p = c3166g.f10841k;
        C3162c c3162c2 = new C3162c(c3292p, interfaceC3204c2, 0);
        this.f10827m = null;
        this.f10828n = 2;
        float f14 = fFloatValue2;
        Object objM5805b = AbstractC3170k.m5805b(this.f10832r, f14, f14, c2872mM5481h, c2838p, c3162c2, this);
        return objM5805b == enumC2577a ? enumC2577a : objM5805b;
    }
}
