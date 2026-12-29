package p191r0;

import p103Y.AbstractC1461c;
import p103Y.C1459a;
import p103Y.C1475q;
import p152i3.C2246m;
import p159k1.C2412i;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: r0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2964m extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C2964m f10149k;

    /* JADX INFO: renamed from: l */
    public static final C2964m f10150l;

    /* JADX INFO: renamed from: m */
    public static final C2964m f10151m;

    /* JADX INFO: renamed from: n */
    public static final C2964m f10152n;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10153j;

    static {
        int i4 = 1;
        f10149k = new C2964m(i4, 0);
        f10150l = new C2964m(i4, 1);
        f10151m = new C2964m(i4, 2);
        f10152n = new C2964m(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2964m(int i4) {
        super(1);
        this.f10153j = 6;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f10153j) {
            case 0:
                return C2246m.f7694a;
            case 1:
                return Boolean.TRUE;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return Boolean.FALSE;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return Boolean.valueOf(AbstractC2905H.m5565g(obj));
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                Boolean boolM2557B = AbstractC1461c.m2557B((C1475q) obj);
                return Boolean.valueOf(boolM2557B != null ? boolM2557B.booleanValue() : true);
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                Boolean boolM2557B2 = AbstractC1461c.m2557B((C1475q) obj);
                return Boolean.valueOf(boolM2557B2 != null ? boolM2557B2.booleanValue() : true);
            default:
                Boolean boolM2557B3 = AbstractC1461c.m2557B((C1475q) obj);
                return Boolean.valueOf(boolM2557B3 != null ? boolM2557B3.booleanValue() : false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2964m(int i4, int i5) {
        super(i4);
        this.f10153j = i5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2964m(C1459a c1459a, int i4) {
        super(1);
        this.f10153j = i4;
    }
}
