package p185q;

import p112a0.C1555N;
import p112a0.C1574r;
import p118b0.C1810d;
import p159k1.C2412i;
import p190r.AbstractC2854d;
import p190r.C2876o;
import p190r.C2880q;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: q.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2712c extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C2712c f9217k;

    /* JADX INFO: renamed from: l */
    public static final C2712c f9218l;

    /* JADX INFO: renamed from: m */
    public static final C2712c f9219m;

    /* JADX INFO: renamed from: n */
    public static final C2712c f9220n;

    /* JADX INFO: renamed from: o */
    public static final C2712c f9221o;

    /* JADX INFO: renamed from: p */
    public static final C2712c f9222p;

    /* JADX INFO: renamed from: q */
    public static final C2712c f9223q;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9224j;

    static {
        int i4 = 1;
        f9217k = new C2712c(i4, 0);
        f9218l = new C2712c(i4, 1);
        f9219m = new C2712c(i4, 2);
        f9220n = new C2712c(i4, 3);
        f9221o = new C2712c(i4, 4);
        f9222p = new C2712c(i4, 5);
        f9223q = new C2712c(i4, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2712c(int i4, int i5) {
        super(i4);
        this.f9224j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f9224j) {
            case 0:
                return obj;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                long jM2985a = C1574r.m2985a(((C1574r) obj).f5405a, C1810d.f6346t);
                return new C2880q(C1574r.m2988d(jM2985a), C1574r.m2992h(jM2985a), C1574r.m2991g(jM2985a), C1574r.m2989e(jM2985a));
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                long j4 = ((C1555N) obj).f5374a;
                return new C2876o(C1555N.m2866b(j4), C1555N.m2867c(j4));
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                C2876o c2876o = (C2876o) obj;
                float f = c2876o.f9847a;
                float f4 = c2876o.f9848b;
                return new C1555N((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L));
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return AbstractC2854d.m5486m(7, null);
            default:
                return AbstractC2690B.f9156c;
        }
    }
}
