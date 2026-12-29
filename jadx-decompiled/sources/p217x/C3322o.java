package p217x;

import p035H.C0713d;
import p035H.C0741q;
import p152i3.C2246m;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;
import p222y.C3376u;

/* JADX INFO: renamed from: x.o */
/* JADX INFO: loaded from: classes.dex */
public final class C3322o extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11228j = 0;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C3376u f11229k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f11230l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f11231m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3322o(int i4, Object obj, C3376u c3376u) {
        super(2);
        this.f11229k = c3376u;
        this.f11230l = i4;
        this.f11231m = obj;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f11228j) {
            case 0:
                C0741q c0741q = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q.m1429A()) {
                    c0741q.m1442O();
                } else {
                    this.f11229k.m5950a(this.f11230l, this.f11231m, c0741q, 0);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int iM1379Q = C0713d.m1379Q(1);
                this.f11229k.m5950a(this.f11230l, this.f11231m, (C0741q) obj, iM1379Q);
                break;
        }
        return C2246m.f7694a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3322o(C3376u c3376u, int i4, Object obj, int i5) {
        super(2);
        this.f11229k = c3376u;
        this.f11230l = i4;
        this.f11231m = obj;
    }
}
