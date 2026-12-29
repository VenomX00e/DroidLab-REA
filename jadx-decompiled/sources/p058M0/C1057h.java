package p058M0;

import p014C3.InterfaceC0144e;
import p152i3.C2246m;
import p159k1.C2412i;
import p211v3.InterfaceC3204c;
import p213w0.AbstractC3258s;
import p213w0.C3248i;
import p213w0.C3255p;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: M0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1057h extends AbstractC3285i implements InterfaceC3204c {

    /* JADX INFO: renamed from: k */
    public static final C1057h f3935k;

    /* JADX INFO: renamed from: l */
    public static final C1057h f3936l;

    /* JADX INFO: renamed from: m */
    public static final C1057h f3937m;

    /* JADX INFO: renamed from: n */
    public static final C1057h f3938n;

    /* JADX INFO: renamed from: o */
    public static final C1057h f3939o;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3940j;

    static {
        int i4 = 1;
        f3935k = new C1057h(i4, 0);
        f3936l = new C1057h(i4, 1);
        f3937m = new C1057h(i4, 2);
        f3938n = new C1057h(i4, 3);
        f3939o = new C1057h(i4, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1057h(int i4, int i5) {
        super(i4);
        this.f3940j = i5;
    }

    @Override // p211v3.InterfaceC3204c
    /* JADX INFO: renamed from: h */
    public final Object mo64h(Object obj) {
        int i4 = this.f3940j;
        C2246m c2246m = C2246m.f7694a;
        switch (i4) {
            case 0:
                ((Number) obj).longValue();
                break;
            case 1:
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                InterfaceC0144e[] interfaceC0144eArr = AbstractC3258s.f11091a;
                ((C3248i) obj).m5836d(C3255p.f11078q, c2246m);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                break;
            default:
                C1071v c1071v = (C1071v) obj;
                if (c1071v.isAttachedToWindow()) {
                    c1071v.m1946l();
                }
                break;
        }
        return c2246m;
    }
}
