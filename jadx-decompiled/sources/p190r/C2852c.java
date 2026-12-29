package p190r;

import p029F3.AbstractC0624y;
import p035H.C0702Z;
import p035H.C0713d;
import p035H.C0732l0;
import p179o3.AbstractC2672i;
import p216w3.AbstractC3284h;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2852c {

    /* JADX INFO: renamed from: a */
    public final C2871l0 f9731a;

    /* JADX INFO: renamed from: b */
    public final Object f9732b;

    /* JADX INFO: renamed from: c */
    public final C2872m f9733c;

    /* JADX INFO: renamed from: d */
    public final C0732l0 f9734d;

    /* JADX INFO: renamed from: e */
    public final C0732l0 f9735e;

    /* JADX INFO: renamed from: f */
    public final C2836N f9736f;

    /* JADX INFO: renamed from: g */
    public final AbstractC2882r f9737g;

    /* JADX INFO: renamed from: h */
    public final AbstractC2882r f9738h;

    /* JADX INFO: renamed from: i */
    public final AbstractC2882r f9739i;

    /* JADX INFO: renamed from: j */
    public final AbstractC2882r f9740j;

    public C2852c(Object obj, C2871l0 c2871l0, Object obj2) {
        this.f9731a = c2871l0;
        this.f9732b = obj2;
        C2872m c2872m = new C2872m(c2871l0, obj, null, 60);
        this.f9733c = c2872m;
        Boolean bool = Boolean.FALSE;
        C0702Z c0702z = C0702Z.f2914n;
        this.f9734d = C0713d.m1369G(bool, c0702z);
        this.f9735e = C0713d.m1369G(obj, c0702z);
        this.f9736f = new C2836N();
        new C2838P(1500.0f, obj2);
        AbstractC2882r abstractC2882r = c2872m.f9833k;
        boolean z4 = abstractC2882r instanceof C2874n;
        AbstractC2882r abstractC2882r2 = z4 ? AbstractC2854d.f9758e : abstractC2882r instanceof C2876o ? AbstractC2854d.f9759f : abstractC2882r instanceof C2878p ? AbstractC2854d.f9760g : AbstractC2854d.f9761h;
        this.f9737g = abstractC2882r2;
        AbstractC2882r abstractC2882r3 = z4 ? AbstractC2854d.f9754a : abstractC2882r instanceof C2876o ? AbstractC2854d.f9755b : abstractC2882r instanceof C2878p ? AbstractC2854d.f9756c : AbstractC2854d.f9757d;
        this.f9738h = abstractC2882r3;
        this.f9739i = abstractC2882r2;
        this.f9740j = abstractC2882r3;
    }

    /* JADX INFO: renamed from: a */
    public static final Object m5467a(C2852c c2852c, Object obj) {
        C2871l0 c2871l0 = c2852c.f9731a;
        AbstractC2882r abstractC2882r = c2852c.f9740j;
        AbstractC2882r abstractC2882r2 = c2852c.f9739i;
        if (!AbstractC3284h.m5894a(abstractC2882r2, c2852c.f9737g) || !AbstractC3284h.m5894a(abstractC2882r, c2852c.f9738h)) {
            AbstractC2882r abstractC2882r3 = (AbstractC2882r) c2871l0.f9829a.mo64h(obj);
            int iMo5512b = abstractC2882r3.mo5512b();
            boolean z4 = false;
            for (int i4 = 0; i4 < iMo5512b; i4++) {
                if (abstractC2882r3.mo5511a(i4) < abstractC2882r2.mo5511a(i4) || abstractC2882r3.mo5511a(i4) > abstractC2882r.mo5511a(i4)) {
                    abstractC2882r3.mo5515e(AbstractC3457a.m6058o(abstractC2882r3.mo5511a(i4), abstractC2882r2.mo5511a(i4), abstractC2882r.mo5511a(i4)), i4);
                    z4 = true;
                }
            }
            if (z4) {
                return c2871l0.f9830b.mo64h(abstractC2882r3);
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static Object m5468b(C2852c c2852c, Object obj, InterfaceC2870l interfaceC2870l, AbstractC2672i abstractC2672i) {
        Object objMo64h = c2852c.f9731a.f9830b.mo64h(c2852c.f9733c.f9833k);
        Object objM5469c = c2852c.m5469c();
        C2871l0 c2871l0 = c2852c.f9731a;
        C2845X c2845x = new C2845X(interfaceC2870l, c2871l0, objM5469c, obj, (AbstractC2882r) c2871l0.f9829a.mo64h(objMo64h));
        long j4 = c2852c.f9733c.f9834l;
        C2836N c2836n = c2852c.f9736f;
        C2848a c2848a = new C2848a(c2852c, objMo64h, c2845x, j4, null);
        c2836n.getClass();
        return AbstractC0624y.m1203f(new C2835M(c2836n, c2848a, null), abstractC2672i);
    }

    /* JADX INFO: renamed from: c */
    public final Object m5469c() {
        return this.f9733c.f9832j.getValue();
    }
}
