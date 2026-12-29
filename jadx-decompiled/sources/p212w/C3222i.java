package p212w;

import p035H.C0713d;
import p035H.C0741q;
import p079R.C1305w;
import p087T.InterfaceC1364l;
import p152i3.C2246m;
import p211v3.InterfaceC3206e;
import p211v3.InterfaceC3208g;
import p216w3.AbstractC3285i;
import p217x.C3315h;
import p222y.C3376u;
import p222y.C3379x;

/* JADX INFO: renamed from: w.i */
/* JADX INFO: loaded from: classes.dex */
public final class C3222i extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10943j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f10944k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f10945l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3222i(int i4, int i5, Object obj) {
        super(2);
        this.f10943j = i5;
        this.f10945l = obj;
        this.f10944k = i4;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f10943j) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC3225l.m5826a((InterfaceC1364l) this.f10945l, (C0741q) obj, C0713d.m1379Q(this.f10944k | 1));
                break;
            default:
                C0741q c0741q = (C0741q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0741q.m1429A()) {
                    c0741q.m1442O();
                } else {
                    C1305w c1305w = ((C3376u) this.f10945l).f11408b.f11406a;
                    int i4 = this.f10944k;
                    C3315h c3315hM2345b = c1305w.m2345b(i4);
                    int i5 = i4 - c3315hM2345b.f11209a;
                    ((InterfaceC3208g) c3315hM2345b.f11211c.f5313k).mo1040j(C3379x.f11435a, Integer.valueOf(i5), c0741q, 0);
                }
                break;
        }
        return C2246m.f7694a;
    }
}
