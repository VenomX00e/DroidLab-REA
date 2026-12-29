package p033G2;

import p037H2.C0765c;
import p060M2.C1077a;
import p060M2.C1084h;
import p133e3.C2063i;
import p137f3.C2101b;
import p156j3.AbstractC2350m;
import p159k1.C2412i;
import p211v3.InterfaceC3202a;

/* JADX INFO: renamed from: G2.h */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0639h implements InterfaceC3202a {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f2668i;

    public /* synthetic */ C0639h(int i4) {
        this.f2668i = i4;
    }

    @Override // p211v3.InterfaceC3202a
    /* JADX INFO: renamed from: a */
    public final Object mo135a() {
        int i4 = 1;
        switch (this.f2668i) {
            case 0:
                return new C0765c(2);
            case 1:
                return new C0765c(10);
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                return new C0765c(11);
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                return new C0765c(0);
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                return new C0765c(9);
            case C2412i.STRING_FIELD_NUMBER /* 5 */:
                return new C0765c(6);
            case C2412i.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0765c(12);
            case C2412i.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0765c(5);
            case C2412i.BYTES_FIELD_NUMBER /* 8 */:
                return AbstractC2350m.m4592u(C1077a.f3999k, C1077a.f3990b, C1077a.f4005q, C1077a.f3991c, C1077a.f3997i, C1077a.f3995g, C1077a.f4002n, C1077a.f3998j, C1077a.f3992d, C1077a.f4007s, C1084h.f4033a, C1077a.f3996h, C1077a.f4004p, C1077a.f3993e, C1077a.f3994f, C1077a.f4001m, C1077a.f4003o, C1077a.f4006r, C1077a.f4000l);
            case 9:
                return new C2063i();
            case 10:
                return new C2063i();
            default:
                return new C2101b(i4);
        }
    }
}
