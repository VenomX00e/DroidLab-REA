package p010C;

import java.util.ArrayList;
import java.util.List;
import p011C0.InterfaceC0057d;
import p018D2.C0321m0;
import p026F0.C0449d;
import p045J0.C0905a;
import p045J0.EnumC0914j;
import p045J0.InterfaceC0906b;
import p079R.C1293k;
import p107Z.C1507d;
import p111a.AbstractC1541a;
import p112a0.C1574r;
import p156j3.AbstractC2349l;
import p156j3.AbstractC2350m;
import p156j3.AbstractC2355r;
import p156j3.C2357t;
import p183p2.AbstractC2686a;
import p186q0.AbstractC2739D;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;
import p223y0.C3382A;
import p223y0.C3385a;
import p223y0.C3387c;
import p223y0.C3394j;
import p223y0.C3395k;
import p223y0.C3407w;
import p223y0.C3408x;
import p226y3.AbstractC3457a;
import p228z0.C3487w;

/* JADX INFO: renamed from: C.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0050f extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f147j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C0053i f148k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0050f(C0053i c0053i, int i4) {
        super(1);
        this.f147j = i4;
        this.f148k = c0053i;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v6 */
    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        InterfaceC0906b interfaceC0906b;
        C3408x c3408x;
        int i4;
        int i5;
        int iM1696g;
        C3408x c3408x2;
        switch (this.f147j) {
            case 0:
                List list = (List) obj;
                C0053i c0053i = this.f148k;
                C0048d c0048dM137C0 = c0053i.m137C0();
                C3382A c3382aM5955b = C3382A.m5955b(c0053i.f160w, C1574r.f5403g, 0L, null, null, null, 0L, 0, 0L, 16777214);
                EnumC0914j enumC0914j = c0048dM137C0.f141o;
                if (enumC0914j == null || (interfaceC0906b = c0048dM137C0.f135i) == null) {
                    c3408x = null;
                } else {
                    C3387c c3387c = new C3387c(c0048dM137C0.f127a, null, null, null);
                    if (c0048dM137C0.f136j == null || c0048dM137C0.f140n == null) {
                        c3408x = null;
                    } else {
                        long jM1690a = C0905a.m1690a(c0048dM137C0.f142p, 0, 0);
                        int i6 = c0048dM137C0.f132f;
                        boolean z4 = c0048dM137C0.f131e;
                        int i7 = c0048dM137C0.f130d;
                        InterfaceC0057d interfaceC0057d = c0048dM137C0.f129c;
                        C2357t c2357t = C2357t.f8136i;
                        C3407w c3407w = new C3407w(c3387c, c3382aM5955b, c2357t, i6, z4, i7, interfaceC0906b, enumC0914j, interfaceC0057d, jM1690a);
                        C0321m0 c0321m0 = new C0321m0(c3387c, c3382aM5955b, c2357t, interfaceC0906b, interfaceC0057d);
                        int i8 = c0048dM137C0.f132f;
                        boolean z5 = c0048dM137C0.f130d == 2;
                        C1293k c1293k = new C1293k();
                        c1293k.f4685c = c0321m0;
                        c1293k.f4683a = i8;
                        if (C0905a.m1699j(jM1690a) != 0 || C0905a.m1698i(jM1690a) != 0) {
                            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = (ArrayList) c0321m0.f1424n;
                        int size = arrayList2.size();
                        int i9 = 0;
                        int i10 = 0;
                        float f = 0.0f;
                        while (true) {
                            if (i9 < size) {
                                C3395k c3395k = (C3395k) arrayList2.get(i9);
                                C0449d c0449d = c3395k.f11484a;
                                int iM1697h = C0905a.m1697h(jM1690a);
                                if (C0905a.m1692c(jM1690a)) {
                                    i5 = i9;
                                    iM1696g = C0905a.m1696g(jM1690a) - ((int) Math.ceil(f));
                                    if (iM1696g < 0) {
                                        iM1696g = 0;
                                    }
                                } else {
                                    i5 = i9;
                                    iM1696g = C0905a.m1696g(jM1690a);
                                }
                                float f4 = f;
                                int i11 = i5;
                                C3385a c3385a = new C3385a(c0449d, c1293k.f4683a - i10, z5, AbstractC1541a.m2824e(iM1697h, iM1696g, 5));
                                float fM5958b = c3385a.m5958b() + f4;
                                C3487w c3487w = c3385a.f11451d;
                                int i12 = i10 + c3487w.f11795e;
                                i4 = i12;
                                arrayList.add(new C3394j(c3385a, c3395k.f11485b, c3395k.f11486c, i10, i12, f4, fM5958b));
                                if (!c3487w.f11793c && (i4 != c1293k.f4683a || i11 == AbstractC2350m.m4588q((ArrayList) ((C0321m0) c1293k.f4685c).f1424n))) {
                                    i9 = i11 + 1;
                                    i10 = i4;
                                    f = fM5958b;
                                }
                            } else {
                                i4 = i10;
                            }
                        }
                        c1293k.f4684b = i4;
                        c1293k.f4687e = arrayList;
                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                        int size2 = arrayList.size();
                        int i13 = 0;
                        while (i13 < size2) {
                            C3394j c3394j = (C3394j) arrayList.get(i13);
                            ?? r13 = c3394j.f11477a.f11453f;
                            ArrayList arrayList4 = new ArrayList(r13.size());
                            int size3 = r13.size();
                            int i14 = 0;
                            ?? r14 = r13;
                            while (i14 < size3) {
                                C1507d c1507d = (C1507d) r14.get(i14);
                                arrayList4.add(c1507d != null ? c1507d.m2733e(AbstractC2686a.m5193e(0.0f, c3394j.f11482f)) : null);
                                i14++;
                                size2 = size2;
                                c3394j = c3394j;
                                r14 = r14;
                            }
                            AbstractC2355r.m4600L(arrayList4, arrayList3);
                            i13++;
                            size2 = size2;
                        }
                        if (arrayList3.size() < ((List) ((C0321m0) c1293k.f4685c).f1421k).size()) {
                            int size4 = ((List) ((C0321m0) c1293k.f4685c).f1421k).size() - arrayList3.size();
                            ArrayList arrayList5 = new ArrayList(size4);
                            for (int i15 = 0; i15 < size4; i15++) {
                                arrayList5.add(null);
                            }
                            arrayList3 = AbstractC2349l.m4556b0(arrayList3, arrayList5);
                        }
                        c1293k.f4686d = arrayList3;
                        c3408x = new C3408x(c3407w, c1293k, c0048dM137C0.f138l);
                    }
                }
                if (c3408x != null) {
                    list.add(c3408x);
                    c3408x2 = c3408x;
                } else {
                    c3408x2 = null;
                }
                return Boolean.valueOf(c3408x2 != null);
            case 1:
                String str = ((C3387c) obj).f11458i;
                C0053i c0053i2 = this.f148k;
                C0049e c0049e = c0053i2.f158F;
                if (c0049e == null) {
                    C0049e c0049e2 = new C0049e(c0053i2.f159v, str);
                    C0048d c0048d = new C0048d(str, c0053i2.f160w, c0053i2.f161x, c0053i2.f162y, c0053i2.f163z, c0053i2.f153A, c0053i2.f154B);
                    c0048d.m134a(c0053i2.m137C0().f135i);
                    c0049e2.f146d = c0048d;
                    c0053i2.f158F = c0049e2;
                } else if (!AbstractC3284h.m5894a(str, c0049e.f144b)) {
                    c0049e.f144b = str;
                    C0048d c0048d2 = c0049e.f146d;
                    if (c0048d2 != null) {
                        C3382A c3382a = c0053i2.f160w;
                        InterfaceC0057d interfaceC0057d2 = c0053i2.f161x;
                        int i16 = c0053i2.f162y;
                        boolean z6 = c0053i2.f163z;
                        int i17 = c0053i2.f153A;
                        int i18 = c0053i2.f154B;
                        c0048d2.f127a = str;
                        c0048d2.f128b = c3382a;
                        c0048d2.f129c = interfaceC0057d2;
                        c0048d2.f130d = i16;
                        c0048d2.f131e = z6;
                        c0048d2.f132f = i17;
                        c0048d2.f133g = i18;
                        c0048d2.f136j = null;
                        c0048d2.f140n = null;
                        c0048d2.f141o = null;
                        c0048d2.f142p = AbstractC1541a.m2795A(0, 0, 0, 0);
                        c0048d2.f138l = AbstractC3457a.m6040e(0, 0);
                        c0048d2.f137k = false;
                    }
                }
                AbstractC2739D.m5291o(c0053i2);
                AbstractC2739D.m5290n(c0053i2);
                AbstractC2739D.m5289m(c0053i2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C0053i c0053i3 = this.f148k;
                C0049e c0049e3 = c0053i3.f158F;
                if (c0049e3 == null) {
                    return Boolean.FALSE;
                }
                c0049e3.f145c = zBooleanValue;
                AbstractC2739D.m5291o(c0053i3);
                AbstractC2739D.m5290n(c0053i3);
                AbstractC2739D.m5289m(c0053i3);
                return Boolean.TRUE;
        }
    }
}
