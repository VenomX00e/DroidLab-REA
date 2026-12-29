package p204u;

import p152i3.C2246m;
import p175n3.EnumC2577a;
import p179o3.AbstractC2666c;
import p190r.AbstractC2854d;
import p190r.C2838P;
import p190r.C2845X;
import p190r.C2872m;
import p190r.C2887w;
import p199t.InterfaceC3084P;
import p211v3.InterfaceC3204c;
import p216w3.C3292p;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: u.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3170k {

    /* JADX INFO: renamed from: a */
    public static final float f10859a = 400;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m5804a(InterfaceC3084P interfaceC3084P, float f, C2872m c2872m, C2887w c2887w, InterfaceC3204c interfaceC3204c, AbstractC2666c abstractC2666c) {
        C3167h c3167h;
        float f4;
        C3292p c3292p;
        if (abstractC2666c instanceof C3167h) {
            c3167h = (C3167h) abstractC2666c;
            int i4 = c3167h.f10847p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3167h.f10847p = i4 - Integer.MIN_VALUE;
            } else {
                c3167h = new C3167h(abstractC2666c);
            }
        } else {
            c3167h = new C3167h(abstractC2666c);
        }
        Object obj = c3167h.f10846o;
        int i5 = c3167h.f10847p;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            C3292p c3292p2 = new C3292p();
            boolean z4 = ((Number) c2872m.m5510b()).floatValue() == 0.0f;
            C3168i c3168i = new C3168i(f, c3292p2, interfaceC3084P, interfaceC3204c, 0);
            c3167h.f10844m = c2872m;
            c3167h.f10845n = c3292p2;
            c3167h.f10843l = f;
            c3167h.f10847p = 1;
            Object objM5478e = AbstractC2854d.m5478e(c2872m, c2887w, !z4, c3168i, c3167h);
            EnumC2577a enumC2577a = EnumC2577a.f8847i;
            if (objM5478e == enumC2577a) {
                return enumC2577a;
            }
            f4 = f;
            c3292p = c3292p2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f4 = c3167h.f10843l;
            c3292p = c3167h.f10845n;
            c2872m = c3167h.f10844m;
            AbstractC3457a.m6026U(obj);
        }
        return new C3160a(new Float(f4 - c3292p.f11161i), c2872m);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: b */
    public static final Object m5805b(InterfaceC3084P interfaceC3084P, float f, float f4, C2872m c2872m, C2838P c2838p, InterfaceC3204c interfaceC3204c, AbstractC2666c abstractC2666c) {
        C3169j c3169j;
        float fFloatValue;
        C2872m c2872m2;
        C3292p c3292p;
        float f5 = f;
        if (abstractC2666c instanceof C3169j) {
            c3169j = (C3169j) abstractC2666c;
            int i4 = c3169j.f10858q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3169j.f10858q = i4 - Integer.MIN_VALUE;
            } else {
                c3169j = new C3169j(abstractC2666c);
            }
        } else {
            c3169j = new C3169j(abstractC2666c);
        }
        C3169j c3169j2 = c3169j;
        Object obj = c3169j2.f10857p;
        int i5 = c3169j2.f10858q;
        if (i5 == 0) {
            AbstractC3457a.m6026U(obj);
            C3292p c3292p2 = new C3292p();
            fFloatValue = ((Number) c2872m.m5510b()).floatValue();
            Float f6 = new Float(f5);
            boolean z4 = ((Number) c2872m.m5510b()).floatValue() == 0.0f;
            C3168i c3168i = new C3168i(f4, c3292p2, interfaceC3084P, interfaceC3204c, 1);
            c3169j2.f10855n = c2872m;
            c3169j2.f10856o = c3292p2;
            c3169j2.f10853l = f5;
            c3169j2.f10854m = fFloatValue;
            c3169j2.f10858q = 1;
            Object objM5476c = AbstractC2854d.m5476c(c2872m, new C2845X(c2838p, c2872m.f9831i, c2872m.f9832j.getValue(), f6, c2872m.f9833k), !z4 ? c2872m.f9834l : Long.MIN_VALUE, c3168i, c3169j2);
            Object obj2 = EnumC2577a.f8847i;
            if (objM5476c != obj2) {
                objM5476c = C2246m.f7694a;
            }
            if (objM5476c == obj2) {
                return obj2;
            }
            c2872m2 = c2872m;
            c3292p = c3292p2;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            float f7 = c3169j2.f10854m;
            float f8 = c3169j2.f10853l;
            c3292p = c3169j2.f10856o;
            c2872m2 = c3169j2.f10855n;
            AbstractC3457a.m6026U(obj);
            fFloatValue = f7;
            f5 = f8;
        }
        return new C3160a(new Float(f5 - c3292p.f11161i), AbstractC2854d.m5481h(c2872m2, m5806c(((Number) c2872m2.m5510b()).floatValue(), fFloatValue), 29));
    }

    /* JADX INFO: renamed from: c */
    public static final float m5806c(float f, float f4) {
        if (f4 == 0.0f) {
            return 0.0f;
        }
        return (f4 <= 0.0f ? f >= f4 : f <= f4) ? f : f4;
    }
}
