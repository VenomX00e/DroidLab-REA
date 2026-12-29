package p191r0;

import p035H.C0713d;
import p035H.C0741q;
import p071P.C1192b;
import p087T.C1356d;
import p087T.InterfaceC1364l;
import p107Z.C1506c;
import p152i3.C2246m;
import p159k1.C2412i;
import p167m.C2528a;
import p186q0.InterfaceC2772f0;
import p199t.C3115k0;
import p199t.C3121n0;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;
import p216w3.C3292p;

/* JADX INFO: renamed from: r0.J */
/* JADX INFO: loaded from: classes.dex */
public final class C2909J extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f9978j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9979k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f9980l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f9981m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2909J(Object obj, Object obj2, Object obj3, int i4) {
        super(2);
        this.f9978j = i4;
        this.f9981m = obj;
        this.f9979k = obj2;
        this.f9980l = obj3;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f9978j) {
            case 0:
                C0741q c0741q = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q.m1429A()) {
                    c0741q.m1442O();
                } else {
                    AbstractC2943b0.m5595a((C2974r) this.f9981m, (C2926S) this.f9979k, (InterfaceC3206e) this.f9980l, c0741q, 0);
                }
                break;
            case 1:
                ((Number) obj2).intValue();
                AbstractC2943b0.m5595a((InterfaceC2772f0) this.f9981m, (C2926S) this.f9979k, (InterfaceC3206e) this.f9980l, (C0741q) obj, C0713d.m1379Q(1));
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                C3292p c3292p = (C3292p) this.f9981m;
                float f = fFloatValue - c3292p.f11161i;
                C3121n0 c3121n0 = (C3121n0) this.f9979k;
                C3115k0 c3115k0 = (C3115k0) this.f9980l;
                long jM5769f = c3121n0.m5769f(c3121n0.m5766c(f));
                C3121n0 c3121n1 = c3115k0.f10693a;
                c3292p.f11161i += c3121n0.m5766c(C1506c.m2722d(C3121n0.m5764a(c3121n1, c3121n1.f10722g, jM5769f, 1)));
                break;
            default:
                ((Number) obj2).intValue();
                C2528a.m4932a((InterfaceC1364l) this.f9981m, (C1356d) this.f9979k, (C1192b) this.f9980l, (C0741q) obj, C0713d.m1379Q(3079));
                break;
        }
        return C2246m.f7694a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2909J(Object obj, Object obj2, InterfaceC3206e interfaceC3206e, int i4, int i5) {
        super(2);
        this.f9978j = i5;
        this.f9981m = obj;
        this.f9979k = obj2;
        this.f9980l = interfaceC3206e;
    }
}
