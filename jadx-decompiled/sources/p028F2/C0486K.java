package p028F2;

import p011C0.C0065l;
import p020E.AbstractC0403l;
import p035H.C0741q;
import p035H.InterfaceC0706a1;
import p080R0.AbstractC1312d;
import p112a0.C1551J;
import p112a0.C1574r;
import p152i3.C2246m;
import p185q.C2721l;
import p190r.C2827E;
import p211v3.InterfaceC3208g;
import p216w3.AbstractC3284h;
import p223y0.C3382A;

/* JADX INFO: renamed from: F2.K */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0486K implements InterfaceC3208g {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2289i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC0706a1 f2290j;

    public /* synthetic */ C0486K(C2827E c2827e, int i4) {
        this.f2289i = i4;
        this.f2290j = c2827e;
    }

    @Override // p211v3.InterfaceC3208g
    /* JADX INFO: renamed from: j */
    public final Object mo1040j(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f2289i) {
            case 0:
                char cCharValue = ((Character) obj2).charValue();
                AbstractC3284h.m5898e((C2721l) obj, "$this$AnimatedContent");
                String strValueOf = String.valueOf(cCharValue);
                long jM2390v = AbstractC1312d.m2390v(84);
                C0065l c0065l = C0065l.f179m;
                AbstractC0403l.m958a(strValueOf, null, C1574r.m2986b(((Number) this.f2290j.getValue()).floatValue(), AbstractC0487L.f2291a), jM2390v, null, c0065l, null, 0L, 0L, 0, false, 0, 0, new C3382A(new C1551J(AbstractC0487L.f2292b, 36.0f, 2), 16769023), (C0741q) obj3, 199680, 1572864, 65490);
                break;
            default:
                char cCharValue2 = ((Character) obj2).charValue();
                AbstractC3284h.m5898e((C2721l) obj, "$this$AnimatedContent");
                String strValueOf2 = String.valueOf(cCharValue2);
                long jM2390v2 = AbstractC1312d.m2390v(72);
                C0065l c0065l2 = C0065l.f178l;
                AbstractC0403l.m958a(strValueOf2, null, C1574r.m2986b(((Number) this.f2290j.getValue()).floatValue(), AbstractC0476E0.f2228a), jM2390v2, null, c0065l2, null, 0L, 0L, 0, false, 0, 0, new C3382A(new C1551J(C1574r.m2986b(0.95f, AbstractC0476E0.f2229b), 28.0f, 2), 16769023), (C0741q) obj3, 199680, 1572864, 65490);
                break;
        }
        return C2246m.f7694a;
    }
}
