package p186q0;

import p044J.C0902d;
import p112a0.C1555N;
import p152i3.C2246m;
import p159k1.C2412i;
import p191r0.C2974r;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2765c extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C2765c f9503k;

    /* JADX INFO: renamed from: l */
    public static final C2765c f9504l;

    /* JADX INFO: renamed from: m */
    public static final C2765c f9505m;

    /* JADX INFO: renamed from: n */
    public static final C2765c f9506n;

    /* JADX INFO: renamed from: o */
    public static final C2765c f9507o;

    /* JADX INFO: renamed from: p */
    public static final C2765c f9508p;

    /* JADX INFO: renamed from: q */
    public static final C2765c f9509q;

    /* JADX INFO: renamed from: r */
    public static final C2765c f9510r;

    /* JADX INFO: renamed from: s */
    public static final C2765c f9511s;

    /* JADX INFO: renamed from: t */
    public static final C2765c f9512t;

    /* JADX INFO: renamed from: u */
    public static final C2765c f9513u;

    /* JADX INFO: renamed from: v */
    public static final C2765c f9514v;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9515j;

    static {
        int i4 = 1;
        f9503k = new C2765c(i4, 0);
        f9504l = new C2765c(i4, 1);
        f9505m = new C2765c(i4, 2);
        f9506n = new C2765c(i4, 3);
        f9507o = new C2765c(i4, 4);
        f9508p = new C2765c(i4, 5);
        f9509q = new C2765c(i4, 6);
        f9510r = new C2765c(i4, 7);
        f9511s = new C2765c(i4, 8);
        f9512t = new C2765c(i4, 9);
        f9513u = new C2765c(i4, 10);
        f9514v = new C2765c(i4, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2765c(int i4, int i5) {
        super(i4);
        this.f9515j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f9515j) {
            case 0:
                ((C2763b) obj).m5406E0();
                break;
            case 1:
                C2780j0 c2780j0 = (C2780j0) obj;
                if (c2780j0.mo5259s()) {
                    c2780j0.f9544j.m5331b0(c2780j0);
                }
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                InterfaceC2770e0 interfaceC2770e0 = ((AbstractC2760Z) obj).f9490K;
                if (interfaceC2770e0 != null) {
                    interfaceC2770e0.invalidate();
                }
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                AbstractC2760Z abstractC2760Z = (AbstractC2760Z) obj;
                if (abstractC2760Z.mo5259s()) {
                    C2795r c2795r = abstractC2760Z.f9486G;
                    if (c2795r == null) {
                        abstractC2760Z.m5389a1(true);
                    } else {
                        C2795r c2795r2 = AbstractC2760Z.f9477M;
                        c2795r2.getClass();
                        c2795r2.f9564a = c2795r.f9564a;
                        c2795r2.f9565b = c2795r.f9565b;
                        c2795r2.f9566c = c2795r.f9566c;
                        c2795r2.f9567d = c2795r.f9567d;
                        c2795r2.f9568e = c2795r.f9568e;
                        abstractC2760Z.m5389a1(true);
                        if (c2795r2.f9564a != c2795r.f9564a || c2795r2.f9565b != c2795r.f9565b || c2795r2.f9566c != c2795r.f9566c || c2795r2.f9567d != c2795r.f9567d || !C1555N.m2865a(c2795r2.f9568e, c2795r.f9568e)) {
                            C2736A c2736a = abstractC2760Z.f9491s;
                            C2744I c2744i = c2736a.f9310D;
                            if (c2744i.f9413n > 0) {
                                if (c2744i.f9412m || c2744i.f9411l) {
                                    c2736a.m5238O(false);
                                }
                                c2744i.f9417r.m5317e0();
                            }
                            InterfaceC2772f0 interfaceC2772f0 = c2736a.f9328q;
                            if (interfaceC2772f0 != null) {
                                C2974r c2974r = (C2974r) interfaceC2772f0;
                                ((C0902d) c2974r.f10202O.f9445e.f5312j).m1675c(c2736a);
                                c2736a.f9316J = true;
                                c2974r.m5662D(null);
                            }
                        }
                    }
                }
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C2766c0 c2766c0 = (C2766c0) obj;
                if (c2766c0.mo5259s()) {
                    c2766c0.f9516i.mo2546H();
                }
                break;
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                C2736A c2736a2 = (C2736A) obj;
                if (c2736a2.m5227C()) {
                    c2736a2.m5238O(false);
                }
                break;
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                C2736A c2736a3 = (C2736A) obj;
                if (c2736a3.m5227C()) {
                    c2736a3.m5238O(false);
                }
                break;
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                C2736A c2736a4 = (C2736A) obj;
                if (c2736a4.m5227C()) {
                    c2736a4.m5237M(false);
                }
                break;
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C2736A c2736a5 = (C2736A) obj;
                if (c2736a5.m5227C()) {
                    c2736a5.m5237M(false);
                }
                break;
            case 9:
                C2736A c2736a6 = (C2736A) obj;
                if (c2736a6.m5227C()) {
                    C2736A.m5222N(c2736a6, false, 7);
                }
                break;
            case 10:
                C2736A c2736a7 = (C2736A) obj;
                if (c2736a7.m5227C()) {
                    C2736A.m5223P(c2736a7, false, 7);
                }
                break;
            default:
                C2736A c2736a8 = (C2736A) obj;
                if (c2736a8.m5227C()) {
                    c2736a8.m5225A();
                }
                break;
        }
        return C2246m.f7694a;
    }
}
