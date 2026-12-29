package p071P;

import p035H.C0713d;
import p035H.C0741q;
import p075Q.C1252i;
import p075Q.InterfaceC1246c;
import p087T.InterfaceC1364l;
import p152i3.C2246m;
import p159k1.C2412i;
import p177o0.AbstractC2639e;
import p177o0.C2631N;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;
import p217x.C3303E;

/* JADX INFO: renamed from: P.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1191a extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f4432j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f4433k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f4434l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f4435m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f4436n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1191a(int i4, int i5, Object obj, Object obj2, Object obj3) {
        super(2);
        this.f4432j = i5;
        this.f4434l = obj;
        this.f4433k = obj2;
        this.f4436n = obj3;
        this.f4435m = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f4432j) {
            case 0:
                ((Number) obj2).intValue();
                C1192b c1192b = (C1192b) this.f4434l;
                int iM1379Q = C0713d.m1379Q(this.f4435m) | 1;
                c1192b.m2133e(this.f4433k, this.f4436n, (C0741q) obj, iM1379Q);
                break;
            case 1:
                ((Number) obj2).intValue();
                C1252i c1252i = (C1252i) this.f4436n;
                C1192b c1192b2 = (C1192b) this.f4434l;
                int iM1379Q2 = C0713d.m1379Q(this.f4435m | 1);
                c1252i.mo2247c(this.f4433k, c1192b2, (C0741q) obj, iM1379Q2);
                break;
            case C2412i.FLOAT_FIELD_NUMBER /* 2 */:
                ((Number) obj2).intValue();
                AbstractC2639e.m5098c((C2631N) this.f4434l, (InterfaceC1364l) this.f4433k, (InterfaceC3206e) this.f4436n, (C0741q) obj, C0713d.m1379Q(this.f4435m | 1));
                break;
            default:
                ((Number) obj2).intValue();
                C3303E c3303e = (C3303E) this.f4436n;
                C1192b c1192b3 = (C1192b) this.f4434l;
                int iM1379Q3 = C0713d.m1379Q(this.f4435m | 1);
                c3303e.mo2247c(this.f4433k, c1192b3, (C0741q) obj, iM1379Q3);
                break;
        }
        return C2246m.f7694a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1191a(InterfaceC1246c interfaceC1246c, Object obj, C1192b c1192b, int i4, int i5) {
        super(2);
        this.f4432j = i5;
        this.f4436n = interfaceC1246c;
        this.f4433k = obj;
        this.f4434l = c1192b;
        this.f4435m = i4;
    }
}
