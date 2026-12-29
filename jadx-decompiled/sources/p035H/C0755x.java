package p035H;

import java.util.Arrays;
import p071P.C1192b;
import p087T.InterfaceC1364l;
import p152i3.C2246m;
import p156j3.AbstractC2362y;
import p159k1.C2412i;
import p177o0.AbstractC2639e;
import p190r.C2861g0;
import p211v3.InterfaceC3204c;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: H.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0755x extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f3082j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f3083k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f3084l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f3085m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0755x(int i4, int i5, Object obj, Object obj2) {
        super(2);
        this.f3082j = i5;
        this.f3084l = obj;
        this.f3085m = obj2;
        this.f3083k = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f3082j) {
            case 0:
                ((Number) obj2).intValue();
                C0748t0[] c0748t0Arr = (C0748t0[]) this.f3084l;
                C0713d.m1382b((C0748t0[]) Arrays.copyOf(c0748t0Arr, c0748t0Arr.length), (InterfaceC3206e) this.f3085m, (C0741q) obj, C0713d.m1379Q(this.f3083k | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                C0713d.m1381a((C0748t0) this.f3084l, (C1192b) this.f3085m, (C0741q) obj, C0713d.m1379Q(this.f3083k | 1));
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ((Number) obj2).intValue();
                C1192b c1192b = (C1192b) this.f3084l;
                int iM1379Q = C0713d.m1379Q(this.f3083k) | 1;
                c1192b.m2132d(this.f3085m, (C0741q) obj, iM1379Q);
                break;
            case C2412i.INTEGER_FIELD_NUMBER /* 3 */:
                ((Number) obj2).intValue();
                AbstractC2639e.m5097b((InterfaceC1364l) this.f3084l, (InterfaceC3206e) this.f3085m, (C0741q) obj, C0713d.m1379Q(this.f3083k | 1));
                break;
            case C2412i.LONG_FIELD_NUMBER /* 4 */:
                ((Number) obj2).intValue();
                C2861g0 c2861g0 = (C2861g0) this.f3084l;
                int iM1379Q2 = C0713d.m1379Q(this.f3083k | 1);
                c2861g0.m5491a(this.f3085m, (C0741q) obj, iM1379Q2);
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC2362y.m4630a((InterfaceC1364l) this.f3084l, (InterfaceC3204c) this.f3085m, (C0741q) obj, C0713d.m1379Q(this.f3083k | 1));
                break;
        }
        return C2246m.f7694a;
    }
}
