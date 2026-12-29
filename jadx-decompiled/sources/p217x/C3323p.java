package p217x;

import p035H.C0713d;
import p035H.C0741q;
import p071P.C1192b;
import p152i3.C2246m;
import p156j3.AbstractC2350m;
import p167m.C2528a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;
import p222y.C3376u;

/* JADX INFO: renamed from: x.p */
/* JADX INFO: loaded from: classes.dex */
public final class C3323p extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f11232j = 1;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f11233k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f11234l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f11235m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f11236n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f11237o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3323p(Object obj, int i4, C3328u c3328u, C1192b c1192b, int i5) {
        super(2);
        this.f11233k = obj;
        this.f11234l = i4;
        this.f11236n = c3328u;
        this.f11237o = c1192b;
        this.f11235m = i5;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        switch (this.f11232j) {
            case 0:
                ((Number) obj2).intValue();
                C3376u c3376u = (C3376u) this.f11236n;
                AbstractC2350m.m4575d(c3376u, this.f11233k, this.f11234l, this.f11237o, (C0741q) obj, C0713d.m1379Q(this.f11235m | 1));
                break;
            default:
                ((Number) obj2).intValue();
                C3328u c3328u = (C3328u) this.f11236n;
                C1192b c1192b = (C1192b) this.f11237o;
                C2528a.m4933b(this.f11233k, this.f11234l, c3328u, c1192b, (C0741q) obj, C0713d.m1379Q(this.f11235m | 1));
                break;
        }
        return C2246m.f7694a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3323p(C3376u c3376u, Object obj, int i4, Object obj2, int i5) {
        super(2);
        this.f11236n = c3376u;
        this.f11233k = obj;
        this.f11234l = i4;
        this.f11237o = obj2;
        this.f11235m = i5;
    }
}
