package p103Y;

import p152i3.C2246m;
import p159k1.C2412i;
import p211v3.InterfaceC3204c;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: Y.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1466h extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C1466h f5124k;

    /* JADX INFO: renamed from: l */
    public static final C1466h f5125l;

    /* JADX INFO: renamed from: m */
    public static final C1466h f5126m;

    /* JADX INFO: renamed from: n */
    public static final C1466h f5127n;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f5128j;

    static {
        int i4 = 1;
        f5124k = new C1466h(i4, 0);
        f5125l = new C1466h(i4, 1);
        f5126m = new C1466h(i4, 2);
        f5127n = new C1466h(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1466h(int i4, int i5) {
        super(i4);
        this.f5128j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        switch (this.f5128j) {
            case 0:
                ((InterfaceC1467i) obj).mo2595b(false);
                return C2246m.f7694a;
            case 1:
                int i4 = ((C1459a) obj).f5112a;
                return C1472n.f5141b;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                int i5 = ((C1459a) obj).f5112a;
                return C1472n.f5141b;
            default:
                Boolean boolM2557B = AbstractC1461c.m2557B((C1475q) obj);
                return Boolean.valueOf(boolM2557B != null ? boolM2557B.booleanValue() : false);
        }
    }
}
