package p223y0;

import java.util.ArrayList;
import java.util.List;
import p002A1.C0017c;
import p011C0.C0063j;
import p011C0.C0064k;
import p011C0.C0065l;
import p011C0.C0072s;
import p021E0.C0404a;
import p021E0.C0405b;
import p040I0.C0820a;
import p040I0.C0825f;
import p040I0.C0826g;
import p040I0.C0827h;
import p040I0.C0830k;
import p040I0.C0831l;
import p045J0.C0916l;
import p045J0.C0917m;
import p075Q.C1245b;
import p107Z.C1506c;
import p112a0.AbstractC1570n;
import p112a0.C1551J;
import p112a0.C1574r;
import p156j3.AbstractC2350m;
import p156j3.C2357t;
import p159k1.C2412i;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3284h;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: y0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C3401q extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: A */
    public static final C3401q f11499A;

    /* JADX INFO: renamed from: B */
    public static final C3401q f11500B;

    /* JADX INFO: renamed from: C */
    public static final C3401q f11501C;

    /* JADX INFO: renamed from: D */
    public static final C3401q f11502D;

    /* JADX INFO: renamed from: E */
    public static final C3401q f11503E;

    /* JADX INFO: renamed from: F */
    public static final C3401q f11504F;

    /* JADX INFO: renamed from: k */
    public static final C3401q f11505k;

    /* JADX INFO: renamed from: l */
    public static final C3401q f11506l;

    /* JADX INFO: renamed from: m */
    public static final C3401q f11507m;

    /* JADX INFO: renamed from: n */
    public static final C3401q f11508n;

    /* JADX INFO: renamed from: o */
    public static final C3401q f11509o;

    /* JADX INFO: renamed from: p */
    public static final C3401q f11510p;

    /* JADX INFO: renamed from: q */
    public static final C3401q f11511q;

    /* JADX INFO: renamed from: r */
    public static final C3401q f11512r;

    /* JADX INFO: renamed from: s */
    public static final C3401q f11513s;

    /* JADX INFO: renamed from: t */
    public static final C3401q f11514t;

    /* JADX INFO: renamed from: u */
    public static final C3401q f11515u;

    /* JADX INFO: renamed from: v */
    public static final C3401q f11516v;

    /* JADX INFO: renamed from: w */
    public static final C3401q f11517w;

    /* JADX INFO: renamed from: x */
    public static final C3401q f11518x;

    /* JADX INFO: renamed from: y */
    public static final C3401q f11519y;

    /* JADX INFO: renamed from: z */
    public static final C3401q f11520z;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11521j;

    static {
        int i4 = 2;
        f11505k = new C3401q(i4, 0);
        f11506l = new C3401q(i4, 1);
        f11507m = new C3401q(i4, 2);
        f11508n = new C3401q(i4, 3);
        f11509o = new C3401q(i4, 4);
        f11510p = new C3401q(i4, 5);
        f11511q = new C3401q(i4, 6);
        f11512r = new C3401q(i4, 7);
        f11513s = new C3401q(i4, 8);
        f11514t = new C3401q(i4, 9);
        f11515u = new C3401q(i4, 10);
        f11516v = new C3401q(i4, 11);
        f11517w = new C3401q(i4, 12);
        f11518x = new C3401q(i4, 13);
        f11519y = new C3401q(i4, 14);
        f11520z = new C3401q(i4, 15);
        f11499A = new C3401q(i4, 16);
        f11500B = new C3401q(i4, 17);
        f11501C = new C3401q(i4, 18);
        f11502D = new C3401q(i4, 19);
        f11503E = new C3401q(i4, 20);
        f11504F = new C3401q(i4, 21);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3401q(int i4, int i5) {
        super(i4);
        this.f11521j = i5;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        EnumC3389e enumC3389e;
        int i4 = 0;
        switch (this.f11521j) {
            case 0:
                C1245b c1245b = (C1245b) obj;
                C3387c c3387c = (C3387c) obj2;
                String str = c3387c.f11458i;
                C0072s c0072s = AbstractC3404t.f11547a;
                List list = c3387c.f11459j;
                List list2 = C2357t.f8136i;
                if (list == null) {
                    list = list2;
                }
                C0072s c0072s2 = AbstractC3404t.f11547a;
                Object objM5965a = AbstractC3404t.m5965a(list, c0072s2, c1245b);
                List list3 = c3387c.f11460k;
                if (list3 != null) {
                    list2 = list3;
                }
                return AbstractC2350m.m4576e(str, objM5965a, AbstractC3404t.m5965a(list2, c0072s2, c1245b), AbstractC3404t.m5965a(c3387c.f11461l, c0072s2, c1245b));
            case 1:
                C1245b c1245b2 = (C1245b) obj;
                List list4 = (List) obj2;
                ArrayList arrayList = new ArrayList(list4.size());
                int size = list4.size();
                while (i4 < size) {
                    arrayList.add(AbstractC3404t.m5965a((C3386b) list4.get(i4), AbstractC3404t.f11548b, c1245b2));
                    i4++;
                }
                return arrayList;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C1245b c1245b3 = (C1245b) obj;
                C3386b c3386b = (C3386b) obj2;
                Object objM5965a2 = c3386b.f11454a;
                if (objM5965a2 instanceof C3397m) {
                    enumC3389e = EnumC3389e.f11463i;
                } else if (objM5965a2 instanceof C3405u) {
                    enumC3389e = EnumC3389e.f11464j;
                } else if (objM5965a2 instanceof C3384C) {
                    enumC3389e = EnumC3389e.f11465k;
                } else if (objM5965a2 instanceof C3383B) {
                    enumC3389e = EnumC3389e.f11466l;
                } else if (objM5965a2 instanceof C3391g) {
                    enumC3389e = EnumC3389e.f11467m;
                } else {
                    enumC3389e = objM5965a2 instanceof C3390f ? EnumC3389e.f11468n : EnumC3389e.f11469o;
                }
                switch (enumC3389e.ordinal()) {
                    case 0:
                        AbstractC3284h.m5896c(objM5965a2, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        objM5965a2 = AbstractC3404t.m5965a((C3397m) objM5965a2, AbstractC3404t.f11553g, c1245b3);
                        break;
                    case 1:
                        AbstractC3284h.m5896c(objM5965a2, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        objM5965a2 = AbstractC3404t.m5965a((C3405u) objM5965a2, AbstractC3404t.f11554h, c1245b3);
                        break;
                    case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                        AbstractC3284h.m5896c(objM5965a2, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        objM5965a2 = AbstractC3404t.m5965a((C3384C) objM5965a2, AbstractC3404t.f11549c, c1245b3);
                        break;
                    case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                        AbstractC3284h.m5896c(objM5965a2, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        objM5965a2 = AbstractC3404t.m5965a((C3383B) objM5965a2, AbstractC3404t.f11550d, c1245b3);
                        break;
                    case C2412i.LONG_FIELD_NUMBER /* 4 */:
                        AbstractC3284h.m5896c(objM5965a2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        objM5965a2 = AbstractC3404t.m5965a((C3391g) objM5965a2, AbstractC3404t.f11551e, c1245b3);
                        break;
                    case C2412i.STRING_FIELD_NUMBER /* 5 */:
                        AbstractC3284h.m5896c(objM5965a2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        objM5965a2 = AbstractC3404t.m5965a((C3390f) objM5965a2, AbstractC3404t.f11552f, c1245b3);
                        break;
                    case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                        C0072s c0072s3 = AbstractC3404t.f11547a;
                        break;
                    default:
                        throw new C0017c();
                }
                return AbstractC2350m.m4576e(enumC3389e, objM5965a2, Integer.valueOf(c3386b.f11455b), Integer.valueOf(c3386b.f11456c), c3386b.f11457d);
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return Float.valueOf(((C0820a) obj2).f3229a);
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C3390f c3390f = (C3390f) obj2;
                String str2 = c3390f.f11471a;
                C0072s c0072s4 = AbstractC3404t.f11547a;
                return AbstractC2350m.m4576e(str2, AbstractC3404t.m5965a(c3390f.f11472b, AbstractC3404t.f11555i, (C1245b) obj));
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                long j4 = ((C1574r) obj2).f5405a;
                return j4 == 16 ? Boolean.FALSE : Integer.valueOf(AbstractC1570n.m2977r(j4));
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return Integer.valueOf(((C0065l) obj2).f185i);
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                C3391g c3391g = (C3391g) obj2;
                String str3 = c3391g.f11473a;
                C0072s c0072s5 = AbstractC3404t.f11547a;
                return AbstractC2350m.m4576e(str3, AbstractC3404t.m5965a(c3391g.f11474b, AbstractC3404t.f11555i, (C1245b) obj));
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C1245b c1245b4 = (C1245b) obj;
                List list5 = ((C0405b) obj2).f1966i;
                ArrayList arrayList2 = new ArrayList(list5.size());
                int size2 = list5.size();
                while (i4 < size2) {
                    arrayList2.add(AbstractC3404t.m5965a((C0404a) list5.get(i4), AbstractC3404t.f11566t, c1245b4));
                    i4++;
                }
                return arrayList2;
            case 9:
                return ((C0404a) obj2).f1964a.toLanguageTag();
            case 10:
                long j5 = ((C1506c) obj2).f5254a;
                if (C1506c.m2720b(j5, 9205357640488583168L)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(C1506c.m2722d(j5));
                C0072s c0072s6 = AbstractC3404t.f11547a;
                return AbstractC2350m.m4576e(fValueOf, Float.valueOf(C1506c.m2723e(j5)));
            case 11:
                C1245b c1245b5 = (C1245b) obj;
                C3397m c3397m = (C3397m) obj2;
                C0825f c0825f = new C0825f(c3397m.f11487a);
                C0072s c0072s7 = AbstractC3404t.f11547a;
                C0827h c0827h = new C0827h(c3397m.f11488b);
                Object objM5965a3 = AbstractC3404t.m5965a(new C0916l(c3397m.f11489c), AbstractC3404t.f11563q, c1245b5);
                C0831l c0831l = c3397m.f11490d;
                C0831l c0831l2 = C0831l.f3248c;
                return AbstractC2350m.m4576e(c0825f, c0827h, objM5965a3, AbstractC3404t.m5965a(c0831l, AbstractC3404t.f11558l, c1245b5));
            case 12:
                C1245b c1245b6 = (C1245b) obj;
                C1551J c1551j = (C1551J) obj2;
                return AbstractC2350m.m4576e(AbstractC3404t.m5965a(new C1574r(c1551j.f5358a), AbstractC3404t.f11562p, c1245b6), AbstractC3404t.m5965a(new C1506c(c1551j.f5359b), AbstractC3404t.f11564r, c1245b6), Float.valueOf(c1551j.f5360c));
            case 13:
                C1245b c1245b7 = (C1245b) obj;
                C3405u c3405u = (C3405u) obj2;
                C1574r c1574r = new C1574r(c3405u.f11567a.mo1615b());
                C3403s c3403s = AbstractC3404t.f11562p;
                Object objM5965a4 = AbstractC3404t.m5965a(c1574r, c3403s, c1245b7);
                C0916l c0916l = new C0916l(c3405u.f11568b);
                C3403s c3403s2 = AbstractC3404t.f11563q;
                Object objM5965a5 = AbstractC3404t.m5965a(c0916l, c3403s2, c1245b7);
                C0065l c0065l = c3405u.f11569c;
                C0065l c0065l2 = C0065l.f176j;
                Object objM5965a6 = AbstractC3404t.m5965a(c0065l, AbstractC3404t.f11559m, c1245b7);
                C0063j c0063j = c3405u.f11570d;
                C0064k c0064k = c3405u.f11571e;
                String str4 = c3405u.f11573g;
                Object objM5965a7 = AbstractC3404t.m5965a(new C0916l(c3405u.f11574h), c3403s2, c1245b7);
                Object objM5965a8 = AbstractC3404t.m5965a(c3405u.f11575i, AbstractC3404t.f11560n, c1245b7);
                Object objM5965a9 = AbstractC3404t.m5965a(c3405u.f11576j, AbstractC3404t.f11557k, c1245b7);
                C0405b c0405b = c3405u.f11577k;
                C0405b c0405b2 = C0405b.f1965k;
                Object objM5965a10 = AbstractC3404t.m5965a(c0405b, AbstractC3404t.f11565s, c1245b7);
                Object objM5965a11 = AbstractC3404t.m5965a(new C1574r(c3405u.f11578l), c3403s, c1245b7);
                Object objM5965a12 = AbstractC3404t.m5965a(c3405u.f11579m, AbstractC3404t.f11556j, c1245b7);
                C1551J c1551j2 = c3405u.f11580n;
                C1551J c1551j3 = C1551J.f5357d;
                return AbstractC2350m.m4576e(objM5965a4, objM5965a5, objM5965a6, c0063j, c0064k, -1, str4, objM5965a7, objM5965a8, objM5965a9, objM5965a10, objM5965a11, objM5965a12, AbstractC3404t.m5965a(c1551j2, AbstractC3404t.f11561o, c1245b7));
            case 14:
                return Integer.valueOf(((C0826g) obj2).f3242a);
            case 15:
                C0830k c0830k = (C0830k) obj2;
                return AbstractC2350m.m4576e(Float.valueOf(c0830k.f3246a), Float.valueOf(c0830k.f3247b));
            case 16:
                C1245b c1245b8 = (C1245b) obj;
                C0831l c0831l3 = (C0831l) obj2;
                C0916l c0916l2 = new C0916l(c0831l3.f3249a);
                C3403s c3403s3 = AbstractC3404t.f11563q;
                return AbstractC2350m.m4576e(AbstractC3404t.m5965a(c0916l2, c3403s3, c1245b8), AbstractC3404t.m5965a(new C0916l(c0831l3.f3250b), c3403s3, c1245b8));
            case 17:
                C1245b c1245b9 = (C1245b) obj;
                C3409y c3409y = (C3409y) obj2;
                C3405u c3405u2 = c3409y.f11602a;
                C0072s c0072s8 = AbstractC3404t.f11554h;
                return AbstractC2350m.m4576e(AbstractC3404t.m5965a(c3405u2, c0072s8, c1245b9), AbstractC3404t.m5965a(c3409y.f11603b, c0072s8, c1245b9), AbstractC3404t.m5965a(c3409y.f11604c, c0072s8, c1245b9), AbstractC3404t.m5965a(c3409y.f11605d, c0072s8, c1245b9));
            case 18:
                long j6 = ((C3410z) obj2).f11608a;
                int i5 = C3410z.f11607c;
                Integer numValueOf = Integer.valueOf((int) (j6 >> 32));
                C0072s c0072s9 = AbstractC3404t.f11547a;
                return AbstractC2350m.m4576e(numValueOf, Integer.valueOf((int) (j6 & 4294967295L)));
            case 19:
                long j7 = ((C0916l) obj2).f3552a;
                if (C0916l.m1722a(j7, C0916l.f3551c)) {
                    return Boolean.FALSE;
                }
                Float fValueOf2 = Float.valueOf(C0916l.m1724c(j7));
                C0072s c0072s10 = AbstractC3404t.f11547a;
                return AbstractC2350m.m4576e(fValueOf2, new C0917m(C0916l.m1723b(j7)));
            case 20:
                String str5 = ((C3383B) obj2).f11446a;
                C0072s c0072s11 = AbstractC3404t.f11547a;
                return str5;
            default:
                String str6 = ((C3384C) obj2).f11447a;
                C0072s c0072s12 = AbstractC3404t.f11547a;
                return str6;
        }
    }
}
