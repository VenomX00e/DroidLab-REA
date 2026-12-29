package p190r;

import p045J0.C0909e;
import p045J0.C0910f;
import p045J0.C0911g;
import p045J0.C0913i;
import p107Z.C1506c;
import p107Z.C1507d;
import p107Z.C1509f;
import p111a.AbstractC1541a;
import p152i3.C2246m;
import p159k1.C2412i;
import p183p2.AbstractC2686a;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;
import p226y3.AbstractC3457a;

/* JADX INFO: renamed from: r.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2863h0 extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: A */
    public static final C2863h0 f9792A;

    /* JADX INFO: renamed from: B */
    public static final C2863h0 f9793B;

    /* JADX INFO: renamed from: C */
    public static final C2863h0 f9794C;

    /* JADX INFO: renamed from: k */
    public static final C2863h0 f9795k;

    /* JADX INFO: renamed from: l */
    public static final C2863h0 f9796l;

    /* JADX INFO: renamed from: m */
    public static final C2863h0 f9797m;

    /* JADX INFO: renamed from: n */
    public static final C2863h0 f9798n;

    /* JADX INFO: renamed from: o */
    public static final C2863h0 f9799o;

    /* JADX INFO: renamed from: p */
    public static final C2863h0 f9800p;

    /* JADX INFO: renamed from: q */
    public static final C2863h0 f9801q;

    /* JADX INFO: renamed from: r */
    public static final C2863h0 f9802r;

    /* JADX INFO: renamed from: s */
    public static final C2863h0 f9803s;

    /* JADX INFO: renamed from: t */
    public static final C2863h0 f9804t;

    /* JADX INFO: renamed from: u */
    public static final C2863h0 f9805u;

    /* JADX INFO: renamed from: v */
    public static final C2863h0 f9806v;

    /* JADX INFO: renamed from: w */
    public static final C2863h0 f9807w;

    /* JADX INFO: renamed from: x */
    public static final C2863h0 f9808x;

    /* JADX INFO: renamed from: y */
    public static final C2863h0 f9809y;

    /* JADX INFO: renamed from: z */
    public static final C2863h0 f9810z;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9811j;

    static {
        int i4 = 1;
        f9795k = new C2863h0(i4, 0);
        f9796l = new C2863h0(i4, 1);
        f9797m = new C2863h0(i4, 2);
        f9798n = new C2863h0(i4, 3);
        f9799o = new C2863h0(i4, 4);
        f9800p = new C2863h0(i4, 5);
        f9801q = new C2863h0(i4, 6);
        f9802r = new C2863h0(i4, 7);
        f9803s = new C2863h0(i4, 8);
        f9804t = new C2863h0(i4, 9);
        f9805u = new C2863h0(i4, 10);
        f9806v = new C2863h0(i4, 11);
        f9807w = new C2863h0(i4, 12);
        f9808x = new C2863h0(i4, 13);
        f9809y = new C2863h0(i4, 14);
        f9810z = new C2863h0(i4, 15);
        f9792A = new C2863h0(i4, 16);
        f9793B = new C2863h0(i4, 17);
        f9794C = new C2863h0(i4, 18);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2863h0(int i4, int i5) {
        super(i4);
        this.f9811j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f9811j) {
            case 0:
                ((InterfaceC3202a) obj).mo135a();
                return C2246m.f7694a;
            case 1:
                long j4 = ((C0910f) obj).f3538a;
                return new C2876o(Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)));
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                C2876o c2876o = (C2876o) obj;
                return new C0910f((((long) Float.floatToRawIntBits(c2876o.f9847a)) << 32) | (((long) Float.floatToRawIntBits(c2876o.f9848b)) & 4294967295L));
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return new C2874n(((C0909e) obj).f3537i);
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return new C0909e(((C2874n) obj).f9846a);
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return new C2874n(((Number) obj).floatValue());
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return Float.valueOf(((C2874n) obj).f9846a);
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                long j5 = ((C0911g) obj).f3539a;
                return new C2876o((int) (j5 >> 32), (int) (j5 & 4294967295L));
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                C2876o c2876o2 = (C2876o) obj;
                return new C0911g(AbstractC2686a.m5192d(Math.round(c2876o2.f9847a), Math.round(c2876o2.f9848b)));
            case 9:
                long j6 = ((C0913i) obj).f3545a;
                return new C2876o((int) (j6 >> 32), (int) (j6 & 4294967295L));
            case 10:
                C2876o c2876o3 = (C2876o) obj;
                int iRound = Math.round(c2876o3.f9847a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(c2876o3.f9848b);
                return new C0913i(AbstractC3457a.m6040e(iRound, iRound2 >= 0 ? iRound2 : 0));
            case 11:
                return new C2874n(((Number) obj).intValue());
            case 12:
                return Integer.valueOf((int) ((C2874n) obj).f9846a);
            case 13:
                long j7 = ((C1506c) obj).f5254a;
                return new C2876o(C1506c.m2722d(j7), C1506c.m2723e(j7));
            case 14:
                C2876o c2876o4 = (C2876o) obj;
                return new C1506c(AbstractC2686a.m5193e(c2876o4.f9847a, c2876o4.f9848b));
            case 15:
                C1507d c1507d = (C1507d) obj;
                return new C2880q(c1507d.f5256a, c1507d.f5257b, c1507d.f5258c, c1507d.f5259d);
            case 16:
                C2880q c2880q = (C2880q) obj;
                return new C1507d(c2880q.f9855a, c2880q.f9856b, c2880q.f9857c, c2880q.f9858d);
            case 17:
                long j8 = ((C1509f) obj).f5268a;
                return new C2876o(C1509f.m2739d(j8), C1509f.m2737b(j8));
            default:
                C2876o c2876o5 = (C2876o) obj;
                return new C1509f(AbstractC1541a.m2831k(c2876o5.f9847a, c2876o5.f9848b));
        }
    }
}
