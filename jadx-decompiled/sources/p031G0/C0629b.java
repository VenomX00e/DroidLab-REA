package p031G0;

import android.graphics.Typeface;
import android.text.Spannable;
import p001A0.C0006b;
import p008B2.C0039g;
import p011C0.AbstractC0070q;
import p011C0.C0059f;
import p011C0.C0063j;
import p011C0.C0064k;
import p011C0.C0065l;
import p011C0.C0073t;
import p026F0.C0448c;
import p026F0.C0449d;
import p029F3.AbstractC0624y;
import p038H3.AbstractC0777j;
import p038H3.C0770c;
import p045J0.EnumC0914j;
import p107Z.C1506c;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p158k0.C2394m;
import p163l0.AbstractC2517d;
import p163l0.C2516c;
import p199t.C3076H;
import p199t.C3107g0;
import p199t.C3128r;
import p199t.EnumC3080L;
import p204u.AbstractC3170k;
import p211v3.InterfaceC3207f;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p222y.C3359d;
import p223y0.C3405u;

/* JADX INFO: renamed from: G0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0629b extends AbstractC3285i implements InterfaceC3207f {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f2617j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2618k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f2619l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0629b(Object obj, int i4, Object obj2) {
        super(3);
        this.f2617j = i4;
        this.f2618k = obj;
        this.f2619l = obj2;
    }

    @Override // p211v3.InterfaceC3207f
    /* JADX INFO: renamed from: c */
    public final Object mo955c(Object obj, Object obj2, Object obj3) {
        Typeface typeface;
        boolean zM4590s;
        switch (this.f2617j) {
            case 0:
                C3405u c3405u = (C3405u) obj;
                int iIntValue = ((Number) obj2).intValue();
                int iIntValue2 = ((Number) obj3).intValue();
                Spannable spannable = (Spannable) this.f2618k;
                C0448c c0448c = (C0448c) this.f2619l;
                AbstractC0070q abstractC0070q = c3405u.f11572f;
                C0065l c0065l = c3405u.f11569c;
                if (c0065l == null) {
                    c0065l = C0065l.f179m;
                }
                C0063j c0063j = c3405u.f11570d;
                int i4 = c0063j != null ? c0063j.f174a : 0;
                C0064k c0064k = c3405u.f11571e;
                int i5 = c0064k != null ? c0064k.f175a : 1;
                C0449d c0449d = c0448c.f2141j;
                C0073t c0073tM141b = ((C0059f) c0449d.f2146m).m141b(abstractC0070q, c0065l, i4, i5);
                if (c0073tM141b instanceof C0073t) {
                    Object obj4 = c0073tM141b.f202i;
                    AbstractC3284h.m5896c(obj4, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj4;
                } else {
                    C0039g c0039g = new C0039g(c0073tM141b, c0449d.f2151r);
                    c0449d.f2151r = c0039g;
                    Object obj5 = c0039g.f100l;
                    AbstractC3284h.m5896c(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj5;
                }
                spannable.setSpan(new C0006b(1, typeface), iIntValue, iIntValue2, 33);
                return C2246m.f7694a;
            case 1:
                C2394m c2394m = (C2394m) obj;
                C2394m c2394m2 = (C2394m) obj2;
                long j4 = ((C1506c) obj3).f5254a;
                C3107g0 c3107g0 = (C3107g0) this.f2618k;
                if (((Boolean) c3107g0.f10655y.mo64h(c2394m)).booleanValue()) {
                    if (!c3107g0.f10641D) {
                        if (c3107g0.f10639B == null) {
                            c3107g0.f10639B = AbstractC0777j.m1561a(Integer.MAX_VALUE, 6, null);
                        }
                        c3107g0.f10641D = true;
                        AbstractC0624y.m1215r(c3107g0.m2418q0(), null, new C3076H(c3107g0, null), 3);
                    }
                    AbstractC2517d.m4917j((C2516c) this.f2619l, c2394m);
                    long jM2725g = C1506c.m2725g(c2394m2.f8309c, j4);
                    C0770c c0770c = c3107g0.f10639B;
                    if (c0770c != null) {
                        c0770c.mo1552q(new C3128r(jM2725g));
                    }
                }
                return C2246m.f7694a;
            default:
                float fFloatValue = ((Number) obj).floatValue();
                float fFloatValue2 = ((Number) obj2).floatValue();
                float fFloatValue3 = ((Number) obj3).floatValue();
                C3359d c3359d = (C3359d) this.f2618k;
                EnumC0914j enumC0914j = (EnumC0914j) this.f2619l;
                char c2 = 0;
                if (c3359d.m5939h().f11422e == EnumC3080L.f10571i || enumC0914j == EnumC0914j.f3546i) {
                    zM4590s = AbstractC2350m.m4590s(c3359d);
                } else {
                    zM4590s = !AbstractC2350m.m4590s(c3359d);
                }
                int i6 = c3359d.m5939h().f11419b;
                float fM4585n = i6 == 0 ? 0.0f : AbstractC2350m.m4585n(c3359d) / i6;
                float f = fM4585n - ((int) fM4585n);
                if (Math.abs(fFloatValue) >= c3359d.f11303p.mo1711r(AbstractC3170k.f10859a)) {
                    c2 = fFloatValue > 0.0f ? (char) 1 : (char) 2;
                }
                if (c2 == 0) {
                    fFloatValue2 = Math.abs(f) > 0.5f ? fFloatValue3 : fFloatValue3;
                } else if (c2 != 1) {
                    if (c2 != 2) {
                        fFloatValue2 = 0.0f;
                    }
                }
                return Float.valueOf(fFloatValue2);
        }
    }
}
