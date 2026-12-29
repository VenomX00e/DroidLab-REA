package p058M0;

import p035H.C0713d;
import p035H.C0741q;
import p071P.C1192b;
import p087T.C1356d;
import p152i3.C2246m;
import p211v3.InterfaceC3202a;
import p211v3.InterfaceC3206e;
import p216w3.AbstractC3285i;

/* JADX INFO: renamed from: M0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1052c extends AbstractC3285i implements InterfaceC3206e {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1356d f3918j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f3919k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC3202a f3920l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C1075z f3921m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C1192b f3922n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1052c(C1356d c1356d, long j4, InterfaceC3202a interfaceC3202a, C1075z c1075z, C1192b c1192b, int i4) {
        super(2);
        this.f3918j = c1356d;
        this.f3919k = j4;
        this.f3920l = interfaceC3202a;
        this.f3921m = c1075z;
        this.f3922n = c1192b;
    }

    @Override // p211v3.InterfaceC3206e
    /* JADX INFO: renamed from: f */
    public final Object mo63f(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iM1379Q = C0713d.m1379Q(24967);
        AbstractC1065p.m1933b(this.f3918j, this.f3919k, this.f3920l, this.f3921m, this.f3922n, (C0741q) obj, iM1379Q);
        return C2246m.f7694a;
    }
}
